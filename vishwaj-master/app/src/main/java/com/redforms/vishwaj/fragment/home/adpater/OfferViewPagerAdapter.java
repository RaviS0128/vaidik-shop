package com.redforms.vishwaj.fragment.home.adpater;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.RequestOptions;
import com.redforms.vishwaj.R;
import com.redforms.vishwaj.fragment.home.model.offer_model.OfferDataItem;

import java.util.List;

public class OfferViewPagerAdapter extends PagerAdapter {
    private Context mContext;
    LayoutInflater mLayoutInflater;
    private List<OfferDataItem> list;

    public OfferViewPagerAdapter(Context mContext, List<OfferDataItem> list) {
        this.mContext = mContext;
        this.list = list;
    }


    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object o) {

        return view == o;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        OfferDataItem model = list.get(position);
        ImageView imageVPI;
        mLayoutInflater = (LayoutInflater) mContext
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View itemView = mLayoutInflater.inflate(R.layout.offer_view_pagger_item, container, false);
        imageVPI = (ImageView) itemView.findViewById(R.id.imageBanner);

        RequestOptions options = new RequestOptions()
                .placeholder(getProgressDrawable(container.getContext()));
        Glide.with(container.getContext())
                .setDefaultRequestOptions(options)
                .load(model.getImage())
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(imageVPI);
        ((ViewPager) container).addView(itemView);
        return itemView;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        ((ViewPager) container).removeView((View) object);
    }

    public static CircularProgressDrawable getProgressDrawable(Context mContext) {
        CircularProgressDrawable cpd = new CircularProgressDrawable(mContext);
        cpd.setStrokeWidth(5f);
        cpd.setCenterRadius(30f);
        cpd.start();
        return cpd;
    }
}
