package com.redforms.vishwaj.activity.my_orders.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.my_orders.model.MyOrdersItem;
import com.redforms.vishwaj.databinding.ItemMyOrdersBinding;
import com.redforms.vishwaj.utility.SetRupeesSymbole;

import java.util.List;

public class MyOrdersAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<MyOrdersItem> myOrdersList;

    public interface OrderActionListener {
        void onOrderAction(MyOrdersItem order, boolean cancel);
    }

    private final OrderActionListener listener;

    public MyOrdersAdapter(List<MyOrdersItem> myOrdersList, OrderActionListener listener) {
        this.myOrdersList = myOrdersList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemMyOrdersBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_my_orders, parent, false);
        return new MyOrders(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        MyOrdersItem data = myOrdersList.get(position);
        MyOrders hold = (MyOrders) holder;
        hold.binding.setOrders(data);
        OrdersItemAdapter ordersItemAdapter = new OrdersItemAdapter(data.getGetMyorderproducts());
        hold.binding.recyclerItem.setAdapter(ordersItemAdapter);

        boolean cancel = data.isCanCancel();
        hold.binding.btnOrderAction.setVisibility(cancel || data.isCanReturn() ? View.VISIBLE : View.GONE);
        hold.binding.btnOrderAction.setText(cancel ? "Cancel order" : "Return order");
        hold.binding.btnOrderAction.setOnClickListener(v -> listener.onOrderAction(data, cancel));



    }

    @Override
    public int getItemCount() {
        return myOrdersList.size();
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public class MyOrders extends RecyclerView.ViewHolder {
        private ItemMyOrdersBinding binding;

        public MyOrders(@NonNull ItemMyOrdersBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }

}
