package com.appnext.core;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Configuration implements Serializable {
    private static final long serialVersionUID = 1;
    public Boolean mute;
    public String categories = "";
    public String postback = "";
    public int maxVideoLength = 0;
    public int minVideoLength = 0;
    public String orientation = Ad.ORIENTATION_DEFAULT;

    protected abstract AbstractC0332r ai();

    public Configuration() {
        ai().a(null);
    }

    public void setCategories(String str) {
        String strEncode = str == null ? "" : str;
        try {
            if (strEncode.equals(URLDecoder.decode(strEncode, "UTF-8"))) {
                strEncode = URLEncoder.encode(strEncode, "UTF-8");
            }
        } catch (Throwable th) {
            strEncode = "";
        }
        this.categories = strEncode;
    }

    public void setPostback(String str) {
        String strEncode = str == null ? "" : str;
        try {
            if (strEncode.equals(URLDecoder.decode(strEncode, "UTF-8"))) {
                strEncode = URLEncoder.encode(strEncode, "UTF-8");
            }
        } catch (UnsupportedEncodingException e) {
            strEncode = "";
        }
        this.postback = strEncode;
    }

    public void setMute(boolean z) {
        this.mute = Boolean.valueOf(z);
    }

    public String getCategories() {
        return this.categories;
    }

    public String getPostback() {
        return this.postback;
    }

    public boolean getMute() {
        return this.mute == null ? Boolean.parseBoolean(ai().get("mute")) : this.mute.booleanValue();
    }

    public String getOrientation() {
        return this.orientation;
    }

    public void setOrientation(String str) {
        if (str == null) {
            throw new IllegalArgumentException("orientation type");
        }
        if (str.equals(Ad.ORIENTATION_AUTO) || str.equals(Ad.ORIENTATION_DEFAULT) || str.equals("landscape") || str.equals("portrait")) {
            this.orientation = str;
            return;
        }
        throw new IllegalArgumentException("Wrong orientation type");
    }

    public int getMaxVideoLength() {
        return this.maxVideoLength;
    }

    public void setMaxVideoLength(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Max Length must be higher than 0");
        }
        if (i > 0 && getMinVideoLength() > 0 && i < getMinVideoLength()) {
            throw new IllegalArgumentException("Max Length cannot be lower than min length");
        }
        this.maxVideoLength = i;
    }

    public int getMinVideoLength() {
        return this.minVideoLength;
    }

    public void setMinVideoLength(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Min Length must be higher than 0");
        }
        if (i > 0 && getMaxVideoLength() > 0 && i > getMaxVideoLength()) {
            throw new IllegalArgumentException("Min Length cannot be higher than max length");
        }
        this.minVideoLength = i;
    }
}
