package com.redforms.vishwaj.activity.search.model;

import com.google.gson.annotations.SerializedName;

public class SelectedItemsItem{

	@SerializedName("SelectedSpecificationId")
	private int selectedSpecificationId;

	@SerializedName("selectedQty")
	private int selectedQty;

	public int getSelectedSpecificationId(){
		return selectedSpecificationId;
	}

	public int getSelectedQty(){
		return selectedQty;
	}
}