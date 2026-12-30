package com.redforms.vishwaj.activity.checkout;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.razorpay.Checkout;
import com.razorpay.PaymentData;
import com.razorpay.PaymentResultWithDataListener;
import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.checkout.model.quote.QuoteModel;
import com.redforms.vishwaj.activity.checkout.model.quote.RazorpayOrderModel;
import com.redforms.vishwaj.activity.checkout.viewmodel.CheckoutViewModel;
import com.redforms.vishwaj.databinding.ActivityCheckoutBinding;
import com.redforms.vishwaj.utility.BaseActivity;
import com.redforms.vishwaj.utility.StaticContent;
import com.redforms.vishwaj.utility.SuccessDialog;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Locale;

public class CheckoutActivity extends BaseActivity implements PaymentResultWithDataListener {
    private ActivityCheckoutBinding binding;
    private String mTotalAmount, mTotalCount, mOrderGUID;
    private CheckoutViewModel checkoutViewModel;
    private QuoteModel.Data mQuote;     // amounts from the server
    private SuccessDialog mSuccessDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCheckoutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Checkout.preload(getApplicationContext());
        events();
    }

    private void events() {
        Bundle bundle = getIntent().getExtras();
        if (bundle == null) {
            finish();
            return;
        }
        mTotalAmount = bundle.getString(StaticContent.IntentKey.TOTAL_AMOUNT);
        mTotalCount = bundle.getString(StaticContent.IntentKey.TOTAL_ITEM);
        mOrderGUID = bundle.getString(StaticContent.IntentKey.ORDER_GUID);

        mSuccessDialog = new SuccessDialog(this);
        checkoutViewModel = new ViewModelProvider(this).get(CheckoutViewModel.class);
        observeViewModel();
        binding.textItems.setText(mTotalCount);
        binding.textTotal.setText(money(Double.parseDouble(mTotalAmount)));
        binding.textOldAmount.setVisibility(View.GONE);
        binding.radioPayOnline.setVisibility(View.GONE);   // shown when the server has Razorpay keys
        binding.radioCashOnDelivery.setChecked(true);

        binding.btnCouponCodeApply.setOnClickListener(view -> {
            String code = binding.editCouponCode.getText().toString().trim();
            if (code.isEmpty()) {
                binding.editCouponCode.setError("Enter coupon code");
                return;
            }
            showLoader();
            checkoutViewModel.requestedCoupon = code;
            refreshQuote();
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
                mQuote = null;      // old amounts belong to the old pincode
                refreshQuote();
            }
        });

        binding.btnPlaceOrder.setOnClickListener(view -> {
            if (!isValid()) return;
            if (mQuote == null) {
                Toast.makeText(getApplicationContext(), "Please wait, calculating the total", Toast.LENGTH_SHORT).show();
                refreshQuote();
            } else if (!mQuote.serviceable) {
                Toast.makeText(getApplicationContext(), "Delivery not available for your location", Toast.LENGTH_SHORT).show();
            } else if (binding.radioPayOnline.isChecked()) {
                showLoader();
                checkoutViewModel.createRazorpayOrder(mOrderGUID, pincode(), addressFields());
            } else {
                checkoutViewModel.razorpayOrderId = "";
                checkoutViewModel.razorpaySignature = "";
                placeOrder("COD", "COD");
            }
        });

        setData();
        refreshQuote();
    }

    private String pincode() {
        return binding.editPincode.getText().toString().trim();
    }

    private HashMap<String, String> addressFields() {
        HashMap<String, String> address = new HashMap<>();
        address.put("FirstName", binding.editFirstname.getText().toString());
        address.put("LastName", binding.editLastName.getText().toString());
        address.put("Address", binding.editAddress.getText().toString());
        address.put("Landmark", binding.editLandmark.getText().toString());
        address.put("City", binding.editCity.getText().toString());
        address.put("Contactnumber", binding.editContactNumber.getText().toString());
        return address;
    }

    private void refreshQuote() {
        String code = checkoutViewModel.requestedCoupon != null
                ? checkoutViewModel.requestedCoupon : checkoutViewModel.appliedCoupon;
        checkoutViewModel.getQuote(mOrderGUID, pincode().length() == 6 ? pincode() : "", code);
    }

    private void placeOrder(String paymentMode, String referenceId) {
        showLoader();
        checkoutViewModel.placeOrder(mOrderGUID,
                binding.editFirstname.getText().toString(),
                binding.editLastName.getText().toString(),
                binding.editAddress.getText().toString(),
                binding.editLandmark.getText().toString(),
                binding.editCity.getText().toString(),
                pincode(),
                binding.editContactNumber.getText().toString(),
                paymentMode,
                referenceId,
                "0",    // delivery charge is decided by the server
                "",
                "");
    }

    private void setData() {
        binding.editFirstname.setText(getStringData(StaticContent.UserDetail.FIRST_NAME));
        binding.editLastName.setText(getStringData(StaticContent.UserDetail.LAST_NAME));
        binding.editAddress.setText(getStringData(StaticContent.UserDetail.SHIPPING_ADDRESS));
        binding.editLandmark.setText(getStringData(StaticContent.UserDetail.LAND_MARK));
        binding.editCity.setText(getStringData(StaticContent.UserDetail.CITY));
        binding.editPincode.setText(getStringData(StaticContent.UserDetail.PINCODE));
        binding.editContactNumber.setText(getStringData(StaticContent.UserDetail.DELIVERY_CONTACT_NUMBER));
    }

    private boolean isValid() {
        if (binding.editFirstname.getText().toString().trim().isEmpty()) {
            alert("Info", "Enter first name");
            return false;
        }
        if (binding.editLastName.getText().toString().trim().isEmpty()) {
            alert("Info", "Enter last name");
            return false;
        }
        if (binding.editAddress.getText().toString().trim().isEmpty()) {
            alert("Info", "Enter address");
            return false;
        }
        if (binding.editLandmark.getText().toString().trim().isEmpty()) {
            alert("Info", "Enter landmark");
            return false;
        }
        if (binding.editCity.getText().toString().trim().isEmpty()) {
            alert("Info", "Enter city");
            return false;
        }
        if (pincode().length() != 6) {
            alert("Info", "Enter pincode");
            return false;
        }
        if (binding.editContactNumber.getText().toString().trim().length() < 10) {
            alert("Info", "Enter valid contact number");
            return false;
        }
        storeStringData(StaticContent.UserDetail.FIRST_NAME, binding.editFirstname.getText().toString());
        storeStringData(StaticContent.UserDetail.LAST_NAME, binding.editLastName.getText().toString());
        storeStringData(StaticContent.UserDetail.SHIPPING_ADDRESS, binding.editAddress.getText().toString());
        storeStringData(StaticContent.UserDetail.LAND_MARK, binding.editLandmark.getText().toString());
        storeStringData(StaticContent.UserDetail.CITY, binding.editCity.getText().toString());
        storeStringData(StaticContent.UserDetail.PINCODE, pincode());
        storeStringData(StaticContent.UserDetail.DELIVERY_CONTACT_NUMBER, binding.editContactNumber.getText().toString());
        return true;
    }

    private void observeViewModel() {
        checkoutViewModel.quoteData.observe(this, quote -> {
            if (quote == null) return;
            dismissLoader();
            if (!quote.isOk()) {
                checkoutViewModel.requestedCoupon = null;
                Toast.makeText(getApplicationContext(), "Could not calculate the total. Check your internet.", Toast.LENGTH_SHORT).show();
                return;
            }
            mQuote = quote.getData();
            String requested = checkoutViewModel.requestedCoupon;
            checkoutViewModel.requestedCoupon = null;
            if (requested != null) {
                if (mQuote.discount > 0) {
                    checkoutViewModel.appliedCoupon = requested;
                    mSuccessDialog.showDialog("Saved " + money(mQuote.discount), true, isSucces -> {
                    });
                } else {
                    checkoutViewModel.appliedCoupon = "";
                    alert("Coupon not applied", "Coupon is not valid for this order");
                }
            }
            showAmounts();
            if (pincode().length() == 6 && !mQuote.serviceable) {
                alert("Pincode alert", "Delivery for pincode not available");
            }
        });

        checkoutViewModel.razorpayData.observe(this, order -> {
            if (order == null) return;
            checkoutViewModel.razorpayData.setValue(null);   // open the payment window only once
            dismissLoader();
            if (order.isOk()) {
                startPayment(order.getData());
            } else {
                alert("Payment", order.getMessage() != null ? order.getMessage() : "Online payment is not available right now");
            }
        });

        checkoutViewModel.placeOrderData.observe(this, placeOrderModel -> {
            dismissLoader();
            if (placeOrderModel == null || !"200".equals(placeOrderModel.getResponseCode())) {
                String message = placeOrderModel != null && placeOrderModel.getResponseData() != null
                        ? placeOrderModel.getResponseData()
                        : placeOrderModel != null && placeOrderModel.getMessage() != null
                        ? placeOrderModel.getMessage() : "Order could not be placed. Please try again.";
                if (!checkoutViewModel.razorpaySignature.isEmpty()) {
                    message = message + " If money was deducted, keep your payment id and contact us.";
                }
                alert("Order not placed", message);
                return;
            }
            Intent intent = new Intent(StaticContent.IntentFilter.MY_CART);
            intent.putExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);
            Intent home = new Intent(StaticContent.IntentFilter.DASHBOARD);
            home.putExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(home);
            mSuccessDialog.showDialog("Order placed successfully", true, isSucces -> finish());
        });
    }

    private String money(double value) {
        String number = value == Math.floor(value)
                ? String.format(Locale.US, "%.0f", value) : String.format(Locale.US, "%.2f", value);
        return getString(R.string.Rs) + number;
    }

    private void showAmounts() {
        int gst = mQuote.gst > 0 ? View.VISIBLE : View.GONE;
        binding.linearGst.setVisibility(gst);
        binding.textGstLabel.setText(pincode().length() != 6 ? "GST" : mQuote.sameState ? "GST (CGST + SGST)" : "GST (IGST)");
        if (pincode().length() == 6 && mQuote.sameState) {
            double cgst = Math.round(mQuote.gst * 50) / 100.0;
            binding.textGst.setText(money(cgst) + " + " + money(Math.round((mQuote.gst - cgst) * 100) / 100.0));
        } else {
            binding.textGst.setText(money(mQuote.gst));
        }

        int delivery = mQuote.serviceable ? View.VISIBLE : View.GONE;
        binding.viewDeliveryCharge.setVisibility(delivery);
        binding.linearDeliveryCharge.setVisibility(delivery);
        binding.textDeliveryCharge.setText(money(mQuote.delivery));

        int coupon = mQuote.discount > 0 ? View.VISIBLE : View.GONE;
        binding.viewCouponCode.setVisibility(coupon);
        binding.linearCouponCode.setVisibility(coupon);
        binding.textCouponCodeValue.setVisibility(coupon);
        binding.textOldAmount.setVisibility(coupon);
        if (mQuote.discount > 0) {
            binding.textCouponCode.setText(checkoutViewModel.appliedCoupon);
            binding.textCouponCodeValue.setText("-" + money(mQuote.discount));
            binding.textOldAmount.setText(money(mQuote.total + mQuote.discount));
            binding.textOldAmount.setPaintFlags(binding.textOldAmount.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        binding.textTotal.setText(money(mQuote.total));
        binding.radioPayOnline.setVisibility(mQuote.onlineAvailable ? View.VISIBLE : View.GONE);
        if (!mQuote.onlineAvailable) binding.radioCashOnDelivery.setChecked(true);
    }

    private void startPayment(RazorpayOrderModel.Data order) {
        Checkout checkout = new Checkout();
        checkout.setKeyID(order.keyId);      // the key comes from the server, none is stored in the app
        checkout.setImage(R.drawable.logo);
        try {
            JSONObject options = new JSONObject();
            options.put("name", "VAIDIK SHOP");
            options.put("order_id", order.razorpayOrderId);
            options.put("currency", "INR");
            options.put("amount", order.amount);
            options.put("prefill.email", getStringData(StaticContent.UserDetail.EMAIL_ID));
            options.put("prefill.contact", getStringData(StaticContent.UserDetail.MOBILE_NUMBER));
            checkout.open(this, options);
        } catch (Exception e) {
            Log.e("Razorpay", "Could not open checkout", e);
            alert("Payment", "Could not open the payment window");
        }
    }

    @Override
    public void onPaymentSuccess(String paymentId, PaymentData paymentData) {
        checkoutViewModel.razorpayOrderId = paymentData.getOrderId();
        checkoutViewModel.razorpaySignature = paymentData.getSignature();
        placeOrder("Razorpay", paymentData.getPaymentId());
    }

    @Override
    public void onPaymentError(int code, String description, PaymentData paymentData) {
        dismissLoader();
        alert("Payment not completed", "Your order is not placed. You can try again or choose Cash on delivery.");
    }
}
