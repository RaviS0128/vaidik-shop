package com.redforms.vishwaj.activity.product_detail;

import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.GridLayoutManager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.Toast;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.all_product.model.SelectedPrice;
import com.redforms.vishwaj.activity.product_detail.model.ProductDetailDataItem;
import com.redforms.vishwaj.activity.product_detail.model.ProductDetailModel;
import com.redforms.vishwaj.databinding.ActivityProductDetailBinding;
import com.redforms.vishwaj.fragment.cart.viewmodel.CartViewModel;
import com.redforms.vishwaj.fragment.home.adpater.SpecialProductAdapter;
import com.redforms.vishwaj.activity.product_detail.adapter.PriceSpinnerAdapter;
import com.redforms.vishwaj.activity.product_detail.adapter.ProductReviewAdapter;
import com.redforms.vishwaj.activity.product_detail.viewmodel.ProductDetailViewModel;
import com.redforms.vishwaj.activity.wishList.viewmodel.WishListViewModel;
import com.redforms.vishwaj.activity.wishList.model.my_wishlist_model.WishListDataItem;
import com.redforms.vishwaj.utility.BaseActivity;
import com.redforms.vishwaj.utility.LoadImage;
import com.redforms.vishwaj.utility.StaticContent;
import com.redforms.vishwaj.utility.Utility;

import java.util.ArrayList;
import java.util.List;

