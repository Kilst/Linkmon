package com.linkmon.controller.services.notifcationsystem;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface INotifications {
    void clearNotification();

    void sendNotification(List<PushNotification> list);
}
