package com.redforms.vishwaj.activity.all_product.model;

import com.google.gson.annotations.SerializedName;

public class SelectedPrice {

    @SerializedName("SelectedSpecificationId")
    int SelectedSpecificationId;

    @SerializedName("selectedQty")
    int selectedQty;

    public int getSelectedSpecificationId() {
        return SelectedSpecificationId;
    }

    public int getSelectedQty() {
        return selectedQty;
    }

    public void setSelectedSpecificationId(int selectedSpecificationId) {
        SelectedSpecificationId = selectedSpecificationId;
    }

    public void setSelectedQty(int selectedQty) {
        this.selectedQty = selectedQty;
    }
}
