package com.redforms.vishwaj.activity.checkout.model.pincode;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class PincodeModel{

	@SerializedName("responseData")
	private List<PincodeDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<PincodeDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}