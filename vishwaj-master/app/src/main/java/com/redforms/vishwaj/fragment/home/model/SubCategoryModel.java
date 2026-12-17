package com.redforms.vishwaj.fragment.home.model;

public class SubCategoryModel {
    String category_id;
    String category_name;
    String Icon;
    String Banner;
    String IsPublished;

    public String getCategory_id() {
        return category_id;
    }

    public void setCategory_id(String category_id) {
        this.category_id = category_id;
    }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }

    public String getIcon() {
        return Icon;
    }

    public void setIcon(String icon) {
        Icon = icon;
    }

    public String getBanner() {
        return Banner;
    }

    public void setBanner(String banner) {
        Banner = banner;
    }

    public String getIsPublished() {
        return IsPublished;
    }

    public void setIsPublished(String isPublished) {
        IsPublished = isPublished;
    }
}
