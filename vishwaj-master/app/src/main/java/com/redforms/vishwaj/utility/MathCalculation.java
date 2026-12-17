package com.redforms.vishwaj.utility;

import java.text.DecimalFormat;

public class MathCalculation {

    public static String getDiscountedAmount(int value, double mHoldTotalAmount) {
        int couponAppliedTotal = 0;
        couponAppliedTotal = (int) mHoldTotalAmount / 100;
        couponAppliedTotal = couponAppliedTotal * value;
        couponAppliedTotal = (int) (mHoldTotalAmount - couponAppliedTotal);
        DecimalFormat f = new DecimalFormat("##.00");
        int mShowInt = (int) Math.round(couponAppliedTotal);
        String mValue = String.valueOf(mShowInt);
        return mValue;
    }

    public static int getDiscountedAmountInt(int value, double mHoldTotalAmount) {
        int couponAppliedTotal = 0;
        couponAppliedTotal = (int) mHoldTotalAmount / 100;
        couponAppliedTotal = couponAppliedTotal * value;
        couponAppliedTotal = (int) (mHoldTotalAmount - couponAppliedTotal);
        DecimalFormat f = new DecimalFormat("##.00");
        int mShowInt = (int) Math.round(couponAppliedTotal);
        return mShowInt;
    }

    public static String getDiscountedValue(int value, double mHoldTotalAmount) {
        int couponAppliedTotal = 0;
        couponAppliedTotal = (int) mHoldTotalAmount / 100;
        couponAppliedTotal = couponAppliedTotal * value;
        return String.valueOf(couponAppliedTotal);
    }


}
