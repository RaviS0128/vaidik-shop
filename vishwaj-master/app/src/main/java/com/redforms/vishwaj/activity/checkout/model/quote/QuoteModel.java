package com.redforms.vishwaj.activity.checkout.model.quote;

/** Order amounts calculated by the server (app/quote). */
public class QuoteModel {
    private String responseCode;
    private Data responseData;

    public boolean isOk() {
        return "200".equals(responseCode) && responseData != null;
    }

    public Data getData() {
        return responseData;
    }

    public static class Data {
        public double items;
        public double gst;
        public double delivery;
        public double discount;
        public double total;
        public boolean serviceable;
        public boolean sameState;
        public boolean onlineAvailable;
    }
}
