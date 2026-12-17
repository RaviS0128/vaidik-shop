package com.redforms.vishwaj.fragment.profile.model.update_password;

import com.google.gson.annotations.SerializedName;

public class UpdatePasswordModel {

	@SerializedName("responseData")
	private String responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public String getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}