package com.redforms.vishwaj.fragment.all_category;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.all_product.AllProductActivity;
import com.redforms.vishwaj.databinding.FragmentAllCategoryBinding;
import com.redforms.vishwaj.fragment.all_category.adapter.AllCategoryAdapter;
import com.redforms.vishwaj.fragment.all_category.adapter.ExpandableListAdapter;
import com.redforms.vishwaj.fragment.home.model.CategoryDataItem;
import com.redforms.vishwaj.fragment.home.model.SubCategoryModel;
import com.redforms.vishwaj.fragment.home.viewmodel.HomeViewModel;
import com.redforms.vishwaj.utility.BaseFragment;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class AllCategoryFragment extends BaseFragment implements com.redforms.vishwaj.fragment.home.adpater.AllCategoryAdapter.SelectedCategoryInterface {
    private FragmentAllCategoryBinding binding;
    private HomeViewModel homeViewModel;

    private AllCategoryAdapter allCategoryAdapter;

    public AllCategoryFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentAllCategoryBinding.inflate(inflater, container, false);
        events();
        return binding.getRoot();
    }

    private void events() {
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        homeViewModel.getCategoryList();
        observeViewModel();
        binding.refresh.setOnRefreshListener(() -> homeViewModel.getCategoryList());
    }

    private void observeViewModel() {
        homeViewModel.categoryData.observe(getActivity(), categoryModel -> {
            HashMap<CategoryDataItem, List<SubCategoryModel>> expandableListDetail = new HashMap<CategoryDataItem, List<SubCategoryModel>>();
            List<CategoryDataItem> title = new ArrayList<>();
            if (binding.refresh.isRefreshing()) {
                binding.refresh.setRefreshing(false);
            }
            if (categoryModel != null) {
                int count = categoryModel.getResponseData().size();
                for (int i = 0; i < count; i++) {
                    title.add(categoryModel.getResponseData().get(i));
                    expandableListDetail.put(categoryModel.getResponseData().get(i), categoryModel.getResponseData().get(i).getSubCategoryList());
                }
                ExpandableListAdapter expandableListAdapter = new ExpandableListAdapter(title, expandableListDetail);
                binding.expandableListView.setAdapter(expandableListAdapter);
               /* allCategoryAdapter = new AllCategoryAdapter(categoryModel.getResponseData(), this);
                binding.recycler.setAdapter(allCategoryAdapter);*/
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
}