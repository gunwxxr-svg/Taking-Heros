package com.tapjoy.internal;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TapjoyConnectCore;
import java.util.Observer;

/* JADX INFO: loaded from: classes2.dex */
public final class fa extends gm {
    private final fc b = new fc() { // from class: com.tapjoy.internal.fa.1
        @Override // com.tapjoy.internal.fc
        protected final /* synthetic */ TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Object obj) {
            gm.a aVar = (gm.a) obj;
            TJPlacement tJPlacementCreatePlacement = TJPlacementManager.createPlacement(TapjoyConnectCore.getContext(), aVar.b, false, tJPlacementListener);
            tJPlacementCreatePlacement.pushId = aVar.a;
            return tJPlacementCreatePlacement;
        }

        @Override // com.tapjoy.internal.fc
        protected final /* bridge */ /* synthetic */ String a(Object obj) {
            gm.a aVar = (gm.a) obj;
            if (aVar != null) {
                return aVar.b;
            }
            return null;
        }

        @Override // com.tapjoy.internal.fc
        protected final /* synthetic */ fc.a b(Object obj) {
            gm.a aVar = (gm.a) obj;
            return new fc.a(aVar, aVar.d);
        }

        @Override // com.tapjoy.internal.fc
        protected final boolean a() {
            return true;
        }

        @Override // com.tapjoy.internal.fc
        protected final boolean a(Observer observer) {
            if (TapjoyConnectCore.isViewOpen()) {
                TJPlacementManager.dismissContentShowing(true);
            }
            return super.a(observer);
        }
    };

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fa;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/fa;-><clinit>()V");
            safedk_fa_clinit_304a914f6846dbda419451a5dfd784f3();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/fa;-><clinit>()V");
        }
    }

    static void safedk_fa_clinit_304a914f6846dbda419451a5dfd784f3() {
        gm.a(new fa());
    }

    public static void a() {
    }

    private fa() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.gm
    public final boolean b() {
        return this.b.b != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.gm
    public final void a(gm.a aVar) {
        this.b.c(aVar);
    }
}
