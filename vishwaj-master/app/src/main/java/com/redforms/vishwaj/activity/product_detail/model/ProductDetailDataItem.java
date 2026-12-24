package com.redforms.vishwaj.activity.product_detail.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;
import com.redforms.vishwaj.activity.all_product.model.SelectedPrice;

public class ProductDetailDataItem {

	@SerializedName("image")
	private String image;

	@SerializedName("maincatid")
	private int maincatid;

	@SerializedName("totalpick")
	private int totalpick;

	@SerializedName("ProductGUID")
	private String productGUID;

	@SerializedName("Description")
	private String description;

	@SerializedName("ProductEndDate")
	private String productEndDate;

	@SerializedName("ProductName")
	private String productName;

	@SerializedName("URLPath")
	private String uRLPath;

	@SerializedName("IsPublished")
	private boolean isPublished;

	@SerializedName("ProductId")
	private int productId;

	@SerializedName("product_Price_s")
	private List<ProductPriceSItem> productPriceS;

	@SerializedName("ProductStartDate")
	private String productStartDate;

	@SerializedName("Category_Id")
	private int categoryId;

	@SerializedName("ShortDescription")
	private String shortDescription;

	@SerializedName("Price")
	private double price;

	@SerializedName("OldPrice")
	private double oldPrice;

	@SerializedName("selectedItems")
	private List<SelectedPrice> selectedItems;

	@SerializedName("status")
	private String status;

	public String getImage(){
		return image;
	}

	public int getMaincatid(){
		return maincatid;
	}

	public int getTotalpick(){
		return totalpick;
	}

	public String getProductGUID(){
		return productGUID;
	}

	public String getDescription(){
		return description;
	}

	public String getProductEndDate(){
		return productEndDate;
	}

	public String getProductName(){
		return productName;
	}

	public String getURLPath(){
		return uRLPath;
	}

	public boolean isIsPublished(){
		return isPublished;
	}

	public int getProductId(){
		return productId;
	}

	public List<ProductPriceSItem> getProductPriceS(){
		return productPriceS;
	}

	public void setProductPriceS(List<ProductPriceSItem> productPriceS){
		this.productPriceS = productPriceS;
	}

	public String getProductStartDate(){
		return productStartDate;
	}

	public int getCategoryId(){
		return categoryId;
	}

	public String getShortDescription(){
		return shortDescription;
	}

	public int getPrice(){
		return (int) Math.round(price);
	}

	public int getOldPrice(){
		return (int) Math.round(oldPrice);
	}

	public List<SelectedPrice> getSelectedItems(){
		return selectedItems;
	}

	public String getStatus(){
		return status;
	}
}