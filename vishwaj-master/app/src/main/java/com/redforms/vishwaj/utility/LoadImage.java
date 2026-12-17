package com.redforms.vishwaj.utility;

import static com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.BindingAdapter;
import androidx.palette.graphics.Palette;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.DrawableCrossFadeFactory;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.material.card.MaterialCardView;
import com.redforms.vishwaj.server_url.ServerConstant;

import java.io.ByteArrayOutputStream;

public class LoadImage {

    public static void loadImage(ImageView imageView, String url, CircularProgressDrawable progressDrawable) {
        String irl = ServerConstant.serverUrl.IMAGE_BASEURL.concat(url.replace("~/", ""));
        DrawableCrossFadeFactory factory =
                new DrawableCrossFadeFactory.Builder().setCrossFadeEnabled(true).build();
        RequestOptions options = new RequestOptions()
                .placeholder(progressDrawable);
        //  .error(R.mipmap.ic_launcher);
        Glide.with(imageView.getContext())
                .setDefaultRequestOptions(options.circleCrop())
                .load(irl)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .transition(withCrossFade(factory))
                .into(imageView);
    }

    public static void loadImageNormal(ImageView imageView, String url, CircularProgressDrawable progressDrawable) {
        String irl = ServerConstant.serverUrl.IMAGE_BASEURL.concat(url);

        DrawableCrossFadeFactory factory =
                new DrawableCrossFadeFactory.Builder().setCrossFadeEnabled(true).build();
        RequestOptions options = new RequestOptions()
                .placeholder(progressDrawable);
        //  .error(R.mipmap.ic_launcher);
        Glide.with(imageView.getContext())
                .setDefaultRequestOptions(options)
                .load(url)
                .apply(new RequestOptions().override(200, 200))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .transition(withCrossFade(factory))
                .into(imageView);
    }

    public static void colorPallet(MaterialCardView cardView, String url, CircularProgressDrawable progressDrawable) {
        DrawableCrossFadeFactory factory =
                new DrawableCrossFadeFactory.Builder().setCrossFadeEnabled(true).build();
        RequestOptions options = new RequestOptions()
                .placeholder(progressDrawable);
        Glide.with(cardView.getContext())
                .setDefaultRequestOptions(options)
                .load(url)
                .apply(new RequestOptions().override(10, 10))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(new CustomTarget() {
                    @Override
                    public void onResourceReady(@NonNull Object resource, @Nullable Transition transition) {
                        Bitmap colorImage = ((BitmapDrawable) resource).getBitmap();
                        Palette.from(colorImage).generate(palette -> {
                            assert palette != null;
                            cardView.setCardBackgroundColor(palette.getLightVibrantColor(cardView.getContext().getResources().getColor(android.R.color.white)));
                        });
                    }

                    @Override
                    public void onLoadCleared(@Nullable Drawable placeholder) {

                    }
                });
    }

    public static CircularProgressDrawable getProgressDrawable(View view, Context context) {
        CircularProgressDrawable cpd = new CircularProgressDrawable(context);
        cpd.setStrokeWidth(5f);
        cpd.setCenterRadius(30f);
        cpd.start();
        return cpd;
    }

    @BindingAdapter("android:imageUrl")
    public static void loadImage(ImageView view, String url) {
        if (url != null) {
            loadImage(view, url, getProgressDrawable(view, view.getContext()));
        }
    }

    @BindingAdapter("android:imageNormal")
    public static void loadImageNormal(ImageView view, String url) {
        if (url != null) {
            loadImageNormal(view, url, getProgressDrawable(view, view.getContext()));
        }
    }

    @BindingAdapter("android:imagePallet")
    public static void colorPallet(MaterialCardView view, String url) {
        if (url != null) {
            colorPallet(view, url, getProgressDrawable(view, view.getContext()));
        }
    }

    public static String convertImageToBase(Bitmap bitmap) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos); // bm is the bitmap object
        byte[] b = baos.toByteArray();
        String encodedImage = Base64.encodeToString(b, Base64.DEFAULT);
        return encodedImage;
    }

}
