package com.redforms.vishwaj.fragment.splash;

import com.redforms.vishwaj.utility.AppController;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;

import com.redforms.vishwaj.databinding.FragmentSplashBinding;
import com.redforms.vishwaj.utility.BaseFragment;
import com.redforms.vishwaj.utility.StaticContent;

public class SplashFragment extends BaseFragment {

    private FragmentSplashBinding binding;
    private NavDirections login, dashboard;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSplashBinding.inflate(getLayoutInflater());

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        events();
    }

    private void events() {
        login = SplashFragmentDirections.actionSplashFragmentToLoginFragment();
        dashboard = SplashFragmentDirections.actionSplashFragmentToHomeNavigationFragment();
        Handler handler = new Handler();
        handler.postDelayed(() -> {
            if (getStringData(StaticContent.UserDetail.LOGIN_TOKEN).isEmpty()) {
                AppController.sharedStogae().clearSharedPreference();
                Navigation.findNavController(binding.getRoot()).navigate(login);
            } else {
                Navigation.findNavController(binding.getRoot()).navigate(dashboard);


            }
        }, 2000);
    }
}