package com.redforms.vishwaj.fragment.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.redforms.vishwaj.databinding.FragmentProfileBinding;
import com.redforms.vishwaj.fragment.profile.viewmodel.ProfileViewModel;
import com.redforms.vishwaj.utility.BaseFragment;

public class ProfileFragment extends BaseFragment {

    private FragmentProfileBinding binding;
    private ProfileViewModel profileViewModel;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if(binding==null) {
            binding = FragmentProfileBinding.inflate(getLayoutInflater());
        }
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        events();
    }

    private void events() {
        profileViewModel = new ViewModelProvider(this).get(ProfileViewModel.class);
        profileViewModel.getProfile();

        observeViewModel();
        binding.btnUpdate.setOnClickListener(v -> {
            if (isValid()) {
                profileViewModel.updateProfile(binding.editName.getText().toString(),
                        binding.editAddress.getText().toString(),
                        binding.editEmail.getText().toString(),
                        binding.editState.getText().toString(),
                        binding.editCity.getText().toString(),
                        binding.editPincode.getText().toString(),
                        binding.editCountry.getText().toString());
                showLoader();
            }
        });

        binding.btnUpdatePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (binding.editOldPassword.getText().toString().isEmpty()) {
                    binding.editOldPassword.setError("Enter valid old password");
                    return;
                }
                if (binding.editNewPassword.getText().toString().isEmpty()) {
                    binding.editNewPassword.setError("Enter new password");
                    return;
                }
                if (!binding.editNewPassword.getText().toString().equals(binding.editConformPassword.getText().toString())) {
                    binding.editConformPassword.setError("Password didn't match");
                    return;
                }
                profileViewModel.updatePassword(binding.editOldPassword.getText().toString(),
                        binding.editNewPassword.getText().toString());
                showLoader();
            }
        });
        binding.imageBack.setOnClickListener(v -> Navigation.findNavController(binding.imageBack).popBackStack());

    }

    private boolean isValid() {
        if (binding.editName.getText().toString().isEmpty()) {
            binding.editName.setError("Enter valid full name");
            return false;
        }
        if (binding.editAddress.getText().toString().isEmpty()) {
            binding.editAddress.setError("Enter address");
            return false;
        }
        if (binding.editState.getText().toString().isEmpty()) {
            binding.editState.setError("Enter state");
            return false;
        }
        if (binding.editCity.getText().toString().isEmpty()) {
            binding.editCity.setError("Enter city");
            return false;
        }
        if (binding.editPincode.getText().toString().length() != 6) {
            binding.editCity.setError("Enter valid pincode");
            return false;
        }
        if (binding.editCountry.getText().toString().isEmpty()) {
            binding.editCountry.setError("Enter country");
            return false;
        }
        return true;
    }

    private void observeViewModel() {
        profileViewModel.updatePasswordData.observe(getViewLifecycleOwner(), updatePasswordModel -> {
            dismissLoader();
            if (updatePasswordModel != null) {
                if (updatePasswordModel.getResponseCode().equals("200")) {
                    Toast.makeText(getContext(), "password updated successfully", Toast.LENGTH_SHORT).show();
                    binding.editNewPassword.setText("");
                    binding.editNewPassword.setText("");
                    binding.editConformPassword.setText("");
                }
            } else {
                Toast.makeText(getContext(), "fail", Toast.LENGTH_SHORT).show();
            }
        });
        profileViewModel.profileData.observe(getViewLifecycleOwner(), profileModel -> {

            if (profileModel != null) {
                binding.editEmailPhone.setText(profileModel.getResponseData().get(0).getUserName());
                binding.editName.setText(profileModel.getResponseData().get(0).getName());
                binding.editAddress.setText(profileModel.getResponseData().get(0).getAddress());
                binding.editCity.setText(profileModel.getResponseData().get(0).getCity());
                binding.editState.setText(profileModel.getResponseData().get(0).getState());
                binding.editPincode.setText(profileModel.getResponseData().get(0).getPincode());
                binding.editCountry.setText(profileModel.getResponseData().get(0).getCountry());
            } else {
                Toast.makeText(getContext(), "fail", Toast.LENGTH_SHORT).show();
            }
        });
        profileViewModel.updateProfileData.observe(getViewLifecycleOwner(), updateProfileModel -> {
            dismissLoader();
            if (updateProfileModel != null) {
                if (updateProfileModel.getResponseCode().equals("200")) {
                    showSnakeBar("Profile Updated", binding.getRoot());
                }
            } else {
                Toast.makeText(getContext(), "fail", Toast.LENGTH_SHORT).show();

            }
        });
    }
}