package com.redforms.vishwaj.activity.all_product;

import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.navigation.Navigation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupMenu;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.all_product.adpater.ProductAdapter;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;
import com.redforms.vishwaj.activity.all_product.model.SelectedPrice;
import com.redforms.vishwaj.activity.all_product.viewmodel.ProductViewModel;
import com.redforms.vishwaj.activity.product_detail.ProductDetailActivity;
import com.redforms.vishwaj.databinding.ActivityAllProductBinding;
import com.redforms.vishwaj.fragment.cart.viewmodel.CartViewModel;
import com.redforms.vishwaj.utility.BaseActivity;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.ArrayList;
import java.util.List;

public class AllProductActivity extends BaseActivity implements ProductAdapter.SelectedProductInterface {
    private ActivityAllProductBinding binding;
    private ProductViewModel productViewModel;
    private String mCatId, mCategoryName;
    private ProductAdapter adapter;
    private CartViewModel cartViewModel;
    private List<ProductDataItem> productList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAllProductBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();
        events();
    }

    private void events() {
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            mCatId = bundle.getString(StaticContent.IntentKey.CATEGORY_ID);
            mCategoryName = bundle.getString(StaticContent.IntentKey.CATEGORY_NAME);
        } else {
            finish();
        }
        binding.textTitle.setText(mCategoryName);
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);
        productViewModel.getProductList(mCatId);
        observeViewModel();
        binding.imageBack.setOnClickListener(v -> finish());

        binding.imageSorting.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(getApplicationContext(), binding.imageSorting);
            popup.inflate(R.menu.sorting);
            popup.setOnMenuItemClickListener((PopupMenu.OnMenuItemClickListener) item -> {
                switch (item.getItemId()) {
                    case R.id.lowToHigh:
                        return true;
                    default:
                        return true;
                }
            });
            popup.show();
        });
        binding.refresh.setOnRefreshListener(() -> productViewModel.getProductList(mCatId));
    }

    private void observeViewModel() {
        cartViewModel.addToCartData.observe(this
                , addToCartModel -> {
                    if (addToCartModel != null) {
                        if (addToCartModel.getResponseCode().equals("200")) {
                            SelectedPrice selectedPrice = new SelectedPrice();
                            selectedPrice.setSelectedQty(addToCartModel.getmQuantity());
                            selectedPrice.setSelectedSpecificationId(addToCartModel.getmPriceOptionId());
                            productList.get(addToCartModel.getmProductPosition()).getSelectedItems().clear();
                            productList.get(addToCartModel.getmProductPosition()).getSelectedItems().add(selectedPrice);
                            productList.get(addToCartModel.getmProductPosition()).setQuantity(addToCartModel.getmQuantity());
                            productList.get(addToCartModel.getmProductPosition()).setAddingToCart(false);
                            adapter.notifyItemChanged(addToCartModel.getmProductPosition(), true);
                            Intent intent = new Intent(StaticContent.IntentFilter.MY_CART);
                            intent.putExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
                            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);

                            Intent intentHomeNavigation = new Intent(StaticContent.IntentFilter.DASHBOARD);
                            intent.putExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
                            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intentHomeNavigation);
                        } else {
                            productList.get(addToCartModel.getmProductPosition()).setAddingToCart(false);
                            adapter.notifyItemChanged(addToCartModel.getmProductPosition(), true);
                            Toast.makeText(this, addToCartModel.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });
        productViewModel.productData.observe(this, productModel -> {
            if (binding.refresh.isRefreshing()) {
                binding.refresh.setRefreshing(false);
            }
            binding.loading.getRoot().setVisibility(View.GONE);
            if (productModel != null) {
                productList.clear();
                productList = productModel.getResponseData();
                adapter = new ProductAdapter(productList, this);
                binding.recycler.setAdapter(adapter);
                binding.textNoDataFound.setVisibility(View.GONE);
                binding.recycler.setVisibility(View.VISIBLE);

            } else {
                binding.textNoDataFound.setVisibility(View.VISIBLE);

            }
        });
    }


    @Override
    public void selectedProductId(String mProductId, String mCatId) {
        Intent intent = new Intent(this, ProductDetailActivity.class);
        intent.putExtra(StaticContent.IntentKey.CATEGORY_ID, mCatId);
        intent.putExtra(StaticContent.IntentKey.PRODUCT_ID, mProductId);

        startActivity(intent);
    }

    @Override
    public void addToCart(ProductDataItem productDataItem, int productPriceSItem, int productPosition) {
        if (productDataItem.getProductPriceS().size() == 0) {
            alert("No data found", "Price and quantity not found");
            return;
        }
        productList.get(productPosition).setAddingToCart(true);
        adapter.notifyItemChanged(productPosition, true);
        int quantity = 0;
        if (productDataItem.getSelectedItems().size() > 0) {
            quantity = productDataItem.getSelectedItems().get(0).getSelectedQty();
        }
        quantity = quantity + 1;
        cartViewModel.addRemoveFromCart(productDataItem, productPriceSItem, quantity, productPosition, true);
    }

    @Override
    public void removeFromCart(ProductDataItem productDataItem, int productPriceSItem, int productPosition) {
        if (productDataItem.getProductPriceS().size() == 0) {
            alert("No data found", "Price and quantity not found");
            return;
        }
        productList.get(productPosition).setAddingToCart(true);
        adapter.notifyItemChanged(productPosition, true);
        int quantity = 0;
        if (productDataItem.getSelectedItems().size() > 0) {
            quantity = productDataItem.getSelectedItems().get(0).getSelectedQty();
        }
        quantity = quantity - 1;
        if (quantity < 0) {
            quantity = 0;
        }
        cartViewModel.addRemoveFromCart(productDataItem, productPriceSItem, quantity, productPosition, false);
    }

}