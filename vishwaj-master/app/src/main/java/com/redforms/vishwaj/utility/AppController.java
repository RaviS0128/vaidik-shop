package com.redforms.vishwaj.utility;

import android.app.Application;



public class AppController extends Application {

    public static final String TAG = AppController.class.getSimpleName();
    private static AppController mInstance;
    private static UserData userData;


    @Override
    public void onCreate() {
        super.onCreate();
        mInstance = this;
        userData = new UserData(this);


    }


    public static synchronized AppController getInstance() {
        return mInstance;
    }

    public static synchronized UserData sharedStogae() {
        if (userData == null) {
            userData = new UserData(getInstance());
        }
        return userData;
    }
}