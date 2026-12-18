package com.facebook.ads.internal.e;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.util.Log;
import com.facebook.ads.internal.c.a.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@UiThread
public class a implements c {
    private static final String a = null;
    private static a b;
    private final LinkedHashMap<String, C0045a> c = new LinkedHashMap<>();

    /* JADX INFO: renamed from: com.facebook.ads.internal.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    public static class C0045a {
        public final String a;
        public final Messenger b;

        @Nullable
        public com.facebook.ads.internal.c.c c;

        C0045a(String str, Messenger messenger) {
            this.a = str;
            this.b = messenger;
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/e/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/e/a;-><clinit>()V");
            safedk_a_clinit_d229e8e2c3e4ede1fdfa01997d5b21e5();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/e/a;-><clinit>()V");
        }
    }

    private a() {
    }

    public static a a() {
        if (b == null) {
            b = new a();
        }
        return b;
    }

    private static void f(String str) {
        Log.d(a, str);
    }

    static void safedk_a_clinit_d229e8e2c3e4ede1fdfa01997d5b21e5() {
        a = a.class.getSimpleName();
    }

    @Nullable
    public com.facebook.ads.internal.c.c a(String str) {
        C0045a c0045a = this.c.get(str);
        if (c0045a != null) {
            return c0045a.c;
        }
        return null;
    }

    public void a(int i, String str) {
        a(i, str, null);
    }

    @Override // com.facebook.ads.internal.c.a.c
    public void a(int i, String str, @Nullable Bundle bundle) {
        C0045a c0045aE = e(str);
        if (c0045aE != null) {
            try {
                Message messageObtain = Message.obtain((Handler) null, i);
                messageObtain.getData().putString("STR_AD_ID_KEY", str);
                if (bundle != null) {
                    messageObtain.getData().putBundle("BUNDLE_EXTRAS_KEY", bundle);
                }
                c0045aE.b.send(messageObtain);
            } catch (RemoteException e) {
                b(str);
            }
        }
        Iterator<Map.Entry<String, C0045a>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            C0045a value = it.next().getValue();
            try {
                value.b.send(Message.obtain((Handler) null, 3));
            } catch (RemoteException e2) {
                b(value.a);
            }
        }
    }

    public void a(String str, Messenger messenger) {
        this.c.put(str, new C0045a(str, messenger));
    }

    public void b() {
        Iterator<Map.Entry<String, C0045a>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            com.facebook.ads.internal.c.c cVar = it.next().getValue().c;
            if (cVar != null) {
                cVar.a();
            }
            it.remove();
        }
    }

    public void b(String str) {
        C0045a c0045a = this.c.get(str);
        if (c0045a == null || c0045a.c == null) {
            return;
        }
        f("Destroyed Ad " + str);
        c0045a.c.a();
        this.c.remove(str);
    }

    public void c(String str) {
        if (this.c.get(str) != null) {
            f("Removed Ad " + str);
            this.c.remove(str);
        }
    }

    public void d(String str) {
        this.c.remove(str);
    }

    @Nullable
    public C0045a e(String str) {
        return this.c.get(str);
    }
}
