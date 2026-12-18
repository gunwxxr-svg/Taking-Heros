package com.applovin.impl.sdk;

import android.app.Application;
import android.content.Context;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class ec {
    private static final String[] a = null;
    private static final String[] b = null;
    private static final String[] c = null;
    private static final String[] d = null;
    private final AppLovinSdkImpl e;
    private final List<String> f = new ArrayList();
    private final AtomicBoolean g = new AtomicBoolean();
    private final AtomicBoolean h = new AtomicBoolean();
    private final AtomicBoolean i = new AtomicBoolean();
    private Date j;
    private Date k;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ec;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ec;-><clinit>()V");
            safedk_ec_clinit_92abec9761f2659c7d7dce14f81ddbe7();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ec;-><clinit>()V");
        }
    }

    ec(AppLovinSdkImpl appLovinSdkImpl) {
        this.e = appLovinSdkImpl;
    }

    private static boolean a(List<String> list, String[] strArr) {
        int size = list.size();
        int length = strArr.length;
        if (size == 0 || length == 0) {
            return false;
        }
        if (size < strArr.length) {
            return false;
        }
        int i = size - length;
        for (int i2 = i; i2 < length; i2++) {
            if (!list.get(i2).equals(strArr[i2 - i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f.add("paused");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f.add("saved_instance_state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.i.get()) {
            return;
        }
        if (((Boolean) this.e.get(ee.dp)).booleanValue() && a(this.f, a)) {
            boolean zBooleanValue = ((Boolean) this.e.get(ee.dm)).booleanValue();
            long millis = TimeUnit.MINUTES.toMillis(((Long) this.e.get(ee.f0do)).longValue());
            if (this.j == null || System.currentTimeMillis() - this.j.getTime() >= millis) {
                ((EventServiceImpl) this.e.getEventService()).a("paused", false);
                if (zBooleanValue) {
                    this.j = new Date();
                }
            }
            if (!zBooleanValue) {
                this.j = new Date();
            }
        }
        this.f.add("stopped");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f.isEmpty()) {
            return;
        }
        String str = this.f.get(this.f.size() - 1);
        if ("stopped".equals(str) || "saved_instance_state".equals(str)) {
            this.f.add(Constants.ParametersKeys.VIDEO_STATUS_STARTED);
        } else {
            this.f.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.i.getAndSet(false)) {
            return;
        }
        if (a(this.f, b) || a(this.f, c) || a(this.f, d)) {
            boolean zBooleanValue = ((Boolean) this.e.get(ee.dm)).booleanValue();
            long millis = TimeUnit.MINUTES.toMillis(((Long) this.e.get(ee.dn)).longValue());
            if (this.k == null || System.currentTimeMillis() - this.k.getTime() >= millis) {
                ((EventServiceImpl) this.e.getEventService()).a("resumed", false);
                if (zBooleanValue) {
                    this.k = new Date();
                }
            }
            if (!zBooleanValue) {
                this.k = new Date();
            }
            this.e.a().a("app_paused_and_resumed");
            this.h.set(true);
        }
        this.f.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f.clear();
    }

    static void safedk_ec_clinit_92abec9761f2659c7d7dce14f81ddbe7() {
        a = new String[]{"paused", "saved_instance_state"};
        b = new String[]{"paused", "saved_instance_state", "stopped", Constants.ParametersKeys.VIDEO_STATUS_STARTED};
        c = new String[]{"paused", "stopped", "saved_instance_state", Constants.ParametersKeys.VIDEO_STATUS_STARTED};
        d = new String[]{"saved_instance_state", "paused", "stopped", Constants.ParametersKeys.VIDEO_STATUS_STARTED};
    }

    public void a() {
        this.i.set(true);
    }

    void a(Context context) {
        if (context == null || !ae.c() || !((Boolean) this.e.get(ee.dl)).booleanValue() || this.g.getAndSet(true)) {
            return;
        }
        Application application = (Application) (context instanceof Application ? context : context.getApplicationContext());
        ed edVar = new ed(this);
        if (edVar != null) {
            application.registerActivityLifecycleCallbacks(edVar);
        }
    }

    public void b() {
        this.i.set(false);
    }

    boolean c() {
        return this.g.get();
    }

    boolean d() {
        return this.h.getAndSet(false);
    }
}
