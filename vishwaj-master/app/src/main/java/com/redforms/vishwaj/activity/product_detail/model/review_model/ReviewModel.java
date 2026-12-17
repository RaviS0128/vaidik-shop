package com.redforms.vishwaj.activity.product_detail.model.review_model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ReviewModel{

	@SerializedName("responseData")
	private List<ReviewDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<ReviewDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}