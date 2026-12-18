package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Build;
import com.safedk.android.internal.special.SpecialsBridge;
import com.tapjoy.FiveRocksIntegration;
import com.tapjoy.TJAdUnit;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJEarnedCurrencyListener;
import com.tapjoy.TJEventOptimizer;
import com.tapjoy.TJGetCurrencyBalanceListener;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TJSetUserIDListener;
import com.tapjoy.TJSpendCurrencyListener;
import com.tapjoy.TJVideoListener;
import com.tapjoy.TapjoyAppSettings;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyException;
import com.tapjoy.TapjoyIntegrationException;
import com.tapjoy.TapjoyLog;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class dv extends du {
    private boolean b = false;
    private String c = "";
    private TJCurrency d = null;
    private TapjoyCache e = null;

    dv() {
    }

    @Override // com.tapjoy.internal.du
    public final String b() {
        return "11.12.1";
    }

    @Override // com.tapjoy.internal.du
    public final void a(boolean z) {
        TapjoyLog.setDebugEnabled(z);
    }

    @Override // com.tapjoy.internal.du
    public final boolean a(Context context, String str) {
        return a(context, str, (Hashtable) null, (TJConnectListener) null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[Catch: all -> 0x006e, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x000d, B:8:0x001b, B:10:0x0022, B:12:0x0032, B:15:0x0037, B:16:0x003a, B:18:0x0046, B:20:0x004e, B:35:0x008a, B:37:0x0096, B:41:0x00a2, B:42:0x00a6, B:23:0x0058, B:25:0x006a, B:31:0x0072, B:33:0x0084), top: B:44:0x0005, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0032 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x000d, B:8:0x001b, B:10:0x0022, B:12:0x0032, B:15:0x0037, B:16:0x003a, B:18:0x0046, B:20:0x004e, B:35:0x008a, B:37:0x0096, B:41:0x00a2, B:42:0x00a6, B:23:0x0058, B:25:0x006a, B:31:0x0072, B:33:0x0084), top: B:44:0x0005, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x000d, B:8:0x001b, B:10:0x0022, B:12:0x0032, B:15:0x0037, B:16:0x003a, B:18:0x0046, B:20:0x004e, B:35:0x008a, B:37:0x0096, B:41:0x00a2, B:42:0x00a6, B:23:0x0058, B:25:0x006a, B:31:0x0072, B:33:0x0084), top: B:44:0x0005, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x004e A[Catch: all -> 0x006e, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x000d, B:8:0x001b, B:10:0x0022, B:12:0x0032, B:15:0x0037, B:16:0x003a, B:18:0x0046, B:20:0x004e, B:35:0x008a, B:37:0x0096, B:41:0x00a2, B:42:0x00a6, B:23:0x0058, B:25:0x006a, B:31:0x0072, B:33:0x0084), top: B:44:0x0005, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2 A[Catch: all -> 0x006e, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x000d, B:8:0x001b, B:10:0x0022, B:12:0x0032, B:15:0x0037, B:16:0x003a, B:18:0x0046, B:20:0x004e, B:35:0x008a, B:37:0x0096, B:41:0x00a2, B:42:0x00a6, B:23:0x0058, B:25:0x006a, B:31:0x0072, B:33:0x0084), top: B:44:0x0005, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x000d, B:8:0x001b, B:10:0x0022, B:12:0x0032, B:15:0x0037, B:16:0x003a, B:18:0x0046, B:20:0x004e, B:35:0x008a, B:37:0x0096, B:41:0x00a2, B:42:0x00a6, B:23:0x0058, B:25:0x006a, B:31:0x0072, B:33:0x0084), top: B:44:0x0005, inners: #3 }] */
    @Override // com.tapjoy.internal.du
    public synchronized boolean a(final Context context, String str, Hashtable hashtable, final TJConnectListener tJConnectListener) {
        String strValueOf;
        boolean z = false;
        synchronized (this) {
            if (hashtable != null) {
                Object objHashtableGet = SpecialsBridge.hashtableGet(hashtable, TapjoyConnectFlag.ENABLE_LOGGING);
                if (objHashtableGet != null) {
                    TapjoyLog.setDebugEnabled("true".equals(objHashtableGet.toString()));
                }
                TapjoyConnectCore.setSDKType("event");
                if (context == null) {
                    TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The application context is NULL"));
                    if (tJConnectListener != null) {
                        tJConnectListener.onConnectFailure();
                    }
                } else {
                    FiveRocksIntegration.a();
                    try {
                        TapjoyAppSettings.init(context);
                        TapjoyConnectCore.requestTapjoyConnect(context, str, hashtable, new TJConnectListener() { // from class: com.tapjoy.internal.dv.1
                            @Override // com.tapjoy.TJConnectListener
                            public final void onConnectSuccess() {
                                dv.this.d = new TJCurrency(context);
                                dv.this.e = new TapjoyCache(context);
                                try {
                                    TJEventOptimizer.init(context);
                                    dv.this.a = true;
                                    if (tJConnectListener != null) {
                                        tJConnectListener.onConnectSuccess();
                                    }
                                } catch (InterruptedException e) {
                                    onConnectFailure();
                                } catch (RuntimeException e2) {
                                    TapjoyLog.w("TapjoyAPI", e2.getMessage());
                                    onConnectFailure();
                                }
                            }

                            @Override // com.tapjoy.TJConnectListener
                            public final void onConnectFailure() {
                                if (tJConnectListener != null) {
                                    tJConnectListener.onConnectFailure();
                                }
                            }
                        });
                        this.b = true;
                        if (Build.VERSION.SDK_INT < 14) {
                            TapjoyLog.i("TapjoyAPI", "Automatic session tracking is not available on this device.");
                        } else {
                            if (hashtable != null && (strValueOf = String.valueOf(SpecialsBridge.hashtableGet(hashtable, TapjoyConnectFlag.DISABLE_AUTOMATIC_SESSION_TRACKING))) != null && strValueOf.equalsIgnoreCase("true")) {
                                z = true;
                            }
                            if (!z) {
                                eo.a(context);
                            } else {
                                TapjoyLog.i("TapjoyAPI", "Automatic session tracking is disabled.");
                            }
                        }
                        z = true;
                    } catch (TapjoyIntegrationException e) {
                        TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e.getMessage()));
                        if (tJConnectListener != null) {
                            tJConnectListener.onConnectFailure();
                        }
                    } catch (TapjoyException e2) {
                        TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e2.getMessage()));
                        if (tJConnectListener != null) {
                            tJConnectListener.onConnectFailure();
                        }
                    }
                }
            } else {
                TapjoyConnectCore.setSDKType("event");
                if (context == null) {
                    TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The application context is NULL"));
                    if (tJConnectListener != null) {
                        tJConnectListener.onConnectFailure();
                    }
                } else {
                    FiveRocksIntegration.a();
                    TapjoyAppSettings.init(context);
                    TapjoyConnectCore.requestTapjoyConnect(context, str, hashtable, new TJConnectListener() { // from class: com.tapjoy.internal.dv.1
                        @Override // com.tapjoy.TJConnectListener
                        public final void onConnectSuccess() {
                            dv.this.d = new TJCurrency(context);
                            dv.this.e = new TapjoyCache(context);
                            try {
                                TJEventOptimizer.init(context);
                                dv.this.a = true;
                                if (tJConnectListener != null) {
                                    tJConnectListener.onConnectSuccess();
                                }
                            } catch (InterruptedException e3) {
                                onConnectFailure();
                            } catch (RuntimeException e4) {
                                TapjoyLog.w("TapjoyAPI", e4.getMessage());
                                onConnectFailure();
                            }
                        }

                        @Override // com.tapjoy.TJConnectListener
                        public final void onConnectFailure() {
                            if (tJConnectListener != null) {
                                tJConnectListener.onConnectFailure();
                            }
                        }
                    });
                    this.b = true;
                    if (Build.VERSION.SDK_INT < 14) {
                        TapjoyLog.i("TapjoyAPI", "Automatic session tracking is not available on this device.");
                    } else {
                        if (hashtable != null) {
                            z = true;
                        }
                        if (!z) {
                            eo.a(context);
                        } else {
                            TapjoyLog.i("TapjoyAPI", "Automatic session tracking is disabled.");
                        }
                    }
                    z = true;
                }
            }
            throw th;
        }
        return z;
    }

    @Override // com.tapjoy.internal.du
    public final TJPlacement a(String str, TJPlacementListener tJPlacementListener) {
        return TJPlacementManager.a(str, "", "", tJPlacementListener);
    }

    @Override // com.tapjoy.internal.du
    public final void a(Activity activity) {
        if (activity != null) {
            d.a(activity);
        } else {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "Cannot set activity to NULL"));
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(float f) {
        if (i("setCurrencyMultiplier")) {
            TapjoyConnectCore.getInstance().setCurrencyMultiplier(f);
        }
    }

    @Override // com.tapjoy.internal.du
    public final float c() {
        if (i("getCurrencyMultiplier")) {
            return TapjoyConnectCore.getInstance().getCurrencyMultiplier();
        }
        return 1.0f;
    }

    @Override // com.tapjoy.internal.du
    public final void e(String str) {
        if (h("actionComplete")) {
            TapjoyConnectCore.getInstance().actionComplete(str);
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        if (this.d != null && h("getCurrencyBalance")) {
            this.d.getCurrencyBalance(tJGetCurrencyBalanceListener);
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(int i, TJSpendCurrencyListener tJSpendCurrencyListener) {
        if (this.d != null && h("spendCurrency")) {
            this.d.spendCurrency(i, tJSpendCurrencyListener);
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(int i, TJAwardCurrencyListener tJAwardCurrencyListener) {
        if (this.d != null && h("awardCurrency")) {
            this.d.awardCurrency(i, tJAwardCurrencyListener);
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(TJEarnedCurrencyListener tJEarnedCurrencyListener) {
        if (this.d != null && h("setEarnedCurrencyListener")) {
            this.d.setEarnedCurrencyListener(tJEarnedCurrencyListener);
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(TJVideoListener tJVideoListener) {
        if (i("setVideoListener")) {
            TJAdUnit.publisherVideoListener = tJVideoListener;
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2, String str3, String str4) {
        fp.a(str, str2, str3, str4);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2) {
        fp.a(str, null, null, str2);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str) {
        fp.a(null, str, null, null, 0L);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, long j) {
        fp.a(null, str, null, null, j);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2, long j) {
        fp.a(str, str2, null, null, j);
    }

    @Override // com.tapjoy.internal.du
    public final void b(String str, String str2, String str3, String str4) {
        fp.a(str, str2, str3, str4, 0L);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2, String str3, String str4, long j) {
        fp.a(str, str2, str3, str4, j);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2, String str3, String str4, String str5, long j) {
        fp.a(str, str2, str3, str4, str5, j, null, 0L, null, 0L);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2) {
        fp.a(str, str2, str3, str4, str5, j, str6, j2, null, 0L);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2, String str7, long j3) {
        fp.a(str, str2, str3, str4, str5, j, str6, j2, str7, j3);
    }

    @Override // com.tapjoy.internal.du
    public final void d() {
        if (i("startSession")) {
            if (Build.VERSION.SDK_INT >= 14) {
                eo.a();
            }
            TapjoyConnectCore.getInstance().appResume();
            fp.a();
        }
    }

    @Override // com.tapjoy.internal.du
    public final void e() {
        if (i("endSession")) {
            if (Build.VERSION.SDK_INT >= 14) {
                eo.a();
            }
            gb.a().n = false;
            TapjoyConnectCore.getInstance().appPause();
            fp.b();
        }
    }

    @Override // com.tapjoy.internal.du
    public final void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 14) {
            eo.a();
        }
        gb.a().n = true;
        fp.a(activity);
    }

    @Override // com.tapjoy.internal.du
    public final void c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 14) {
            eo.a();
        }
        fp.b(activity);
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, TJSetUserIDListener tJSetUserIDListener) {
        if (i("setUserID")) {
            TapjoyConnectCore.setUserID(str, tJSetUserIDListener);
            gb gbVarA = gb.a();
            if (!gbVarA.c("setUserId")) {
                return;
            }
            gbVarA.f.b(fw.a(str));
            return;
        }
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(this.c);
        }
    }

    @Override // com.tapjoy.internal.du
    public final Set f() {
        return gb.a().c();
    }

    @Override // com.tapjoy.internal.du
    public final void a(Set set) {
        gb.a().a(set);
    }

    @Override // com.tapjoy.internal.du
    public final void g() {
        gb.a().a((Set) null);
    }

    @Override // com.tapjoy.internal.du
    public final void c(String str) {
        if (!ct.c(str)) {
            gb gbVarA = gb.a();
            Set setC = gbVarA.c();
            if (setC.add(str)) {
                gbVarA.a(setC);
            }
        }
    }

    @Override // com.tapjoy.internal.du
    public final void d(String str) {
        if (!ct.c(str)) {
            gb gbVarA = gb.a();
            Set setC = gbVarA.c();
            if (setC.remove(str)) {
                gbVarA.a(setC);
            }
        }
    }

    @Override // com.tapjoy.internal.du
    public final boolean h() {
        gb gbVarA = gb.a();
        if (!gbVarA.c("isPushNotificationDisabled")) {
            return false;
        }
        boolean zF = gbVarA.f.f();
        fy.a("isPushNotificationDisabled = {}", Boolean.valueOf(zF));
        return zF;
    }

    @Override // com.tapjoy.internal.du
    public final void b(boolean z) {
        String str;
        Object objValueOf;
        Object[] objArr;
        Object[] objArr2;
        String strB;
        char c = 0;
        gb gbVarA = gb.a();
        if (!gbVarA.c("setPushNotificationDisabled")) {
            return;
        }
        boolean zA = gbVarA.f.a(z);
        if (zA) {
            Object[] objArr3 = new Object[1];
            objValueOf = Boolean.valueOf(z);
            objArr = objArr3;
            objArr2 = objArr3;
            str = "setPushNotificationDisabled({}) called";
        } else {
            str = "setPushNotificationDisabled({}) called, but it is already {}";
            Object[] objArr4 = new Object[2];
            objArr4[0] = Boolean.valueOf(z);
            if (z) {
                objValueOf = "disabled";
                c = 1;
                objArr = objArr4;
                objArr2 = objArr4;
            } else {
                objValueOf = "enabled";
                c = 1;
                objArr = objArr4;
                objArr2 = objArr4;
            }
        }
        objArr[c] = objValueOf;
        fy.a(str, objArr2);
        if (!zA || !gbVarA.k || ct.c(gbVarA.d)) {
            return;
        }
        if (gbVarA.o != null) {
            strB = null;
        } else {
            gd gdVarB = gd.b(gbVarA.e);
            strB = ct.b(gdVarB.b.b(gdVarB.a));
        }
        gbVarA.a(strB);
    }

    @Override // com.tapjoy.internal.du
    public final boolean i() {
        return this.a;
    }

    @Override // com.tapjoy.internal.du
    public final String g(String str) {
        if (h("getSupportURL")) {
            return TapjoyConnectCore.getSupportURL(str);
        }
        return null;
    }

    private boolean h(String str) {
        if (this.a) {
            return true;
        }
        TapjoyLog.w("TapjoyAPI", "Can not call " + str + " because Tapjoy SDK has not successfully connected.");
        return false;
    }

    private boolean i(String str) {
        if (this.b) {
            return true;
        }
        this.c = "Can not call " + str + " because Tapjoy SDK is not initialized.";
        TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, this.c));
        return false;
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2, double d, String str3) {
        String strA;
        String strA2;
        gb gbVarA = gb.a();
        if (gbVarA.b("trackPurchase") && (strA = fw.a(str, "trackPurchase", "productId")) != null && (strA2 = fw.a(str2, "trackPurchase", "currencyCode")) != null) {
            if (strA2.length() != 3) {
                fy.a("trackPurchase", "currencyCode", "invalid currency code");
            } else {
                gbVarA.g.a(strA, strA2.toUpperCase(Locale.US), d, (String) null, (String) null, fw.b(str3));
                fy.a("trackPurchase called");
            }
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(String str, String str2, String str3, String str4, Map map) {
        gb gbVarA = gb.a();
        if (gbVarA.b("trackEvent") && !ct.c(str2)) {
            LinkedHashMap linkedHashMapB = cx.b();
            if (map != null && map.size() > 0) {
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    if (key != null) {
                        if (key instanceof String) {
                            String strA = fw.a((String) key, "trackEvent", "key in values map");
                            if (strA != null) {
                                Object value = entry.getValue();
                                if (value instanceof Number) {
                                    linkedHashMapB.put(strA, Long.valueOf(((Number) value).longValue()));
                                } else {
                                    fy.a("trackEvent", "value in values map", "must be a long");
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        if (!fy.a) {
                            return;
                        }
                        ac.a("Tapjoy", "{}: {} must not be null", "trackEvent", "key in values map");
                        return;
                    }
                }
            }
            gbVarA.g.a(str, str2, str3, str4, linkedHashMapB);
            fy.a("trackEvent category:{}, name:{}, p1:{}, p2:{}, values:{} called", str, str2, str3, str4, linkedHashMapB);
        }
    }

    @Override // com.tapjoy.internal.du
    public final void a(int i) {
        gb gbVarA = gb.a();
        if (!gbVarA.c("setUserLevel")) {
            return;
        }
        fy.a("setUserLevel({}) called", Integer.valueOf(i));
        gbVarA.f.a(i >= 0 ? Integer.valueOf(i) : null);
    }

    @Override // com.tapjoy.internal.du
    public final void b(int i) {
        gb gbVarA = gb.a();
        if (!gbVarA.c("setUserFriendCount")) {
            return;
        }
        fy.a("setUserFriendCount({}) called", Integer.valueOf(i));
        gbVarA.f.b(i >= 0 ? Integer.valueOf(i) : null);
    }

    @Override // com.tapjoy.internal.du
    public final void b(String str) {
        gb gbVarA = gb.a();
        if (!gbVarA.c("setAppDataVersion")) {
            return;
        }
        gbVarA.f.a(fw.a(str));
    }

    @Override // com.tapjoy.internal.du
    public final void a(int i, String str) {
        gb gbVarA = gb.a();
        if (!gbVarA.c("setUserCohortVariable")) {
            return;
        }
        boolean z = i > 0 && i <= 5;
        if (fy.a && !z) {
            fy.b("setCohortVariable: variableIndex is out of range");
        }
        if (!z) {
            return;
        }
        fy.a("setUserCohortVariable({}, {}) called", Integer.valueOf(i), str);
        gbVarA.f.a(i, fw.a(str));
    }

    @Override // com.tapjoy.internal.du
    public final void f(String str) {
        gb gbVarA = gb.a();
        fy.a("setGcmSender({}) called", str);
        gbVarA.d = ct.a(str);
        gbVarA.b();
    }

    @Override // com.tapjoy.internal.du
    public final void a(GLSurfaceView gLSurfaceView) {
        gb.a();
        gb.a(gLSurfaceView);
    }
}
