package com.redforms.vishwaj.activity.my_orders;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Bundle;
import android.view.View;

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

    private void observeViewModel() {
        myOrdersViewModel.myOrders.observe(this, myOrdersModel -> {
            if (binding.refresh.isRefreshing()) {
                binding.refresh.setRefreshing(false);
            }
            if (myOrdersModel != null) {
                binding.textDatNotFound.setVisibility(View.GONE);
                binding.recyclerMyOrders.setVisibility(View.VISIBLE);
                myOrdersAdapter = new MyOrdersAdapter(myOrdersModel.getResponseData());
                binding.recyclerMyOrders.setAdapter(myOrdersAdapter);
            } else {
                binding.textDatNotFound.setVisibility(View.VISIBLE);
                binding.recyclerMyOrders.setVisibility(View.GONE);
            }
        });
    }
}