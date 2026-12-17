package com.redforms.vishwaj.fragment.profile.model.my_profile;

import com.google.gson.annotations.SerializedName;

public class ResponseDataItem{

	@SerializedName("Status")
	private Object status;

	@SerializedName("CoverImage")
	private Object coverImage;

	@SerializedName("UserName")
	private String userName;

	@SerializedName("Address")
	private String address;

	@SerializedName("State")
	private String state;

	@SerializedName("InsertDate")
	private String insertDate;

	@SerializedName("ContactNumber")
	private String contactNumber;

	@SerializedName("Country")
	private String country;

	@SerializedName("City")
	private String city;

	@SerializedName("Pincode")
	private String pincode;

	@SerializedName("Name")
	private String name;

	public Object getStatus(){
		return status;
	}

	public Object getCoverImage(){
		return coverImage;
	}

	public String getUserName(){
		return userName;
	}

	public String getAddress(){
		return address;
	}

	public String getState(){
		return state;
	}

	public String getInsertDate(){
		return insertDate;
	}

	public String getContactNumber(){
		return contactNumber;
	}

	public String getCountry(){
		return country;
	}

	public String getCity(){
		return city;
	}

	public String getPincode(){
		return pincode;
	}

	public String getName(){
		return name;
	}
}