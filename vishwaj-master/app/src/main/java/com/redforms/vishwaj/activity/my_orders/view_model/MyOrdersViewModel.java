package com.redforms.vishwaj.activity.my_orders.view_model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.activity.my_orders.model.MyOrdersModel;
import com.redforms.vishwaj.activity.my_orders.model.OrderActionModel;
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


    public MutableLiveData<String> actionMessage = new MutableLiveData<>();

    public void orderAction(String orderGUID, String reason, boolean cancel) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("orderGUID", orderGUID);
        hashMap.put("reason", reason);
        compositeDisposable.add((cancel ? serverCall.cancelOrder(hashMap) : serverCall.returnOrder(hashMap))
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<OrderActionModel>() {
                    @Override
                    public void onSuccess(@NonNull OrderActionModel result) {
                        actionMessage.postValue(result.getMessage());
                        myOrders();
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        actionMessage.postValue("Could not reach the server. Check your orders before trying again.");
                        myOrders();
                    }
                }));
    }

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
