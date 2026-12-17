package com.redforms.vishwaj.utility;


import android.app.Dialog;
import android.content.Context;

import com.redforms.vishwaj.R;


public class ShowLoader {

    private Dialog dialog;
    private Context context;

    public ShowLoader(Context context) {
        this.context = context;
    }

    public ShowLoader showDialog() {

        if (dialog != null) {
            dialog = null;
        }

        dialog = new Dialog(context);
        dialog.setContentView(R.layout.progress);
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.show();
        return null;
    }

    public void dismissDialog() {
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    public boolean isLoading() {
        return dialog.isShowing();
    }
}
