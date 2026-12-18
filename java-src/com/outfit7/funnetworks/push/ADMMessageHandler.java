package com.outfit7.funnetworks.push;

import android.content.Intent;
import com.amazon.device.messaging.ADMMessageHandlerBase;
import com.amazon.device.messaging.ADMMessageReceiver;

/* JADX INFO: loaded from: classes5.dex */
public class ADMMessageHandler extends ADMMessageHandlerBase {
    public ADMMessageHandler() {
        super(ADMMessageHandler.class.getName());
    }

    public ADMMessageHandler(String className) {
        super(className);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Receiver extends ADMMessageReceiver {
        public Receiver() {
            super(ADMMessageHandler.class);
        }
    }

    protected void onRegistered(String newRegistrationId) {
        PushHandler.onRegistered(getBaseContext(), "ADM|" + newRegistrationId);
    }

    protected void onUnregistered(String registrationId) {
        PushHandler.onUnregistered(getBaseContext(), "ADM|" + registrationId);
    }

    protected void onRegistrationError(String errorId) {
        PushHandler.onError(getBaseContext(), errorId);
    }

    protected void onMessage(Intent intent) {
        PushHandler.onMessage(getBaseContext(), intent);
    }
}