public class ProductDetailActivity extends BaseActivity implements SpecialProductAdapter.SpecialSelectedProductInterface {
    private ActivityProductDetailBinding binding;
    private ProductDetailViewModel productDetailViewModel;
    private PriceSpinnerAdapter priceSpinnerAdapter;
    private ProductReviewAdapter productReviewAdapter;
    private SpecialProductAdapter specialProductAdapter;
    private WishListViewModel wishListViewModel;
    private String mProductId, mCategoryId;
    private ProductDetailModel productDetailModelData;
    private CartViewModel cartViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProductDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();
        events();
    }

    private void events() {
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            mCategoryId = bundle.getString(StaticContent.IntentKey.CATEGORY_ID);
            mProductId = bundle.getString(StaticContent.IntentKey.PRODUCT_ID);
        } else {
            finish();
        }
        cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);
        wishListViewModel = new ViewModelProvider(this).get(WishListViewModel.class);
        wishListViewModel.getMyWishList();
        productDetailViewModel = new ViewModelProvider(this).get(ProductDetailViewModel.class);
        productDetailViewModel.getProductDetail(mProductId);
        productDetailViewModel.getProductReview(mProductId);
        productDetailViewModel.getSimilarProduct(mCategoryId);
        showLoader();
        observeViewModel();

        binding.cardWishlist.setOnClickListener(v -> {
            wishListViewModel.addToWishlist(mProductId);
            showLoader();
        });
        binding.imageBack.setOnClickListener(v -> finish());

        binding.textAddToCart.setOnClickListener(view -> {
            if (productDetailModelData.getResponseData().get(0).getProductPriceS().size() == 0) {
                alert("No data found", "Price and quantity not found");
                return;
            }
            int quantity = 0;
            if (productDetailModelData.getResponseData().get(0).getSelectedItems().size() > 0) {
                quantity = productDetailModelData.getResponseData().get(0).getSelectedItems().get(0).getSelectedQty();
            }
            quantity = quantity + 1;
            binding.progress.setVisibility(View.VISIBLE);
            binding.textQuantity.setText("");
            cartViewModel.addRemoveFromCartProductDetail(productDetailModelData.getResponseData().get(0), getSelectedPricePosition(productDetailModelData.getResponseData().get(0)), quantity, 0, true);

        });
    }


    private void observeViewModel() {
        wishListViewModel.wishlistData.observe(this, wishListModel -> {
            dismissLoader();
            if (wishListModel != null) {
                if (wishListViewModel.wishlistData.getValue() == null) {
                    return;
                }
                List<WishListDataItem> wishlist = wishListModel.getResponseData();
                int count = wishlist.size();
                binding.cardWishlist.setVisibility(View.VISIBLE);

                for (int i = 0; i < count; i++) {
                    if (String.valueOf(wishlist.get(i).getProductId()).equals(mProductId)) {
                        binding.cardWishlist.setVisibility(View.GONE);
                        break;
                    }
                }
            }
        });
        wishListViewModel.addToWishlistData.observe(this, addToWishlistModel -> {
            dismissLoader();
            if (addToWishlistModel != null) {
                if (addToWishlistModel.getResponseCode().equals("200")) {
                    binding.cardWishlist.setVisibility(View.GONE);
                    wishListViewModel.getMyWishList();
                    showSnakeBar("added to wishlist", binding.getRoot());
                } else {
                    showSnakeBar("fail", binding.getRoot());

                }
            } else {
                showSnakeBar("fail", binding.getRoot());

            }
        });
        productDetailViewModel.similarProductData.observe(this, productModel -> {
            if (productModel != null) {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
                binding.recyclerSimilar.setLayoutManager(gridLayoutManager);
                binding.recyclerSimilar.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 0, true));
                binding.recyclerSimilar.setLayoutManager(gridLayoutManager);
                specialProductAdapter = new SpecialProductAdapter(productModel.getResponseData(), this);
                binding.recyclerSimilar.setAdapter(specialProductAdapter);
            }
        });
        productDetailViewModel.productDetailData.observe(this, productDetailModel -> {
            binding.progress.setVisibility(View.GONE);
            dismissLoader();
            if (productDetailModel != null) {
                this.productDetailModelData = productDetailModel;
                ProductDetailDataItem product = productDetailModelData.getResponseData().get(0);
                ensurePriceOptions(product);
                LoadImage.loadImageNormal(binding.imageProduct, product.getImage());
                binding.textProductTitle.setText(product.getProductName());
                binding.textProductDescription.setText(Html.fromHtml(product.getDescription()));
                priceSpinnerAdapter = new PriceSpinnerAdapter(
                        this,
                        R.layout.spinner_drop_down,
                        product.getProductPriceS(),
                        product.getPrice());
                binding.spinnerPrice.setAdapter(priceSpinnerAdapter);
                if (product.getSelectedItems().size() > 0) {
                    int count = product.getProductPriceS().size();
                    for (int i = 0; i < count; i++) {
                        if (product.getSelectedItems().get(0).getSelectedSpecificationId() == product.getProductPriceS().get(i).getProductSpecificationId()) {
                            binding.spinnerPrice.setSelection(i);
                            break;
                        }
                    }
                    if (product.getSelectedItems().get(0).getSelectedQty() > 0) {
                        binding.linearAddToCart.setVisibility(View.VISIBLE);
                        binding.textAddToCart.setVisibility(View.GONE);
                        binding.textQuantity.setText(String.valueOf(product.getSelectedItems().get(0).getSelectedQty()));
                        binding.imageAdd.setOnClickListener(view -> {
                            if (binding.progress.getVisibility() != View.VISIBLE) {
                                if (product.getProductPriceS().size() == 0) {
                                    alert("No data found", "Price and quantity not found");
                                    return;
                                }
                                int quantity = 0;
                                if (product.getSelectedItems().size() > 0) {
                                    quantity = product.getSelectedItems().get(0).getSelectedQty();
                                }
                                quantity = quantity + 1;
                                binding.progress.setVisibility(View.VISIBLE);
                                binding.textQuantity.setText("");
                                cartViewModel.addRemoveFromCartProductDetail(product, getSelectedPricePosition(product), quantity, 0, true);
                            }
                        });
                        binding.imageRemove.setOnClickListener(view -> {
                            if (binding.progress.getVisibility() != View.VISIBLE) {
                                if (product.getProductPriceS().size() == 0) {
                                    alert("No data found", "Price and quantity not found");
                                    return;
                                }
                                int quantity = 0;
                                if (product.getSelectedItems().size() > 0) {
                                    quantity = product.getSelectedItems().get(0).getSelectedQty();
                                }
                                quantity = quantity - 1;
                                if (quantity < 0) {
                                    quantity = 0;
                                }
                                binding.progress.setVisibility(View.VISIBLE);
                                binding.textQuantity.setText("");
                                cartViewModel.addRemoveFromCartProductDetail(product, getSelectedPricePosition(product), quantity, 0, false);
                            }
                        });
                    } else {
                        binding.linearAddToCart.setVisibility(View.GONE);
                        binding.textQuantity.setText("0");
                        binding.textAddToCart.setVisibility(View.VISIBLE);
                        binding.progress.setVisibility(View.GONE);
                    }
                } else {
                    binding.linearAddToCart.setVisibility(View.GONE);
                    binding.textAddToCart.setVisibility(View.VISIBLE);

                }


            } else {
                Toast.makeText(this, "fail", Toast.LENGTH_SHORT).show();
            }
        });

        productDetailViewModel.productReviewData.observe(this, reviewModel -> {
            if (reviewModel != null) {
                productReviewAdapter = new ProductReviewAdapter(reviewModel.getResponseData());
                binding.recyclerReview.setAdapter(productReviewAdapter);
            }
        });

        cartViewModel.addToCartData.observe(this
                , addToCartModel -> {
                    binding.progress.setVisibility(View.GONE);
                    if (addToCartModel != null && "200".equals(addToCartModel.getResponseCode())) {

                            productDetailViewModel.getProductDetail(mProductId);
                            Intent intent = new Intent(StaticContent.IntentFilter.MY_CART);
                            intent.putExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
                            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);

                            Intent intentHomeNavigation = new Intent(StaticContent.IntentFilter.DASHBOARD);
                            intent.putExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
                            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intentHomeNavigation);
                    } else {
                        showSnakeBar("Unable to add to cart", binding.getRoot());
                    }
                });
    }

    private void ensurePriceOptions(ProductDetailDataItem product) {
        List<com.redforms.vishwaj.activity.product_detail.model.ProductPriceSItem> prices =
                product.getProductPriceS();
        if (prices == null || prices.isEmpty()) {
            prices = new ArrayList<>();
            com.redforms.vishwaj.activity.product_detail.model.ProductPriceSItem fallback =
                    new com.redforms.vishwaj.activity.product_detail.model.ProductPriceSItem();
            fallback.setPrice(product.getPrice());
            fallback.setProductSpecificationId(0);
            fallback.setSpecification("Standard");
            prices.add(fallback);
            product.setProductPriceS(prices);
            return;
        }

        for (com.redforms.vishwaj.activity.product_detail.model.ProductPriceSItem price : prices) {
            if (price.getPrice() <= 0) {
                price.setPrice(product.getPrice());
            }
        }
    }

    private int getSelectedPricePosition(ProductDetailDataItem productDetailDataItem) {
        int position = 0;
        int size = productDetailDataItem.getProductPriceS().size();
        for (int i = 0; i < size; i++) {
            if (productDetailDataItem.getProductPriceS().get(i).getProductSpecificationId() == productDetailDataItem.getProductPriceS().get(binding.spinnerPrice.getSelectedItemPosition()).getProductSpecificationId()) {
                position = i;
                break;
            }
        }
        return position;
    }

    @Override
    public void selectedSpecialProduct(String mProductId, String mCatId) {
        productDetailViewModel.getProductDetail(mProductId);
        productDetailViewModel.getProductReview(mProductId);
        productDetailViewModel.getSimilarProduct(mCatId);
        wishListViewModel.getMyWishList();
        showLoader();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }
}