package com.linkmon.helpers;

/* JADX INFO: loaded from: classes.dex */
public class CompleteMessageFactory {
    public static CompleteMessage getMessageFromId(int id) {
        switch (id) {
            case 0:
                return new CompleteMessage(false, "Full Error", "Your Linkmon is still full!");
            case 1:
                return new CompleteMessage(false, "Item Error", "can only be used in battle!");
            case 2:
                return new CompleteMessage(false, "Sick Error", "You Linkmon is not sick!");
            case 3:
                return new CompleteMessage(false, "Item Error", "Your Linkmon isn't dead!");
            case 4:
                return new CompleteMessage(false, "Asleep Error", "Your Linkmon is asleep!");
            default:
                return null;
        }
    }
}
