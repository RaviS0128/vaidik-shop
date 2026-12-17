package com.redforms.vishwaj.activity.checkout.model.payment;

import java.io.Serializable;
import java.util.List;
import com.google.gson.annotations.SerializedName;

public class PaymentInitModel implements Serializable {

	@SerializedName("responseData")
	private List<PaymentInitDataItem> responseData;

	@SerializedName("message")
	private String message;

	@SerializedName("responseCode")
	private String responseCode;

	public List<PaymentInitDataItem> getResponseData(){
		return responseData;
	}

	public String getMessage(){
		return message;
	}

	public String getResponseCode(){
		return responseCode;
	}
}