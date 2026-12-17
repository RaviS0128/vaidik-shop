package com.redforms.vishwaj.fragment.home.adpater;


import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.databinding.ItemSpecialProductBinding;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;

import java.util.List;

public class SpecialProductAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<ProductDataItem> list;
    private SpecialSelectedProductInterface specialSelectedProductInterface;

    public SpecialProductAdapter(List<ProductDataItem> list, SpecialSelectedProductInterface specialSelectedProductInterface) {
        this.list = list;
        this.specialSelectedProductInterface = specialSelectedProductInterface;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemSpecialProductBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_special_product, parent, false);
        return new SpecialProduct(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        SpecialProduct hold = (SpecialProduct) holder;
        hold.binding.setProduct(list.get(position));

        hold.binding.getRoot().setOnClickListener(v -> specialSelectedProductInterface.selectedSpecialProduct(String.valueOf(list.get(position).getProductId()), String.valueOf(list.get(position).getCategoryId())));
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


    class SpecialProduct extends RecyclerView.ViewHolder {
        private ItemSpecialProductBinding binding;

        public SpecialProduct(@NonNull ItemSpecialProductBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }

    public interface SpecialSelectedProductInterface {
        public void selectedSpecialProduct(String mProductId, String mCatId);
    }
}
