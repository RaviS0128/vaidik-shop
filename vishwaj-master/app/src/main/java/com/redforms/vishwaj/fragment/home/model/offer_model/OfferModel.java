package com.redforms.vishwaj.fragment.home.model.offer_model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class OfferModel{

	@SerializedName("responseData")
	private List<OfferDataItem> responseData;

	@SerializedName("responseCode")
	private String responseCode;

	public List<OfferDataItem> getResponseData(){
		return responseData;
	}

	public String getResponseCode(){
		return responseCode;
	}
}