package com.redforms.vishwaj.fragment.login.model;

import com.google.gson.annotations.SerializedName;

public class LoginDataItem {

	@SerializedName("Email")
	private String email;

	@SerializedName("Username")
	private String username;

	@SerializedName("UserId")
	private String userId;

	@SerializedName("CreatedDate")
	private String createdDate;

	@SerializedName("LastLoginDate")
	private String lastLoginDate;

	@SerializedName("GUID")
	private String gUID;

	@SerializedName("Password")
	private Object password;

	public String getEmail(){
		return email;
	}

	public String getUsername(){
		return username;
	}

	public String getUserId(){
		return userId;
	}

	public String getCreatedDate(){
		return createdDate;
	}

	public String getLastLoginDate(){
		return lastLoginDate;
	}

	public String getGUID(){
		return gUID;
	}

	public Object getPassword(){
		return password;
	}
}