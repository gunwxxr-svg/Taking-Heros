package com.outfit7.ads.models;

/* JADX INFO: loaded from: classes4.dex */
public class DynamicAdParams {
    public boolean isO7Provider;
    private boolean isS2S;
    private String name;
    private String params;
    private String s2sTemplateName;

    public DynamicAdParams(String name) {
        this(name, null);
    }

    public DynamicAdParams(String name, String params) {
        this.isS2S = false;
        this.isO7Provider = false;
        this.name = name;
        this.params = params;
    }

    public DynamicAdParams(String name, String s2sTemplateName, String params) {
        this.isS2S = false;
        this.isO7Provider = false;
        this.isS2S = true;
        this.name = name;
        this.s2sTemplateName = s2sTemplateName;
        this.params = params;
    }

    public String getName() {
        return this.name;
    }

    public String getParams() {
        return this.params;
    }

    public boolean isS2S() {
        return this.isS2S;
    }

    public String getS2sTemplateName() {
        return this.s2sTemplateName;
    }

    public String toString() {
        return "DynamicAdParams(name: " + this.name + ", params: " + this.params + ")@" + hashCode();
    }
}
