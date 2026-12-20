package com.linkmon.game.android;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class NotificationService extends Service {
    private NotificationManager mManager;

    @Override // android.app.Service
    public IBinder onBind(Intent arg0) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mManager = (NotificationManager) getApplicationContext().getSystemService("notification");
    }

    @Override // android.app.Service
    @TargetApi(16)
    public void onStart(Intent intent, int startId) {
        super.onStart(intent, startId);
        try {
            this.mManager = (NotificationManager) getApplicationContext().getSystemService("notification");
            Bundle bundle = intent.getExtras();
            int id = bundle.getInt("id");
            String title = bundle.getString("title");
            String body = bundle.getString("body");
            Notification.Builder mBuilder = new Notification.Builder(getApplicationContext()).setSmallIcon(R.drawable.baby_robot).setContentTitle(title).setContentText(body).setDefaults(7).setAutoCancel(true).setWhen(System.currentTimeMillis());
            this.mManager.notify(id, mBuilder.build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
