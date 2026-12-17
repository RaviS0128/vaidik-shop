package com.redforms.vishwaj.activity.search.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;

public class SearchModel{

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