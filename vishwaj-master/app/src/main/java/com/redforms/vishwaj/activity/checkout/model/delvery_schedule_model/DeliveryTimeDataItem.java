package com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model;

import com.google.gson.annotations.SerializedName;

public class DeliveryTimeDataItem {

	@SerializedName("Firsttslot")
	private String firsttslot;

	@SerializedName("Secondslot")
	private String secondslot;

	@SerializedName("scheduledate")
	private String scheduledate;

	@SerializedName("Fourthslot")
	private String fourthslot;

	@SerializedName("Fifthslot")
	private String fifthslot;

	@SerializedName("Thirdtslot")
	private String thirdtslot;

	public String getFirsttslot(){
		return firsttslot;
	}

	public String getSecondslot(){
		return secondslot;
	}

	public String getScheduledate(){
		return scheduledate;
	}

	public String getFourthslot(){
		return fourthslot;
	}

	public String getFifthslot(){
		return fifthslot;
	}

	public String getThirdtslot(){
		return thirdtslot;
	}
}