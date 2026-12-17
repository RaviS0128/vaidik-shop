package com.redforms.vishwaj.activity.all_product.adpater;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.databinding.BindingAdapter;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;
import com.redforms.vishwaj.activity.all_product.model.SelectedPrice;
import com.redforms.vishwaj.databinding.ItemProductBinding;
import com.redforms.vishwaj.activity.all_product.model.ProductPriceSItem;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<ProductDataItem> list;
    private SelectedProductInterface selectedProductInterface;

    public ProductAdapter(List<ProductDataItem> list, SelectedProductInterface selectedProductInterface) {
        this.list = list;
        this.selectedProductInterface = selectedProductInterface;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemProductBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_product, parent, false);
        return new Product(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Product hold = (Product) holder;
        ProductDataItem productModel = list.get(position);

        if (productModel.isAddingToCart()) {
            hold.binding.linearAddToCart.setVisibility(View.GONE);
            hold.binding.textAddToCart.setVisibility(View.GONE);
            hold.binding.progress.setVisibility(View.VISIBLE);
        } else {
            if (productModel.getSelectedItems().size() > 0) {
                hold.binding.linearAddToCart.setVisibility(View.VISIBLE);
                hold.binding.textQuantity.setText(String.valueOf(productModel.getSelectedItems().get(0).getSelectedQty()));
                hold.binding.textAddToCart.setVisibility(View.GONE);
            } else {
                hold.binding.linearAddToCart.setVisibility(View.GONE);
                hold.binding.textQuantity.setText("0");

                hold.binding.textAddToCart.setVisibility(View.VISIBLE);
            }
            hold.binding.progress.setVisibility(View.GONE);
        }
        hold.binding.imageAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectedProductInterface.addToCart(productModel, hold.binding.spinnerPrice.getSelectedItemPosition(), position);
            }
        });
        hold.binding.imageRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectedProductInterface.removeFromCart(productModel, hold.binding.spinnerPrice.getSelectedItemPosition(), position);
            }
        });
        hold.binding.textAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectedProductInterface.addToCart(productModel, hold.binding.spinnerPrice.getSelectedItemPosition(), position);
            }
        });

        hold.binding.setProduct(productModel);
        ProductPriceSpinnerAdapter priceSpinnerAdapter = new ProductPriceSpinnerAdapter(hold.binding.getRoot().getContext(), R.layout.spinner_drop_down, productModel.getProductPriceS());
        hold.binding.spinnerPrice.setAdapter(priceSpinnerAdapter);
        hold.binding.getRoot().setOnClickListener(v -> selectedProductInterface.selectedProductId(String.valueOf(productModel.getProductId()), String.valueOf(list.get(position).getCategoryId())));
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


    class Product extends RecyclerView.ViewHolder {
        private ItemProductBinding binding;

        public Product(@NonNull ItemProductBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }

    public interface SelectedProductInterface {
        void selectedProductId(String mProductId, String mCatId);

        void addToCart(ProductDataItem productDataItem, int productPriceSItem, int productPosition);

        void removeFromCart(ProductDataItem productDataItem, int productPriceSItem, int productPosition);
    }

    @BindingAdapter({"priceList", "selectedPrice"})
    public static void setSelectedPrice(Spinner spinner
            , List<ProductPriceSItem> productPrice, List<SelectedPrice> selectedPrices) {
        int count = productPrice.size();
        if (count > 0) {
            if (selectedPrices.size() > 0) {
                for (int i = 0; i < count; i++) {
                    if (productPrice.get(i).getProductSpecificationId() == selectedPrices.get(0).getSelectedSpecificationId()) {
                        spinner.setSelection(i, true);
                        break;
                    }
                }
            }
        }

    }
}
