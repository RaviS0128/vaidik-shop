package com.redforms.vishwaj.activity.my_orders.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.my_orders.model.MyOrderProductsItem;
import com.redforms.vishwaj.databinding.ItemMyOrdersBinding;
import com.redforms.vishwaj.databinding.ItemMyOrdersProductBinding;
import com.redforms.vishwaj.utility.SetRupeesSymbole;

import java.util.List;

public class OrdersItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<MyOrderProductsItem> list;

    public OrdersItemAdapter(List<MyOrderProductsItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemMyOrdersProductBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_my_orders_product, parent, false);
        return new OrderItems(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        MyOrderProductsItem data = list.get(position);
        OrderItems hold = (OrderItems) holder;
        hold.binding.setProduct(data);

        if (data.getProductPriceS().size() > 0) {
            hold.binding.textSelectedQuantityAmount.setText(hold.binding.textSelectedQuantityAmount.getText().toString().concat("~").concat(data.getProductPriceS().get(0).getSpecification()));

            int count = data.getProductPriceS().size();
            for (int i = 0; i < count; i++) {
                if (data.getSelectedId() == data.getProductPriceS().get(i).getProductSpecificationId()) {
                    SetRupeesSymbole.setRupees(hold.binding.textSelectedQuantityAmount, String.valueOf(data.getProductPriceS().get(i).getPrice()));
                    hold.binding.textSelectedQuantityAmount.setText(hold.binding.textSelectedQuantityAmount.getText().toString().concat("~").concat(data.getProductPriceS().get(i).getSpecification()));
                }
            }
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public class OrderItems extends RecyclerView.ViewHolder {
        private ItemMyOrdersProductBinding binding;

        public OrderItems(@NonNull ItemMyOrdersProductBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }
}
