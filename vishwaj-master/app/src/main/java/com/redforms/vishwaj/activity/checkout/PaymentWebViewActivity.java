package com.redforms.vishwaj.activity.checkout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import com.redforms.vishwaj.Api;
import com.redforms.vishwaj.R;
import com.redforms.vishwaj.activity.checkout.model.payment.PaymentInitModel;
import com.redforms.vishwaj.activity.checkout.viewmodel.CheckoutViewModel;
import com.redforms.vishwaj.databinding.ActivityPaymentWebViewBinding;
import com.redforms.vishwaj.server_url.ServerConstant;
import com.redforms.vishwaj.utility.BaseActivity;
import com.redforms.vishwaj.utility.StaticContent;

public class PaymentWebViewActivity extends BaseActivity {
    private ActivityPaymentWebViewBinding binding;
    private CheckoutViewModel checkoutViewModel;
    private String mTotalAmount, mOrderId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPaymentWebViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            //  mTotalAmount = bundle.getString(StaticContent.IntentKey.TOTAL_AMOUNT);
            mTotalAmount = "1";
            mOrderId = bundle.getString(StaticContent.IntentKey.ORDER_GUID);
        } else {
            Toast.makeText(getApplicationContext(), "error", Toast.LENGTH_SHORT).show();
        }
        initialization();
        events();
    }

    private void initialization() {
        checkoutViewModel = new ViewModelProvider(this).get(CheckoutViewModel.class);
        checkoutViewModel.initPaymentModel(mTotalAmount, mOrderId);
        showLoader();
        observeViewModel();
    }

    private void observeViewModel() {
        checkoutViewModel.paymentInitData.observe(this, paymentInitModel -> {
            dismissLoader();

            if (paymentInitModel != null) {
                binding.webView.getSettings().setJavaScriptEnabled(true);
                String url = ServerConstant.serverUrl.CC_AVENUE_BASE_URL.concat(paymentInitModel.getResponseData().get(0).getEncVal()).concat("&access_code=").concat(paymentInitModel.getResponseData().get(0).getAccessCode());
                binding.webView.loadUrl(url);
            } else {
                Toast.makeText(getApplicationContext(), "Server side error", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void events() {
        binding.webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                Toast.makeText(getApplicationContext(), url.toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }


}