package com.linkmon.controller.services.notifcationsystem;

import com.badlogic.gdx.Gdx;
import com.linkmon.controller.ControllerService;
import com.linkmon.helpers.TimerLengths;
import com.linkmon.model.linkmon.LinkmonTimerLengths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NotificationService {
    private INotifications nHandler;
    private ControllerService service;
    private boolean disablePushNotifications = false;
    private boolean notificationsSent = true;

    public NotificationService(INotifications nHandler) {
        this.nHandler = nHandler;
    }

    public void addControllerService(ControllerService controllerService) {
        this.service = controllerService;
        this.notificationsSent = false;
    }

    public void setNotifications() {
        if (!this.notificationsSent && !this.disablePushNotifications) {
            List<PushNotification> pushList = new ArrayList<>();
            if (this.service.getLinkmonController().getPoopCount() < 3 && !this.service.getLinkmonController().isAsleep()) {
                long newLastPooped = sleepCheck();
                this.service.getLinkmonController().setLastPooped(newLastPooped);
                pushList.add(NotificationFactory.getPushNotification(1, (60000000000L - (System.nanoTime() - newLastPooped)) / TimerLengths.NANO_FROM_MILLI));
                Gdx.app.log("NOTIFY", "Poop Time: " + (60000000000L - (System.nanoTime() - newLastPooped)));
                Gdx.app.log("NOTIFY", "System - lastPoop: " + (System.nanoTime() - newLastPooped));
            }
            if (this.service.getLinkmonController().getHungerLevel() != 0) {
                pushList.add(NotificationFactory.getPushNotification(2, ((((long) this.service.getLinkmonController().getHungerLevel()) * LinkmonTimerLengths.HUNGER) - (System.nanoTime() - this.service.getLinkmonController().getLastHunger())) / TimerLengths.NANO_FROM_MILLI));
            }
            pushList.add(NotificationFactory.getPushNotification(4, (System.nanoTime() + (LinkmonTimerLengths.OLD_AGE - this.service.getLinkmonController().getBirthNano())) / TimerLengths.NANO_FROM_MILLI));
            this.nHandler.sendNotification(pushList);
            this.notificationsSent = true;
            Gdx.app.log("NOTIFY", "Notifications sent");
        }
    }

    private long sleepCheck() {
        long excessTime = System.nanoTime() - this.service.getLinkmonController().getLastPoop();
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(11);
        int min = calendar.get(12);
        int sec = calendar.get(13);
        int hourDiff = 19 - hour;
        int minDiff = 1 - min;
        int secDiff = 0 - sec;
        long nanoTimeUntilBed = (((long) hourDiff) * 3600000000000L) + (((long) minDiff) * 60000000000L) + (((long) secDiff) * 1000000000);
        long nanoTimeUntilWake = ((long) hourDiff) + 43200000000000L + ((long) minDiff) + 60000000000L + ((long) secDiff) + 0;
        long selfSleepTime = 0;
        if (!this.service.getLinkmonController().isAsleep()) {
            selfSleepTime = 10800000000000L;
        }
        if (60000000000L - excessTime < nanoTimeUntilBed + selfSleepTime && nanoTimeUntilBed > 0) {
            Gdx.app.log("GameSave", String.valueOf(hourDiff) + " No added poop time   NanoTimeTilBed: " + nanoTimeUntilBed);
            return this.service.getLinkmonController().getLastPoop();
        }
        Gdx.app.log("GameSave", "Added sleep poop time");
        return this.service.getLinkmonController().getLastPoop() + nanoTimeUntilWake;
    }

    public void clearNotifications() {
        this.nHandler.clearNotification();
    }

    public void setDisabled(boolean disablePushNotifications) {
        this.disablePushNotifications = disablePushNotifications;
    }

    public boolean getDisablePushNotifications() {
        return this.disablePushNotifications;
    }
}
