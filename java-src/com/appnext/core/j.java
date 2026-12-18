package com.appnext.core;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: classes2.dex */
public class j extends q {
    String bj;
    String bk;
    String bl;
    String bm;
    String bn;
    ResultReceiver bo;
    String dq;
    String dr;
    String guid;

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public j() {
    }

    public j(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ResultReceiver resultReceiver) {
        this.bj = str;
        this.bk = str2;
        this.guid = str3;
        this.bl = str4;
        this.bm = str5;
        this.bo = resultReceiver;
        this.bn = str6;
        this.dq = str7;
        this.dr = str8;
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ResultReceiver resultReceiver) {
        this.bj = str;
        this.bk = str2;
        this.guid = str3;
        this.bl = str4;
        this.bm = str5;
        this.bo = resultReceiver;
        this.bn = str6;
        this.dq = str7;
        this.dr = str8;
    }

    @Override // com.appnext.core.q
    protected void a(Intent intent) {
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "added_info", AdsService.ADD_PACK);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "package", this.bj);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "link", this.bk);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, TapjoyConstants.TJC_GUID, this.guid);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "bannerid", this.bl);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "placementid", this.bm);
        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "receiver", this.bo);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "vid", this.bn);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "tid", this.dq);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "auid", this.dr);
    }

    @Override // com.appnext.core.q
    public void d(Context context) {
        super.d(context);
        this.bo = null;
    }
}
