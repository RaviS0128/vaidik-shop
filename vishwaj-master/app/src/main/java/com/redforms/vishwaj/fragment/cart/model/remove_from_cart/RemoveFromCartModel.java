package com.redforms.vishwaj.fragment.cart.model.remove_from_cart;

import com.google.gson.annotations.SerializedName;

public class RemoveFromCartModel{

	@SerializedName("responseData")
	private String responseData;

	@SerializedName("message")
	private String message;

	@SerializedName("responseCode")
	private String responseCode;

	int mCartItemPosition;

	public int getmCartItemPosition() {
		return mCartItemPosition;
	}

	public void setmCartItemPosition(int mCartItemPosition) {
		this.mCartItemPosition = mCartItemPosition;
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