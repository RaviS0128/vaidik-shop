package com.redforms.vishwaj.fragment.profile.model.my_profile;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ProfileModel{

	@SerializedName("responseData")
	private List<ResponseDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<ResponseDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}