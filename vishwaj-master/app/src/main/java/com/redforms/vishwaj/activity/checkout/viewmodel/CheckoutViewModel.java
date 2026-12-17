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
    }
}
