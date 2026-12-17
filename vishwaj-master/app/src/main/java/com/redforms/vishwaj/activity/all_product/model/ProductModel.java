package com.redforms.vishwaj.activity.all_product.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ProductModel{

	@SerializedName("responseData")
	private List<ProductDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;




	public List<ProductDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}