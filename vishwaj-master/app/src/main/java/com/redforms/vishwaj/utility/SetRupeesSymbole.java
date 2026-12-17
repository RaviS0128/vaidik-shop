package com.redforms.vishwaj.utility;

import android.graphics.Paint;
import android.widget.TextView;

import androidx.databinding.BindingAdapter;

import com.redforms.vishwaj.R;

import java.text.DecimalFormat;

public class SetRupeesSymbole {


    @BindingAdapter("android:setRupees")
    public static void setRupees(TextView textView, String data) {
        if (data != null) {
            String mHold = textView.getContext().getResources().getString(R.string.Rs).concat(indianFormat(data));
            textView.setText(mHold);
        }
    }

    @BindingAdapter("android:setStrikeThroughRupees")
    public static void setStrikeThroughRupees(TextView textView, String data) {
        if (data != null) {
            String mHold = textView.getContext().getResources().getString(R.string.Rs).concat(indianFormat(data));
            textView.setText(mHold);
            textView.setPaintFlags(textView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);

        }
    }

    public static String indianFormat(String mValue) {
        if (!mValue.isEmpty()) {
            float val = Float.valueOf(mValue);
            return new DecimalFormat("##,##,##0").format(val);
        } else {
            return "0";
        }
    }


}
