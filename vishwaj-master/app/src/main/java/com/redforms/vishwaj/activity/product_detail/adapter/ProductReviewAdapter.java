package com.redforms.vishwaj.activity.product_detail.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.product_detail.model.review_model.ReviewDataItem;
import com.redforms.vishwaj.databinding.ItemReviewBinding;

import java.util.List;

public class ProductReviewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<ReviewDataItem> list;

    public ProductReviewAdapter(List<ReviewDataItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemReviewBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_review, parent, false);
        return new ReviewItem(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ReviewItem hold = (ReviewItem) holder;
        ReviewDataItem model = list.get(position);
        hold.binding.setReview(model);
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


    public class ReviewItem extends RecyclerView.ViewHolder {
        private ItemReviewBinding binding;

        public ReviewItem(@NonNull ItemReviewBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }
}
