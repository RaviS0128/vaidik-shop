package com.redforms.vishwaj.activity.all_product.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.activity.all_product.model.ProductModel;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class ProductViewModel extends AndroidViewModel {
    public MutableLiveData<ProductModel> productData = new MutableLiveData<>();
    private ServerCall serverCall = new ServerCall();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();


    public void getProductList(String mCatId) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("catId", mCatId);
        hashMap.put("action", "SubCat");
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        compositeDisposable.add(serverCall.productList(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<ProductModel>() {
                    @Override
                    public void onSuccess(@NonNull ProductModel productModel) {
                        productData.postValue(productModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        productData.postValue(null);

                    }
                }));
    }


    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.clear();
    }

    public ProductViewModel(@NonNull Application application) {
        super(application);
    }
}
