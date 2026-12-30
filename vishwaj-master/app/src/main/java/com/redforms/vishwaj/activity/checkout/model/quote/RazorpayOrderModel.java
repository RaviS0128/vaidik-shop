package com.redforms.vishwaj.activity.checkout.model.quote;

/** Razorpay order created by the server (app/razorpay/order). */
public class RazorpayOrderModel {
    private String responseCode;
    private String message;
    private Data responseData;

    public boolean isOk() {
        return "200".equals(responseCode) && responseData != null;
    }

    public String getMessage() {
        return message;
    }

    public Data getData() {
        return responseData;
    }

    public static class Data {
        public String razorpayOrderId;
        public long amount;
        public String keyId;
    }
}
