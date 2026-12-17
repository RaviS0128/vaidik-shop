package com.redforms.vishwaj.activity.my_orders.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class MyOrdersModel{

	@SerializedName("responseData")
	private List<MyOrdersItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<MyOrdersItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}