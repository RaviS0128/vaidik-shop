package com.redforms.vishwaj.activity.product_detail.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class ProductDetailModel{

	@SerializedName("responseData")
	private List<ProductDetailDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<ProductDetailDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}