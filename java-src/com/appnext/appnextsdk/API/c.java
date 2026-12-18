package com.appnext.appnextsdk.API;

import com.appnext.core.AbstractC0332r;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class c extends AbstractC0332r {
    private static c fp;
    private String bW = "https://cdn.appnext.com/tools/sdk/config/2.3.0/native_ads_config.txt";
    private HashMap<String, String> bq = null;

    public static synchronized c aD() {
        if (fp == null) {
            fp = new c();
        }
        return fp;
    }

    private c() {
    }

    @Override // com.appnext.core.AbstractC0332r
    protected String getUrl() {
        return this.bW;
    }

    public void setUrl(String str) {
        this.bW = str;
    }

    public void b(HashMap<String, String> map) {
        this.bq = map;
    }

    @Override // com.appnext.core.AbstractC0332r
    protected HashMap<String, String> D() {
        return this.bq;
    }

    @Override // com.appnext.core.AbstractC0332r
    protected HashMap<String, String> E() {
        HashMap<String, String> map = new HashMap<>();
        map.put("postview_location", "play_video_pv");
        map.put("capRange", "6");
        map.put("resolve_timeout", "8");
        map.put("urlApp_protection", "true");
        map.put("ads_caching_time_minutes", "0");
        map.put("gdpr", "false");
        return map;
    }
}
