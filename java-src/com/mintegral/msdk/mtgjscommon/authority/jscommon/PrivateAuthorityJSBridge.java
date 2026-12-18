package com.mintegral.msdk.mtgjscommon.authority.jscommon;

import android.text.TextUtils;
import android.util.Base64;
import com.mintegral.msdk.base.controller.authoritycontroller.a;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityActivity;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.mtgjscommon.windvane.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class PrivateAuthorityJSBridge extends i {
    private static final String TAG = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/jscommon/PrivateAuthorityJSBridge;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/authority/jscommon/PrivateAuthorityJSBridge;-><clinit>()V");
            safedk_PrivateAuthorityJSBridge_clinit_b1401ad06f3e30e10a0084c98764164d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/authority/jscommon/PrivateAuthorityJSBridge;-><clinit>()V");
        }
    }

    static void safedk_PrivateAuthorityJSBridge_clinit_b1401ad06f3e30e10a0084c98764164d() {
        TAG = PrivateAuthorityJSBridge.class.getName();
    }

    public void getPrivateAuthorityStatus(Object obj, String str) {
        a.a();
        String strC = a.c();
        h.a(TAG, "GET authorityStatusString:" + strC);
        g.a();
        g.a(obj, TextUtils.isEmpty(strC) ? "" : Base64.encodeToString(strC.getBytes(), 2));
    }

    public void setPrivateAuthorityStatus(Object obj, String str) {
        h.a(TAG, "SET authorityStatusString:" + str);
        try {
            if (TextUtils.isEmpty(str)) {
                finishActivity(obj);
            } else {
                a.a().b(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        } finally {
            finishActivity(obj);
        }
    }

    private void finishActivity(Object obj) {
        h.a(TAG, "close activity" + this.mContext);
        if (this.mContext instanceof MTGAuthorityActivity) {
            ((MTGAuthorityActivity) this.mContext).finish();
        }
    }
}
