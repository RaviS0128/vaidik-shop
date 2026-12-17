package com.redforms.vishwaj.activity.product_detail.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.activity.all_product.model.ProductModel;
import com.redforms.vishwaj.activity.product_detail.model.ProductDetailModel;
import com.redforms.vishwaj.activity.product_detail.model.review_model.ReviewModel;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class ProductDetailViewModel extends AndroidViewModel {
    public MutableLiveData<ProductDetailModel> productDetailData = new MutableLiveData<>();
    public MutableLiveData<ProductModel> similarProductData = new MutableLiveData<>();
    public MutableLiveData<ReviewModel> productReviewData = new MutableLiveData<>();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();
    private ServerCall serverCall = new ServerCall();

    public void getSimilarProduct(String mCatId) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("catId", mCatId);
        hashMap.put("action", "MainCat");
        compositeDisposable.add(serverCall.similarProduct(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<ProductModel>() {
                    @Override
                    public void onSuccess(@NonNull ProductModel productModel) {
                        similarProductData.postValue(productModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        similarProductData.postValue(null);

                    }
                }));
    }

    public void getProductReview(String mProductId) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("productid", mProductId);
        compositeDisposable.add(serverCall.productReview(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<ReviewModel>() {
                    @Override
                    public void onSuccess(@NonNull ReviewModel reviewModel) {
                        productReviewData.postValue(reviewModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        productReviewData.postValue(null);

                    }
                }));
    }

    public void getProductDetail(String mProductId) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("productid", mProductId);
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        compositeDisposable.add(serverCall.productDetail(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<ProductDetailModel>() {
                    @Override
                    public void onSuccess(@NonNull ProductDetailModel productDetailModel) {
                        productDetailData.postValue(productDetailModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        productDetailData.postValue(null);

                    }
                }));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.clear();
    }

    public ProductDetailViewModel(@NonNull Application application) {
        super(application);
    }
}
