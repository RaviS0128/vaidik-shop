package com.redforms.vishwaj.activity.wishList.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.activity.wishList.model.add_to_wishlist_model.AddToWishlistModel;
import com.redforms.vishwaj.activity.wishList.model.my_wishlist_model.WishListModel;
import com.redforms.vishwaj.activity.wishList.model.remove_model.RemoveWishlistModel;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class WishListViewModel extends AndroidViewModel {

    public MutableLiveData<WishListModel> wishlistData = new MutableLiveData<>();
    public MutableLiveData<AddToWishlistModel> addToWishlistData = new MutableLiveData<>();
    public MutableLiveData<RemoveWishlistModel> removeWishlistData = new MutableLiveData<>();
    private ServerCall serverCall = new ServerCall();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();


    public void addToWishlist(String mProductId) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("ip", "dummy ip");
        hashMap.put("productid", mProductId);
        compositeDisposable.add(serverCall.addToWishlist(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<AddToWishlistModel>() {
                    @Override
                    public void onSuccess(@NonNull AddToWishlistModel addToWishlistModel) {
                        addToWishlistData.postValue(addToWishlistModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        addToWishlistData.postValue(null);

                    }
                }));
    }

    public void removeFromWishlist(String mProductId) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("productid", mProductId);
        compositeDisposable.add(serverCall.removeWishlist(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<RemoveWishlistModel>() {
                    @Override
                    public void onSuccess(@NonNull RemoveWishlistModel removeWishlistModel) {
                        removeWishlistData.postValue(removeWishlistModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        removeWishlistData.postValue(null);

                    }
                }));
    }

    public void getMyWishList() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        compositeDisposable.add(serverCall.myWishlist(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<WishListModel>() {
                    @Override
                    public void onSuccess(@NonNull WishListModel wishListModel) {

                        wishlistData.postValue(wishListModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        wishlistData.postValue(null);

                    }
                }));
    }

    @Override
    protected void onCleared() {
        compositeDisposable.clear();
        super.onCleared();
    }

    public WishListViewModel(@NonNull Application application) {
        super(application);
    }
}
