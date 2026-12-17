package com.redforms.vishwaj.activity.wishList.model.my_wishlist_model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class WishListModel{

	@SerializedName("responseData")
	private List<WishListDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<WishListDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}