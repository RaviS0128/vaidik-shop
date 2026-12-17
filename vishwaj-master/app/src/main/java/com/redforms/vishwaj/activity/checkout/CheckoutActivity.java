package com.redforms.vishwaj.activity.checkout;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Toast;

import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.razorpay.Checkout;
import com.razorpay.PaymentData;
import com.razorpay.PaymentResultWithDataListener;
import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.checkout.adapter.DateSpinnerAdapter;
import com.redforms.vishwaj.activity.checkout.adapter.TimeSpinnerAdapter;
import com.redforms.vishwaj.activity.checkout.model.coupon_code_model.CouponCodeModel;
import com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model.DeliveryTimeDataItem;
import com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model.DeliveryTimeModel;
import com.redforms.vishwaj.activity.checkout.model.pincode.PincodeModel;
import com.redforms.vishwaj.activity.checkout.viewmodel.CheckoutViewModel;
import com.redforms.vishwaj.databinding.ActivityCheckoutBinding;
import com.redforms.vishwaj.utility.BaseActivity;
import com.redforms.vishwaj.utility.DatePickerHelper;
import com.redforms.vishwaj.utility.MathCalculation;
import com.redforms.vishwaj.utility.SetRupeesSymbole;
import com.redforms.vishwaj.utility.StaticContent;
import com.redforms.vishwaj.utility.SuccessDialog;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class CheckoutActivity extends BaseActivity implements PaymentResultWithDataListener {
    private ActivityCheckoutBinding binding;
    private String mTotalAmount, mTotalCount, mOrderGUID;
    private double defaultTotal = 0;
    private double showTotal = 0;
    private CheckoutViewModel checkoutViewModel;
    private int mCouponCodeValue = 0;
    private PincodeModel mPincode;
    private CouponCodeModel mCouponCode;
    private DateSpinnerAdapter dateSpinnerAdapter;
    private DeliveryTimeModel mDeliveryTimeModel;
    private SuccessDialog mSuccessDialog;
    private Checkout checkout = new Checkout();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCheckoutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        events();
    }

    private void events() {
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            mTotalAmount = bundle.getString(StaticContent.IntentKey.TOTAL_AMOUNT);
            mTotalCount = bundle.getString(StaticContent.IntentKey.TOTAL_ITEM);
            mOrderGUID = bundle.getString(StaticContent.IntentKey.ORDER_GUID);
        } else {
            finish();
        }
        mSuccessDialog = new SuccessDialog(this);
        checkoutViewModel = new ViewModelProvider(this).get(CheckoutViewModel.class);
        checkoutViewModel.getDeliveryDateTime();
        showLoader();
        observeViewModel();
        binding.textItems.setText(mTotalCount);
        SetRupeesSymbole.setRupees(binding.textTotal, mTotalAmount);
        binding.textOldAmount.setVisibility(View.GONE);
        defaultTotal = Double.parseDouble(mTotalAmount);
        binding.btnCouponCodeApply.setOnClickListener(view -> {
            if (!binding.editCouponCode.getText().toString().isEmpty()) {
                checkoutViewModel.couponCode(binding.editCouponCode.getText().toString());
                showLoader();
            } else {
                binding.editCouponCode.setError("Enter coupon code");
            }
        });

        binding.editPincode.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (editable.length() == 6) {
                    checkoutViewModel.getPinCode(editable.toString());

                } else {
                    mPincode = null;
                    calculation();
                }
            }
        });

        binding.spinnerDeliveryDate.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                List<String> timeList = new ArrayList<>();
                int count = mDeliveryTimeModel.getResponseData().size();
                for (int k = 0; k < count; k++) {
                    timeList.add(mDeliveryTimeModel.getResponseData().get(k).getFirsttslot());
                    timeList.add(mDeliveryTimeModel.getResponseData().get(k).getSecondslot());
                    timeList.add(mDeliveryTimeModel.getResponseData().get(k).getThirdtslot());
                    timeList.add(mDeliveryTimeModel.getResponseData().get(k).getFourthslot());
                    timeList.add(mDeliveryTimeModel.getResponseData().get(k).getFifthslot());
                }
                TimeSpinnerAdapter timeSpinnerAdapter = new TimeSpinnerAdapter(getApplicationContext(), R.layout.spinner_selected, timeList);
                binding.spinnerDeliveryTime.setAdapter(timeSpinnerAdapter);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        binding.btnPlaceOrder.setOnClickListener(view -> {
            if (isValid()) {
                if (binding.radioPayOnline.isChecked()) {
                    startPayment();
                } else {
                    if (mPincode != null) {
                        showLoader();
                        DeliveryTimeDataItem dataItem = (DeliveryTimeDataItem) binding.spinnerDeliveryDate.getSelectedItem();

                        checkoutViewModel.placeOrder(mOrderGUID,
                                binding.editFirstname.getText().toString(),
                                binding.editLastName.getText().toString(),
                                binding.editAddress.getText().toString(),
                                binding.editLandmark.getText().toString(),
                                binding.editCity.getText().toString(),
                                binding.editPincode.getText().toString(),
                                binding.editContactNumber.getText().toString(),
                                "COD",
                                "COD",
                                String.valueOf(mPincode.getResponseData().get(0).getCharge()),
                                dataItem.getScheduledate(),
                                binding.spinnerDeliveryTime.getSelectedItem().toString());

                    } else {
                        Toast.makeText(getApplicationContext(), "Delivery not available for your location", Toast.LENGTH_SHORT).show();
                    }

                }
            }
        });

        setData();
    }

    private void setData() {
        binding.editFirstname.setText(getStringData(StaticContent.UserDetail.FIRST_NAME));
        binding.editLastName.setText(getStringData(StaticContent.UserDetail.LAST_NAME));
        binding.editLandmark.setText(getStringData(StaticContent.UserDetail.LAND_MARK));
        binding.editAddress.setText(getStringData(StaticContent.UserDetail.SHIPPING_ADDRESS));
        binding.editLandmark.setText(getStringData(StaticContent.UserDetail.LAND_MARK));
        binding.editCity.setText(getStringData(StaticContent.UserDetail.CITY));
        binding.editPincode.setText(getStringData(StaticContent.UserDetail.PINCODE));
        binding.editContactNumber.setText(getStringData(StaticContent.UserDetail.DELIVERY_CONTACT_NUMBER));
    }

    public void startPayment() {
      //  checkout.setKeyID("rzp_test_MBx7jHB5xabM9p");
        checkout.setKeyID("rzp_live_HX9HKyexw3rn07");

        checkout.setImage(R.drawable.logo);


        try {
            JSONObject options = new JSONObject();

            options.put("name", "VAIDIK SHOP");
            // options.put("description", "Reference No. #123456");
            //  options.put("order_id", "123456");//from response of step 3.
            options.put("currency", "INR");
            options.put("amount", String.valueOf(showTotal * 100));//pass amount in currency subunits
            //  options.put("order_id", "order_ughtjfbykg");
            options.put("prefill.email", getStringData(StaticContent.UserDetail.EMAIL_ID));
            options.put("prefill.contact", getStringData(StaticContent.UserDetail.MOBILE_NUMBER));
            JSONObject retryObj = new JSONObject();
            retryObj.put("enabled", true);
            retryObj.put("max_count", 4);
            options.put("retry", retryObj);

            checkout.open(this, options);

        } catch (Exception e) {
            Log.i("Exception", e.toString());
        }
    }

    private boolean isValid() {
        if (binding.editFirstname.getText().toString().isEmpty()) {
            alert("Info", "Enter first name");
            return false;
        }
        if (binding.editLastName.getText().toString().isEmpty()) {
            alert("Info", "Enter last name");
            return false;
        }
        if (binding.editAddress.getText().toString().isEmpty()) {
            alert("Info", "Enter address ");
            return false;
        }
        if (binding.editAddress.getText().toString().isEmpty()) {
            alert("Info", "Enter landmark ");
            return false;
        }
        if (binding.editAddress.getText().toString().isEmpty()) {
            alert("Info", "Enter city ");
            return false;
        }
        if (binding.editAddress.getText().toString().isEmpty()) {
            alert("Info", "Enter pincode ");
            return false;
        }
        if (binding.editAddress.getText().toString().isEmpty()) {
            alert("Info", "Enter valid contact number ");
            return false;
        }
        storeStringData(StaticContent.UserDetail.FIRST_NAME, binding.editFirstname.getText().toString());
        storeStringData(StaticContent.UserDetail.LAST_NAME, binding.editLastName.getText().toString());
        storeStringData(StaticContent.UserDetail.SHIPPING_ADDRESS, binding.editAddress.getText().toString());
        storeStringData(StaticContent.UserDetail.LAND_MARK, binding.editLandmark.getText().toString());
        storeStringData(StaticContent.UserDetail.CITY, binding.editCity.getText().toString());
        storeStringData(StaticContent.UserDetail.PINCODE, binding.editPincode.getText().toString());
        storeStringData(StaticContent.UserDetail.DELIVERY_CONTACT_NUMBER, binding.editContactNumber.getText().toString());
        return true;
    }

    private void observeViewModel() {

        checkoutViewModel.placeOrderData.observe(this, placeOrderModel -> {
            dismissLoader();
            if (placeOrderModel != null) {
                Intent intent = new Intent(StaticContent.IntentFilter.MY_CART);
                intent.putExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
                LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);

                Intent intentHomeNavigation = new Intent(StaticContent.IntentFilter.DASHBOARD);
                intent.putExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
                LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intentHomeNavigation);
                mSuccessDialog.showDialog("Order placed successfully", true, new SuccessDialog.DialogCloseInterface() {
                    @Override
                    public void dialogClosed(boolean isSucces) {
                        finish();
                    }
                });
            }
        });
        checkoutViewModel.pincodeData.observe(this, pincodeModel -> {
            dismissLoader();
            mPincode = pincodeModel;

            if (pincodeModel != null) {
            } else {
                alert("Pincode alert", "Delivery for pincode not available");
            }
            calculation();
        });
        checkoutViewModel.deliveryDateTimeData.observe(this, deliveryTimeModel -> {
            dismissLoader();
            if (deliveryTimeModel != null) {
                mDeliveryTimeModel = deliveryTimeModel;
                dateSpinnerAdapter = new DateSpinnerAdapter(getApplicationContext(), R.layout.spinner_member_ship_plan_selected, deliveryTimeModel.getResponseData());
                binding.spinnerDeliveryDate.setAdapter(dateSpinnerAdapter);
            } else {
                alert("Alert", "No Delivery date and time available", () -> finish());
            }
        });
        checkoutViewModel.couponCodeData.observe(this, couponCodeModel -> {
            mCouponCodeValue = 0;
            mCouponCode = couponCodeModel;
            dismissLoader();
            calculation();
            if (couponCodeModel != null) {
                mSuccessDialog.showDialog("Saved ".concat(getApplicationContext().getResources().getString(R.string.Rs).
                        concat(SetRupeesSymbole.indianFormat(MathCalculation.getDiscountedValue(mCouponCode.getResponseData().
                                get(0).getValue(), defaultTotal)))), true, new SuccessDialog.DialogCloseInterface() {
                    @Override
                    public void dialogClosed(boolean isSucces) {

                    }
                });

            } else {
                alert("Invalid coupon code", "Coupon code is not valid");
            }
        });
    }

    private void calculation() {
        if (mCouponCode != null) {
            if (mCouponCode.getResponseData().size() > 0) {
                long startDate = DatePickerHelper.getMillisecond(mCouponCode.getResponseData().get(0).getStartdate());
                long endDate = DatePickerHelper.getMillisecond(mCouponCode.getResponseData().get(0).getEnddate());
                long mCurrentDate = System.currentTimeMillis();
                if (startDate > mCurrentDate || mCurrentDate > endDate) {
                    alert("Coupon not valid", "Coupon code is not valid ");
                    binding.viewCouponCode.setVisibility(View.GONE);
                    binding.linearCouponCode.setVisibility(View.GONE);
                    binding.textCouponCodeValue.setVisibility(View.GONE);
                    binding.textOldAmount.setVisibility(View.GONE);
                    mCouponCodeValue = 0;
                    SetRupeesSymbole.setRupees(binding.textTotal, mTotalAmount);
                    return;
                } else {
                    mCouponCodeValue = mCouponCode.getResponseData().get(0).getValue();
                    binding.viewCouponCode.setVisibility(View.VISIBLE);
                    binding.linearCouponCode.setVisibility(View.VISIBLE);
                    binding.textCouponCodeValue.setVisibility(View.VISIBLE);
                    binding.textOldAmount.setVisibility(View.VISIBLE);
                    binding.textCouponCode.setText(mCouponCode.getResponseData().get(0).getCode());
                    /*String mCouponCodeAppliedAmount = MathCalculation.getDiscountedAmount(mCouponCode.getResponseData().get(0).getValue(), defaultTotal);
                    SetRupeesSymbole.setRupees(binding.textTotal, mCouponCodeAppliedAmount);*/
                    String mCouponCodeValue = MathCalculation.getDiscountedValue(mCouponCode.getResponseData().get(0).getValue(), defaultTotal);
                    SetRupeesSymbole.setRupees(binding.textCouponCodeValue, mCouponCodeValue);
                    binding.textCouponCodeValue.setText("-".concat(binding.textCouponCodeValue.getText().toString()));


                }
            } else {
                alert("Coupon not valid", "Coupon code is not valid ");
                binding.viewCouponCode.setVisibility(View.GONE);
                binding.linearCouponCode.setVisibility(View.GONE);
                binding.textCouponCodeValue.setVisibility(View.GONE);
                binding.textOldAmount.setVisibility(View.GONE);
                mCouponCodeValue = 0;
                SetRupeesSymbole.setRupees(binding.textTotal, mTotalAmount);
            }
        } else {
            binding.viewCouponCode.setVisibility(View.GONE);
            binding.linearCouponCode.setVisibility(View.GONE);
            binding.textCouponCodeValue.setVisibility(View.GONE);
            binding.textOldAmount.setVisibility(View.GONE);
            mCouponCodeValue = 0;
            SetRupeesSymbole.setRupees(binding.textTotal, mTotalAmount);
        }
        if (mPincode != null) {
            SetRupeesSymbole.setRupees(binding.textDeliveryCharge, String.valueOf(mPincode.getResponseData().get(0).getCharge()));
            binding.viewDeliveryCharge.setVisibility(View.VISIBLE);
            binding.linearDeliveryCharge.setVisibility(View.VISIBLE);
        } else {
            binding.viewDeliveryCharge.setVisibility(View.GONE);
            binding.linearDeliveryCharge.setVisibility(View.GONE);
        }

        int ans = 0;
        ans = (int) defaultTotal;
        if (mPincode != null) {
            ans = ans + mPincode.getResponseData().get(0).getCharge();
        }
        if (mCouponCode != null) {
            SetRupeesSymbole.setRupees(binding.textOldAmount, mTotalAmount);
            binding.textOldAmount.setPaintFlags(binding.textOldAmount.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            ans = MathCalculation.getDiscountedAmountInt(mCouponCode.getResponseData().get(0).getValue(), ans);
            String couponCodeData = MathCalculation.getDiscountedValue(mCouponCode.getResponseData().get(0).getValue(), ans);
        } else {
            binding.textOldAmount.setText("");

        }
        showTotal = ans;
        String amount = String.valueOf(ans);
        SetRupeesSymbole.setRupees(binding.textTotal, amount);

    }

    @Override
    public void onPaymentSuccess(String s, PaymentData paymentData) {
        showLoader();
        DeliveryTimeDataItem dataItem = (DeliveryTimeDataItem) binding.spinnerDeliveryDate.getSelectedItem();
        checkoutViewModel.placeOrder(mOrderGUID,
                binding.editFirstname.getText().toString(),
                binding.editLastName.getText().toString(),
                binding.editAddress.getText().toString(),
                binding.editLandmark.getText().toString(),
                binding.editCity.getText().toString(),
                binding.editPincode.getText().toString(),
                binding.editContactNumber.getText().toString(),
                "Online",
                paymentData.getPaymentId(),
                String.valueOf(mPincode.getResponseData().get(0).getCharge()),
                dataItem.getScheduledate(),
                binding.spinnerDeliveryTime.getSelectedItem().toString());
    }

    @Override
    public void onPaymentError(int i, String s, PaymentData paymentData) {

    }

   /* public void startPayment() {
       Intent intent=new Intent(this,PaymentWebViewActivity.class);
       intent.putExtra(StaticContent.IntentKey.ORDER_GUID,mOrderGUID);
       intent.putExtra(StaticContent.IntentKey.TOTAL_AMOUNT,mTotalAmount);
       startActivity(intent);
    }
*/
}