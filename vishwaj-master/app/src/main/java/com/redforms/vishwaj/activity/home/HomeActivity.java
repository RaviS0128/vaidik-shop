package com.redforms.vishwaj.activity.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.GravityCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;

import com.redforms.vishwaj.BuildConfig;
import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.my_orders.MyOrdersActivity;
import com.redforms.vishwaj.activity.support.SupportActivity;
import com.redforms.vishwaj.activity.search.SearchActivity;
import com.redforms.vishwaj.activity.wishList.WishListActivity;
import com.redforms.vishwaj.databinding.ActivityHomeBinding;
import com.redforms.vishwaj.fragment.cart.viewmodel.CartViewModel;
import com.redforms.vishwaj.activity.wishList.viewmodel.WishListViewModel;
import com.redforms.vishwaj.utility.BaseActivity;
import com.redforms.vishwaj.utility.StaticContent;

public class HomeActivity extends BaseActivity {
    private ActivityHomeBinding binding;
    private WishListViewModel wishListViewModel;
    private CartViewModel cartViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();
        events();
    }

    private void events() {
        cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);
        cartViewModel.myCart();
        wishListViewModel = new ViewModelProvider(this).get(WishListViewModel.class);
        wishListViewModel.getMyWishList();
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.host);
        NavController navController = navHostFragment.getNavController();
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            if (destination.getId() == R.id.loginFragment || destination.getId() == R.id.splashFragment || destination.getId() == R.id.signupFragment) {
                binding.cardToolBar.setVisibility(View.GONE);

            } else {
                binding.cardToolBar.setVisibility(View.VISIBLE);

            }
        });
        binding.imageDrawer.setOnClickListener(v -> binding.drawerLayout.openDrawer(GravityCompat.START));
        binding.navView.setNavigationItemSelectedListener(item -> {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
            switch (item.getItemId()) {
                case R.id.profile: {
                    binding.drawerLayout.closeDrawer(GravityCompat.START);
                    Intent intent=new Intent(StaticContent.IntentFilter.DASHBOARD);
                    intent.putExtra(StaticContent.IntentKey.POSITION,1);
                    LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
                    break;
                }
                case R.id.wishlist: {
                    binding.drawerLayout.closeDrawer(GravityCompat.START);
                    Intent intent = new Intent(this, WishListActivity.class);
                    startActivity(intent);
                    break;
                }case R.id.my_orders: {
                    binding.drawerLayout.closeDrawer(GravityCompat.START);
                    Intent intent = new Intent(this, MyOrdersActivity.class);
                    startActivity(intent);
                    break;
                }
                case R.id.support: {
                    startActivity(new Intent(this, SupportActivity.class));
                    break;
                }
                case R.id.cart: {
                    Intent intent=new Intent(StaticContent.IntentFilter.DASHBOARD);
                    intent.putExtra(StaticContent.IntentKey.POSITION,2);
                    LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
                    break;
                }case R.id.share: {
                    try {
                        Intent shareIntent = new Intent(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "My application name");
                        String shareMessage= "\nLet me recommend you this application\n\n";
                        shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID +"\n\n";
                        shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                        startActivity(Intent.createChooser(shareIntent, "choose one"));
                    } catch(Exception e) {
                        //e.toString();
                    }
                    break;
                }
                case R.id.log_out: {
                    binding.drawerLayout.closeDrawer(GravityCompat.START);
                    logOutAlert(false);
                    break;
                }
                default: {
                    break;
                }
            }
            return true;
        });

        binding.imageSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, SearchActivity.class));
            }
        });
    }

    @Override
    public void onBackPressed() {
        Navigation.findNavController(this, R.id.host).popBackStack();
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}