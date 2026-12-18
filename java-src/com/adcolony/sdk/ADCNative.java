package com.adcolony.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class ADCNative {
    static ADCNative lock;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ADCNative;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ADCNative;-><clinit>()V");
            safedk_ADCNative_clinit_8755ef0031835d753b8f4fc6fc496642();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ADCNative;-><clinit>()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void EventTracker__logEvent(long j, byte[] bArr);

    static native void nativeCreateSceneController(int i, int i2);

    static native void nativeCreateTexture(int i, int i2, int i3, String str, ByteBuffer byteBuffer, int i4, int i5, int i6, int i7);

    static native void nativeDeleteSceneController(int i, int i2);

    static native void nativeHelloWorld();

    static native boolean nativeIsArm();

    static native boolean nativeNeonSupported();

    static native void nativeRender(int i, int i2, int i3, int i4);

    ADCNative() {
    }

    static void safedk_ADCNative_clinit_8755ef0031835d753b8f4fc6fc496642() {
        lock = new ADCNative();
    }

    static void Logger__logNative(String[] parameters) {
        a.b(parameters);
    }

    static void EventTracker__logEvent(final JSONObject payload) {
        final ADCVMModule aDCVMModule = (ADCVMModule) com.adcolony.sdk.a.a().q().e().get(1);
        if (aDCVMModule == null || l.C().equals("")) {
            AdColonyEventTracker.a(payload);
            return;
        }
        ExecutorService executorServiceE = aDCVMModule.e();
        if (executorServiceE != null) {
            executorServiceE.submit(new Runnable() { // from class: com.adcolony.sdk.ADCNative.1
                @Override // java.lang.Runnable
                public void run() {
                    long jD = aDCVMModule.d();
                    ADCNative.a(payload);
                    ADCNative.EventTracker__logEvent(jD, ("ADC3__EventTracker__logEvent(" + payload.toString() + ")").getBytes(Charset.forName("UTF-8")));
                }
            });
        } else {
            new aa.a().a("ExecutorService is null.").a(aa.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(JSONObject jSONObject) {
        JSONObject jSONObjectF = y.f(jSONObject, "payload");
        if (ADCVMModule.a) {
            y.a(jSONObjectF, TapjoyConstants.TJC_API_KEY, "bb2cf0647ba654d7228dd3f9405bbc6a");
        } else {
            y.a(jSONObjectF, TapjoyConstants.TJC_API_KEY, l.C());
        }
        try {
            jSONObject.remove("payload");
            jSONObject.put("payload", jSONObjectF);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private static class a {
        static int a;
        static int b;
        static int c;
        static int d;
        static int e;

        static {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ADCNative$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ADCNative$a;-><clinit>()V");
                safedk_ADCNative$a_clinit_a2c81d2fbea59b1f1397dbcd5dee7fcb();
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/ADCNative$a;-><clinit>()V");
            }
        }

        private a() {
        }

        static void safedk_ADCNative$a_clinit_a2c81d2fbea59b1f1397dbcd5dee7fcb() {
            a = 4;
            b = 0;
            c = 1;
            d = 2;
            e = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(String[] strArr) {
            if (strArr != null && strArr.length == a) {
                ac.a(Integer.parseInt(strArr[b]), Integer.parseInt(strArr[c]), strArr[d], Boolean.parseBoolean(strArr[e]));
            }
        }
    }
}
