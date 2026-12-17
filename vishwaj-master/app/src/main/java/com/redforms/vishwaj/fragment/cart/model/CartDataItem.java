package com.redforms.vishwaj.fragment.cart.model;

import com.google.gson.annotations.SerializedName;
import com.redforms.vishwaj.activity.all_product.model.ProductPriceSItem;

import java.util.List;

public class CartDataItem {

	@SerializedName("image")
	private String image;

	@SerializedName("ProductGUID")
	private String productGUID;

	@SerializedName("ProductName")
	private String productName;

	@SerializedName("orderid")
	private int orderid;

	@SerializedName("orderGUID")
	private String orderGUID;

	@SerializedName("Price")
	private String price;

	@SerializedName("Qty")
	private int qty;

	@SerializedName("SelectSpecificationId")
	private int selectSpecificationId;

	@SerializedName("ProductId")
	private int productId;

	@SerializedName("product_Price_s")
	private List<ProductPriceSItem> productPriceS;


	private boolean isRemoveFromCart;

	public boolean isRemoveFromCart() {
		return isRemoveFromCart;
	}

	public void setRemoveFromCart(boolean removeFromCart) {
		isRemoveFromCart = removeFromCart;
	}
	public String getImage(){
		return image;
	}

	public String getProductGUID(){
		return productGUID;
	}

	public String getProductName(){
		return productName;
	}

	public int getOrderid(){
		return orderid;
	}

	public String getOrderGUID(){
		return orderGUID;
	}

	public String getPrice(){
		return price;
	}

	public int getQty(){
		return qty;
	}

	public int getSelectSpecificationId(){
		return selectSpecificationId;
	}

	public int getProductId(){
		return productId;
	}

	public List<ProductPriceSItem> getProductPriceS(){
		return productPriceS;
	}
}