package com.redforms.vishwaj.activity.all_product.adpater;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.all_product.model.ProductPriceSItem;
import com.redforms.vishwaj.utility.SetRupeesSymbole;

import java.util.List;

public class ProductPriceSpinnerAdapter extends ArrayAdapter<ProductPriceSItem> {
    private Context mContext;

    public ProductPriceSpinnerAdapter(Context context, int textViewResourceId, List<ProductPriceSItem> list) {
        super(context, textViewResourceId, list);
        this.mContext = context;
    }

    public View getCustomView(int position, View convertView, ViewGroup parent) {
        ProductPriceSItem model=getItem(position);
        View layout = LayoutInflater.from(mContext).inflate(R.layout.spinner_selected, parent, false);
        TextView textPiece = (TextView) layout.findViewById(R.id.textPiece);
        TextView textPrice = (TextView) layout.findViewById(R.id.textPrice);
        textPiece.setText(model.getSpecification());
        SetRupeesSymbole.setRupees(textPrice, String.valueOf(model.getPrice()));
        return layout;
    }

    public View getDropView(int position, View convertView, ViewGroup parent) {
        ProductPriceSItem model=getItem(position);
        View layout = LayoutInflater.from(mContext).inflate(R.layout.spinner_drop_down, parent, false);
        TextView textPiece = (TextView) layout.findViewById(R.id.textPiece);
        TextView textPrice = (TextView) layout.findViewById(R.id.textPrice);
        textPiece.setText(model.getSpecification());
        SetRupeesSymbole.setRupees(textPrice, String.valueOf(model.getPrice()));
        return layout;
    }

    @Override
    public View getDropDownView(int position, View convertView,
                                ViewGroup parent) {
        return getDropView(position, convertView, parent);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return getCustomView(position, convertView, parent);
    }
}