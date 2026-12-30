package com.redforms.vishwaj.activity.checkout.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.activity.checkout.model.coupon_code_model.CouponCodeModel;
import com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model.DeliveryTimeModel;
import com.redforms.vishwaj.activity.checkout.model.payment.PaymentInitModel;
import com.redforms.vishwaj.activity.checkout.model.pincode.PincodeModel;
import com.redforms.vishwaj.activity.checkout.model.place_order.PlaceOrderModel;
import com.redforms.vishwaj.activity.checkout.model.quote.QuoteModel;
import com.redforms.vishwaj.activity.checkout.model.quote.RazorpayOrderModel;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class CheckoutViewModel extends AndroidViewModel {
    public MutableLiveData<PaymentInitModel> paymentInitData = new MutableLiveData<>();
    public MutableLiveData<CouponCodeModel> couponCodeData = new MutableLiveData<>();
    public MutableLiveData<DeliveryTimeModel> deliveryDateTimeData = new MutableLiveData<>();
    public MutableLiveData<PincodeModel> pincodeData = new MutableLiveData<>();
    public MutableLiveData<PlaceOrderModel> placeOrderData = new MutableLiveData<>();
    private ServerCall serverCall = new ServerCall();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();


    public void placeOrder(String mOrderGUID,
                           String mFirstName,
                           String mLastName,
                           String mAddrrss,
                           String mLandmark,
                           String mCity,
                           String mPincode,
                           String mContactNumber,
                           String mPaymentMode,
                           String mReferenceId,
                           String mDeliveryCharge,
                           String mDeliveryDate,
                           String mDeliverySlot) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("orderGUID", mOrderGUID);
        hashMap.put("FirstName", mFirstName);
        hashMap.put("LastName", mLastName);
        hashMap.put("Address", mAddrrss);
        hashMap.put("Landmark", mLandmark);
        hashMap.put("City", mCity);
        hashMap.put("Pincode", mPincode);
        hashMap.put("Contactnumber", mContactNumber);
        hashMap.put("UserName", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("OrderStatus", "Confirmed");
        hashMap.put("PaymentMode", mPaymentMode);
        hashMap.put("ReferenceID", mReferenceId);
        hashMap.put("deliverycharge", mDeliveryCharge);
        hashMap.put("deliverydate", mDeliveryDate);
        hashMap.put("deliveryslot", mDeliverySlot);
        hashMap.put("couponcode", appliedCoupon);
        hashMap.put("razorpay_order_id", razorpayOrderId);
        hashMap.put("razorpay_signature", razorpaySignature);
        compositeDisposable.add(serverCall.placeOrder(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<PlaceOrderModel>() {
                    @Override
                    public void onSuccess(@NonNull PlaceOrderModel placeOrderModel) {
                        placeOrderData.postValue(placeOrderModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        placeOrderData.postValue(null);

                    }
                }));

    }

    public void initPaymentModel(String mAmount, String mOrderId) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("orderGUID", mOrderId);
        hashMap.put("amount", mAmount);
        compositeDisposable.add(serverCall.paymentInit(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<PaymentInitModel>() {
                    @Override
                    public void onSuccess(@NonNull PaymentInitModel paymentInitModel) {
                        paymentInitData.postValue(paymentInitModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        paymentInitData.postValue(null);

                    }
                }));
    }

    public void getDeliveryDateTime() {
        compositeDisposable.add(serverCall.deliverySchedule()
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<DeliveryTimeModel>() {
                    @Override
                    public void onSuccess(@NonNull DeliveryTimeModel deliveryTimeModel) {
                        deliveryDateTimeData.postValue(deliveryTimeModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        deliveryDateTimeData.postValue(null);

                    }
                }));
    }

    public void getPinCode(String mPinCode) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("pincode", mPinCode);
        compositeDisposable.add(serverCall.pincode(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<PincodeModel>() {
                    @Override
                    public void onSuccess(@NonNull PincodeModel pincodeModel) {
                        pincodeData.postValue(pincodeModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        pincodeData.postValue(null);

                    }
                }));
    }

    public String appliedCoupon = "";
    public String razorpayOrderId = "";
    public String razorpaySignature = "";
    public String requestedCoupon = null;   // coupon typed by the user, waiting for the server's answer

    public MutableLiveData<QuoteModel> quoteData = new MutableLiveData<>();
    public MutableLiveData<RazorpayOrderModel> razorpayData = new MutableLiveData<>();
    private final CompositeDisposable quoteRequest = new CompositeDisposable();

    private HashMap<String, String> orderFields(String orderGUID, String pincode, String coupon) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("orderGUID", orderGUID);
        hashMap.put("UserName", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("Pincode", pincode);
        hashMap.put("couponcode", coupon);
        return hashMap;
    }

    public void getQuote(String orderGUID, String pincode, String coupon) {
        quoteRequest.clear();   // only the latest answer counts
        quoteRequest.add(serverCall.quote(orderFields(orderGUID, pincode, coupon))
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<QuoteModel>() {
                    @Override
                    public void onSuccess(@NonNull QuoteModel model) {
                        quoteData.postValue(model);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        quoteData.postValue(new QuoteModel());
                    }
                }));
    }

    public void createRazorpayOrder(String orderGUID, String pincode, HashMap<String, String> address) {
        HashMap<String, String> fields = orderFields(orderGUID, pincode, appliedCoupon);
        fields.putAll(address);
        compositeDisposable.add(serverCall.razorpayOrder(fields)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<RazorpayOrderModel>() {
                    @Override
                    public void onSuccess(@NonNull RazorpayOrderModel model) {
                        razorpayData.postValue(model);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        razorpayData.postValue(new RazorpayOrderModel());
                    }
                }));
    }

    public void couponCode(String mCouponcode) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("code", mCouponcode);
        compositeDisposable.add(serverCall.couponCode(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<CouponCodeModel>() {
                    @Override
                    public void onSuccess(@NonNull CouponCodeModel couponCodeModel) {
                        couponCodeData.postValue(couponCodeModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        couponCodeData.postValue(null);

                    }
                }));
    }

    public CheckoutViewModel(@NonNull Application application) {
        super(application);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        quoteRequest.clear();
    }
}
