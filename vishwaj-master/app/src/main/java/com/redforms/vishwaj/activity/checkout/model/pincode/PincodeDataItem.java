package com.redforms.vishwaj.activity.checkout.model.pincode;

import com.google.gson.annotations.SerializedName;

public class PincodeDataItem {

	@SerializedName("pincode")
	private String pincode;

	@SerializedName("charge")
	private int charge;

	@SerializedName("status")
	private int status;

	public String getPincode(){
		return pincode;
	}

	public int getCharge(){
		return charge;
	}

	public int getStatus(){
		return status;
	}
}