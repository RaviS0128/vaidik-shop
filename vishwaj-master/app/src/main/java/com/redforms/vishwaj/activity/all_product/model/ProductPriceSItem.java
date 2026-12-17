package com.redforms.vishwaj.activity.all_product.model;

import com.google.gson.annotations.SerializedName;

public class ProductPriceSItem {

    @SerializedName("price")
    private int price;


    @SerializedName("quantity")
    private String quantity;

    @SerializedName("ProductSpecificationId")
    private int productSpecificationId;

    @SerializedName("Specification")
    private String specification;


    public String getQuantity() {
        return quantity;
    }
    public int getPrice() {
        return price;
    }

    public int getProductSpecificationId() {
        return productSpecificationId;
    }

    public String getSpecification() {
        return specification;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public void setProductSpecificationId(int productSpecificationId) {
        this.productSpecificationId = productSpecificationId;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }
}