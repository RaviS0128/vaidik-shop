package com.redforms.vishwaj.fragment.cart.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.redforms.vishwaj.ServerCall;
import com.redforms.vishwaj.activity.product_detail.model.ProductDetailDataItem;
import com.redforms.vishwaj.fragment.cart.model.CartDataItem;
import com.redforms.vishwaj.fragment.cart.model.CartModel;
import com.redforms.vishwaj.fragment.cart.model.add_to_cart.AddToCartModel;
import com.redforms.vishwaj.fragment.cart.model.remove_from_cart.RemoveFromCartModel;
import com.redforms.vishwaj.activity.all_product.model.ProductDataItem;
import com.redforms.vishwaj.utility.AppController;
import com.redforms.vishwaj.utility.StaticContent;

import java.util.HashMap;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observers.DisposableSingleObserver;
import io.reactivex.schedulers.Schedulers;

public class CartViewModel extends AndroidViewModel {
    public MutableLiveData<CartModel> cartListData = new MutableLiveData<>();
    public MutableLiveData<AddToCartModel> addToCartData = new MutableLiveData<>();
    public MutableLiveData<RemoveFromCartModel> removeFromCartData = new MutableLiveData<>();
    private ServerCall serverCall = new ServerCall();
    private CompositeDisposable compositeDisposable = new CompositeDisposable();

    public void addRemoveFromCartProductDetail(ProductDetailDataItem productDataItem, int pricePosition, int quantity, int mProductPosition, boolean toAdd) {
        String mOrderId = AppController.sharedStogae().getStringData(StaticContent.IntentKey.ORDER_ID);
        int price = productDataItem.getProductPriceS().get(pricePosition).getPrice();
        int priceAns = 0;
        priceAns = quantity * price;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("productid", String.valueOf(productDataItem.getProductId()));
        if (!mOrderId.isEmpty()) {
            hashMap.put("orderGUID", mOrderId);
        }
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("price", String.valueOf(priceAns));
        hashMap.put("qty", String.valueOf(quantity));
        if (quantity == 0) {
            removeProductCart(mOrderId, String.valueOf(productDataItem.getProductId()));
        }
        if (quantity == 1) {
            hashMap.put("type", "Add");
        } else {
            hashMap.put("type", "Update");
        }
        if (!toAdd) {
            hashMap.put("type", "Update");

        }
        hashMap.put("ProductSpecificationId", String.valueOf(productDataItem.getProductPriceS().get(pricePosition).getProductSpecificationId()));
        compositeDisposable.add(serverCall.addToCart(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<AddToCartModel>() {
                    @Override
                    public void onSuccess(@NonNull AddToCartModel addToCartModel) {
                        AddToCartModel model = addToCartModel;
                        model.setmQuantity(quantity);
                        model.setmProductPosition(mProductPosition);
                        model.setPriceSelectedPosition(pricePosition);
                        model.setmPriceOptionId(productDataItem.getProductPriceS().get(pricePosition).getProductSpecificationId());
                        model.setmPriceOptionPrice(productDataItem.getProductPriceS().get(pricePosition).getPrice());
                        addToCartData.postValue(addToCartModel);
                        myCart();
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        addToCartData.postValue(null);

                    }
                }));
    }

    public void addRemoveFromCart(ProductDataItem productDataItem, int pricePosition, int quantity, int mProductPosition, boolean toAdd) {
        String mOrderId = AppController.sharedStogae().getStringData(StaticContent.IntentKey.ORDER_ID);
        int price = productDataItem.getProductPriceS().get(pricePosition).getPrice();
        int priceAns = 0;
        priceAns = quantity * price;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("productid", productDataItem.getProductId());
        if (!mOrderId.isEmpty()) {
            hashMap.put("orderGUID", mOrderId);
        }
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        hashMap.put("price", String.valueOf(priceAns));
        hashMap.put("qty", String.valueOf(quantity));
        if (quantity == 0) {
            removeProductCart(mOrderId, productDataItem.getProductId());
        }
        if (quantity == 1) {
            hashMap.put("type", "Add");
        } else {
            hashMap.put("type", "Update");
        }
        if (!toAdd) {
            hashMap.put("type", "Update");

        }
        hashMap.put("ProductSpecificationId", String.valueOf(productDataItem.getProductPriceS().get(pricePosition).getProductSpecificationId()));
        compositeDisposable.add(serverCall.addToCart(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<AddToCartModel>() {
                    @Override
                    public void onSuccess(@NonNull AddToCartModel addToCartModel) {
                        AddToCartModel model = addToCartModel;
                        model.setmQuantity(quantity);
                        model.setmProductPosition(mProductPosition);
                        model.setPriceSelectedPosition(pricePosition);
                        model.setmPriceOptionId(productDataItem.getProductPriceS().get(pricePosition).getProductSpecificationId());
                        model.setmPriceOptionPrice(productDataItem.getProductPriceS().get(pricePosition).getPrice());
                        addToCartData.postValue(addToCartModel);
                        myCart();
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        addToCartData.postValue(null);

                    }
                }));
    }

    public void removeFromCart(CartDataItem cartDataItem, int mCartItemPosition) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("orderGUID", cartDataItem.getOrderGUID());
        hashMap.put("productid", String.valueOf(cartDataItem.getProductId()));
        compositeDisposable.add(serverCall.removeFromCart(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<RemoveFromCartModel>() {
                    @Override
                    public void onSuccess(@NonNull RemoveFromCartModel removeFromCartModel) {
                        removeFromCartModel.setmCartItemPosition(mCartItemPosition);
                        removeFromCartData.postValue(removeFromCartModel);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        removeFromCartData.postValue(null);

                    }
                }));
    }

    public void removeProductCart(String morderGUID, String mProductId) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("orderGUID", morderGUID);
        hashMap.put("productid", mProductId);
        compositeDisposable.add(serverCall.removeFromCart(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<RemoveFromCartModel>() {
                    @Override
                    public void onSuccess(@NonNull RemoveFromCartModel removeFromCartModel) {
                        removeFromCartData.postValue(removeFromCartModel);
                        myCart();
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        removeFromCartData.postValue(null);

                    }
                }));
    }

    public void myCart() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
        compositeDisposable.add(serverCall.myCart(hashMap)
                .subscribeOn(Schedulers.newThread())
                .subscribeWith(new DisposableSingleObserver<CartModel>() {
                    @Override
                    public void onSuccess(@NonNull CartModel cartModel) {
                        cartListData.postValue(cartModel);
                        if (cartListData == null) {
                            AppController.sharedStogae().setStringData(StaticContent.IntentKey.ORDER_ID, "");

                        }
                        if (cartModel.getResponseData().size() > 0) {
                            AppController.sharedStogae().setStringData(StaticContent.IntentKey.ORDER_ID, cartModel.getResponseData().get(0).getOrderGUID());
                        }
                        if (cartModel.getResponseData().size() == 0) {
                            AppController.sharedStogae().setStringData(StaticContent.IntentKey.ORDER_ID, "");
                        }
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        cartListData.postValue(null);
                        AppController.sharedStogae().setStringData(StaticContent.IntentKey.ORDER_ID, "");

                    }
                }));
    }

    public CartViewModel(@NonNull Application application) {
        super(application);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.clear();

    }
}
