package com.linkmon.helpers;

/* JADX INFO: loaded from: classes.dex */
public class Timer {
    public double elapsedSeconds;
    public long elapsedTime;
    private long endTime;
    public boolean ended;
    private long firstFinish;
    private int loopCount;
    private boolean loopForever;
    private String name;
    private long startTime;
    public boolean stopped;

    public Timer(long finish, boolean loopForever) {
        this.firstFinish = 0L;
        this.startTime = 0L;
        this.endTime = 0L;
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.ended = true;
        this.stopped = true;
        this.loopForever = false;
        this.loopCount = 0;
        this.endTime = (long) (finish * 1.0E9d);
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.loopForever = loopForever;
        this.stopped = true;
    }

    public Timer(long finish, int loopCount, String name) {
        this.firstFinish = 0L;
        this.startTime = 0L;
        this.endTime = 0L;
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.ended = true;
        this.stopped = true;
        this.loopForever = false;
        this.loopCount = 0;
        this.endTime = (long) (finish * 1.0E9d);
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.loopCount = loopCount;
        this.stopped = true;
    }

    public Timer(long firstFinish, long finish, boolean loopForever) {
        this.firstFinish = 0L;
        this.startTime = 0L;
        this.endTime = 0L;
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.ended = true;
        this.stopped = true;
        this.loopForever = false;
        this.loopCount = 0;
        this.firstFinish = (long) (firstFinish * 1.0E9d);
        this.endTime = (long) (finish * 1.0E9d);
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.loopForever = loopForever;
        this.stopped = true;
    }

    public void start() {
        this.startTime = System.nanoTime();
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.ended = false;
        this.stopped = false;
    }

    public void restart() {
        this.startTime = System.nanoTime();
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.ended = false;
        this.stopped = false;
    }

    public void stop() {
        this.stopped = true;
        this.ended = false;
        this.startTime = 0L;
        this.endTime = 0L;
        this.elapsedTime = 0L;
        this.elapsedSeconds = 0.0d;
        this.loopForever = false;
        this.loopCount = 0;
    }

    public boolean checkTimer() {
        if (this.stopped) {
            return false;
        }
        this.elapsedTime = System.nanoTime() - this.startTime;
        if (this.firstFinish != 0 && this.elapsedTime > this.firstFinish) {
            this.firstFinish = 0L;
            this.ended = true;
            if (this.loopForever) {
                this.startTime = System.nanoTime();
            } else if (this.loopCount > 1) {
                this.startTime = System.nanoTime();
                this.loopCount--;
            }
            return this.ended;
        }
        if (this.elapsedTime > this.endTime) {
            this.ended = true;
            if (this.loopForever) {
                this.startTime = System.nanoTime();
            } else if (this.loopCount > 1) {
                this.startTime = System.nanoTime();
                this.loopCount--;
            }
            return this.ended;
        }
        this.ended = false;
        return this.ended;
    }

    public int getTotalElapsedTime() {
        this.elapsedTime = System.nanoTime() - this.startTime;
        return (int) (this.elapsedTime / 1.0E9d);
    }
}
