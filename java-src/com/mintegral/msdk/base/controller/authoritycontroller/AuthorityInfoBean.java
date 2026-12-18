package com.mintegral.msdk.base.controller.authoritycontroller;

import com.mintegral.msdk.MIntegralConstans;

/* JADX INFO: loaded from: classes4.dex */
public class AuthorityInfoBean {
    public int getAuthGenDataStatus() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GENERAL_DATA).equals("")) {
            return 1;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GENERAL_DATA));
    }

    public int getAuthDeviceIdStatus() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_DEVICE_ID).equals("")) {
            return 1;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_DEVICE_ID));
    }

    public int getAuthGpsStatus() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GPS).equals("")) {
            return 1;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GPS));
    }

    public int getAuthImeiAndMacStatus() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITYIMEIMAC).equals("")) {
            return 1;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITYIMEIMAC));
    }

    public int getAuthAndroidIdStatus() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_ANDROID_ID).equals("")) {
            return 1;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_ANDROID_ID));
    }

    public int getAuthAppListStatus() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APPLIST).equals("")) {
            return 1;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APPLIST));
    }

    public int getAuthAppDownloadStatus() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_DOWNLOAD).equals("")) {
            return 1;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_DOWNLOAD));
    }

    public int getAuthAppProgressStatus() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_PROGRESS).equals("")) {
            return 1;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_PROGRESS));
    }

    protected final AuthorityInfoBean a(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GENERAL_DATA, String.valueOf(i));
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_DEVICE_ID, String.valueOf(i));
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GPS, String.valueOf(i));
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITYIMEIMAC, String.valueOf(i));
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_ANDROID_ID, String.valueOf(i));
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APPLIST, String.valueOf(i));
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_DOWNLOAD, String.valueOf(i));
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_PROGRESS, String.valueOf(i));
        return this;
    }

    protected final AuthorityInfoBean b(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GENERAL_DATA, String.valueOf(i));
        return this;
    }

    protected final AuthorityInfoBean c(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_DEVICE_ID, String.valueOf(i));
        return this;
    }

    protected final AuthorityInfoBean d(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GPS, String.valueOf(i));
        return this;
    }

    protected final AuthorityInfoBean e(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITYIMEIMAC, String.valueOf(i));
        return this;
    }

    protected final AuthorityInfoBean f(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_ANDROID_ID, String.valueOf(i));
        return this;
    }

    protected final AuthorityInfoBean g(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APPLIST, String.valueOf(i));
        return this;
    }

    protected final AuthorityInfoBean h(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_DOWNLOAD, String.valueOf(i));
        return this;
    }

    protected final AuthorityInfoBean i(int i) {
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_PROGRESS, String.valueOf(i));
        return this;
    }
}
