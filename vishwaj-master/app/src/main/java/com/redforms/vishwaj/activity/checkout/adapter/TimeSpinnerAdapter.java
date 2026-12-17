package com.redforms.vishwaj.activity.checkout.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model.DeliveryTimeDataItem;
import com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model.TimeModel;

import java.util.List;

public class TimeSpinnerAdapter extends ArrayAdapter<String> {
    private Context mContext;

    public TimeSpinnerAdapter(Context context, int textViewResourceId, List<String> list) {
        super(context, textViewResourceId, list);
        this.mContext = context;
    }

    public View getCustomView(int position, View convertView, ViewGroup parent) {
        String time = getItem(position);
        View layout = LayoutInflater.from(mContext).inflate(R.layout.spinner_member_ship_plan_selected, parent, false);
        TextView textAgentSelected = (TextView) layout.findViewById(R.id.textAgentSelected);
        textAgentSelected.setText(time);
        return layout;
    }

    public View getDropView(int position, View convertView, ViewGroup parent) {
        String time = getItem(position);
        View layout = LayoutInflater.from(mContext).inflate(R.layout.spinner_member_ship_plan_drop_down, parent, false);
        TextView textAgentName = (TextView) layout.findViewById(R.id.textAgentDropDown);
        textAgentName.setText(time);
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

