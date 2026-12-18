package com.tapjoy;

import com.tapjoy.internal.ct;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class TJPlacementData implements Serializable {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private int f;
    private String g;
    private String h;
    private int i;
    private boolean j;
    private String k;
    private boolean l;
    private String m;
    private String n;
    private boolean o;
    private boolean p;

    public TJPlacementData(String key, String url) {
        this.o = true;
        this.p = false;
        setKey(key);
        updateUrl(url);
        setPlacementType("app");
    }

    public TJPlacementData(String baseUrl, String httpResponse, String callbackID) {
        this.o = true;
        this.p = false;
        setBaseURL(baseUrl);
        setHttpResponse(httpResponse);
        this.m = callbackID;
        this.o = false;
        setPlacementType("app");
    }

    public void resetPlacementRequestData() {
        setHttpResponse(null);
        setHttpStatusCode(0);
        setRedirectURL(null);
        setHasProgressSpinner(false);
        setPrerenderingRequested(false);
        setPreloadDisabled(false);
        setContentViewId(null);
    }

    public String getCallbackID() {
        return this.m;
    }

    public boolean isBaseActivity() {
        return this.o;
    }

    public void setKey(String key) {
        this.a = key;
    }

    public void setBaseURL(String baseURL) {
        this.c = baseURL;
    }

    public void setMediationURL(String mediationURL) {
        this.d = mediationURL;
    }

    public void setHttpResponse(String httpResponse) {
        this.e = httpResponse;
    }

    public void setHttpStatusCode(int httpStatusCode) {
        this.f = httpStatusCode;
    }

    public void setPlacementName(String placementName) {
        this.g = placementName;
    }

    public void setPlacementType(String placementType) {
        this.h = placementType;
    }

    public void setViewType(int viewType) {
        this.i = viewType;
    }

    public void setRedirectURL(String redirectURL) {
        this.k = redirectURL;
    }

    public void setHasProgressSpinner(boolean hasProgressSpinner) {
        this.j = hasProgressSpinner;
    }

    public void setContentViewId(String contentViewId) {
        this.n = contentViewId;
    }

    public String getUrl() {
        return this.b;
    }

    public String getKey() {
        return this.a;
    }

    public String getBaseURL() {
        return this.c;
    }

    public String getMediationURL() {
        return this.d;
    }

    public String getHttpResponse() {
        return this.e;
    }

    public int getHttpStatusCode() {
        return this.f;
    }

    public String getPlacementName() {
        return this.g;
    }

    public String getPlacementType() {
        return this.h;
    }

    public int getViewType() {
        return this.i;
    }

    public String getRedirectURL() {
        return this.k;
    }

    public String getContentViewId() {
        return this.n;
    }

    public boolean hasProgressSpinner() {
        return this.j;
    }

    public void setPreloadDisabled(boolean value) {
        this.p = value;
    }

    public boolean isPreloadDisabled() {
        return this.p;
    }

    public boolean isPrerenderingRequested() {
        return this.l;
    }

    public void setPrerenderingRequested(boolean prerenderingRequested) {
        this.l = prerenderingRequested;
    }

    public void updateUrl(String url) {
        this.b = url;
        if (!ct.c(url)) {
            setBaseURL(url.substring(0, url.indexOf(47, url.indexOf("//") + 3)));
        }
    }
}
