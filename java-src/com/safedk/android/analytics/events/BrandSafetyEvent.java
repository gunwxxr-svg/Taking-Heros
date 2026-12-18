package com.safedk.android.analytics.events;

import android.text.TextUtils;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import com.safedk.android.analytics.brandsafety.i;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OptionalDataException;
import java.io.Serializable;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BrandSafetyEvent extends StatsEvent implements Serializable {
    private static final String H = "BrandSafetyEvent";
    private static final String I = "optionalName";
    public static final String a = "hash";
    public static final String b = "adType";
    public static final String c = "imagesTaken";
    public static final String d = "clicks";
    public static final String e = "clickUrl";
    public static final String f = "count";
    public static final String g = "isInternalBrowser";
    public static final String h = "fileSize";
    public static final String i = "maxUniformPixel";
    public static final String j = "shouldTakeSecondScreenshot";
    public static final String k = "isBannerTouched";
    public static final String l = "foregroundActivityName";
    public static final String m = "impressionId";
    public static final String n = "didDeviceOrientationChanged";
    public static final String o = "screenWidth";
    public static final String p = "screenHeight";
    public static final String q = "viewWidth";
    public static final String r = "viewHeight";
    public static final String s = "hierarchyCount";
    private static final long serialVersionUID = 0;
    public static final String t = "webViewAddress";
    private String J;
    private int K;
    private String L;
    private int M;
    private int N;
    private String O;
    private boolean P;
    private int Q;
    private int R;
    private boolean S;
    private String T;
    private boolean U;
    private transient JSONObject V;
    private boolean W;
    private boolean X;
    private final String Y;
    private final String Z;
    private final String aa;
    private int ab;
    private int ac;
    private int ad;
    private int ae;
    private int af;
    private String ag;

    public BrandSafetyEvent(String sdk, String hashValue, String type, boolean clicked, String clickUrl, boolean shouldReportImpression, String foregroundActivityName, String md5, String aggregatorKey) {
        this(sdk, hashValue, type, 0, clicked, clickUrl, null, false, 0, 0, 0L, false, false, shouldReportImpression, foregroundActivityName, md5, aggregatorKey, 0, 0, 0, 0, 0, "", false);
    }

    public BrandSafetyEvent(String sdk, String hashValue, String type, int imagesTaken, boolean clicked, String clickUrl, c creativeInfo, boolean isInternalBrowser, int fileSize, int maxUniformPixel, long timestamp, boolean shouldTakeSecondPicture, boolean isBannerTouched, boolean shouldReportImpression, String foregroundActivityName, String impressionMd5, String aggregatorKey, int screenWidth, int screenHeight, int viewWidth, int viewHeight, int hierarchyCount, String webViewAddress, boolean orientationChanged) {
        super(sdk, StatsCollector.EventType.BrandSafety);
        this.S = false;
        this.U = false;
        this.W = false;
        this.X = false;
        this.ab = 0;
        this.ac = 0;
        this.ad = 0;
        this.ae = 0;
        this.af = 0;
        this.ag = "";
        this.C = SafeDK.getInstance().c(this.B);
        if (timestamp > 0) {
            this.F = g.b(timestamp);
        }
        this.J = hashValue;
        this.L = type;
        Logger.d(H, "creative info: " + creativeInfo);
        if (creativeInfo != null) {
            if (creativeInfo.j().equals(sdk)) {
                Logger.d(H, "creative info sdk is equal to event SDK");
                this.T = creativeInfo.d();
                this.V = creativeInfo.a();
                if (clickUrl == null) {
                    Logger.d(H, "self click url is null, setting creative info click url");
                    clickUrl = creativeInfo.h();
                }
            } else {
                Logger.d(H, "creative info sdk != sdk.");
                Logger.d(H, "creative info sdk: " + creativeInfo.j());
                Logger.d(H, "sdk: " + sdk);
            }
        }
        String clickUrl2 = i.b(clickUrl);
        this.O = clickUrl2;
        this.N = clicked ? 1 : 0;
        this.K = shouldReportImpression ? 1 : 0;
        this.M = imagesTaken;
        this.P = isInternalBrowser;
        this.Q = fileSize;
        this.R = maxUniformPixel;
        if (clickUrl2 != null && !clickUrl2.isEmpty() && clicked) {
            i.a().a(clickUrl2, hashValue);
        }
        this.W = shouldTakeSecondPicture;
        this.X = isBannerTouched;
        this.Y = foregroundActivityName;
        this.Z = impressionMd5;
        this.aa = aggregatorKey;
        this.S = orientationChanged;
        this.ab = screenWidth;
        this.ac = screenHeight;
        this.ad = viewWidth;
        this.ae = viewHeight;
        this.af = hierarchyCount;
        this.ag = webViewAddress;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.BrandSafety;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return this.Z;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
        this.K = ((BrandSafetyEvent) statsEvent).K + this.K;
        this.N = ((BrandSafetyEvent) statsEvent).N + this.N;
        JSONObject jSONObject = ((BrandSafetyEvent) statsEvent).V;
        if (jSONObject != null) {
            this.V = jSONObject;
            this.T = ((BrandSafetyEvent) statsEvent).T;
        }
        String str = ((BrandSafetyEvent) statsEvent).J;
        if (!TextUtils.isEmpty(str)) {
            this.J = str;
            this.R = ((BrandSafetyEvent) statsEvent).R;
            this.Q = ((BrandSafetyEvent) statsEvent).Q;
            this.M = ((BrandSafetyEvent) statsEvent).M;
        }
        String str2 = ((BrandSafetyEvent) statsEvent).O;
        if (!TextUtils.isEmpty(str2)) {
            this.O = str2;
        }
        long jF = statsEvent.f();
        if (jF != 0 && jF < this.F) {
            this.F = jF;
        }
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObject;
        JSONException jSONException;
        try {
            JSONObject jSONObjectC = super.c();
            try {
                if (!TextUtils.isEmpty(this.J)) {
                    jSONObjectC.put(a, this.J);
                }
                jSONObjectC.put(b, this.L);
                if (this.M > 0) {
                    jSONObjectC.put(c, this.M);
                }
                jSONObjectC.put("count", this.K);
                jSONObjectC.put(d, this.N);
                if (!TextUtils.isEmpty(this.O)) {
                    jSONObjectC.put(e, this.O);
                }
                if (this.V != null) {
                    Iterator<String> itKeys = this.V.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectC.put(next, this.V.get(next));
                    }
                }
                jSONObjectC.put(g, this.P);
                jSONObjectC.put(h, this.Q);
                jSONObjectC.put(i, this.R);
                if (this.W) {
                    jSONObjectC.put(j, this.W);
                }
                if (this.X) {
                    jSONObjectC.put(k, true);
                }
                if (!TextUtils.isEmpty(this.Y)) {
                    jSONObjectC.put(l, this.Y);
                }
                jSONObjectC.put(m, this.Z);
                if (!TextUtils.isEmpty(this.aa)) {
                    jSONObjectC.put(I, this.aa);
                }
                jSONObjectC.put(n, this.S);
                if (BrandSafetyUtils.AdType.NATIVE.name().equals(this.L)) {
                    jSONObjectC.put(o, this.ab);
                    jSONObjectC.put(p, this.ac);
                    jSONObjectC.put(q, this.ad);
                    jSONObjectC.put(r, this.ae);
                    jSONObjectC.put(s, this.af);
                    jSONObjectC.put(t, this.ag);
                }
                return jSONObjectC;
            } catch (JSONException e2) {
                jSONObject = jSONObjectC;
                jSONException = e2;
                Logger.e(H, "Failed to create JSON for event", jSONException);
                return jSONObject;
            }
        } catch (JSONException e3) {
            jSONObject = null;
            jSONException = e3;
        }
    }

    private String a(String str) {
        String string = null;
        try {
            if (str != null) {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(CommonMD5.TAG);
                    messageDigest.update(str.getBytes());
                    string = new BigInteger(1, messageDigest.digest()).toString(16);
                } catch (NoSuchAlgorithmException e2) {
                    Logger.e(H, "Failed to get hash value", e2);
                }
            }
        } catch (Throwable th) {
        }
        return string;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        if (this.V != null) {
            objectOutputStream.writeObject(this.V.toString());
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        try {
            try {
                this.V = new JSONObject((String) objectInputStream.readObject());
            } catch (JSONException e2) {
            }
        } catch (OptionalDataException e3) {
        }
    }

    public String toString() {
        return String.format("type: %s, impression md5: %s, timestamp: %d, sdk: %s, count: %d, clicks: %d, md5Impressions: %s, aggregatorKey: %s", this.L, this.Z, Long.valueOf(this.F), this.B, Integer.valueOf(this.K), Integer.valueOf(this.N), this.Z, this.aa);
    }
}
