package com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class DeliveryTimeModel{

	@SerializedName("responseData")
	private List<DeliveryTimeDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<DeliveryTimeDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}