package com.redforms.vishwaj.notification;

import android.content.Context;
import android.content.Intent;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.util.Log;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.redforms.vishwaj.activity.home.HomeActivity;

import org.json.JSONException;
import org.json.JSONObject;

public class MyFirebaseMessagingService extends FirebaseMessagingService {
    private static final String TAG = MyFirebaseMessagingService.class.getSimpleName();

    private NotificationUtils notificationUtils;

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        try {
            Uri notification = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
            Ringtone r = RingtoneManager.getRingtone(getApplicationContext(), notification);
            r.play();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.e(TAG, "From: " + remoteMessage.getFrom());

        if (remoteMessage == null)
            return;

        // Check if message contains a notification payload.
        if (remoteMessage.getNotification() != null) {
            Log.e(TAG, "Notification Body: " + remoteMessage.getNotification().getBody());
            //     handleNotification(remoteMessage.getNotification().getBody());
            handlePayload(remoteMessage);
        }

        // Check if message contains a data payload.
        if (remoteMessage.getData().size() > 0) {
            Log.e(TAG, "Data Payload: " + remoteMessage.getData().toString());
            handlePayload(remoteMessage);

           /* try {
                JSONObject json = new JSONObject(remoteMessage.getData().toString());
                handleDataMessage(json);
            } catch (Exception e) {
                Log.e(TAG, "Exception: " + e.getMessage());
            }*/
        }
    }

    private void handlePayload(RemoteMessage remoteMessage) {
        String title = remoteMessage.getData().get("title");
        String description = remoteMessage.getData().get("description");
        String image = remoteMessage.getData().get("image");

        Intent resultIntent;
        resultIntent = new Intent(getApplicationContext(), HomeActivity.class);

        if (image == null) {
            showNotificationMessage(getApplicationContext(), resultIntent, title, description);
        } else {
            showNotificationMessageWithBigImage(getApplicationContext(), resultIntent, image, title, description);
        }
    }

    private void handleNotification(String message) {
        if (!NotificationUtils.isAppIsInBackground(getApplicationContext())) {
            // app is in foreground, broadcast the push message
            Intent pushNotification = new Intent(Config.PUSH_NOTIFICATION);
            pushNotification.putExtra("message", message);
            LocalBroadcastManager.getInstance(this).sendBroadcast(pushNotification);

            // play notification sound
            NotificationUtils notificationUtils = new NotificationUtils(getApplicationContext());
        } else {
            // If the app is in background, firebase itself handles the notification
        }
    }

    private void handleDataMessage(JSONObject json) {
        Log.e(TAG, "push json: " + json.toString());
        String image = "";
        try {
            JSONObject data = json.getJSONObject("data");
            String title = data.optString("title");
            String type = data.optString("type");
            String message = data.optString("message");
            image = data.optString("image");
            //  image="http://nikvay.com/demo/fantasy11/media/news_img/not-available.jpg";
            Intent resultIntent = new Intent(getApplicationContext(), HomeActivity.class);
            resultIntent.putExtra("type", type);
            if (image.isEmpty() || image.equals("null")) {
                showNotificationMessage(getApplicationContext(), resultIntent, title, message);
            } else {
                showNotificationMessageWithBigImage(getApplicationContext(), resultIntent, image, title, message);
            }
        } catch (JSONException e) {
            Log.e(TAG, "Json Exception: " + e.getMessage());
        } catch (Exception e) {
            Log.e(TAG, "Exception: " + e.getMessage());
        }
        //  broadcastNotification();
    }

   /* private void broadcastNotification() {
        Intent intent = new Intent(StaticContent.IntentFilter.NOTIFICATION);
        intent.putExtra(StaticContent.IntentFilter.NOTIFICATION, true);
        LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(intent);
    }*/


    /**
     * Showing notification with text only
     */
    private void showNotificationMessage(Context context, Intent intent, String title, String message) {
        notificationUtils = new NotificationUtils(context);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        notificationUtils.showNotificationMessage(intent, title, message);
    }

    /**
     * Showing notification with text and image
     */
    private void showNotificationMessageWithBigImage(Context context, Intent intent, String image, String title, String message) {
        notificationUtils = new NotificationUtils(context);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        notificationUtils.showNotificationMessage(intent, image, title, message);
    }


}