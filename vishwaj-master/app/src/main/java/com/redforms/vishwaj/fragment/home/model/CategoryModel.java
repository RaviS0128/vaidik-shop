package com.redforms.vishwaj.fragment.home.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CategoryModel{

	@SerializedName("responseData")
	private List<CategoryDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<CategoryDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}