package com.redforms.vishwaj.activity.my_orders;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.redforms.vishwaj.activity.my_orders.model.MyOrdersItem;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.my_orders.adapter.MyOrdersAdapter;
import com.redforms.vishwaj.activity.my_orders.view_model.MyOrdersViewModel;
import com.redforms.vishwaj.databinding.ActivityMyOrdersBinding;

public class MyOrdersActivity extends AppCompatActivity {
    private ActivityMyOrdersBinding binding;
    private MyOrdersViewModel myOrdersViewModel;
    private MyOrdersAdapter myOrdersAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMyOrdersBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();

        events();
    }

    private void events() {
        myOrdersViewModel = new ViewModelProvider(this).get(MyOrdersViewModel.class);
        myOrdersViewModel.myOrders();
        observeViewModel();
        binding.imageBack.setOnClickListener(v -> finish());
        binding.refresh.setOnRefreshListener(() -> myOrdersViewModel.myOrders());
    }

    private void askReason(MyOrdersItem order, boolean cancel) {
        EditText reason = new EditText(this);
        reason.setHint("Reason");
        reason.setFilters(new InputFilter[]{new InputFilter.LengthFilter(500)});
        new MaterialAlertDialogBuilder(this)
                .setTitle(cancel ? "Cancel this order?" : "Return this order?")
                .setMessage("Delivery charge is not refunded.")
                .setView(reason)
                .setPositiveButton("Submit", (dialog, which) -> {
                    String text = reason.getText().toString().trim();
                    if (text.isEmpty()) {
                        Toast.makeText(this, "Please enter the reason", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    myOrdersViewModel.orderAction(order.getOrderGUID(), text, cancel);
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void observeViewModel() {
        myOrdersViewModel.actionMessage.observe(this, message -> Toast.makeText(this, message, Toast.LENGTH_LONG).show());
        myOrdersViewModel.myOrders.observe(this, myOrdersModel -> {
            if (binding.refresh.isRefreshing()) {
                binding.refresh.setRefreshing(false);
            }
            if (myOrdersModel != null) {
                binding.textDatNotFound.setVisibility(View.GONE);
                binding.recyclerMyOrders.setVisibility(View.VISIBLE);
                myOrdersAdapter = new MyOrdersAdapter(myOrdersModel.getResponseData(), this::askReason);
                binding.recyclerMyOrders.setAdapter(myOrdersAdapter);
            } else {
                binding.textDatNotFound.setVisibility(View.VISIBLE);
                binding.recyclerMyOrders.setVisibility(View.GONE);
            }
        });
    }
}