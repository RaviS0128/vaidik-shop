package com.redforms.vishwaj.activity.wishList.adpater;


import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.wishList.model.my_wishlist_model.WishListDataItem;
import com.redforms.vishwaj.databinding.ItemWishlistProductBinding;

import java.util.List;

public class WishlistProductAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<WishListDataItem> list;
    private SelectedWishlistProductInterface selectedProductInterface;

    public WishlistProductAdapter(List<WishListDataItem> list, SelectedWishlistProductInterface selectedProductInterface) {
        this.list = list;
        this.selectedProductInterface = selectedProductInterface;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemWishlistProductBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_wishlist_product, parent, false);
        return new WishlistProduct(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        WishlistProduct hold = (WishlistProduct) holder;
        WishListDataItem model = list.get(position);
        hold.binding.setProduct(model);
        hold.binding.btnRemoveFromWishlist.setOnClickListener(v -> selectedProductInterface.removeProductFromWishlist(position, model));
        hold.binding.getRoot().setOnClickListener(v -> selectedProductInterface.selectedWishlistProductId(String.valueOf(list.get(position).getProductId()), String.valueOf(list.get(position).getCategoryId())));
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


    class WishlistProduct extends RecyclerView.ViewHolder {
        private ItemWishlistProductBinding binding;

        public WishlistProduct(@NonNull ItemWishlistProductBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }

    public interface SelectedWishlistProductInterface {
        public void selectedWishlistProductId(String mProductId, String mCatId);

        public void removeProductFromWishlist(int position, WishListDataItem wishListDataIte);
    }
}
