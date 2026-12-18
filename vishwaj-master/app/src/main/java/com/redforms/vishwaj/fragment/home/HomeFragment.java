package com.redforms.vishwaj.fragment.home;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;

import com.redforms.vishwaj.activity.all_product.AllProductActivity;
import com.redforms.vishwaj.activity.all_product.adpater.ProductAdapter;
import com.redforms.vishwaj.activity.all_product.viewmodel.ProductViewModel;
import com.redforms.vishwaj.activity.product_detail.ProductDetailActivity;
import com.redforms.vishwaj.databinding.FragmentHomeBinding;
import com.redforms.vishwaj.fragment.home.adpater.AllCategoryAdapter;
import com.redforms.vishwaj.fragment.home.adpater.OfferViewPagerAdapter;
import com.redforms.vishwaj.fragment.home.adpater.SpecialProductAdapter;
import com.redforms.vishwaj.fragment.home.model.CategoryDataItem;
import com.redforms.vishwaj.fragment.home.viewmodel.HomeViewModel;
import com.redforms.vishwaj.utility.BaseFragment;
import com.redforms.vishwaj.utility.StaticContent;
import com.redforms.vishwaj.utility.Utility;

import java.util.ArrayList;
import java.util.List;


public class HomeFragment extends BaseFragment implements AllCategoryAdapter.SelectedCategoryInterface, SpecialProductAdapter.SpecialSelectedProductInterface {

