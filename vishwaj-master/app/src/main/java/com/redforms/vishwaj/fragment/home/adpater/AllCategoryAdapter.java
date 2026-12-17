package com.redforms.vishwaj.fragment.home.adpater;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.databinding.ItemCategoryBinding;
import com.redforms.vishwaj.fragment.home.model.CategoryDataItem;
import com.redforms.vishwaj.utility.Utility;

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
        ItemCategoryBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_category, parent, false);
        return new Category(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Category hold = (Category) holder;
        hold.binding.setCategory(list.get(position));
        hold.binding.textCategory.setText(list.get(position).getCategoryName());
            SubCategoryAdapter categoryProductAdapter = new SubCategoryAdapter(list.get(position).getSubCategoryList(), null);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(hold.binding.getRoot().getContext(), 4);
            hold.binding.carProductRecycler.addItemDecoration(new Utility.GridSpacingItemDecoration(4, 0, true));
            hold.binding.carProductRecycler.setLayoutManager(gridLayoutManager);
            hold.binding.carProductRecycler.setAdapter(categoryProductAdapter);
            hold.binding.carProductRecycler.setNestedScrollingEnabled(false);


       // hold.binding.getRoot().setOnClickListener(v -> selectedCategoryInterface.selectedCategory(list.get(position)));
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

    class Category extends RecyclerView.ViewHolder {
        private ItemCategoryBinding binding;

        public Category(@NonNull ItemCategoryBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }

    public interface SelectedCategoryInterface {
        void selectedCategory(CategoryDataItem mCategory);
    }
}
