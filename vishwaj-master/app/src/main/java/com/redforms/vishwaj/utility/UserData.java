package com.redforms.vishwaj.utility;

import android.content.Context;
import android.content.SharedPreferences;


public class UserData {
    private Context mContext;
    private SharedPreferences sharedPreferences;

    public UserData(Context mContext) {
        this.mContext = mContext;
        this.sharedPreferences = mContext.getSharedPreferences(StaticContent.APP_PREF, Context.MODE_PRIVATE);
    }

    public boolean setStringData(String mKey, String mValue) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(mKey, mValue);
        return editor.commit();
    }

    public boolean setIntData(String mKey, int mValue) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(mKey, mValue);
        return editor.commit();
    }

    public boolean setBooleanData(String mKey, boolean mValue) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(mKey, mValue);
        return editor.commit();
    }


    public String getStringData(String mKey) {
        return sharedPreferences.getString(mKey, "");
    }

    public int getIntData(String mKey) {
        return sharedPreferences.getInt(mKey,0);
    }

    public boolean getBoolean(String mKey) {
        return sharedPreferences.getBoolean(mKey, false);
    }

    public boolean clearSharedPreference() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        return editor.commit();
    }
}
