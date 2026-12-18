package com.soomla.traceback.i;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.AdListener;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.EventExpander;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.JsContext;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.OnValueReceivedListener;
import com.soomla.traceback.SoomlaTraceback;
import com.soomla.traceback.UidReadyCallback;
import com.soomla.traceback.UserAdActionsCallback;
import com.soomla.traceback.ViewFilter;
import com.soomla.traceback.i.v.AnonymousClass1;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class s extends SoomlaTraceback {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static s f1573;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private v f1574 = new v();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/s;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/s;-><clinit>()V");
            safedk_s_clinit_bebbec0157ae614f362ec19304a8d255();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/s;-><clinit>()V");
        }
    }

    static void safedk_s_clinit_bebbec0157ae614f362ec19304a8d255() {
        f1573 = null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static s m1210() {
        synchronized (s.class) {
            if (f1573 == null) {
                f1573 = new s();
            }
        }
        return f1573;
    }

    private s() {
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initialize(Application application, String str, String str2) {
        this.f1574.m1333(application, str, str2, false);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initialize(Application application, String str, String str2, boolean z) {
        this.f1574.m1333(application, str, str2, z);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initialize(Activity activity, String str, String str2) {
        this.f1574.m1362(activity, str, str2, false);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initialize(Activity activity, String str, String str2, boolean z) {
        this.f1574.m1362(activity, str, str2, z);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initializeWithoutGAIDCollection(Application application, String str, String str2) {
        this.f1574.m1340(application, str, str2);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initializeWithoutGAIDCollection(Application application, String str, String str2, boolean z) {
        this.f1574.m1363(application, str, str2, z);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initializeWithoutGAIDCollection(Activity activity, String str, String str2) {
        this.f1574.m1361(activity, str, str2);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initializeWithoutGAIDCollection(Activity activity, String str, String str2, boolean z) {
        this.f1574.m1332(activity, str, str2, z);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initializeWithAutoUserId(Application application, String str) {
        this.f1574.m1350(application, str, false);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initializeWithAutoUserId(Application application, String str, boolean z) {
        this.f1574.m1350(application, str, z);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initializeWithAutoUserId(Activity activity, String str) {
        this.f1574.m1349(activity, str, false);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void initializeWithAutoUserId(Activity activity, String str, boolean z) {
        this.f1574.m1349(activity, str, z);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public synchronized void shutdown() {
        this.f1574.m1331();
    }

    @Deprecated
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final synchronized boolean m1229() {
        return this.f1574.m1367();
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void setUserConsent(boolean z) {
        this.f1574.m1337(z);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void getGAIDWithFallbackAsync(Context context, UidReadyCallback uidReadyCallback) {
        SoomlaThreadBridge.threadStart(new Thread(this.f1574.new AnonymousClass1(context, uidReadyCallback)));
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void setUserId(String str) {
        this.f1574.m1355(str);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void addTags(List<String> list) {
        this.f1574.m1365(list);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void removeTags(List<String> list) {
        this.f1574.m1345(list);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void setAdListener(AdListener adListener) {
        this.f1574.m1351(adListener);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void getUserAdActions(UserAdActionsCallback userAdActionsCallback) {
        this.f1574.m1353(userAdActionsCallback);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void overrideCountryCode(String str) {
        this.f1574.m1342(str);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void onInAppPurchaseCompleted(String str, double d, String str2) {
        this.f1574.m1356(str, d, str2);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void onCrossPromotionAdDisplayed(Object obj, Advertising.AdType adType, String str) {
        this.f1574.m1354(obj, adType, str);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void onCrossPromotionAdClicked(Object obj, Advertising.AdType adType, String str) {
        this.f1574.m1334(obj, adType, str);
    }

    @Override // com.soomla.traceback.SoomlaTraceback
    public void onCrossPromotionAdClosed(Object obj, Advertising.AdType adType, String str) {
        this.f1574.m1323(obj, adType, str);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final String m1220(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        return this.f1574.m1339(str, str2, onValueReceivedListener);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final String m1224(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        return this.f1574.m1330(str, str2, onValueReceivedListener);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final JsContext m1214(String str) {
        return this.f1574.m1328(str);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final <T> ObjectField<T> m1219(Field field, Object obj) {
        return this.f1574.m1329(field, obj);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final <T> ObjectField<T> m1215(Object obj, ObjectFieldChecker objectFieldChecker, FieldGetter fieldGetter, List<String> list, int i, boolean z) {
        return this.f1574.m1338(obj, objectFieldChecker, fieldGetter, list, i, z);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1226(JSONObject jSONObject) {
        this.f1574.m1358(jSONObject);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1223(JSONObject jSONObject, EventExpander eventExpander) {
        this.f1574.m1359(jSONObject, eventExpander);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1213(JSONObject jSONObject) {
        this.f1574.m1336(jSONObject);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1217(JSONObject jSONObject) {
        this.f1574.m1326(jSONObject);
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1231(JSONObject jSONObject) {
        this.f1574.m1346(jSONObject);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1222(JSONObject jSONObject) {
        this.f1574.m1366(jSONObject);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1227(JSONObject jSONObject, ViewFilter viewFilter) {
        this.f1574.m1360(jSONObject, viewFilter);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final void m1211(JSONObject jSONObject) {
        this.f1574.m1322(jSONObject);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1216(FrameListener frameListener) {
        this.f1574.m1341(frameListener);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1221(FrameListener frameListener) {
        this.f1574.m1352(frameListener);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1212(String str) {
        this.f1574.m1324(str);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1225(String str) {
        this.f1574.m1364(str);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1228(boolean z) {
        this.f1574.m1327(z);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final boolean m1218() {
        return this.f1574.m1347();
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final JSONObject m1230() {
        return this.f1574.m1348();
    }
}
