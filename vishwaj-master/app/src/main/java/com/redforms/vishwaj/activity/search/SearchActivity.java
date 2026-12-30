package com.redforms.vishwaj.activity.search;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.product_detail.ProductDetailActivity;
import com.redforms.vishwaj.activity.search.viewmodel.SearchViewModel;
import com.redforms.vishwaj.databinding.ActivitySearchBinding;
import com.redforms.vishwaj.fragment.home.adpater.SpecialProductAdapter;
import com.redforms.vishwaj.utility.StaticContent;
import com.redforms.vishwaj.utility.Utility;

public class SearchActivity extends AppCompatActivity implements SpecialProductAdapter.SpecialSelectedProductInterface {
    private ActivitySearchBinding binding;
    private SearchViewModel searchViewModel;
    private SpecialProductAdapter specialProductAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySearchBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();
        initialization();
        events();
    }

    private void events() {
        binding.imageBack.setOnClickListener(view -> finish());
        binding.imageSearch.setOnClickListener(view -> searchViewModel.getSearchResult(binding.editSearch.getText().toString()));
        binding.editSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                binding.textNoResultFound.setVisibility(View.GONE);
                if (editable.toString().trim().isEmpty()) {
                    searchViewModel.cancelSearch();
                    binding.progress.setVisibility(View.GONE);
                    binding.recyclerSearch.setVisibility(View.GONE);
                } else {
                    binding.progress.setVisibility(View.VISIBLE);
                    searchViewModel.getSearchResult(editable.toString().trim());
                }
            }
        });


    }

    private void initialization() {
        binding.recyclerSearch.setLayoutManager(new GridLayoutManager(getApplicationContext(), 2));
        binding.recyclerSearch.addItemDecoration(new Utility.GridSpacingItemDecoration(2, 0, true));
        searchViewModel = new ViewModelProvider(this).get(SearchViewModel.class);
        observationViewModel();
    }

    private void observationViewModel() {
        searchViewModel.searchResult.observe(this, searchModel ->
        {
            binding.progress.setVisibility(View.GONE);

            if (searchModel != null) {
                if (searchModel.getResponseData().size() > 0) {
                    binding.textNoResultFound.setVisibility(View.GONE);
                    binding.recyclerSearch.setVisibility(View.VISIBLE);

                    specialProductAdapter = new SpecialProductAdapter(searchModel.getResponseData(), this);
                    binding.recyclerSearch.setAdapter(specialProductAdapter);
                } else {
                    binding.recyclerSearch.setVisibility(View.GONE);
                    binding.textNoResultFound.setVisibility(View.VISIBLE);
                }
            } else {
                binding.recyclerSearch.setVisibility(View.GONE);
                binding.textNoResultFound.setVisibility(View.VISIBLE);
            }
        });
    }

    @Override
    public void selectedSpecialProduct(String mProductId, String mCatId) {
        Intent intent = new Intent(getApplicationContext(), ProductDetailActivity.class);
        intent.putExtra(StaticContent.IntentKey.CATEGORY_ID, mCatId);
        intent.putExtra(StaticContent.IntentKey.PRODUCT_ID, mProductId);
        startActivity(intent);
    }
}