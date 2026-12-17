package com.redforms.vishwaj.activity.my_orders.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class MyOrdersItem {

	@SerializedName("orderdeliverystatus")
	private String orderdeliverystatus;

	@SerializedName("OrderGUID")
	private String orderGUID;

	@SerializedName("orderid")
	private String orderid;

	@SerializedName("totalPrice")
	private String totalPrice;

	@SerializedName("GetMyorderproducts")
	private List<MyOrderProductsItem> getMyorderproducts;

	@SerializedName("orderdate")
	private String orderdate;

	public String getOrderdeliverystatus(){
		return orderdeliverystatus;
	}

	public String getOrderGUID(){
		return orderGUID;
	}

	public String getOrderid(){
		return orderid;
	}

	public String getTotalPrice(){
		return totalPrice;
	}

	public List<MyOrderProductsItem> getGetMyorderproducts(){
		return getMyorderproducts;
	}

	public String getOrderdate(){
		return orderdate;
	}
}