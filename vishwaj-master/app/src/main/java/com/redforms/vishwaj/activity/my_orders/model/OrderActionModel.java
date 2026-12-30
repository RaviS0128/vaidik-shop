package com.redforms.vishwaj.activity.my_orders.model;

import com.google.gson.annotations.SerializedName;

public class OrderActionModel {

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("message")
    private String message;

    public String getResponseCode() {
        return responseCode;
    }

    public String getMessage() {
        return message;
    }
}
