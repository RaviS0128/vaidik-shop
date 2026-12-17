package com.redforms.vishwaj.fragment.home.adpater;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.all_product.AllProductActivity;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;
import com.redforms.vishwaj.activity.product_detail.ProductDetailActivity;
import com.redforms.vishwaj.databinding.ItemSubCategoryBinding;
import com.redforms.vishwaj.fragment.home.model.SubCategoryModel;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.List;

public class SubCategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<SubCategoryModel> list;
    private SpecialSelectedProductInterface specialSelectedProductInterface;

    public SubCategoryAdapter(List<SubCategoryModel> list, SpecialSelectedProductInterface specialSelectedProductInterface) {
        this.list = list;
        this.specialSelectedProductInterface = specialSelectedProductInterface;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemSubCategoryBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_sub_category, parent, false);
        return new SubCategory(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        SubCategory hold = (SubCategory) holder;
        hold.binding.setProduct(list.get(position));

        hold.binding.getRoot().setOnClickListener(v -> {
            Intent intent = new Intent(hold.binding.getRoot().getContext(), AllProductActivity.class);

            intent.putExtra(StaticContent.IntentKey.CATEGORY_NAME, list.get(position).getCategory_name());
            intent.putExtra(StaticContent.IntentKey.CATEGORY_ID, list.get(position).getCategory_id());
            hold.binding.getRoot().getContext().startActivity(intent);
        });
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


    class SubCategory extends RecyclerView.ViewHolder {
        private ItemSubCategoryBinding binding;

        public SubCategory(@NonNull ItemSubCategoryBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }

    public interface SpecialSelectedProductInterface {
        public void selectedSpecialProduct(String mProductId, String mCatId);
    }
}
