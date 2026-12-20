package com.linkmon.game.android;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;
import com.linkmon.controller.services.notifcationsystem.INotifications;
import com.linkmon.controller.services.notifcationsystem.PushNotification;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NotificationHandler implements INotifications {
    public static Activity activity;
    public static AlarmManager alarmManager;
    public Intent alarmintent;
    private NotificationManager mManager;
    public PendingIntent sender;

    public NotificationHandler() {
    }

    public NotificationHandler(Activity activity2) {
        alarmManager = (AlarmManager) activity2.getSystemService("alarm");
        activity = activity2;
        Toast.makeText(activity2.getApplicationContext(), "Creating Alarm Class", 0).show();
    }

    @Override // com.linkmon.controller.services.notifcationsystem.INotifications
    public void clearNotification() {
        this.alarmintent = new Intent(activity.getApplicationContext(), (Class<?>) AlarmReceiver.class);
        alarmManager = (AlarmManager) activity.getSystemService("alarm");
        this.sender = PendingIntent.getBroadcast(activity, 2, this.alarmintent, 134217728);
        alarmManager.cancel(this.sender);
        this.sender = PendingIntent.getBroadcast(activity, 4, this.alarmintent, 134217728);
        alarmManager.cancel(this.sender);
        this.sender = PendingIntent.getBroadcast(activity, 1, this.alarmintent, 134217728);
        alarmManager.cancel(this.sender);
        this.mManager = (NotificationManager) activity.getApplicationContext().getSystemService("notification");
        this.mManager.cancelAll();
    }

    @Override // com.linkmon.controller.services.notifcationsystem.INotifications
    @SuppressLint({"NewApi"})
    public void sendNotification(List<PushNotification> pushList) {
        for (PushNotification push : pushList) {
            Log.d("NOTIFY", "Sending notification  id: " + push.id);
            this.alarmintent = new Intent(activity.getApplicationContext(), (Class<?>) AlarmReceiver.class);
            this.alarmintent.putExtra("id", push.id);
            this.alarmintent.putExtra("title", push.title);
            this.alarmintent.putExtra("body", push.body);
            this.sender = PendingIntent.getBroadcast(activity, push.id, this.alarmintent, 134217728);
            Log.d("NOTIFY", "Trying Alarm");
            alarmManager.setExact(0, System.currentTimeMillis() + push.milliTime, this.sender);
            Log.d("NOTIFY", "Sent  id: " + push.id);
        }
    }
}
