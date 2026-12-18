package com.mintegral.msdk.nativex.view.mtgfullview;

import android.content.Context;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: FullViewFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends c {
    private static volatile a b;
    private WeakReference<Context> a;

    public static a a(Context context) {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a(context);
                }
            }
        }
        return b;
    }

    private a(Context context) {
        this.a = new WeakReference<>(context);
    }

    public final <T extends View> T a(int i) {
        BaseView mIntegralFullView;
        Context context = this.a.get();
        if (context == null) {
            return null;
        }
        switch (AnonymousClass1.a[i - 1]) {
            case 1:
                mIntegralFullView = new MIntegralTopFullView(context);
                break;
            case 2:
                mIntegralFullView = new MIntegralFullView(context);
                break;
            default:
                mIntegralFullView = null;
                break;
        }
        if (mIntegralFullView != null) {
            mIntegralFullView.setStytle$64568c2d(i);
            return mIntegralFullView;
        }
        return mIntegralFullView;
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.nativex.view.mtgfullview.a$1, reason: invalid class name */
    /* JADX INFO: compiled from: FullViewFactory.java */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/a$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/a$1;-><clinit>()V");
                safedk_a$1_clinit_5aa2be55b4b2c6f22e766928396b7023();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/a$1;-><clinit>()V");
            }
        }

        static void safedk_a$1_clinit_5aa2be55b4b2c6f22e766928396b7023() {
            a = new int[BaseView.a.a().length];
            try {
                a[BaseView.a.a - 1] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[BaseView.a.b - 1] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }
}
