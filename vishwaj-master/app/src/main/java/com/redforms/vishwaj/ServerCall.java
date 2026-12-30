package com.redforms.vishwaj;


import com.redforms.vishwaj.activity.checkout.model.coupon_code_model.CouponCodeModel;
import com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model.DeliveryTimeModel;
import com.redforms.vishwaj.activity.checkout.model.payment.PaymentInitModel;
import com.redforms.vishwaj.activity.checkout.model.pincode.PincodeModel;
import com.redforms.vishwaj.activity.checkout.model.place_order.PlaceOrderModel;
import com.redforms.vishwaj.activity.checkout.model.quote.QuoteModel;
import com.redforms.vishwaj.activity.checkout.model.quote.RazorpayOrderModel;
import com.redforms.vishwaj.activity.my_orders.model.MyOrdersModel;
import com.redforms.vishwaj.activity.product_detail.model.ProductDetailModel;
import com.redforms.vishwaj.activity.search.model.SearchModel;
import com.redforms.vishwaj.fragment.cart.model.CartModel;
import com.redforms.vishwaj.fragment.cart.model.add_to_cart.AddToCartModel;
import com.redforms.vishwaj.fragment.cart.model.remove_from_cart.RemoveFromCartModel;
import com.redforms.vishwaj.fragment.home.model.CategoryModel;
import com.redforms.vishwaj.fragment.home.model.offer_model.OfferModel;
import com.redforms.vishwaj.fragment.login.model.LoginModel;
import com.redforms.vishwaj.activity.all_product.model.ProductModel;
import com.redforms.vishwaj.activity.product_detail.model.review_model.ReviewModel;
import com.redforms.vishwaj.fragment.profile.model.my_profile.ProfileModel;
import com.redforms.vishwaj.fragment.profile.model.update_password.UpdatePasswordModel;
import com.redforms.vishwaj.fragment.profile.model.update_profile.UpdateProfileModel;
import com.redforms.vishwaj.fragment.signup.model.SignupModel;
import com.redforms.vishwaj.activity.wishList.model.add_to_wishlist_model.AddToWishlistModel;
import com.redforms.vishwaj.activity.wishList.model.my_wishlist_model.WishListModel;
import com.redforms.vishwaj.activity.wishList.model.remove_model.RemoveWishlistModel;
import com.redforms.vishwaj.server_url.ServerConstant;

import java.util.HashMap;

import io.reactivex.Single;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

public class ServerCall {
    private Api api;

    public ServerCall() {
        api = new Retrofit.Builder()
                .baseUrl(ServerConstant.serverUrl.BASEURL)
                .addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build()
                .create(Api.class);
    }


    public Single<SignupModel> signup(HashMap<String, String> hashMap) {
        return api.signup(hashMap);
    }

    public Single<SearchModel> search(HashMap<String, String> hashMap) {
        return api.search(hashMap);
    }

    public Single<PaymentInitModel> paymentInit(HashMap<String, String> hashMap) {
        return api.paymentInit(hashMap);
    }

    public Single<CategoryModel> category() {
        return api.categoryList(new HashMap<>());
    }

    public Single<ProductModel> productList(HashMap<String, String> hashMap) {
        return api.productList(hashMap);
    }

    public Single<LoginModel> login(HashMap<String, String> hashMap) {
        return api.login(hashMap);
    }

    public Single<ProfileModel> profile(HashMap<String, String> hashMap) {
        return api.profile(hashMap);
    }

    public Single<UpdateProfileModel> updateProfile(HashMap<String, String> hashMap) {
        return api.updateProfile(hashMap);
    }

    public Single<RemoveFromCartModel> removeFromCart(HashMap<String, String> hashMap) {
        return api.removeFromCart(hashMap);
    }

    public Single<ProductModel> specialProduct(HashMap<String, String> hashMap) {
        return api.specialProduct(hashMap);
    }

    public Single<CartModel> myCart(HashMap<String, String> hashMap) {
        return api.myCart(hashMap);
    }

    public Single<UpdatePasswordModel> updatePassword(HashMap<String, String> hashMap) {
        return api.updatePassword(hashMap);
    }

    public Single<AddToCartModel> addToCart(HashMap<String, String> hashMap) {
        return api.addToCart(hashMap);
    }

    public Single<ProductDetailModel> productDetail(HashMap<String, String> hashMap) {
        return api.productDetail(hashMap);
    }

    public Single<WishListModel> myWishlist(HashMap<String, String> hashMap) {
        return api.myWishlist(hashMap);
    }

    public Single<RemoveWishlistModel> removeWishlist(HashMap<String, String> hashMap) {
        return api.removeWishlist(hashMap);
    }

    public Single<ReviewModel> productReview(HashMap<String, String> hashMap) {
        return api.productReview(hashMap);
    }

    public Single<ProductModel> similarProduct(HashMap<String, String> hashMap) {
        return api.similarProduct(hashMap);
    }

    public Single<AddToWishlistModel> addToWishlist(HashMap<String, String> hashMap) {
        return api.addToWishlist(hashMap);
    }

    public Single<CouponCodeModel> couponCode(HashMap<String, String> hashMap) {
        return api.couponCode(hashMap);
    }

    public Single<DeliveryTimeModel> deliverySchedule() {
        return api.deliverySchedule(new HashMap<String, String>());
    }

    public Single<PincodeModel> pincode(HashMap<String, String> hashMap) {
        return api.pincode(hashMap);
    }

    public Single<QuoteModel> quote(HashMap<String, String> hashMap) {
        return api.quote(hashMap);
    }

    public Single<RazorpayOrderModel> razorpayOrder(HashMap<String, String> hashMap) {
        return api.razorpayOrder(hashMap);
    }

    public Single<PlaceOrderModel> placeOrder(HashMap<String, String> hashMap) {
        return api.placeOrder(hashMap);
    }

    public Single<MyOrdersModel> myOrders(HashMap<String, String> hashMap) {
        return api.myOrders(hashMap);
    }

    public Single<OfferModel> offer() {
        return api.offer(new HashMap<>());
    }


}
