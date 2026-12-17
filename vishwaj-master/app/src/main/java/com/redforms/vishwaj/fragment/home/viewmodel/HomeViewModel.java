package com.redforms.vishwaj.fragment.home.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.fragment.home.model.CategoryModel;
import com.redforms.vishwaj.fragment.home.model.offer_model.OfferModel;
import com.redforms.vishwaj.activity.all_product.model.ProductModel;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class HomeViewModel extends AndroidViewModel {
    public MutableLiveData<CategoryModel> categoryData = new MutableLiveData<>();
    public MutableLiveData<ProductModel> homeSpecialProduct = new MutableLiveData<>();
    public MutableLiveData<ProductModel> bestSellerProduct = new MutableLiveData<>();
    public MutableLiveData<ProductModel> featuredProduct = new MutableLiveData<>();
    public MutableLiveData<ProductModel> newArrivalProduct = new MutableLiveData<>();
    public MutableLiveData<ProductModel> fastDeliveryProduct = new MutableLiveData<>();
    public MutableLiveData<ProductModel> recommendedProduct = new MutableLiveData<>();
    public MutableLiveData<OfferModel> offerData = new MutableLiveData<>();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();
    private ServerCall serverCall = new ServerCall();

    public void getOffer() {
        compositeDisposable.add(serverCall.offer()
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<OfferModel>() {
                    @Override
                    public void onSuccess(@NonNull OfferModel offerModel) {
                        offerData.postValue(offerModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        offerData.postValue(null);

                    }
                }));
    }

    public void getCategoryList() {
        compositeDisposable.add(serverCall.category()
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<CategoryModel>() {
                    @Override
                    public void onSuccess(@NonNull CategoryModel categoryModel) {
                        categoryData.postValue(categoryModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        categoryData.postValue(null);

                    }
                }));
    }

    public void getSpecialProduct(String mStatusCode) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("statusid", mStatusCode);
        compositeDisposable.add(serverCall.specialProduct(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<ProductModel>() {
                    @Override
                    public void onSuccess(@NonNull ProductModel productModel) {
                        switch (mStatusCode) {
                            case "1": {
                                homeSpecialProduct.postValue(productModel);
                                break;
                            }
                            case "3": {
                                bestSellerProduct.postValue(productModel);
                                break;
                            }
                            case "4": {
                                featuredProduct.postValue(productModel);
                                break;
                            }
                            case "7": {
                                newArrivalProduct.postValue(productModel);
                                break;
                            }
                            case "8": {
                                fastDeliveryProduct.postValue(productModel);
                                break;
                            }
                            case "10": {
                                recommendedProduct.postValue(productModel);
                                break;
                            }
                        }
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {

                    }
                }));
    }

    public HomeViewModel(@NonNull Application application) {
        super(application);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.clear();
    }
}
