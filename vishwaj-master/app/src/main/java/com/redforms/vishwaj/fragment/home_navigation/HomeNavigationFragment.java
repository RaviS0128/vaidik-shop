package com.redforms.vishwaj.fragment.home_navigation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.navigation.NavigationBarView;
import com.redforms.vishwaj.R;
import com.redforms.vishwaj.databinding.FragmentHomeNavigationBinding;
import com.redforms.vishwaj.fragment.all_category.AllCategoryFragment;
import com.redforms.vishwaj.fragment.cart.CartFragment;
import com.redforms.vishwaj.fragment.cart.viewmodel.CartViewModel;
import com.redforms.vishwaj.fragment.home.HomeFragment;
import com.redforms.vishwaj.fragment.home_navigation.adapter.NavigationPaggerAdapter;
import com.redforms.vishwaj.fragment.profile.ProfileFragment;
import com.redforms.vishwaj.utility.StaticContent;


public class HomeNavigationFragment extends Fragment {

    private FragmentHomeNavigationBinding binding;
    private CartViewModel cartViewModel;
    private NavigationPaggerAdapter navigationPaggerAdapter;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (binding == null) {
            binding = FragmentHomeNavigationBinding.inflate(inflater, container, false);
            events();
        }
        return binding.getRoot();
    }

    private void events() {
        setPagger();
        //  NavHostFragment navHostFragment = (NavHostFragment) getChildFragmentManager().findFragmentById(R.id.bottom_nav_host);
        //   NavigationUI.setupWithNavController(binding.bottomNavigation, navHostFragment.getNavController());
        cartViewModel = new ViewModelProvider(getActivity()).get(CartViewModel.class);
        cartViewModel.myCart();
        observeViewModel();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(broadcastReceiver, new IntentFilter(StaticContent.IntentFilter.DASHBOARD));
    }

    public BroadcastReceiver broadcastReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            boolean toRefresh = intent.getBooleanExtra(StaticContent.IntentKey.REFRESH_CART_LIST, true);
            if (toRefresh) {
                cartViewModel.myCart();
            }
            switch (intent.getIntExtra(StaticContent.IntentKey.POSITION,0)) {
                case 0: {
                    binding.bottomNavigation.setSelectedItemId(R.id.bottom_home);
                    break;
                }
                case 1: {
                    binding.bottomNavigation.setSelectedItemId(R.id.bottom_profile);
                    break;
                }
                case 2: {
                    binding.bottomNavigation.setSelectedItemId(R.id.bottom_cart);
                    break;
                }
                case 3: {
                    binding.bottomNavigation.setSelectedItemId(R.id.bottom_all_cat);
                    break;
                }
            }
        }
    };

    private void setPagger() {
        navigationPaggerAdapter = new NavigationPaggerAdapter(getChildFragmentManager(), getLifecycle());
        HomeFragment homeFragment = new HomeFragment();
        ProfileFragment profileFragment = new ProfileFragment();
        CartFragment cartFragment = new CartFragment();
        AllCategoryFragment allCategoryFragment = new AllCategoryFragment();
        navigationPaggerAdapter.addFragment(homeFragment);
        navigationPaggerAdapter.addFragment(profileFragment);
        navigationPaggerAdapter.addFragment(cartFragment);
        navigationPaggerAdapter.addFragment(allCategoryFragment);
        binding.viewPagger.setOffscreenPageLimit(4);
        binding.viewPagger.setAdapter(navigationPaggerAdapter);
        binding.viewPagger.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }

            @Override
            public void onPageSelected(int position) {
                switch (position) {
                    case 0: {
                        binding.bottomNavigation.setSelectedItemId(R.id.bottom_home);
                        break;
                    }
                    case 1: {
                        binding.bottomNavigation.setSelectedItemId(R.id.bottom_profile);
                        break;
                    }
                    case 2: {
                        binding.bottomNavigation.setSelectedItemId(R.id.bottom_cart);
                        break;
                    }
                    case 3: {
                        binding.bottomNavigation.setSelectedItemId(R.id.bottom_all_cat);
                        break;
                    }
                }
            }
        });
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            switch (item.getItemId()) {
                case R.id.bottom_home: {
                    binding.viewPagger.setCurrentItem(0);
                    break;
                }
                case R.id.bottom_profile: {
                    binding.viewPagger.setCurrentItem(1);
                    break;
                }
                case R.id.bottom_cart: {
                    binding.viewPagger.setCurrentItem(2);
                    break;
                }
                case R.id.bottom_all_cat: {
                    binding.viewPagger.setCurrentItem(3);
                    break;
                }
            }
            return true;
        });
    }

    private void observeViewModel() {
        cartViewModel.cartListData.observe(getViewLifecycleOwner(), cartModel -> {
            if (cartModel != null) {
                int count = cartModel.getResponseData().size();
                if (count == 0) {
                    binding.bottomNavigation.getOrCreateBadge(R.id.bottom_cart).setVisible(false);

                } else {
                    binding.bottomNavigation.getOrCreateBadge(R.id.bottom_cart).setVisible(true);

                    binding.bottomNavigation.getOrCreateBadge(R.id.bottom_cart).setNumber(count);
                }
            } else {
                binding.bottomNavigation.getOrCreateBadge(R.id.bottom_cart).setVisible(false);

            }

        });
    }
}
