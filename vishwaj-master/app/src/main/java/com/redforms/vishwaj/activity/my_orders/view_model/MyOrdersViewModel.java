package com.redforms.vishwaj.activity.my_orders.view_model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.activity.my_orders.model.MyOrdersModel;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class MyOrdersViewModel extends AndroidViewModel {
    public MutableLiveData<MyOrdersModel> myOrders = new MutableLiveData<>();
    private ServerCall serverCall = new ServerCall();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();


    public void myOrders() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        compositeDisposable.add(serverCall.myOrders(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<MyOrdersModel>() {
                    @Override
                    public void onSuccess(@NonNull MyOrdersModel myOrdersViewModel) {
                        myOrders.postValue(myOrdersViewModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        myOrders.postValue(null);
                    }
                }));
    }


    public MyOrdersViewModel(@NonNull Application application) {
        super(application);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.clear();
    }
}
