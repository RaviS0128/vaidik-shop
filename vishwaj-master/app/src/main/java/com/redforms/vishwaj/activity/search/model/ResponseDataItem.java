package com.redforms.vishwaj.activity.search.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class ResponseDataItem{

	@SerializedName("image")
	private String image;

	@SerializedName("maincatid")
	private int maincatid;

	@SerializedName("totalpick")
	private Object totalpick;

	@SerializedName("ProductGUID")
	private String productGUID;

	@SerializedName("ProductName_Hindi")
	private String productNameHindi;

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
	private int price;

	@SerializedName("OldPrice")
	private int oldPrice;

	@SerializedName("selectedItems")
	private List<Object> selectedItems;

	@SerializedName("status")
	private Object status;

	public String getImage(){
		return image;
	}

	public int getMaincatid(){
		return maincatid;
	}

	public Object getTotalpick(){
		return totalpick;
	}

	public String getProductGUID(){
		return productGUID;
	}

	public String getProductNameHindi(){
		return productNameHindi;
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
		return price;
	}

	public int getOldPrice(){
		return oldPrice;
	}

	public List<Object> getSelectedItems(){
		return selectedItems;
	}

	public Object getStatus(){
		return status;
	}
}