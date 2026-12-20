package com.linkmon.model.linkmon;

import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class BirthDate {
    private int day;
    private int hour;
    private int minute;
    private int month;
    private long nano;
    private int year;

    public BirthDate() {
        Calendar calendar = Calendar.getInstance();
        this.day = calendar.get(5);
        this.month = calendar.get(2) + 1;
        this.year = calendar.get(1);
        this.hour = calendar.get(11);
        this.minute = calendar.get(12);
        this.nano = System.nanoTime();
    }

    public BirthDate(int hour2, int minute2, int day2, int month2, int year2, long nano2) {
        this.day = day2;
        this.month = month2;
        this.year = year2;
        this.hour = hour2;
        this.minute = minute2;
        this.nano = nano2;
    }

    public int getDay() {
        return this.day;
    }

    public int getMonth() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    public int getHour() {
        return this.hour;
    }

    public int getMinute() {
        return this.minute;
    }

    public long getNano() {
        return this.nano;
    }
}
