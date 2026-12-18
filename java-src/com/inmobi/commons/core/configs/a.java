package com.inmobi.commons.core.configs;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public C0095a s = new C0095a();

    public abstract String a();

    public abstract boolean c();

    public abstract a d();

    public void a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("includeIds");
        for (int i = 0; i < jSONObject2.length(); i++) {
            this.s.a.put("O1", Boolean.valueOf(jSONObject2.getBoolean("O1")));
            this.s.a.put("UM5", Boolean.valueOf(jSONObject2.getBoolean("UM5")));
            this.s.a.put("GPID", Boolean.valueOf(jSONObject2.getBoolean("GPID")));
            this.s.a.put("SHA1_IMEI", Boolean.valueOf(jSONObject2.optBoolean("SHA1_IMEI", false)));
            this.s.a.put("MD5_IMEI", Boolean.valueOf(jSONObject2.optBoolean("MD5_IMEI", false)));
        }
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("O1", this.s.a.get("O1"));
        jSONObject2.put("UM5", this.s.a.get("UM5"));
        jSONObject2.put("GPID", this.s.a.get("GPID"));
        jSONObject2.put("SHA1_IMEI", this.s.a.get("SHA1_IMEI"));
        jSONObject2.put("MD5_IMEI", this.s.a.get("MD5_IMEI"));
        jSONObject.put("includeIds", jSONObject2);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        return obj != null && obj.getClass() == getClass() && a().equals(((a) obj).a());
    }

    public int hashCode() {
        return a().hashCode();
    }

    /* JADX INFO: renamed from: com.inmobi.commons.core.configs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Config.java */
    public static final class C0095a {
        public HashMap<String, Boolean> a = new HashMap<>();

        public C0095a() {
            this.a.put("O1", true);
            this.a.put("UM5", true);
            this.a.put("GPID", true);
            this.a.put("SHA1_IMEI", false);
            this.a.put("MD5_IMEI", false);
        }
    }
}
