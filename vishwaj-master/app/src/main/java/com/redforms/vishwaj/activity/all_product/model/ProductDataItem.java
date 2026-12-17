package com.redforms.vishwaj.activity.all_product.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ProductDataItem {

    @SerializedName("image")
    private String image;

    @SerializedName("SelectSpecificationId")
    private int SelectSpecificationId;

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
    private String productId;

    @SerializedName("product_Price_s")
    private List<ProductPriceSItem> productPriceS;

    @SerializedName("ProductStartDate")
    private String productStartDate;

    @SerializedName("Category_Id")
    private String categoryId;

    @SerializedName("ShortDescription")
    private String shortDescription;

    @SerializedName("Price")
    private String price;

    @SerializedName("OldPrice")
    private String oldPrice;

    @SerializedName("selectedItems")
    private List<SelectedPrice> selectedItems;

    @SerializedName("status")
    private String status;

    private boolean isAddingToCart;

    private int quantity;

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isAddingToCart() {
        return isAddingToCart;
    }

    public void setAddingToCart(boolean addingToCart) {
        isAddingToCart = addingToCart;
    }
    public String getImage() {
        return image;
    }

    public int getMaincatid() {
        return maincatid;
    }

    public int getTotalpick() {
        return totalpick;
    }

    public String getProductGUID() {
        return productGUID;
    }

    public String getDescription() {
        return description;
    }

    public String getProductEndDate() {
        return productEndDate;
    }

    public String getProductName() {
        return productName;
    }

    public String getURLPath() {
        return uRLPath;
    }

    public boolean isIsPublished() {
        return isPublished;
    }

    public String getProductId() {
        return productId;
    }

    public List<ProductPriceSItem> getProductPriceS() {
        return productPriceS;
    }

    public String getProductStartDate() {
        return productStartDate;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getPrice() {
        return price;
    }

    public String getOldPrice() {
        return oldPrice;
    }

    public List<SelectedPrice> getSelectedItems() {
        return selectedItems;
    }

    public int getSelectSpecificationId() {
        return SelectSpecificationId;
    }

    public String getStatus() {
        return status;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setSelectSpecificationId(int selectSpecificationId) {
        SelectSpecificationId = selectSpecificationId;
    }

    public void setMaincatid(int maincatid) {
        this.maincatid = maincatid;
    }

    public void setTotalpick(int totalpick) {
        this.totalpick = totalpick;
    }

    public void setProductGUID(String productGUID) {
        this.productGUID = productGUID;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setProductEndDate(String productEndDate) {
        this.productEndDate = productEndDate;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setuRLPath(String uRLPath) {
        this.uRLPath = uRLPath;
    }

    public void setPublished(boolean published) {
        isPublished = published;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setProductPriceS(List<ProductPriceSItem> productPriceS) {
        this.productPriceS = productPriceS;
    }

    public void setProductStartDate(String productStartDate) {
        this.productStartDate = productStartDate;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setOldPrice(String oldPrice) {
        this.oldPrice = oldPrice;
    }

    public void setSelectedItems(List<SelectedPrice> selectedItems) {
        this.selectedItems = selectedItems;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}