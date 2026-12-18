package com.adcolony.sdk;

import android.support.annotation.NonNull;
import com.safedk.android.internal.partials.AdColonyThreadBridge;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AdColonyCustomMessage {
    String a;
    String b;

    public AdColonyCustomMessage(@NonNull String type, @NonNull String message) {
        if (aw.d(type) || aw.d(message)) {
            this.a = type;
            this.b = message;
        }
    }

    public String getMessage() {
        return this.b;
    }

    public String getType() {
        return this.a;
    }

    public AdColonyCustomMessage set(String type, String message) {
        this.a = type;
        this.b = message;
        return this;
    }

    public void send() {
        try {
            AdColonyThreadBridge.executorExecute(AdColony.a, new Runnable() { // from class: com.adcolony.sdk.AdColonyCustomMessage.1
                @Override // java.lang.Runnable
                public void run() {
                    AdColony.a();
                    JSONObject jSONObjectA = y.a();
                    y.a(jSONObjectA, "type", AdColonyCustomMessage.this.a);
                    y.a(jSONObjectA, "message", AdColonyCustomMessage.this.b);
                    new af("CustomMessage.native_send", 1, jSONObjectA).b();
                }
            });
        } catch (RejectedExecutionException e) {
        }
    }
}
