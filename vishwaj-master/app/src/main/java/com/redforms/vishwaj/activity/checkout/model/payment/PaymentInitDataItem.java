package com.redforms.vishwaj.activity.checkout.model.payment;

import com.google.gson.annotations.SerializedName;

public class PaymentInitDataItem {

	@SerializedName("enc_val")
	private String encVal;

	@SerializedName("access_code")
	private String accessCode;

	@SerializedName("order_id")
	private String orderId;

	public String getEncVal(){
		return encVal;
	}

	public String getAccessCode(){
		return accessCode;
	}

	public String getOrderId(){
		return orderId;
	}
}