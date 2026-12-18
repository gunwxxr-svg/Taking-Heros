package com.mintegral.msdk.interstitial.jscommon;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mintegral.msdk.base.b.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.interstitial.b.a;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.mtgjscommon.windvane.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class interstitial extends i {
    private static final String a = null;
    private Object b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/interstitial/jscommon/interstitial;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/interstitial/jscommon/interstitial;-><clinit>()V");
            safedk_interstitial_clinit_727d8f18d964edc97f59ce8836e6dda2();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/interstitial/jscommon/interstitial;-><clinit>()V");
        }
    }

    static void safedk_interstitial_clinit_727d8f18d964edc97f59ce8836e6dda2() {
        a = interstitial.class.getName();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a7 -> B:78:0x0074). Please report as a decompilation issue!!! */
    public void getInfo(Object obj, String str) {
        MTGInterstitialActivity mTGInterstitialActivity;
        try {
            h.b(a, "======前端调用 getInfo() 获取campaign数据 params:" + str);
            this.b = obj;
            if (this.mContext == null) {
                h.d(a, "getInfo() context 为空 return");
                b();
                return;
            }
            int iA = a(this.mContext);
            String strC = c();
            if (TextUtils.isEmpty(strC)) {
                h.d(a, "getInfo() unitid is null");
                b();
                return;
            }
            h.b(a, "getInfo() mCurrentCallState:" + iA + " unitid:" + strC);
            if (iA == 1) {
                try {
                    h.b(a, "instersGetInfo hideLoading");
                    try {
                        if (this.mContext != null && a(this.mContext) == 1) {
                            try {
                                MTGInterstitialActivity mTGInterstitialActivity2 = (MTGInterstitialActivity) this.mContext;
                                if (mTGInterstitialActivity2 != null) {
                                    mTGInterstitialActivity2.hideLoading();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        if (this.mContext != null && a(this.mContext) == 1 && (mTGInterstitialActivity = (MTGInterstitialActivity) this.mContext) != null) {
                            mTGInterstitialActivity.showWebView();
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    if (this.mContext == null) {
                        h.b(a, "instersGetInfo context 为空 通知前端没有数据");
                        b();
                        return;
                    }
                    if (a(this.mContext) != 1) {
                        h.d(a, "instersGetInfo mCurrentCallState!=INTERSTITIAL_CALL");
                        b();
                        return;
                    }
                    if (this.mContext instanceof MTGInterstitialActivity) {
                        ((MTGInterstitialActivity) this.mContext).mIsMtgPage = true;
                        h.b(a, "set mIsMtgPage true");
                    }
                    final String strC2 = c();
                    if (TextUtils.isEmpty(strC2)) {
                        h.d(a, "instersGetInfo unitid is null");
                        b();
                        return;
                    }
                    final List<CampaignEx> listA = a(strC2);
                    h.b(a, "instersGetInfo 开始从缓存里取数据");
                    if (listA != null) {
                        h.d(a, "instersGetInfo 从缓存里取到的数据 不为空 size：" + listA.size());
                        String strA = a(listA);
                        if (TextUtils.isEmpty(strA)) {
                            h.d(a, "instersGetInfo campListJson is null return");
                            b();
                            return;
                        }
                        g.a();
                        g.a(obj, strA);
                        a(strC2, listA);
                        try {
                            if (!TextUtils.isEmpty(strC2) && listA != null && listA.size() != 0) {
                                MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.interstitial.jscommon.interstitial.2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i = 0;
                                        while (true) {
                                            int i2 = i;
                                            if (i2 < listA.size()) {
                                                CampaignEx campaignEx = (CampaignEx) listA.get(i2);
                                                if (campaignEx != null) {
                                                    l.a(com.mintegral.msdk.base.b.i.a(interstitial.this.mContext)).b(campaignEx.getId());
                                                    h.b(interstitial.a, "======更新frequence：" + campaignEx.getId() + " sUnitId:" + strC2);
                                                }
                                                i = i2 + 1;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }));
                            }
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        try {
                            MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.interstitial.jscommon.interstitial.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    h.b(interstitial.a, "清除本地的InterstitialCampaign集合");
                                    a aVarA = a.a();
                                    if (aVarA != null) {
                                        aVarA.a(listA, strC2);
                                    }
                                }
                            }));
                            return;
                        } catch (Exception e5) {
                            e5.printStackTrace();
                            return;
                        }
                    }
                    b();
                } catch (Exception e6) {
                    e6.printStackTrace();
                    b();
                }
            }
        } catch (Exception e7) {
            e7.printStackTrace();
            b();
        }
    }

    public void install(Object obj, String str) {
        try {
            h.b(a, "======前端调用 install()  params:" + str);
            if (this.mContext == null) {
                h.d(a, "install() context 为空 return");
            } else {
                h.b(a, "install() 开始tracking跳转");
                if (this.mContext instanceof MTGInterstitialActivity) {
                    ((MTGInterstitialActivity) this.mContext).clickTracking();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void b() {
        try {
            h.b(a, "通知h5 没有数据");
            g.a();
            g.a(this.b, "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static List<CampaignEx> a(String str) {
        try {
            if (TextUtils.isEmpty(str) || a.a() == null) {
                return null;
            }
            return a.a().a(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String a(List<CampaignEx> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            JSONArray camplistToJson = CampaignEx.parseCamplistToJson(list);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("campaignList", camplistToJson);
            String string = jSONObject.toString();
            h.b(a, "===========campListJson:" + string);
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            return Base64.encodeToString(string.getBytes(), 2);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    public List<String> getExcludeIdList(String str) {
        ArrayList arrayList;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strOptString = new JSONObject(str).optString("exclude_ids");
            if (TextUtils.isEmpty(strOptString)) {
                arrayList = null;
            } else {
                JSONArray jSONArray = new JSONArray(strOptString);
                if (jSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            if (!TextUtils.isEmpty(jSONArray.optString(i))) {
                                arrayList.add(jSONArray.optString(i));
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                        }
                    }
                } else {
                    arrayList = null;
                }
            }
            return arrayList;
        } catch (Exception e2) {
            e = e2;
            arrayList = null;
        }
        e.printStackTrace();
        return arrayList;
    }

    private static int a(Context context) {
        if (context == null || !(context instanceof MTGInterstitialActivity)) {
            return -1;
        }
        return 1;
    }

    private String c() {
        MTGInterstitialActivity mTGInterstitialActivity;
        try {
            if (this.mContext == null) {
                return null;
            }
            if (a(this.mContext) == 1) {
                try {
                    if (this.mContext != null && (this.mContext instanceof MTGInterstitialActivity) && (mTGInterstitialActivity = (MTGInterstitialActivity) this.mContext) != null) {
                        return mTGInterstitialActivity.mUnitid;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    private static void a(String str, List<CampaignEx> list) {
        try {
            if (!TextUtils.isEmpty(str) && list != null && list.size() != 0) {
                int i = 0;
                while (true) {
                    int i2 = i;
                    if (i2 < list.size()) {
                        CampaignEx campaignEx = list.get(i2);
                        if (campaignEx != null) {
                            h.b(a, "======更新displayid：" + campaignEx.getId());
                            com.mintegral.msdk.interstitial.c.a.a(str, campaignEx.getId());
                        }
                        i = i2 + 1;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