    private HomeViewModel homeViewModel;
    private FragmentHomeBinding binding;
    private AllCategoryAdapter adapter;
    private List<CategoryDataItem> catFourList = new ArrayList<>();
    private List<CategoryDataItem> catAllList = new ArrayList<>();
    private SpecialProductAdapter specialProductAdapter, bestSellerAdapter, featuredAdapter, newArrivalAdapter,
            fastDelivery, recommendedAdapter;
    private OfferViewPagerAdapter topBannerAdapter;
    private Runnable runnable = null;
    private Handler handler = new Handler();
    private ProductViewModel productViewModel;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (binding == null) {
            binding = FragmentHomeBinding.inflate(inflater, container, false);
            events();
        }
        return binding.getRoot();

    }


    private void events() {
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        homeViewModel.getCategoryList();
        homeViewModel.getSpecialProduct("1");
        homeViewModel.getSpecialProduct("3");
        homeViewModel.getSpecialProduct("4");
        homeViewModel.getSpecialProduct("7");
        homeViewModel.getSpecialProduct("8");
        homeViewModel.getSpecialProduct("10");
        homeViewModel.getOffer();
        observeViewModel();
        //  GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        //   binding.recycler.setLayoutManager(gridLayoutManager);
        //   binding.recycler.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 10, true));


        binding.refresh.setOnRefreshListener(() -> {
            homeViewModel.getCategoryList();
            homeViewModel.getSpecialProduct("1");
            homeViewModel.getSpecialProduct("3");
            homeViewModel.getSpecialProduct("4");
            homeViewModel.getSpecialProduct("7");
            homeViewModel.getSpecialProduct("8");
            homeViewModel.getSpecialProduct("10");
        });
        binding.textCatMore.setOnClickListener(v -> {
            if (binding.textCatMore.getText().equals("more")) {
                binding.textCatMore.setText("less");
                adapter = new AllCategoryAdapter(catAllList, HomeFragment.this);
            } else {
                binding.textCatMore.setText("more");

                adapter = new AllCategoryAdapter(catFourList, HomeFragment.this);
            }
            binding.recycler.setAdapter(adapter);

        });
    }

    private void observeViewModel() {
        productViewModel.productData.observe(getViewLifecycleOwner(), productModel -> {
            if (binding.refresh.isRefreshing()) {
                binding.refresh.setRefreshing(false);
            }
            if (productModel != null) {
                int count = catAllList.size();
                for (int i = 0; i < count; i++) {
                    CategoryDataItem categoryDataItem = catAllList.get(i);
                    int productCount = productModel.getResponseData().size()>=4?4:(Math.min(productModel.getResponseData().size(), 4));
                    for (int j = 0; j < productCount; j++) {
                        if (categoryDataItem.getCategoryId().equals(productModel.getResponseData().get(j).getCategoryId())) {
                            catAllList.get(i).setProductDataItemList(productModel.getResponseData().subList(0,productModel.getResponseData().size()>=4?4:(Math.min(productModel.getResponseData().size(), 4))));
                            adapter.notifyItemChanged(i);
                            break;
                        }
                    }
                }


            } else {

            }
        });
        homeViewModel.offerData.observe(getViewLifecycleOwner(), offerModel -> {
            if (offerModel != null) {
                topBannerAdapter = new OfferViewPagerAdapter(getContext(), offerModel.getResponseData());
                binding.paggerOffer.setAdapter(topBannerAdapter);
                binding.paggerOffer.setClipToPadding(false);
                binding.paggerOffer.setPadding(0, 0, 0, 0);
                binding.paggerOffer.setPageMargin(24);
                binding.indicator.setupWithViewPager(binding.paggerOffer);
                binding.paggerOffer.setCurrentItem(1);
                startAutoSlider(offerModel.getResponseData().size());
            }
        });
        homeViewModel.homeSpecialProduct.observe(getViewLifecycleOwner(), productModel -> {
            if (productModel != null) {
                specialProductAdapter = new SpecialProductAdapter(productModel.getResponseData(), this);
                binding.recyclerTopSeller.setAdapter(specialProductAdapter);
            }
        });
        homeViewModel.featuredProduct.observe(getViewLifecycleOwner(), productModel -> {
            if (productModel != null) {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
                binding.recyclerFeaturedSeller.setLayoutManager(gridLayoutManager);
                binding.recyclerFeaturedSeller.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 0, true));
                binding.recyclerFeaturedSeller.setLayoutManager(gridLayoutManager);
                featuredAdapter = new SpecialProductAdapter(productModel.getResponseData(), this);
                binding.recyclerFeaturedSeller.setAdapter(featuredAdapter);
            }
        });
        homeViewModel.newArrivalProduct.observe(getViewLifecycleOwner(), productModel -> {
            if (productModel != null) {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
                binding.recyclerNewArrival.setLayoutManager(gridLayoutManager);
                binding.recyclerNewArrival.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 0, true));
                binding.recyclerNewArrival.setLayoutManager(gridLayoutManager);

                newArrivalAdapter = new SpecialProductAdapter(productModel.getResponseData(), this);
                binding.recyclerNewArrival.setAdapter(newArrivalAdapter);
            }
        });
        homeViewModel.fastDeliveryProduct.observe(getViewLifecycleOwner(), productModel -> {
            if (productModel != null) {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
                binding.recyclerFastDelivery.setLayoutManager(gridLayoutManager);
                binding.recyclerFastDelivery.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 0, true));
                binding.recyclerFastDelivery.setLayoutManager(gridLayoutManager);

                fastDelivery = new SpecialProductAdapter(productModel.getResponseData(), this);
                binding.recyclerFastDelivery.setAdapter(fastDelivery);
            }
        });
        homeViewModel.recommendedProduct.observe(getViewLifecycleOwner(), productModel -> {
            if (productModel != null) {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
                binding.recyclerRecommended.setLayoutManager(gridLayoutManager);
                binding.recyclerRecommended.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 0, true));
                binding.recyclerRecommended.setLayoutManager(gridLayoutManager);


                recommendedAdapter = new SpecialProductAdapter(productModel.getResponseData(), this);
                binding.recyclerRecommended.setAdapter(recommendedAdapter);
            }
        });
        homeViewModel.bestSellerProduct.observe(getViewLifecycleOwner(), productModel -> {
            if (productModel != null) {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
                binding.recyclerBestSeller.setLayoutManager(gridLayoutManager);
                binding.recyclerBestSeller.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 0, true));
                binding.recyclerBestSeller.setLayoutManager(gridLayoutManager);


                bestSellerAdapter = new SpecialProductAdapter(productModel.getResponseData(), this);
                binding.recyclerBestSeller.setAdapter(bestSellerAdapter);
            }
        });
        homeViewModel.categoryData.observe(getViewLifecycleOwner(), categoryModel -> {
            if (binding.refresh.isRefreshing()) {
                binding.refresh.setRefreshing(false);
            }
            if (categoryModel != null) {
                if (categoryModel.getResponseData().size() > 0) {
                    catAllList = categoryModel.getResponseData();
                    catFourList = categoryModel.getResponseData();
                    //  binding.loading.getRoot().setVisibility(View.GONE);
                    adapter = new AllCategoryAdapter(catFourList, this);
                    binding.recycler.setAdapter(adapter);
                    binding.recycler.setVisibility(View.VISIBLE);
                    int count = categoryModel.getResponseData().size();
                    for (int i = 0; i < count; i++) {
                        productViewModel.getProductList(categoryModel.getResponseData().get(i).getCategoryId());
                    }
                }
            }
        });
    }

    @Override
    public void selectedCategory(CategoryDataItem mCategory) {
        Intent intent = new Intent(getContext(), AllProductActivity.class);
        intent.putExtra(StaticContent.IntentKey.CATEGORY_NAME, mCategory.getCategoryName());
        intent.putExtra(StaticContent.IntentKey.CATEGORY_ID, mCategory.getCategoryId());

        getContext().startActivity(intent);
    }

    @Override
    public void selectedSpecialProduct(String mProductId, String mCatId) {
        Intent intent = new Intent(getContext(), ProductDetailActivity.class);
        intent.putExtra(StaticContent.IntentKey.CATEGORY_ID, mCatId);
        intent.putExtra(StaticContent.IntentKey.PRODUCT_ID, mProductId);

        getContext().startActivity(intent);
    }

    void startAutoSlider(final int count) {

        runnable = new Runnable() {
            @Override
            public void run() {
                int pos = binding.paggerOffer.getCurrentItem();
                pos = pos + 1;
                if (pos >= count) pos = 0;
                binding.paggerOffer.setCurrentItem(pos);
                handler.postDelayed(runnable, 3000);
            }
        };
        handler.postDelayed(runnable, 3000);
    }

    @Override
    public void onDestroy() {
        if (runnable != null) handler.removeCallbacks(runnable);
        super.onDestroy();
    }
}