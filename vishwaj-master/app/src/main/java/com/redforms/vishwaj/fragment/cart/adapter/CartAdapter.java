package com.redforms.vishwaj.fragment.cart.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;
import com.redforms.vishwaj.databinding.ItemMyCartBinding;
import com.redforms.vishwaj.fragment.cart.model.CartDataItem;
import com.redforms.vishwaj.utility.SetRupeesSymbole;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<CartDataItem> list;
    private SelectedCartItemInterface selectedCartItemInterface;

    public CartAdapter(List<CartDataItem> list, SelectedCartItemInterface selectedCartItemInterface) {
        this.list = list;
        this.selectedCartItemInterface = selectedCartItemInterface;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        ItemMyCartBinding binding = DataBindingUtil.inflate(layoutInflater, R.layout.item_my_cart, parent, false);
        return new CartView(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        CartDataItem cartDataItem = list.get(position);
        CartView hold = (CartView) holder;
        hold.binding.setCart(cartDataItem);

        hold.binding.imageAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int count = cartDataItem.getProductPriceS().size();
                int foundPosition = 0;
                for (int i = 0; i < count; i++) {
                    if (cartDataItem.getSelectSpecificationId() == cartDataItem.getProductPriceS().get(i).getProductSpecificationId()) {
                        foundPosition = i;
                        break;
                    }
                }
                ProductDataItem productDataItem = new ProductDataItem();
                productDataItem.setProductId(String.valueOf(cartDataItem.getProductId()));
                productDataItem.setProductPriceS(cartDataItem.getProductPriceS());
                productDataItem.setQuantity(cartDataItem.getQty());

                selectedCartItemInterface.addToCart(productDataItem, foundPosition, position);
            }
        });
        hold.binding.imageRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int count = cartDataItem.getProductPriceS().size();
                int foundPosition = 0;
                for (int i = 0; i < count; i++) {
                    if (cartDataItem.getSelectSpecificationId() == cartDataItem.getProductPriceS().get(i).getProductSpecificationId()) {
                        foundPosition = i;
                        break;
                    }
                }
                ProductDataItem productDataItem = new ProductDataItem();
                productDataItem.setProductId(String.valueOf(cartDataItem.getProductId()));
                productDataItem.setProductPriceS(cartDataItem.getProductPriceS());
                productDataItem.setQuantity(cartDataItem.getQty());
                selectedCartItemInterface.removeFromCart(productDataItem, foundPosition, position);
            }
        });
        hold.binding.textQuantity.setText(String.valueOf(cartDataItem.getQty()));
        hold.binding.btnRemove.setOnClickListener(view -> selectedCartItemInterface.selectedCartItem(list.get(position), position));
        if (cartDataItem.getProductPriceS().size() > 0) {
            SetRupeesSymbole.setRupees(hold.binding.textSelectedQuantityAmount, String.valueOf(cartDataItem.getProductPriceS().get(0).getPrice()));
            hold.binding.textSelectedQuantityAmount.setText(hold.binding.textSelectedQuantityAmount.getText().toString().concat("~").concat(cartDataItem.getProductPriceS().get(0).getSpecification()));

            int count = cartDataItem.getProductPriceS().size();
            for (int i = 0; i < count; i++) {
                if (cartDataItem.getSelectSpecificationId() == cartDataItem.getProductPriceS().get(i).getProductSpecificationId()) {
                    SetRupeesSymbole.setRupees(hold.binding.textSelectedQuantityAmount, String.valueOf(cartDataItem.getProductPriceS().get(i).getPrice()));
                    hold.binding.textSelectedQuantityAmount.setText(hold.binding.textSelectedQuantityAmount.getText().toString().concat("~").concat(cartDataItem.getProductPriceS().get(i).getSpecification()));
                    break;
                }
            }
        }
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

    public class CartView extends RecyclerView.ViewHolder {
        private ItemMyCartBinding binding;

        public CartView(@NonNull ItemMyCartBinding itemView) {
            super(itemView.getRoot());
            binding = itemView;
        }
    }

    public interface SelectedCartItemInterface {
        void selectedCartItem(CartDataItem cartDataItem, int mPosition);

        void addToCart(ProductDataItem productDataItem, int productPriceSItem, int productPosition);

        void removeFromCart(ProductDataItem productDataItem, int productPriceSItem, int productPosition);
    }
}
