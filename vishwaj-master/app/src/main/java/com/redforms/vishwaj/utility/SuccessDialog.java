package com.redforms.vishwaj.utility;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.redforms.vishwaj.R;


public class SuccessDialog {
    private Dialog dialog;
    private TextView textMesageDialog,textOk;
    private ImageView imageView;

    public SuccessDialog(Context mContext) {
        this.dialog = new Dialog(mContext);
        this.dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        this.dialog.setContentView(R.layout.dialog_success);
        this.dialog.setCancelable(false);
        this.textMesageDialog = (TextView) dialog.findViewById(R.id.textMesageDialog);
        this.textOk = (TextView) dialog.findViewById(R.id.textOk);
        this.imageView = (ImageView) dialog.findViewById(R.id.image);
    }

    public void showDialog(String message, boolean isSuccess,DialogCloseInterface dialogCloseInterface) {
        dialog.show();
        textMesageDialog.setText(message);
        if (isSuccess) {
            imageView.setImageResource(R.drawable.ic_check);
        } else {
            imageView.setImageResource(R.drawable.ic_cancel);

        }
        Window window = dialog.getWindow();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        window.setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        textOk.setOnClickListener(view -> {
            dialog.dismiss();
            dialogCloseInterface.dialogClosed(isSuccess);
        });

    }

    public interface DialogCloseInterface {
        void dialogClosed(boolean isSucces);
    }

}
