package com.redforms.vishwaj.activity.my_orders.model;

import com.google.gson.annotations.SerializedName;
import com.redforms.vishwaj.activity.all_product.model.ProductPriceSItem;

import java.util.List;

public class MyOrderProductsItem {

    @SerializedName("productid")
    private int productid;

    @SerializedName("price")
    private String price;

    @SerializedName("qty")
    private String qty;

    @SerializedName("SelectedId")
    private int SelectedId;

    @SerializedName("productname")
    private String productname;

    @SerializedName("product_Price_s")
    private List<ProductPriceSItem> productPriceS;

    public int getSelectedId() {
        return SelectedId;
    }

    public List<ProductPriceSItem> getProductPriceS() {
        return productPriceS;
    }

    public int getProductid() {
        return productid;
    }

    public String getPrice() {
        return price;
    }

    public String getQty() {
        return qty;
    }

    public String getProductname() {
        return productname;
    }
}