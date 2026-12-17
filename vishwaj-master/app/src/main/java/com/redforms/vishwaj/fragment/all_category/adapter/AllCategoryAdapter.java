package com.redforms.vishwaj.fragment.all_category.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.databinding.ItemAllCatrgoryBinding;
import com.redforms.vishwaj.fragment.home.model.CategoryDataItem;
import com.redforms.vishwaj.fragment.home.adpater.AllCategoryAdapter.SelectedCategoryInterface;

import java.util.List;

public class AllCategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<CategoryDataItem> list;
    private SelectedCategoryInterface selectedCategoryInterface;

    public AllCategoryAdapter(List<CategoryDataItem> list, SelectedCategoryInterface selectedCategoryInterface) {
        this.list = list;
        this.selectedCategoryInterface = selectedCategoryInterface;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemAllCatrgoryBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_all_catrgory, parent, false);
        return new AllCategory(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        AllCategory hold = (AllCategory) holder;
        CategoryDataItem categoryDataItem = list.get(position);
        hold.binding.setCategory(categoryDataItem);
        hold.binding.getRoot().setOnClickListener(view -> selectedCategoryInterface.selectedCategory(categoryDataItem));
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

    class AllCategory extends RecyclerView.ViewHolder {
        private ItemAllCatrgoryBinding binding;

        public AllCategory(@NonNull ItemAllCatrgoryBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }


}
