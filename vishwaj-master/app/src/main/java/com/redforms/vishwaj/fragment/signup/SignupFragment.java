package com.redforms.vishwaj.fragment.signup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;

import com.redforms.vishwaj.databinding.FragmentSignupBinding;
import com.redforms.vishwaj.fragment.signup.viewmodel.SignupViewModel;
import com.redforms.vishwaj.utility.BaseFragment;
import com.redforms.vishwaj.utility.Validator;


public class SignupFragment extends BaseFragment {
    private FragmentSignupBinding binding;
    private SignupViewModel signupViewModel;
    private NavController navController;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSignupBinding.inflate(getLayoutInflater());
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        events();
    }

    private void events() {
        navController = NavHostFragment.findNavController(this);
        signupViewModel = new ViewModelProvider(this).get(SignupViewModel.class);
        observeViewModel();
        binding.btnSignup.setOnClickListener(v -> {
            if (isValid()) {
                signupViewModel.signup(binding.editEmailPhone.getText().toString(), binding.editPassword.getText().toString());
                showLoader();
            }
        });

        binding.btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Navigation.findNavController(binding.btnLogin).popBackStack();
            }
        });
    }

    private boolean isValid() {
        if (!Validator.phoneValidator(binding.editEmailPhone)) {
            binding.editEmailPhone.setError("Enter valid phone number");
            return false;
        }
        if (binding.editPassword.getText().toString().isEmpty()) {
            binding.editEmailPhone.setError("Enter password");

            return false;
        }
        if (!binding.editPassword.getText().toString().equals(binding.editConformPassword.getText().toString())) {
            binding.editEmailPhone.setError("Enter valid phone number");
            return false;
        }
        return true;
    }

    private void observeViewModel() {
        signupViewModel.signupData.observe(getViewLifecycleOwner(), signupModel -> {
            dismissLoader();
            if (signupModel != null) {
                if (signupModel.getResponseCode().equals("200")) {
                    Toast.makeText(getContext(), "Registered successfully", Toast.LENGTH_SHORT).show();
                    navController.popBackStack();
                }
                showSnakeBar(signupModel.getResponseData(), binding.getRoot());
            } else {
                Toast.makeText(getContext(), "fail", Toast.LENGTH_SHORT).show();
            }
        });
    }
}