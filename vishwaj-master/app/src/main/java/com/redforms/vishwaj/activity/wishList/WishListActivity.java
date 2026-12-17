package com.redforms.vishwaj.activity.wishList;

import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.redforms.vishwaj.activity.product_detail.ProductDetailActivity;
import com.redforms.vishwaj.databinding.ActivityWishListBinding;
import com.redforms.vishwaj.activity.wishList.viewmodel.WishListViewModel;
import com.redforms.vishwaj.activity.wishList.adpater.WishlistProductAdapter;
import com.redforms.vishwaj.activity.wishList.model.my_wishlist_model.WishListDataItem;
import com.redforms.vishwaj.utility.BaseActivity;
import com.redforms.vishwaj.utility.StaticContent;
import com.redforms.vishwaj.utility.Utility;

import java.util.List;

public class WishListActivity extends BaseActivity implements WishlistProductAdapter.SelectedWishlistProductInterface {
    private ActivityWishListBinding binding;
    private WishListViewModel wishListViewModel;
    private WishlistProductAdapter adapter;
    private int removePosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityWishListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();
        events();
    }

    private void events() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        binding.recycler.setLayoutManager(gridLayoutManager);
        binding.recycler.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 20, true));
        wishListViewModel = new ViewModelProvider(this).get(WishListViewModel.class);
        wishListViewModel.getMyWishList();
        observeViewModel();
        binding.refresh.setOnRefreshListener(() -> wishListViewModel.getMyWishList());
        binding.imageBack.setOnClickListener(v -> finish());

    }

    private void observeViewModel() {
        wishListViewModel.wishlistData.observe(this, wishListModel -> {
            binding.loading.getRoot().setVisibility(View.GONE);
            if (wishListModel != null) {
                if (wishListModel.getResponseData().size() > 0) {
                    adapter = new WishlistProductAdapter(wishListModel.getResponseData(), this);
                    binding.recycler.setAdapter(adapter);
                    binding.textNoDataFound.setVisibility(View.GONE);
                    binding.refresh.setVisibility(View.VISIBLE);
                } else {
                    binding.textNoDataFound.setVisibility(View.VISIBLE);
                    binding.refresh.setVisibility(View.GONE);
                }
            } else {
                binding.textNoDataFound.setVisibility(View.VISIBLE);
                binding.refresh.setVisibility(View.GONE);
            }
        });

        wishListViewModel.removeWishlistData.observe(this, removeWishlistModel -> {
            dismissLoader();
            if (removeWishlistModel != null) {
                List<WishListDataItem> wishListDataItemList = wishListViewModel.wishlistData.getValue().getResponseData();
                wishListDataItemList.remove(removePosition);
                if (wishListDataItemList.size() > 0) {
                    adapter = new WishlistProductAdapter(wishListDataItemList, this);
                    binding.recycler.setAdapter(adapter);
                } else {
                    binding.textNoDataFound.setVisibility(View.VISIBLE);
                    binding.refresh.setVisibility(View.GONE);

                }
            } else {
                Toast.makeText(this, "fail", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void selectedWishlistProductId(String mProductId, String mCatId) {
        Intent intent = new Intent(this, ProductDetailActivity.class);
        intent.putExtra(StaticContent.IntentKey.CATEGORY_ID, mCatId);
        intent.putExtra(StaticContent.IntentKey.PRODUCT_ID, mProductId);

        this.startActivity(intent);
    }

    @Override
    public void removeProductFromWishlist(int position, WishListDataItem wishListDataItem) {
        removePosition

                = position;
        new MaterialAlertDialogBuilder(this)
                .setTitle("Remove from wishlist?")
                .setMessage("Are you sure you want to remove ".concat(wishListDataItem.getProductName()).concat(" from wishlist?"))
                .setPositiveButton("Yes", /* listener = */ (dialogInterface, i) ->

                {
                    showLoader();
                    wishListViewModel.removeFromWishlist(String.valueOf(wishListDataItem.getProductId()));

                })
                .setNegativeButton("No", /* listener = */ null)
                .show();
    }
}