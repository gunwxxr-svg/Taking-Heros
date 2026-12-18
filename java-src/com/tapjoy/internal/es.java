package com.tapjoy.internal;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class es extends fv implements Observer {
    private boolean d;
    private final Map b = new HashMap();
    private final el c = new el();
    private final fc e = new fc() { // from class: com.tapjoy.internal.es.1
        @Override // com.tapjoy.internal.fc
        protected final boolean a() {
            return super.a() && !gm.c();
        }

        @Override // com.tapjoy.internal.fc
        protected final /* bridge */ /* synthetic */ String a(Object obj) {
            return "AppLaunch";
        }

        @Override // com.tapjoy.internal.fc
        protected final /* synthetic */ TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Object obj) {
            return TJPlacementManager.createPlacement(context, "AppLaunch", true, tJPlacementListener);
        }
    };

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/es;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/es;-><clinit>()V");
            safedk_es_clinit_27bede35a57ce823b7555529ca343be6();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/es;-><clinit>()V");
        }
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Set safedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getCategories()Ljava/util/Set;");
        return p0 == null ? (Set) DexBridge.generateEmptyObject("Ljava/util/Set;") : p0.getCategories();
    }

    public static ComponentName safedk_Intent_getComponent_915b5744a6fceadf82691a04cbcfc509(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;");
        return p0 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.getComponent();
    }

    static void safedk_es_clinit_27bede35a57ce823b7555529ca343be6() {
        fv.a = new es();
    }

    public static void a() {
    }

    private es() {
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object data) {
        ev.a aVar = ev.d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    /* JADX WARN: Code duplicated, block: B:8:0x000e  */
    @Override // com.tapjoy.internal.fv
    public final void a(Activity activity) {
        Intent intent;
        boolean z;
        ComponentName componentNameSafedk_Intent_getComponent_915b5744a6fceadf82691a04cbcfc509;
        if (activity == null) {
            if (!this.d && this.c.a()) {
                this.e.c(null);
            }
        } else {
            int taskId = activity.getTaskId();
            if (taskId == -1 || (intent = activity.getIntent()) == null) {
                z = false;
            } else {
                Set setSafedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae = safedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae(intent);
                if ((setSafedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae != null && setSafedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae.contains("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent))) && (componentNameSafedk_Intent_getComponent_915b5744a6fceadf82691a04cbcfc509 = safedk_Intent_getComponent_915b5744a6fceadf82691a04cbcfc509(intent)) != null) {
                    Integer num = (Integer) this.b.put(componentNameSafedk_Intent_getComponent_915b5744a6fceadf82691a04cbcfc509.getClassName(), Integer.valueOf(taskId));
                    z = num == null || num.intValue() != taskId;
                } else {
                    z = false;
                }
            }
            if (z) {
                this.e.c(null);
            } else if (!this.d) {
                this.e.c(null);
            }
        }
        this.d = true;
    }
}
