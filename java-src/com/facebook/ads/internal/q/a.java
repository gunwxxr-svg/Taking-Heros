package com.facebook.ads.internal.q;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.facebook.ads.internal.w.h.b;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private final Context a;
    private final String b;
    private final String c;
    private Messenger e;
    private boolean d = false;
    private final ServiceConnection f = new ServiceConnection() { // from class: com.facebook.ads.internal.q.a.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a.this.d = true;
            a.this.e = new Messenger(iBinder);
            Message messageObtain = Message.obtain((Handler) null, 1);
            messageObtain.setData(a.a(a.this));
            try {
                a.this.e.send(messageObtain);
            } catch (RemoteException e) {
                com.facebook.ads.internal.w.h.a.b(a.this.a, "generic", b.y, e);
            }
            a.this.a.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            try {
                a.this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
            }
            a.this.e = null;
            a.this.d = false;
        }
    };

    public a(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    static /* synthetic */ Bundle a(a aVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_PROTOCOL_VERSION", 1);
        bundle.putString("PARAM_AN_UUID", aVar.c);
        bundle.putString("PARAM_REQUEST_ID", aVar.b);
        return bundle;
    }

    public static boolean safedk_Context_bindService_ee8273f64819172bf9413c425be38921(Context p0, Intent p1, ServiceConnection p2, int p3) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        if (p1 == null) {
            return false;
        }
        return p0.bindService(p1, p2, p3);
    }

    public static Intent safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClassName(p1, p2);
    }

    public void a() {
        Intent intent = new Intent();
        safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(intent, "com.facebook.katana", "com.facebook.audiencenetwork.AudienceNetworkService");
        try {
            if (safedk_Context_bindService_ee8273f64819172bf9413c425be38921(this.a, intent, this.f, 1)) {
                return;
            }
            this.a.unbindService(this.f);
        } catch (Exception e) {
            com.facebook.ads.internal.w.h.a.b(this.a, "generic", b.z, e);
        }
    }
}
