package com.redforms.vishwaj.fragment.cart.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CartModel{

	@SerializedName("responseData")
	private List<CartDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<CartDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}