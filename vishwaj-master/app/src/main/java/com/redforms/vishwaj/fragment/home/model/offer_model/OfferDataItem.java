package com.redforms.vishwaj.fragment.home.model.offer_model;

import com.google.gson.annotations.SerializedName;

public class OfferDataItem {

	@SerializedName("StartDate")
	private String startDate;

	@SerializedName("Status")
	private String status;

	@SerializedName("Placement")
	private Object placement;

	@SerializedName("Image")
	private String image;

	@SerializedName("Aid")
	private int aid;

	@SerializedName("EndDate")
	private String endDate;

	public String getStartDate(){
		return startDate;
	}

	public String getStatus(){
		return status;
	}

	public Object getPlacement(){
		return placement;
	}

	public String getImage(){
		return image;
	}

	public int getAid(){
		return aid;
	}

	public String getEndDate(){
		return endDate;
	}
}