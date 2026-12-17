package com.redforms.vishwaj.fragment.cart.model.add_to_cart;

import com.google.gson.annotations.SerializedName;

public class AddToCartModel{

	@SerializedName("responseData")
	private String responseData;

	@SerializedName("message")
	private String message;

	@SerializedName("responseCode")
	private String responseCode;


	private int priceSelectedPosition;
	private int mQuantity;
	private int mProductPosition;
	private int mPriceOptionId;
	private int mPriceOptionPrice;

	public int getmPriceOptionId() {
		return mPriceOptionId;
	}

	public void setmPriceOptionId(int mPriceOptionId) {
		this.mPriceOptionId = mPriceOptionId;
	}

	public int getmPriceOptionPrice() {
		return mPriceOptionPrice;
	}

	public void setmPriceOptionPrice(int mPriceOptionPrice) {
		this.mPriceOptionPrice = mPriceOptionPrice;
	}

	public int getmProductPosition() {
		return mProductPosition;
	}

	public void setmProductPosition(int mProductPosition) {
		this.mProductPosition = mProductPosition;
	}

	public int getPriceSelectedPosition() {
		return priceSelectedPosition;
	}

	public void setPriceSelectedPosition(int priceSelectedPosition) {
		this.priceSelectedPosition = priceSelectedPosition;
	}

	public int getmQuantity() {
		return mQuantity;
	}

	public void setmQuantity(int mQuantity) {
		this.mQuantity = mQuantity;
	}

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