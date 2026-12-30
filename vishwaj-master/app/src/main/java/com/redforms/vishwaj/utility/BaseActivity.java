package com.redforms.vishwaj.utility;

import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import com.redforms.vishwaj.ServerCall;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.redforms.vishwaj.R;

public class BaseActivity extends AppCompatActivity {
    private ShowLoader showLoader;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showLoader = new ShowLoader(this);
        eventss();
    }

    protected void eventss() {
    }


    public void showLoader() {
        showLoader.showDialog();
    }

    public void alert(String mTitle, String mMessage) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(mTitle)
                .setMessage(mMessage)
                .setPositiveButton("oK", /* listener = */ (dialogInterface, i) -> {

                })
                .show();
    }

    public void alert(String mTitle, String mMessage, AlertInterface alertInterface) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(mTitle)
                .setMessage(mMessage)
                .setPositiveButton("oK", /* listener = */ (dialogInterface, i) -> {
                    alertInterface.onClick();
                })
                .show();
    }

    public void dismissLoader() {
        showLoader.dismissDialog();
    }

    public boolean isLoaderLoading() {
        return showLoader.isLoading();
    }

    public void showSnakeBar(String msg, View view) {
        Snackbar.make(view, msg, Snackbar.LENGTH_LONG)
                .setActionTextColor(getResources().getColor(android.R.color.holo_red_light))
                .show();
    }

    public void storeIntData(String mKey, int mValue) {
        AppController.sharedStogae().setIntData(mKey, mValue);

    }

    public void storeStringData(String mKey, String mValue) {
        AppController.sharedStogae().setStringData(mKey, mValue);

    }

    public int getIntData(String mKey) {
        return AppController.sharedStogae().getIntData(mKey);

    }

    public String getStringData(String mKey) {
        return AppController.sharedStogae().getStringData(mKey);

    }


    @SuppressLint("RestrictedApi")
    public void logOutAlert(boolean close) {
        new MaterialAlertDialogBuilder(this)
                .setTitle("Logout")
                .setMessage("Are you really want to logout?")
                .setPositiveButton("Yes", /* listener = */ (dialogInterface, i) -> {
                    String token = AppController.sharedStogae().getStringData(StaticContent.UserDetail.LOGIN_TOKEN);
                    HashMap<String, String> map = new HashMap<>();
                    map.put("username", AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME));
                    AppController.sharedStogae().clearSharedPreference();
                    new ServerCall().logout(map, token).subscribeOn(Schedulers.io()).subscribe(result -> { }, error -> { });
                    Toast.makeText(getApplicationContext(), "Log out successfully", Toast.LENGTH_SHORT).show();
                    NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.host);
                    NavController navController = navHostFragment.getNavController();
                    while (navController.getBackStack().size() != 0) {
                        navController.popBackStack();
                    }
                    navController.navigate(R.id.loginFragment);

                })
                .setNegativeButton("No", /* listener = */ null)
                .show();
    }


    public interface AlertInterface {
        public void onClick();
    }

/*public void  shareAndEarn(Context mContext){
        Task<ShortDynamicLink> shortLinkTask = FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLink(Uri.parse(ServerConstant.serverUrl.DYNAMIC_LINK_BASEURL.concat("/").concat(AppController.sharedStogae().getStringData(StaticContent.UserDetail.USER_NAME))))
                .setDomainUriPrefix(ServerConstant.serverUrl.DYNAMIC_LINK_BASEURL)
                .setAndroidParameters(new DynamicLink.AndroidParameters.Builder().build())
                // Set parameters
                // ...
                .buildShortDynamicLink()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        // Short link created
                        Uri shortLink = task.getResult().getShortLink();
                        Uri flowchartLink = task.getResult().getPreviewLink();
                        Validator.shareDynamicLink(mContext, shortLink.toString());
                    } else {
                        // Error
                        // ...
                    }
                });

    }*/
}
