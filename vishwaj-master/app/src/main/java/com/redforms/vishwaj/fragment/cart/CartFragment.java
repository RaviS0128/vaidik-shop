package com.redforms.vishwaj.fragment.cart;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;
import com.redforms.vishwaj.activity.all_product.model.SelectedPrice;
import com.redforms.vishwaj.activity.checkout.CheckoutActivity;
import com.redforms.vishwaj.databinding.FragmentCartBinding;
import com.redforms.vishwaj.fragment.cart.adapter.CartAdapter;
import com.redforms.vishwaj.fragment.cart.model.CartDataItem;
import com.redforms.vishwaj.fragment.cart.viewmodel.CartViewModel;
import com.redforms.vishwaj.utility.BaseFragment;
import com.redforms.vishwaj.utility.SetRupeesSymbole;
import com.redforms.vishwaj.utility.StaticContent;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;


public class CartFragment extends BaseFragment implements CartAdapter.SelectedCartItemInterface {
    private FragmentCartBinding binding;
    private CartViewModel cartViewModel;
    private CartAdapter cartAdapter;
    private List<CartDataItem> cartList = new ArrayList<>();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (binding == null) {
            binding = FragmentCartBinding.inflate(inflater, container, false);
            events();
        }
        return binding.getRoot();
    }

    private void events() {
        cartViewModel = new ViewModelProvider(getActivity()).get(CartViewModel.class);
        cartViewModel.myCart();
        observeViewModel();
        binding.refrsh.setOnRefreshListener(() -> cartViewModel.myCart());
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(broadcastReceiver, new IntentFilter(StaticContent.IntentFilter.MY_CART));

    }

    BroadcastReceiver broadcastReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            boolean toRefresh = intent.getBooleanExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
            if (toRefresh) {
                cartViewModel.myCart();
            }
        }
    };

    private void observeViewModel() {
        cartViewModel.cartListData.observe(getActivity(), cartModel -> {

            if (binding.refrsh.isRefreshing()) {
                binding.refrsh.setRefreshing(false);
            }
            if (cartModel != null) {
                cartCalculation(cartModel.getResponseData());
                cartList.clear();
                cartList = cartModel.getResponseData();
                if (cartList.size() > 0) {
                    binding.cardCheckout.setVisibility(View.VISIBLE);

                    binding.textEmptyCart.setVisibility(View.GONE);
                    binding.recycler.setVisibility(View.VISIBLE);
                    cartAdapter = new CartAdapter(cartList, this);
                    binding.recycler.setAdapter(cartAdapter);
                } else {
                    binding.textEmptyCart.setVisibility(View.VISIBLE);
                    binding.recycler.setVisibility(View.GONE);
                    binding.cardCheckout.setVisibility(View.GONE);

                }
            } else {
                binding.textEmptyCart.setVisibility(View.VISIBLE);
                binding.cardCheckout.setVisibility(View.GONE);
                binding.recycler.setVisibility(View.GONE);
            }
        });

        cartViewModel.removeFromCartData.observe(getActivity(), removeFromCartModel -> {
            if (removeFromCartModel != null) {
                //   cartList.remove(removeFromCartModel.getmCartItemPosition());
                //  cartAdapter.notifyDataSetChanged();
                cartViewModel.myCart();
            }
        });

        cartViewModel.addToCartData.observe(getViewLifecycleOwner()
                , addToCartModel -> {
                    if (addToCartModel != null) {
                       if ("100".equals(addToCartModel.getResponseCode()) && addToCartModel.getMessage() != null) {
                           Toast.makeText(getContext(), addToCartModel.getMessage(), Toast.LENGTH_SHORT).show();
                       }
                       cartViewModel.myCart();
                    }
                });
    }

    private void cartCalculation(List<CartDataItem> cartList) {
        int count = cartList.size();
        double amount = 0;
        for (int i = 0; i < count; i++) {
            amount = amount + Double.parseDouble(cartList.get(i).getPrice());
            /*int priceCount = cartList.get(i).getProductPriceS().size();
            for (int j = 0; j < priceCount; j++) {
                if (cartList.get(i).getSelectSpecificationId() == cartList.get(i).getProductPriceS().get(j).getProductSpecificationId()) {
                    {
                        amount = amount + cartList.get(i).getProductPriceS().get(i).getPrice();
                    }
                }
            }*/
        }
        String totalAmount = String.valueOf(amount);
        SetRupeesSymbole.setRupees(binding.textTotal, totalAmount);
        double finalAmount = amount;
        binding.cardCheckout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (finalAmount > 0) {
                    Intent intent = new Intent(getContext(), CheckoutActivity.class);
                    intent.putExtra(StaticContent.IntentKey.TOTAL_AMOUNT, totalAmount);
                    intent.putExtra(StaticContent.IntentKey.ORDER_GUID, cartList.get(0).getOrderGUID());
                    intent.putExtra(StaticContent.IntentKey.TOTAL_ITEM, String.valueOf(count));
                    getContext().startActivity(intent);
                } else {
                    Toast.makeText(getContext(), "cart is empty", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public void selectedCartItem(CartDataItem cartDataItem, int mPosition) {
        cartList.get(mPosition).setRemoveFromCart(true);
        new MaterialAlertDialogBuilder(requireActivity())
                .setTitle("Remove from cart?")
                .setMessage("Are you sure you want to remove\n\n".concat(cartDataItem.getProductName() == null ? "" : cartDataItem.getProductName()).concat(" from cart?"))
                .setPositiveButton("Yes", /* listener = */ (dialogInterface, i) ->

                {
                    cartViewModel.removeFromCart(cartDataItem, mPosition);

                })
                .setNegativeButton("No", /* listener = */ null)
                .show();
    }

    @Override
    public void addToCart(ProductDataItem productDataItem, int productPriceSItem, int productPosition) {
        if (productDataItem.getProductPriceS().size() == 0) {
            alert("No data found", "Price and quantity not found");
            return;
        }
        int quantity = 0;
        if (productDataItem.getQuantity() > 0) {
            quantity = productDataItem.getQuantity();
        }
        quantity = quantity + 1;
        cartViewModel.addRemoveFromCart(productDataItem, productPriceSItem, quantity, productPosition, true);
    }

    @Override
    public void removeFromCart(ProductDataItem productDataItem, int productPriceSItem, int productPosition) {
        if (productDataItem.getProductPriceS().size() == 0) {
            alert("No data found", "Price and quantity not found");
            return;
        }
        int quantity = 0;
        if (productDataItem.getQuantity() > 0) {
            quantity = productDataItem.getQuantity();
        }
        quantity = quantity - 1;
        if (quantity < 0) {
            quantity = 0;
        }
        cartViewModel.addRemoveFromCart(productDataItem, productPriceSItem, quantity, productPosition, false);
    }
}