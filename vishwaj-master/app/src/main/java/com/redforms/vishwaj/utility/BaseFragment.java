package com.redforms.vishwaj.utility;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;

public class BaseFragment extends Fragment {
    private ShowLoader showLoader;


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        showLoader = new ShowLoader(getActivity());
    }


    public void showSnakeBar(String msg, View view) {
        Snackbar.make(view, msg, Snackbar.LENGTH_LONG)
                .setActionTextColor(getResources().getColor(android.R.color.holo_red_light))
                .show();
    }


    public void alert(String mTitle, String mMessage) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(mTitle)
                .setMessage(mMessage)
                .setPositiveButton("oK", /* listener = */ (dialogInterface, i) -> {

                })
                .show();
    }

    public void showLoader() {
        showLoader.showDialog();
    }


    public void dismissLoader() {
        showLoader.dismissDialog();
    }

    public void storeIntData(String mKey, int mValue) {
        AppController.sharedStogae().setIntData(mKey, mValue);

    }

    public void storeStringData(String mKey, String mValue) {
        AppController.sharedStogae().setStringData(mKey, mValue);

    }

    public int getIntData(String mKey) {
        return AppController.sharedStogae().getIntData(mKey);

    }

    public String getStringData(String mKey) {
        return AppController.sharedStogae().getStringData(mKey);

    }


}
