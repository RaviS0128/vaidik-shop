package com.redforms.vishwaj.activity.checkout.model.place_order;

import com.google.gson.annotations.SerializedName;

public class PlaceOrderModel{

	@SerializedName("responseData")
	private String responseData;

	@SerializedName("message")
	private String message;

	@SerializedName("responseCode")
	private String responseCode;

	public String getResponseData(){
		return responseData;
	}

	public String getMessage(){
		return message;
	}

	public String getResponseCode(){
		return responseCode;
	}
}