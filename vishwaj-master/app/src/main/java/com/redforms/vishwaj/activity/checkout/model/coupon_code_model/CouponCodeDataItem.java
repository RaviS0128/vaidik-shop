package com.redforms.vishwaj.activity.checkout.model.coupon_code_model;

import com.google.gson.annotations.SerializedName;

public class CouponCodeDataItem {

	@SerializedName("Value")
	private int value;

	@SerializedName("CodeType")
	private String codeType;

	@SerializedName("Enddate")
	private String enddate;

	@SerializedName("Code")
	private String code;

	@SerializedName("Startdate")
	private String startdate;

	@SerializedName("No_Of_Uses")
	private int noOfUses;

	@SerializedName("status")
	private int status;

	public int getValue(){
		return value;
	}

	public String getCodeType(){
		return codeType;
	}

	public String getEnddate(){
		return enddate;
	}

	public String getCode(){
		return code;
	}

	public String getStartdate(){
		return startdate;
	}

	public int getNoOfUses(){
		return noOfUses;
	}

	public int getStatus(){
		return status;
	}

	@SerializedName("MinOrder")
	private double minOrder;

	@SerializedName("MaxDiscount")
	private double maxDiscount;

	public double getMinOrder(){
		return minOrder;
	}

	public double getMaxDiscount(){
		return maxDiscount;
	}
}
