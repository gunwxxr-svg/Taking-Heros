package com.facebook.ads.internal.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import com.facebook.ads.internal.ipc.AdsMessengerService;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class h extends Handler {

    @Nullable
    Messenger a;
    boolean b;
    boolean c;
    private final Context d;
    private final Messenger e;
    private final b f;
    private ServiceConnection g;

    h(Context context, b bVar) {
        super(Looper.getMainLooper());
        this.g = new ServiceConnection() { // from class: com.facebook.ads.internal.c.h.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                h.this.a = new Messenger(iBinder);
                h.this.a("Attached.");
                try {
                    h.this.a(h.this.a, 1, null);
                    if (h.this.c) {
                        h.this.c = false;
                        h.this.f.b();
                    }
                } catch (RemoteException e) {
                    h.b(h.this);
                }
                h.this.a("Remote service connected.");
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                h.this.a("Disconnected.");
                if (h.this.b) {
                    h.b(h.this);
                }
            }
        };
        this.d = context;
        this.e = new Messenger(this);
        this.f = bVar;
    }

    static /* synthetic */ void b(h hVar) {
        hVar.a = null;
        hVar.b();
        hVar.f.a(10, AdErrorType.REMOTE_ADS_SERVICE_ERROR, (String) null);
    }

    public static boolean safedk_Context_bindService_ee8273f64819172bf9413c425be38921(Context p0, Intent p1, ServiceConnection p2, int p3) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        if (p1 == null) {
            return false;
        }
        return p0.bindService(p1, p2, p3);
    }

    void a() {
        this.b = safedk_Context_bindService_ee8273f64819172bf9413c425be38921(this.d, new Intent(this.d, (Class<?>) AdsMessengerService.class), this.g, 1);
        if (this.b) {
            a("Binding.");
            return;
        }
        com.facebook.ads.internal.w.h.a.a(this.d, "ipc", com.facebook.ads.internal.w.h.b.ab, new Exception("Context.bind() returned false."));
        this.c = false;
        a("Can't bind to service. Use internal.");
        this.f.c();
    }

    void a(Messenger messenger, int i, @Nullable Bundle bundle) {
        Message messageObtain = Message.obtain((Handler) null, i);
        messageObtain.replyTo = this.e;
        if (bundle != null) {
            messageObtain.setData(bundle);
        }
        messageObtain.getData().putString("STR_AD_ID_KEY", this.f.c);
        messenger.send(messageObtain);
    }

    public void a(String str) {
    }

    void b() {
        if (this.b) {
            if (this.a != null) {
                try {
                    a(this.a, 2, null);
                } catch (RemoteException e) {
                }
            }
            this.b = false;
            this.d.unbindService(this.g);
            a("Unbinding.");
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 3) {
            a("Received check alive.");
            return;
        }
        String string = message.getData().getString("STR_AD_ID_KEY");
        a("Received message " + message.what + " for Ad: " + string);
        if (this.f.c.equals(string)) {
            this.f.a(message);
        }
    }
}
