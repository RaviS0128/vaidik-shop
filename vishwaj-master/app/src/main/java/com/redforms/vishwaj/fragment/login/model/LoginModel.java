package com.redforms.vishwaj.fragment.login.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class LoginModel{

	@SerializedName("responseData")
	private List<LoginDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<LoginDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}