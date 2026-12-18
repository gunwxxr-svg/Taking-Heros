package com.smaato.soma.internal.vast;

import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public class CompanionAd {
    private String companionClickThrough;
    private Vector<String> events = new Vector<>();
    private String hTMLResource;
    private int height;
    private String staticResource;
    private int width;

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

    public String getStaticResource() {
        return this.staticResource;
    }

    public void setStaticResource(String staticResource) {
        this.staticResource = staticResource;
    }

    public Vector<String> getEvents() {
        return this.events;
    }

    public void setEvents(Vector<String> events) {
        this.events = events;
    }

    public String getCompanionClickThrough() {
        return this.companionClickThrough;
    }

    public void setCompanionClickThrough(String companionClickThrough) {
        this.companionClickThrough = companionClickThrough;
    }

    public void setHTMLResource(String hTMLResource) {
        this.hTMLResource = hTMLResource;
    }

    public String getHTMLResource() {
        return this.hTMLResource;
    }
}
