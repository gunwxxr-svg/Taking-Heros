package com.p002iqzone.android.nativeads;

/* JADX INFO: loaded from: classes2.dex */
public class NativeAdAssets {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final Runnable i;
    private final Runnable j;
    private final boolean k;

    public NativeAdAssets(String title, String text, String callToAction, String callToActionText, String iconImageURL, String mainImageURL, String privacyInformationIconImageURL, String privacyInformationIconClickThroughUrl, Runnable clickRunnable, Runnable privacyRunnable, boolean isVideo) {
        this.k = isVideo;
        this.i = clickRunnable;
        this.j = privacyRunnable;
        this.h = mainImageURL;
        this.g = callToActionText;
        this.a = title;
        this.b = text;
        this.c = callToAction;
        this.d = iconImageURL;
        this.e = privacyInformationIconImageURL;
        this.f = privacyInformationIconClickThroughUrl;
    }

    public boolean isVideo() {
        return this.k;
    }

    public Runnable getClickRunnable() {
        return this.i;
    }

    public Runnable getPrivacyRunnable() {
        return this.j;
    }

    public String getMainImageURL() {
        return this.h;
    }

    public String getCallToActionText() {
        return this.g;
    }

    public String getTitle() {
        return this.a;
    }

    public String getText() {
        return this.b;
    }

    public String getCallToAction() {
        return this.c;
    }

    public String getIconImageURL() {
        return this.d;
    }

    public String getPrivacyInformationIconImageURL() {
        return this.e;
    }

    public String getPrivacyInformationIconClickThroughUrl() {
        return this.f;
    }
}
