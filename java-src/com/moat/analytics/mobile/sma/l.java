package com.moat.analytics.mobile.sma;

import android.os.Build;
import com.mintegral.msdk.base.entity.CampaignEx;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class l {
    private boolean a = false;
    private boolean b = false;
    private boolean c = false;
    private int d = 200;

    l(String str) {
        a(str);
    }

    private void a(String str) {
        int i;
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("sa");
            boolean zEquals = string.equals("953154ac4464acdcdc8f392f879c5bd5798cd286");
            boolean zEquals2 = string.equals("8f1d08a2d6496191a5ebae8f0590f513e2619489");
            if ((string.equals(com.appnext.base.b.c.jx) || zEquals || zEquals2) && !a(jSONObject) && !b(jSONObject)) {
                this.a = true;
                this.b = zEquals;
                this.c = zEquals2;
                if (this.c) {
                    this.b = true;
                }
            }
            if (jSONObject.has("in") && (i = jSONObject.getInt("in")) >= 100 && i <= 1000) {
                this.d = i;
            }
            if (c(jSONObject)) {
                ((k) MoatAnalytics.getInstance()).c = true;
            }
        } catch (Exception e) {
            this.a = false;
            this.b = false;
            this.d = 200;
            m.a(e);
        }
    }

    private boolean a(JSONObject jSONObject) {
        try {
            if (16 > Build.VERSION.SDK_INT) {
                return true;
            }
            if (jSONObject.has("ob")) {
                JSONArray jSONArray = jSONObject.getJSONArray("ob");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    if (jSONArray.getInt(i) == Build.VERSION.SDK_INT) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    private boolean b(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("ap")) {
                return false;
            }
            String strB = new s.a().b();
            JSONArray jSONArray = jSONObject.getJSONArray("ap");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (jSONArray.getString(i).contentEquals(strB)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            m.a(e);
            return false;
        }
    }

    private boolean c(JSONObject jSONObject) {
        try {
            if (!jSONObject.has(CampaignEx.JSON_KEY_AD_AL)) {
                return false;
            }
            String strB = new s.a().b();
            JSONArray jSONArray = jSONObject.getJSONArray(CampaignEx.JSON_KEY_AD_AL);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (jSONArray.getString(i).contentEquals(strB)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            m.a(e);
            return false;
        }
    }

    boolean a() {
        return this.b;
    }

    boolean b() {
        return this.c;
    }

    int c() {
        return this.d;
    }

    w.d d() {
        return this.a ? w.d.b : w.d.a;
    }
}
