package com.appnext.appnextsdk.API;

import android.util.Log;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes2.dex */
public class AppnextAdRequest extends com.appnext.core.b {
    private String category;
    private int count;
    private int maxVideoLength;
    private int minVideoLength;
    private String postback;

    public AppnextAdRequest() {
        this.postback = "";
        this.count = 1;
        this.category = "";
        this.maxVideoLength = 0;
        this.minVideoLength = 0;
    }

    AppnextAdRequest(AppnextAdRequest appnextAdRequest) {
        this.postback = "";
        this.count = 1;
        this.category = "";
        this.maxVideoLength = 0;
        this.minVideoLength = 0;
        this.postback = appnextAdRequest.postback;
        this.count = appnextAdRequest.count;
        this.category = appnextAdRequest.category;
        this.maxVideoLength = appnextAdRequest.maxVideoLength;
        this.minVideoLength = appnextAdRequest.minVideoLength;
    }

    public AppnextAdRequest setPostback(String str) {
        String strEncode;
        if (str == null) {
            str = "";
        }
        try {
            strEncode = URLEncoder.encode(str, "UTF-8");
        } catch (Throwable th) {
            Log.e("appnext native ads SDK", "postback text encoding error, please check your parameters.");
            strEncode = "";
        }
        this.postback = strEncode;
        return this;
    }

    public AppnextAdRequest setCategory(String str) {
        String strEncode;
        if (str == null) {
            str = "";
        }
        try {
            strEncode = URLEncoder.encode(str, "UTF-8");
        } catch (Throwable th) {
            Log.e("appnext native ads SDK", "categoty text encoding error, please check your parameters.");
            strEncode = "";
        }
        this.category = strEncode;
        return this;
    }

    public AppnextAdRequest setCount(int i) {
        if (i < 1) {
            i = 1;
        }
        this.count = i;
        return this;
    }

    public String getPostback() {
        return this.postback;
    }

    public int getCount() {
        return this.count;
    }

    public String getCategory() {
        return this.category;
    }

    public int getMaxVideoLength() {
        return this.maxVideoLength;
    }

    public AppnextAdRequest setMaxVideoLength(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Max Length must be higher than 0");
        }
        if (getMinVideoLength() > 0 && i < getMinVideoLength()) {
            throw new IllegalArgumentException("Max Length cannot be lower than min length");
        }
        this.maxVideoLength = i;
        return this;
    }

    public int getMinVideoLength() {
        return this.minVideoLength;
    }

    public AppnextAdRequest setMinVideoLength(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Min Length must be higher than 0");
        }
        if (getMaxVideoLength() > 0 && i > getMaxVideoLength()) {
            throw new IllegalArgumentException("Min Length cannot be higher than max length");
        }
        this.minVideoLength = i;
        return this;
    }
}
