package com.linkmon.controller.services.notifcationsystem;

/* JADX INFO: loaded from: classes.dex */
public class PushNotification {
    public String body;
    public int id;
    public long milliTime;
    public String title;

    public PushNotification(int id, String title, String body, long timerLength) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.milliTime = timerLength;
    }
}
