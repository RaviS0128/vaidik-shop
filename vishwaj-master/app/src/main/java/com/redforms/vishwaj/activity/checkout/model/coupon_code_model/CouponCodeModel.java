package com.redforms.vishwaj.activity.checkout.model.coupon_code_model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class CouponCodeModel{

	@SerializedName("responseData")
	private List<CouponCodeDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<CouponCodeDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}