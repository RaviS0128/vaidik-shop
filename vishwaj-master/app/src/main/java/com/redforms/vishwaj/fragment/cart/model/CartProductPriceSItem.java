package com.redforms.vishwaj.fragment.cart.model;

import com.google.gson.annotations.SerializedName;

public class CartProductPriceSItem {

	@SerializedName("price")
	private int price;

	@SerializedName("ProductSpecificationId")
	private int productSpecificationId;

	@SerializedName("Specification")
	private String specification;

	public int getPrice(){
		return price;
	}

	public int getProductSpecificationId(){
		return productSpecificationId;
	}

	public String getSpecification(){
		return specification;
	}
}