package com.linkmon.controller.services.notifcationsystem;

/* JADX INFO: loaded from: classes.dex */
public class NotificationFactory {
    public static PushNotification getPushNotification(int id, long time) {
        switch (id) {
            case 1:
                return new PushNotification(1, "Linkmon Poop", "Your Linkmon has pooped!", time);
            case 2:
                return new PushNotification(2, "Linkmon Hungry", "Your Linkmon is hungry!", time);
            case 3:
            default:
                return null;
            case 4:
                return new PushNotification(4, "Linkmon Dead", "Your Linkmon has DIED! :(", time);
            case 5:
                return new PushNotification(5, "Mystery Gift", "Timer up! Go collect that sweet gift!", time);
        }
    }
}
