package com.google.ads.interactivemedia.v3.api;

import android.content.Context;
import android.net.Uri;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.obf.gj;
import com.google.obf.gp;
import com.google.obf.gt;
import com.google.obf.gu;
import com.google.obf.gz;
import com.google.obf.hg;
import com.google.obf.hh;
import com.google.obf.hq;
import com.google.obf.hs;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class ImaSdkFactory {
    private static ImaSdkFactory instance;

    private ImaSdkFactory() {
    }

    public static ImaSdkFactory getInstance() {
        if (instance == null) {
            instance = new ImaSdkFactory();
        }
        return instance;
    }

    public ImaSdkSettings createImaSdkSettings() {
        return new hh();
    }

    public AdsLoader createAdsLoader(Context context) {
        return createAdsLoader(context, createImaSdkSettings());
    }

    public AdsLoader createAdsLoader(Context context, ImaSdkSettings imaSdkSettings) {
        Uri uri = hg.b;
        if (imaSdkSettings != null && imaSdkSettings.isDebugMode()) {
            uri = hg.c;
        }
        return new gp(context, uri, imaSdkSettings);
    }

    private AdsLoader createAdsLoader(Context context, ImaSdkSettings imaSdkSettings, TestingConfiguration testingConfiguration) {
        Uri uri = hg.b;
        if (imaSdkSettings != null && imaSdkSettings.isDebugMode()) {
            uri = hg.c;
        }
        return createAdsLoader(context, uri, imaSdkSettings, testingConfiguration);
    }

    private AdsLoader createAdsLoader(Context context, Uri uri, ImaSdkSettings imaSdkSettings, TestingConfiguration testingConfiguration) {
        gp gpVar = new gp(context, uri, imaSdkSettings, testingConfiguration);
        gpVar.a();
        return gpVar;
    }

    public AdDisplayContainer createAdDisplayContainer() {
        return new gj();
    }

    public StreamDisplayContainer createStreamDisplayContainer() {
        return new hq();
    }

    public AdsRenderingSettings createAdsRenderingSettings() {
        return new gt();
    }

    public AdsRequest createAdsRequest() {
        return new gu();
    }

    public StreamRequest createLiveStreamRequest(String str, String str2, StreamDisplayContainer streamDisplayContainer) {
        hs hsVar = new hs();
        hsVar.a(str);
        hsVar.d(str2);
        hsVar.a(streamDisplayContainer);
        return hsVar;
    }

    public StreamRequest createVodStreamRequest(String str, String str2, String str3, StreamDisplayContainer streamDisplayContainer) {
        hs hsVar = new hs();
        hsVar.b(str);
        hsVar.c(str2);
        hsVar.d(str3);
        hsVar.a(streamDisplayContainer);
        return hsVar;
    }

    public CompanionAdSlot createCompanionAdSlot() {
        return new gz();
    }
}
