package com.redforms.vishwaj.fragment.profile.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.fragment.profile.model.my_profile.ProfileModel;
import com.redforms.vishwaj.fragment.profile.model.update_password.UpdatePasswordModel;
import com.redforms.vishwaj.fragment.profile.model.update_profile.UpdateProfileModel;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class ProfileViewModel extends AndroidViewModel {
    public MutableLiveData<ProfileModel> profileData = new MutableLiveData<>();
    public MutableLiveData<UpdateProfileModel> updateProfileData = new MutableLiveData<>();
    public MutableLiveData<UpdatePasswordModel> updatePasswordData = new MutableLiveData<>();
    private ServerCall serverCall = new ServerCall();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();

    public void getProfile() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        compositeDisposable.add(serverCall.profile(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<ProfileModel>() {
                    @Override
                    public void onSuccess(@NonNull ProfileModel profileModel) {
                        profileData.postValue(profileModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        profileData.postValue(null);

                    }
                }));
    }

    public void updatePassword(String mOldPassword, String mNewPassword) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("oldpassword", mOldPassword);
        hashMap.put("newpassword", mNewPassword);
        compositeDisposable.add(serverCall.updatePassword(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<UpdatePasswordModel>() {
                    @Override
                    public void onSuccess(@NonNull UpdatePasswordModel updatePasswordModel) {
                        updatePasswordData.postValue(updatePasswordModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        updatePasswordData.postValue(null);

                    }
                }));

    }

    public void updateProfile(String mFullName, String mAddress, String mEmail, String mState, String mCity, String mPincode, String mCountry) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("address", mAddress);
        hashMap.put("city", mCity);
        hashMap.put("state", mState);
        hashMap.put("country", mCountry);
        hashMap.put("pin", mPincode);
        hashMap.put("contactno", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("profilename", mFullName);
        hashMap.put("email", mEmail);
        compositeDisposable.add(serverCall.updateProfile(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<UpdateProfileModel>() {
                    @Override
                    public void onSuccess(@NonNull UpdateProfileModel updateProfileModel) {
                        updateProfileData.postValue(updateProfileModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        updateProfileData.postValue(null);

                    }
                }));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.clear();
    }

    public ProfileViewModel(@NonNull Application application) {
        super(application);
    }
}
