package com.redforms.vishwaj.activity.product_detail.model;

import com.google.gson.annotations.SerializedName;

public class ProductPriceSItem{

	@SerializedName("price")
	private double price;

	@SerializedName("ProductSpecificationId")
	private int productSpecificationId;

	@SerializedName("Specification")
	private String specification;

	public int getPrice(){
		return (int) Math.round(price);
	}

	public int getProductSpecificationId(){
		return productSpecificationId;
	}

	public String getSpecification(){
		return specification;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public void setProductSpecificationId(int productSpecificationId) {
		this.productSpecificationId = productSpecificationId;
	}

	public void setSpecification(String specification) {
		this.specification = specification;
	}
}