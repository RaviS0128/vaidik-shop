package com.redforms.vishwaj.fragment.login;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.redforms.vishwaj.databinding.FragmentLoginBinding;
import com.redforms.vishwaj.fragment.signup.viewmodel.SignupViewModel;
import com.redforms.vishwaj.utility.BaseFragment;
import com.redforms.vishwaj.utility.StaticContent;
import com.redforms.vishwaj.utility.Validator;


public class LoginFragment extends BaseFragment {

    private FragmentLoginBinding binding;
    private SignupViewModel signupViewModel;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(getLayoutInflater());
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        events();
    }

    private void events() {
        signupViewModel = new ViewModelProvider(this).get(SignupViewModel.class);
        observeViewModel();
        binding.btnSignup.setOnClickListener(v -> Navigation.findNavController(binding.getRoot()).navigate(LoginFragmentDirections.actionLoginFragmentToSignupFragment()));
        binding.btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!Validator.phoneValidator(binding.editEmailPhone)) {
                    binding.editEmailPhone.setError("Enter valid phone number");
                    return;
                }
                if (binding.editPassword.getText().toString().isEmpty()) {
                    binding.editPassword.setError("Enter password");
                    return;
                }
                signupViewModel.login(binding.editEmailPhone.getText().toString(), binding.editPassword.getText().toString());
                showLoader();
            }
        });
    }

    private void observeViewModel() {
        signupViewModel.loginData.observe(getViewLifecycleOwner(), loginModel -> {
            dismissLoader();
            if (loginModel != null) {
                if (loginModel.getResponseCode().equals("200")) {
                    Toast.makeText(getContext(), "Welcome to VAIDIK SHOP", Toast.LENGTH_SHORT).show();
                    storeStringData(StaticContent.UserDetail.LOGIN_TOKEN, loginModel.getToken());
                    storeStringData(StaticContent.UserDetail.USER_ID, loginModel.getResponseData().get(0).getUserId());
                    storeStringData(StaticContent.UserDetail.USER_NAME, loginModel.getResponseData().get(0).getUsername());
                    Navigation.findNavController(binding.getRoot()).navigate(LoginFragmentDirections.actionLoginFragmentToHomeNavigationFragment());
                } else {
                    showSnakeBar("fail please try again", binding.getRoot());
                }
            } else {
                showSnakeBar("login credentials not found", binding.getRoot());

            }
        });
    }
}