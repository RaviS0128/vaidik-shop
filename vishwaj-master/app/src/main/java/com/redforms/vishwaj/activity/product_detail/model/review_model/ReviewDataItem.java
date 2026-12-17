package com.redforms.vishwaj.activity.product_detail.model.review_model;

import com.google.gson.annotations.SerializedName;

public class ReviewDataItem {

	@SerializedName("UserName")
	private String userName;

	@SerializedName("Star")
	private int star;

	@SerializedName("Comments")
	private String comments;

	@SerializedName("InsertDate")
	private String insertDate;

	public String getUserName(){
		return userName;
	}

	public int getStar(){
		return star;
	}

	public String getComments(){
		return comments;
	}

	public String getInsertDate(){
		return insertDate;
	}
}