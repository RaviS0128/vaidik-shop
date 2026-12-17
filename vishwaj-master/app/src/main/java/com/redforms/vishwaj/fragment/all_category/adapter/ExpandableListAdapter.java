package com.redforms.vishwaj.fragment.all_category.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.material.card.MaterialCardView;
import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.all_product.AllProductActivity;
import com.redforms.vishwaj.activity.product_detail.ProductDetailActivity;
import com.redforms.vishwaj.fragment.home.model.CategoryDataItem;
import com.redforms.vishwaj.fragment.home.model.SubCategoryModel;
import com.redforms.vishwaj.utility.LoadImage;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;
import java.util.List;

public class ExpandableListAdapter extends BaseExpandableListAdapter {
    private List<CategoryDataItem> expandableListTitle;
    private HashMap<CategoryDataItem, List<SubCategoryModel>> expandableListDetail;

    public ExpandableListAdapter(List<CategoryDataItem> expandableListTitle, HashMap<CategoryDataItem, List<SubCategoryModel>> expandableListDetail) {
        this.expandableListTitle = expandableListTitle;
        this.expandableListDetail = expandableListDetail;
    }

    @Override
    public Object getChild(int listPosition, int expandedListPosition) {
        return this.expandableListDetail.get(this.expandableListTitle.get(listPosition))
                .get(expandedListPosition);
    }

    @Override
    public long getChildId(int listPosition, int expandedListPosition) {
        return expandedListPosition;
    }

    @Override
    public View getChildView(int listPosition, final int expandedListPosition,
                             boolean isLastChild, View convertView, ViewGroup parent) {
        final SubCategoryModel expandedListText = (SubCategoryModel) getChild(listPosition, expandedListPosition);
        if (convertView == null) {
            LayoutInflater layoutInflater = (LayoutInflater) parent.getContext()
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.item_sub_cat_title, null);
        }
        TextView expandedListTextView = (TextView) convertView.findViewById(R.id.textSubCat);
        ImageView image = (ImageView) convertView.findViewById(R.id.image);
        LoadImage.loadImageNormal(image,expandedListText.getIcon());
        expandedListTextView.setText(expandedListText.getCategory_name());
        convertView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(parent.getContext(), AllProductActivity.class);
                intent.putExtra(StaticContent.IntentKey.CATEGORY_NAME, expandedListText.getCategory_name());
                intent.putExtra(StaticContent.IntentKey.CATEGORY_ID, expandedListText.getCategory_id());

                parent.getContext().startActivity(intent);
            }
        });
        return convertView;
    }

    @Override
    public int getChildrenCount(int listPosition) {
        return this.expandableListDetail.get(this.expandableListTitle.get(listPosition))
                .size();
    }

    @Override
    public Object getGroup(int listPosition) {
        return this.expandableListTitle.get(listPosition);
    }

    @Override
    public int getGroupCount() {
        return this.expandableListTitle.size();
    }

    @Override
    public long getGroupId(int listPosition) {
        return listPosition;
    }

    @Override
    public View getGroupView(int listPosition, boolean isExpanded,
                             View convertView, ViewGroup parent) {
        CategoryDataItem listTitle = (CategoryDataItem) getGroup(listPosition);
        if (convertView == null) {
            LayoutInflater layoutInflater = (LayoutInflater) parent.getContext().
                    getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.item_category_title, null);
        }
        TextView listTitleTextView = (TextView) convertView.findViewById(R.id.textCAtName);
        MaterialCardView card = (MaterialCardView) convertView.findViewById(R.id.card);
        ImageView image = (ImageView) convertView.findViewById(R.id.image);
        LoadImage.loadImageNormal(image,listTitle.getIcon());
        LoadImage.colorPallet(card,listTitle.getIcon());
        listTitleTextView.setText(listTitle.getCategoryName());
        return convertView;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public boolean isChildSelectable(int listPosition, int expandedListPosition) {
        return true;
    }
}