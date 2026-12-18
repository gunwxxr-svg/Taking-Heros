package com.smaato.soma.mediation;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MediationNetworkInfo {
    private String adunitid;
    private String appid;
    private String className;
    private String clickUrl;
    private String impressionUrl;
    private String methodName;
    private String name;
    private int priority;
    private int width = 0;
    private int height = 0;
    private Map<String, String> serverBundle = new HashMap();

    public Map<String, String> getServerBundle() {
        return this.serverBundle;
    }

    public void setServerBundle(Map<String, String> serverBundle) {
        this.serverBundle = serverBundle;
    }

    public String getClassName() {
        return this.className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getMethodName() {
        return this.methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return this.priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getImpressionUrl() {
        return this.impressionUrl;
    }

    public void setImpressionUrl(String impressionUrl) {
        this.impressionUrl = impressionUrl;
    }

    public String getClickUrl() {
        return this.clickUrl;
    }

    public void setClickUrl(String clickUrl) {
        this.clickUrl = clickUrl;
    }

    public String getAdunitid() {
        return this.adunitid;
    }

    public void setAdunitid(String adunitid) {
        this.adunitid = adunitid;
    }

    public String getAppid() {
        return this.appid;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }
}
