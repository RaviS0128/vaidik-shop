package com.redforms.vishwaj.fragment.home.model;

import com.google.gson.annotations.SerializedName;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;

import java.util.List;

public class CategoryDataItem {

	@SerializedName("SEO_PageName")
	private Object sEOPageName;

	@SerializedName("parent_category_name")
	private String categoryName;

	@SerializedName("Description")
	private Object description;

	@SerializedName("UserName")
	private Object userName;

	@SerializedName("DisplayOrder")
	private int displayOrder;

	@SerializedName("Banner")
	private Object banner;

	@SerializedName("URLPath")
	private Object uRLPath;

	@SerializedName("InsertDate")
	private String insertDate;

	@SerializedName("IsPublished")
	private boolean isPublished;

	@SerializedName("IsIncludeMenu")
	private boolean isIncludeMenu;

	@SerializedName("SEO_Keyword")
	private Object sEOKeyword;

	@SerializedName("SEO_Title")
	private Object sEOTitle;

	@SerializedName("ModifiedDate")
	private String modifiedDate;

	@SerializedName("parent_category_id")
	private int parentCategoryId;

	@SerializedName("category_id")
	private String categoryId;

	@SerializedName("IsShowHomePage")
	private boolean isShowHomePage;

	@SerializedName("parent_category_Icon")
	private String icon;

	@SerializedName("SEO_Description")
	private Object sEODescription;

	@SerializedName("subCategories")
	private List<SubCategoryModel> subCategoryList;


	private List<ProductDataItem> productDataItemList;

	public List<ProductDataItem> getProductDataItemList() {
		return productDataItemList;
	}

	public List<SubCategoryModel> getSubCategoryList() {
		return subCategoryList;
	}

	public void setProductDataItemList(List<ProductDataItem> productDataItemList) {
		this.productDataItemList = productDataItemList;
	}

	public Object getSEOPageName(){
		return sEOPageName;
	}

	public String getCategoryName(){
		return categoryName;
	}

	public Object getDescription(){
		return description;
	}

	public Object getUserName(){
		return userName;
	}

	public int getDisplayOrder(){
		return displayOrder;
	}

	public Object getBanner(){
		return banner;
	}

	public Object getURLPath(){
		return uRLPath;
	}

	public String getInsertDate(){
		return insertDate;
	}

	public boolean isIsPublished(){
		return isPublished;
	}

	public boolean isIsIncludeMenu(){
		return isIncludeMenu;
	}

	public Object getSEOKeyword(){
		return sEOKeyword;
	}

	public Object getSEOTitle(){
		return sEOTitle;
	}

	public String getModifiedDate(){
		return modifiedDate;
	}

	public int getParentCategoryId(){
		return parentCategoryId;
	}

	public String getCategoryId(){
		return categoryId;
	}

	public boolean isIsShowHomePage(){
		return isShowHomePage;
	}

	public String getIcon(){
		return icon;
	}

	public Object getSEODescription(){
		return sEODescription;
	}


}