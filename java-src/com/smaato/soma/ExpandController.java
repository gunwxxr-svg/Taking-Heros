package com.smaato.soma;

/* JADX INFO: loaded from: classes4.dex */
public class ExpandController {
    private static ExpandController instance;
    public long lastExpandTimeStamp = 0;

    private ExpandController() {
    }

    public static ExpandController getInstance() {
        if (instance == null) {
            instance = new ExpandController();
        }
        return instance;
    }

    public void setLastExpandTimeStamp(long timestamp) {
        this.lastExpandTimeStamp = timestamp;
    }

    public long getLastExpandTimeStamp() {
        return this.lastExpandTimeStamp;
    }
}
