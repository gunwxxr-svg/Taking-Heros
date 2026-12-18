package com.google.obf;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hi extends ImageView implements View.OnClickListener {
    private final CompanionData a;
    private final hk b;
    private final String c;
    private final List<CompanionAdSlot.ClickListener> d;

    public hi(Context context, hk hkVar, CompanionData companionData, String str, List<CompanionAdSlot.ClickListener> list) {
        super(context);
        this.b = hkVar;
        this.a = companionData;
        this.c = str;
        this.d = list;
        setOnClickListener(this);
    }

    public static void safedk_CompanionAdSlot$ClickListener_onCompanionAdClick_8c545a9096b371bcd404458cb414906b(CompanionAdSlot.ClickListener p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot$ClickListener;->onCompanionAdClick()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot$ClickListener;->onCompanionAdClick()V");
            p0.onCompanionAdClick();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot$ClickListener;->onCompanionAdClick()V");
        }
    }

    public static String safedk_CompanionData_clickThroughUrl_db9279541d47f03324e6c35ea61cacb7(CompanionData p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->clickThroughUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->clickThroughUrl()Ljava/lang/String;");
        String strClickThroughUrl = p0.clickThroughUrl();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->clickThroughUrl()Ljava/lang/String;");
        return strClickThroughUrl;
    }

    public static String safedk_CompanionData_companionId_571845ffe572a66469e1a699eb95587d(CompanionData p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->companionId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->companionId()Ljava/lang/String;");
        String strCompanionId = p0.companionId();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->companionId()Ljava/lang/String;");
        return strCompanionId;
    }

    Bitmap a(String str) throws IOException {
        return BitmapFactory.decodeStream(new URL(str).openConnection().getInputStream());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.obf.hi$1] */
    public void a() {
        new AsyncTask<Void, Void, Bitmap>() { // from class: com.google.obf.hi.1
            Exception a = null;

            public static String safedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b(CompanionData p0) {
                Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->src()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->src()Ljava/lang/String;");
                String strSrc = p0.src();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->src()Ljava/lang/String;");
                return strSrc;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Bitmap doInBackground(Void... voidArr) {
                try {
                    return hi.this.a(safedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b(hi.this.a));
                } catch (IOException e) {
                    this.a = e;
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Bitmap bitmap) {
                if (bitmap == null) {
                    String strSafedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b = safedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b(hi.this.a);
                    String strValueOf = String.valueOf(this.a);
                    Log.e("IMASDK", new StringBuilder(String.valueOf(strSafedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b).length() + 33 + String.valueOf(strValueOf).length()).append("Loading image companion ").append(strSafedk_CompanionData_src_957e52a7ae2d0195e3f1f4740767090b).append(" failed: ").append(strValueOf).toString());
                } else {
                    hi.this.b();
                    hi.this.setImageBitmap(bitmap);
                }
            }
        }.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.b.a(safedk_CompanionData_companionId_571845ffe572a66469e1a699eb95587d(this.a), this.c);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Iterator<CompanionAdSlot.ClickListener> it = this.d.iterator();
        while (it.hasNext()) {
            safedk_CompanionAdSlot$ClickListener_onCompanionAdClick_8c545a9096b371bcd404458cb414906b(it.next());
        }
        this.b.d(safedk_CompanionData_clickThroughUrl_db9279541d47f03324e6c35ea61cacb7(this.a));
    }
}
