package com.redforms.vishwaj;


import com.redforms.vishwaj.activity.checkout.model.coupon_code_model.CouponCodeModel;
import com.redforms.vishwaj.activity.checkout.model.delvery_schedule_model.DeliveryTimeModel;
import com.redforms.vishwaj.activity.checkout.model.payment.PaymentInitModel;
import com.redforms.vishwaj.activity.checkout.model.pincode.PincodeModel;
import com.redforms.vishwaj.activity.checkout.model.place_order.PlaceOrderModel;
import com.redforms.vishwaj.activity.checkout.model.quote.QuoteModel;
import com.redforms.vishwaj.activity.checkout.model.quote.RazorpayOrderModel;
import com.redforms.vishwaj.activity.my_orders.model.MyOrdersModel;
import com.redforms.vishwaj.activity.my_orders.model.OrderActionModel;
import com.redforms.vishwaj.activity.support.TicketModel;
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
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;


public interface Api {
    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.REGISTRATION)
    Single<SignupModel> signup(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.CATEGORY_LIST)
    Single<CategoryModel> categoryList(@FieldMap HashMap<String, String> hashMap);


    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.PRODUCT)
    Single<ProductModel> productList(@FieldMap HashMap<String, String> hashMap);


    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.LOGIN)
    Single<LoginModel> login(@FieldMap HashMap<String, String> hashMap);


    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.PROFILE)
    Single<ProfileModel> profile(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.UPDATE_PROFILE)
    Single<UpdateProfileModel> updateProfile(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.REMOVE_FROM_CART)
    Single<RemoveFromCartModel> removeFromCart(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.SPECIAL_PRODUCT)
    Single<ProductModel> specialProduct(@FieldMap HashMap<String, String> hashMap);


    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.UPDATE_PASSWORD)
    Single<UpdatePasswordModel> updatePassword(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.PRODUCT_DETAIL)
    Single<ProductDetailModel> productDetail(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.MY_CART_LIST)
    Single<CartModel> myCart(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.ADD_TO_CART)
    Single<AddToCartModel> addToCart(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.MY_WISHLIST)
    Single<WishListModel> myWishlist(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.REMOVE_WISHLIST)
    Single<RemoveWishlistModel> removeWishlist(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.PRODUCT_RVIEW)
    Single<ReviewModel> productReview(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.SIMILAR_PRODUCT)
    Single<ProductModel> similarProduct(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.OFFER)
    Single<OfferModel> offer(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.ADD_TO_WISHLIST)
    Single<AddToWishlistModel> addToWishlist(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.COUPON_CODE)
    Single<CouponCodeModel> couponCode(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.DELIVERY_SCHEDULE)
    Single<DeliveryTimeModel> deliverySchedule(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.CHECKOUT)
    Single<PlaceOrderModel> placeOrder(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.QUOTE)
    Single<QuoteModel> quote(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.RAZORPAY_ORDER)
    Single<RazorpayOrderModel> razorpayOrder(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.MY_ORDERS)
    Single<MyOrdersModel> myOrders(@FieldMap HashMap<String, String> hashMap);


    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.ORDER_CANCEL)
    Single<OrderActionModel> cancelOrder(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.ORDER_RETURN)
    Single<OrderActionModel> returnOrder(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.LOGOUT)
    Single<OrderActionModel> logout(@FieldMap HashMap<String, String> hashMap, @Header("Authorization") String authorization);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.TICKET_LIST)
    Single<TicketModel> ticketList(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.TICKET_DETAIL)
    Single<TicketModel> ticketDetail(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.TICKET_CREATE)
    Single<OrderActionModel> ticketCreate(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.TICKET_REPLY)
    Single<OrderActionModel> ticketReply(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.PINCODE)
    Single<PincodeModel> pincode(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.SEARCH)
    Single<SearchModel> search(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST(ServerConstant.serverUrl.INIT_PAYMENT)
    Single<PaymentInitModel> paymentInit(@FieldMap HashMap<String, String> hashMap);


}
