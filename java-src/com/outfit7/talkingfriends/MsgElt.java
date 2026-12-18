package com.outfit7.talkingfriends;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public class MsgElt {
    public Bitmap appIcon;
    public int image;
    public MessageType messageType;
    public String text;

    public enum MessageType {
        REWARD_BUBBLE
    }

    public MsgElt(MessageType messageType, int image, String text, Bitmap appIcon) {
        this.messageType = messageType;
        this.image = image;
        this.text = text;
        this.appIcon = appIcon;
    }

    public MsgElt(MessageType messageType, int image, String text) {
        this.messageType = messageType;
        this.image = image;
        this.text = text;
    }

    public MsgElt(MessageType messageType, String text) {
        this.messageType = messageType;
        this.text = text;
    }

    public boolean hasImage() {
        return Integer.valueOf(this.image) != null;
    }
}
