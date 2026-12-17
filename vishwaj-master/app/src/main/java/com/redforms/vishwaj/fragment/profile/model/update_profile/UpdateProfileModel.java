package com.redforms.vishwaj.fragment.profile.model.update_profile;

import com.google.gson.annotations.SerializedName;

public class UpdateProfileModel{

	@SerializedName("responseData")
	private String responseData;

	@SerializedName("message")
	private String message;

	@SerializedName("responseCode")
	private String responseCode;

	public String getResponseData(){
		return responseData;
	}

	public String getMessage(){
		return message;
	}

	public String getResponseCode(){
		return responseCode;
	}
}