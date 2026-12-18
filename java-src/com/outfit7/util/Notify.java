package com.outfit7.util;

import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.MsgElt;

/* JADX INFO: loaded from: classes2.dex */
public class Notify {
    private int image;
    private MainProxy mainProxy;
    private MsgElt.MessageType messageType;
    private String text;

    public Notify(MainProxy mainProxy, MsgElt.MessageType messageType, int image, String text) {
        this.mainProxy = mainProxy;
        this.messageType = messageType;
        this.image = image;
        this.text = text;
    }

    public void exec() {
        MainProxy.messageQueue.addMessage(new NotifyMessage(this.mainProxy, true).addMsg(this.messageType, this.image, this.text));
    }
}
