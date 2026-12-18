package com.mintegral.msdk.base.fragment;

import android.support.v4.app.Fragment;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class BaseFragment extends Fragment {
    /* JADX WARN: Illegal instructions before constructor call */
    public BaseFragment() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/fragment/BaseFragment;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/fragment/BaseFragment;-><init>()V");
    }

    public static boolean c() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/fragment/BaseFragment;->c()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/fragment/BaseFragment;->c()Z");
        boolean zSafedk_BaseFragment_c_127e158cc02b010b7874fc7a30e52ada = safedk_BaseFragment_c_127e158cc02b010b7874fc7a30e52ada();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/fragment/BaseFragment;->c()Z");
        return zSafedk_BaseFragment_c_127e158cc02b010b7874fc7a30e52ada;
    }

    private BaseFragment(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/fragment/BaseFragment;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/fragment/BaseFragment;-><init>()V")) {
        }
    }

    public static boolean safedk_BaseFragment_c_127e158cc02b010b7874fc7a30e52ada() {
        return false;
    }
}
