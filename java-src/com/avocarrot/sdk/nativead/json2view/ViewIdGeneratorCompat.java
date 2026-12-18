package com.avocarrot.sdk.nativead.json2view;

import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
final class ViewIdGeneratorCompat {

    @NonNull
    private static final ViewIdGeneratorCompatImpl IMPL = null;

    /* JADX INFO: loaded from: classes3.dex */
    private interface ViewIdGeneratorCompatImpl {
        int generateViewId();
    }

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/ViewIdGeneratorCompat;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/ViewIdGeneratorCompat;-><clinit>()V");
            safedk_ViewIdGeneratorCompat_clinit_f7011d16fa5a5b54e7200fd1ca18d4db();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/ViewIdGeneratorCompat;-><clinit>()V");
        }
    }

    static void safedk_ViewIdGeneratorCompat_clinit_f7011d16fa5a5b54e7200fd1ca18d4db() {
        if (Build.VERSION.SDK_INT >= 17) {
            IMPL = new JellyBeanMr1ViewIdGeneratorCompatImpl();
        } else {
            IMPL = new BaseViewIdGeneratorCompat();
        }
    }

    private ViewIdGeneratorCompat() {
    }

    static int generateViewId() {
        return IMPL.generateViewId();
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class BaseViewIdGeneratorCompat implements ViewIdGeneratorCompatImpl {

        @NonNull
        private static final AtomicInteger ID = null;

        static {
            Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/ViewIdGeneratorCompat$BaseViewIdGeneratorCompat;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.avocarrot")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/ViewIdGeneratorCompat$BaseViewIdGeneratorCompat;-><clinit>()V");
                safedk_ViewIdGeneratorCompat$BaseViewIdGeneratorCompat_clinit_95d31392f860e2c19d76e951772adc16();
                startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/ViewIdGeneratorCompat$BaseViewIdGeneratorCompat;-><clinit>()V");
            }
        }

        private BaseViewIdGeneratorCompat() {
        }

        static void safedk_ViewIdGeneratorCompat$BaseViewIdGeneratorCompat_clinit_95d31392f860e2c19d76e951772adc16() {
            ID = new AtomicInteger(1);
        }

        @Override // com.avocarrot.sdk.nativead.json2view.ViewIdGeneratorCompat.ViewIdGeneratorCompatImpl
        public int generateViewId() {
            int result;
            int newValue;
            do {
                result = ID.get();
                newValue = result + 1;
                if (newValue > 16777215) {
                    newValue = 1;
                }
            } while (!ID.compareAndSet(result, newValue));
            return result;
        }
    }

    @RequiresApi(api = 17)
    private static final class JellyBeanMr1ViewIdGeneratorCompatImpl implements ViewIdGeneratorCompatImpl {
        private JellyBeanMr1ViewIdGeneratorCompatImpl() {
        }

        @Override // com.avocarrot.sdk.nativead.json2view.ViewIdGeneratorCompat.ViewIdGeneratorCompatImpl
        public int generateViewId() {
            return View.generateViewId();
        }
    }
}
