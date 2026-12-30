package com.redforms.vishwaj.activity.search.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.activity.search.model.SearchModel;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class SearchViewModel extends AndroidViewModel {

    public MutableLiveData<SearchModel> searchResult = new MutableLiveData<>();
    private ServerCall serverCall = new ServerCall();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();


    public void cancelSearch() {
        compositeDisposable.clear();
    }

    public void getSearchResult(String mProductName) {
        // drop the previous request so an older reply cannot replace a newer one
        compositeDisposable.clear();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("productname", mProductName);
        compositeDisposable.add(serverCall.search(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<SearchModel>() {
                    @Override
                    public void onSuccess(@NonNull SearchModel searchModel) {
                        searchResult.postValue(searchModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        searchResult.postValue(null);

                    }
                }));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.clear();
    }

    public SearchViewModel(@NonNull Application application) {
        super(application);
    }
}
