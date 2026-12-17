package com.redforms.vishwaj.fragment.signup.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.google.firebase.messaging.FirebaseMessaging;
import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.fragment.login.model.LoginModel;
import com.redforms.vishwaj.fragment.signup.model.SignupModel;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class SignupViewModel extends AndroidViewModel {
    public MutableLiveData<SignupModel> signupData = new MutableLiveData<>();
    public MutableLiveData<LoginModel> loginData = new MutableLiveData<>();
    private ServerCall serverCall = new ServerCall();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();

    public SignupViewModel(@NonNull Application application) {
        super(application);
    }

    public void signup(String mPhoneNumber, String mPassword) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", mPhoneNumber);
        hashMap.put("password", mPassword);
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        return;
                    }
                    hashMap.put("firebaseid", task.getResult());

                    compositeDisposable.add(serverCall.signup(hashMap)
                            .subscribeOn(Schedulers.newThread())
                            .subscribeWith(new DisposableSingleObserver<SignupModel>() {
                                @Override
                                public void onSuccess(@NonNull SignupModel signupModel) {
                                    signupData.postValue(signupModel);
                                }

                                @Override
                                public void onError(@NonNull Throwable e) {
                                    signupData.postValue(null);

                                }
                            }));
                });
    }

    public void login(String mPhoneNumber, String mPassword) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", mPhoneNumber);
        hashMap.put("userpwd", mPassword);

        compositeDisposable.add(serverCall.login(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<LoginModel>() {
                    @Override
                    public void onSuccess(@NonNull LoginModel loginModel) {
                        loginData.postValue(loginModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        loginData.postValue(null);

                    }
                }));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.clear();
    }
}
