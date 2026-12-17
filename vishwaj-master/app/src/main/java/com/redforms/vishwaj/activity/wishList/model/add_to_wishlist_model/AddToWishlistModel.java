package com.redforms.vishwaj.activity.wishList.model.add_to_wishlist_model;

import com.google.gson.annotations.SerializedName;

public class AddToWishlistModel{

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