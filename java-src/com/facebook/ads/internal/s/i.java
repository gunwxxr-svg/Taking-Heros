package com.facebook.ads.internal.s;

import android.content.Context;
import android.database.Cursor;
import android.support.annotation.VisibleForTesting;
import com.facebook.ads.internal.w.b.v;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class i implements b.a {
    private static final String a = null;
    private Context b;
    private com.facebook.ads.internal.j.d c;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/s/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/s/i;-><clinit>()V");
            safedk_i_clinit_bf9399cbfee7fa9da885a74ffbb1526a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/s/i;-><clinit>()V");
        }
    }

    @VisibleForTesting
    public i(Context context, com.facebook.ads.internal.j.d dVar) {
        this.b = context;
        this.c = dVar;
    }

    private static JSONArray a(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        double d;
        double d2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        double d3;
        if (jSONArray == null) {
            return jSONArray2;
        }
        if (jSONArray2 == null) {
            return jSONArray;
        }
        int length = jSONArray.length();
        int length2 = jSONArray2.length();
        JSONArray jSONArray3 = new JSONArray();
        int i2 = 0;
        JSONObject jSONObject3 = null;
        JSONObject jSONObject4 = null;
        double d4 = Double.MAX_VALUE;
        double d5 = Double.MAX_VALUE;
        int i3 = 0;
        while (true) {
            if ((i2 >= length && i3 >= length2) || i <= 0) {
                break;
            }
            if (i2 < length && jSONObject3 == null) {
                try {
                    jSONObject2 = jSONArray.getJSONObject(i2);
                    d3 = jSONObject2.getDouble("time");
                } catch (JSONException e) {
                    jSONObject2 = null;
                    d3 = Double.MAX_VALUE;
                }
                d4 = d3;
                jSONObject3 = jSONObject2;
                i2++;
            }
            if (i3 >= length2 || jSONObject4 != null) {
                d = d5;
            } else {
                try {
                    jSONObject = jSONArray2.getJSONObject(i3);
                    d = jSONObject.getDouble("time");
                } catch (JSONException e2) {
                    jSONObject = null;
                    d = Double.MAX_VALUE;
                }
                i3++;
                jSONObject4 = jSONObject;
            }
            if (jSONObject3 == null && jSONObject4 == null) {
                d5 = d;
            } else {
                if (jSONObject3 == null || d < d4) {
                    jSONArray3.put(jSONObject4);
                    jSONObject4 = null;
                    d = Double.MAX_VALUE;
                    d2 = d4;
                } else {
                    jSONArray3.put(jSONObject3);
                    d2 = Double.MAX_VALUE;
                    jSONObject3 = null;
                }
                i--;
                d5 = d;
                d4 = d2;
            }
        }
        if (i > 0) {
            if (jSONObject3 != null) {
                jSONArray3.put(jSONObject3);
            } else if (jSONObject4 != null) {
                jSONArray3.put(jSONObject4);
            }
        }
        return jSONArray3;
    }

    private JSONObject a(int i) throws Throwable {
        Cursor cursorA;
        Cursor cursorD;
        Cursor cursor;
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONArray jSONArrayA;
        try {
            cursorD = this.c.d();
            try {
                cursorA = this.c.a(i);
                try {
                    if (cursorA.getCount() > 0) {
                        JSONObject jSONObjectA = a(cursorA);
                        jSONArray = new JSONArray();
                        cursorA.moveToPosition(-1);
                        while (cursorA.moveToNext()) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("id", cursorA.getString(2));
                            jSONObject3.put("token_id", cursorA.getString(0));
                            jSONObject3.put("type", cursorA.getString(4));
                            jSONObject3.put("time", v.a(cursorA.getDouble(5)));
                            jSONObject3.put("session_time", v.a(cursorA.getDouble(6)));
                            jSONObject3.put("session_id", cursorA.getString(7));
                            String string = cursorA.getString(8);
                            jSONObject3.put("data", string != null ? new JSONObject(string) : new JSONObject());
                            jSONObject3.put("attempt", cursorA.getString(9));
                            jSONArray.put(jSONObject3);
                        }
                        jSONObject = jSONObjectA;
                    } else {
                        jSONArray = null;
                        jSONObject = null;
                    }
                    JSONArray jSONArrayA2 = (!com.facebook.ads.internal.r.a.p(this.b) || (jSONArrayA = com.facebook.ads.internal.k.e.a(this.b, i)) == null || jSONArrayA.length() <= 0) ? jSONArray : a(jSONArrayA, jSONArray, i);
                    if (jSONArrayA2 != null) {
                        jSONObject2 = new JSONObject();
                        if (jSONObject != null) {
                            jSONObject2.put("tokens", jSONObject);
                        }
                        jSONObject2.put("events", jSONArrayA2);
                    } else {
                        jSONObject2 = null;
                    }
                    if (cursorD != null) {
                        cursorD.close();
                    }
                    if (cursorA == null) {
                        return jSONObject2;
                    }
                    cursorA.close();
                    return jSONObject2;
                } catch (JSONException e) {
                    cursor = cursorA;
                    if (cursorD != null) {
                        cursorD.close();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    if (cursorD != null) {
                        cursorD.close();
                    }
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    throw th;
                }
            } catch (JSONException e2) {
                cursor = null;
            } catch (Throwable th2) {
                th = th2;
                cursorA = null;
            }
        } catch (JSONException e3) {
            cursor = null;
            cursorD = null;
        } catch (Throwable th3) {
            th = th3;
            cursorA = null;
            cursorD = null;
        }
    }

    private JSONObject a(Cursor cursor) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        while (cursor.moveToNext()) {
            jSONObject.put(cursor.getString(0), cursor.getString(1));
        }
        return jSONObject;
    }

    private void a(String str) {
        if (com.facebook.ads.internal.k.e.c(str)) {
            com.facebook.ads.internal.k.e.a(str);
        } else {
            this.c.a(str);
        }
    }

    private JSONObject e() throws Throwable {
        Cursor cursorE;
        Cursor cursorF;
        Cursor cursor;
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONArray jSONArrayA;
        JSONObject jSONObject2;
        JSONArray jSONArrayA2;
        try {
            cursorF = this.c.f();
            try {
                cursorE = this.c.e();
                try {
                    if (cursorF.getCount() <= 0 || cursorE.getCount() <= 0) {
                        jSONArray = null;
                        jSONObject = null;
                    } else {
                        JSONObject jSONObjectA = a(cursorF);
                        jSONArray = new JSONArray();
                        cursorE.moveToPosition(-1);
                        while (cursorE.moveToNext()) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("id", cursorE.getString(com.facebook.ads.internal.j.c.a.a));
                            jSONObject3.put("token_id", cursorE.getString(com.facebook.ads.internal.j.c.b.a));
                            jSONObject3.put("type", cursorE.getString(com.facebook.ads.internal.j.c.d.a));
                            jSONObject3.put("time", v.a(cursorE.getDouble(com.facebook.ads.internal.j.c.e.a)));
                            jSONObject3.put("session_time", v.a(cursorE.getDouble(com.facebook.ads.internal.j.c.f.a)));
                            jSONObject3.put("session_id", cursorE.getString(com.facebook.ads.internal.j.c.g.a));
                            String string = cursorE.getString(com.facebook.ads.internal.j.c.h.a);
                            jSONObject3.put("data", string != null ? new JSONObject(string) : new JSONObject());
                            jSONObject3.put("attempt", cursorE.getString(com.facebook.ads.internal.j.c.i.a));
                            jSONArray.put(jSONObject3);
                        }
                        jSONObject = jSONObjectA;
                    }
                    if (!com.facebook.ads.internal.r.a.p(this.b) || (jSONArrayA2 = com.facebook.ads.internal.k.e.a(this.b)) == null || jSONArrayA2.length() <= 0) {
                        jSONArrayA = jSONArray;
                    } else {
                        int length = jSONArrayA2 != null ? 0 + jSONArrayA2.length() : 0;
                        if (jSONArray != null) {
                            length += jSONArray.length();
                        }
                        jSONArrayA = a(jSONArrayA2, jSONArray, length);
                    }
                    if (jSONArrayA != null) {
                        jSONObject2 = new JSONObject();
                        if (jSONObject != null) {
                            jSONObject2.put("tokens", jSONObject);
                        }
                        jSONObject2.put("events", jSONArrayA);
                    } else {
                        jSONObject2 = null;
                    }
                    if (cursorF != null) {
                        cursorF.close();
                    }
                    if (cursorE == null) {
                        return jSONObject2;
                    }
                    cursorE.close();
                    return jSONObject2;
                } catch (JSONException e) {
                    cursor = cursorE;
                    if (cursorF != null) {
                        cursorF.close();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    if (cursorF != null) {
                        cursorF.close();
                    }
                    if (cursorE != null) {
                        cursorE.close();
                    }
                    throw th;
                }
            } catch (JSONException e2) {
                cursor = null;
            } catch (Throwable th2) {
                th = th2;
                cursorE = null;
            }
        } catch (JSONException e3) {
            cursor = null;
            cursorF = null;
        } catch (Throwable th3) {
            th = th3;
            cursorE = null;
            cursorF = null;
        }
    }

    static void safedk_i_clinit_bf9399cbfee7fa9da885a74ffbb1526a() {
        a = i.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.s.b.a
    public JSONObject a() {
        int iX = com.facebook.ads.internal.r.a.x(this.b);
        return iX > 0 ? a(iX) : e();
    }

    @Override // com.facebook.ads.internal.s.b.a
    public boolean a(JSONArray jSONArray) {
        boolean zP = com.facebook.ads.internal.r.a.p(this.b);
        boolean z = true;
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("id");
                int i2 = jSONObject.getInt("code");
                if (i2 == 1) {
                    if (!this.c.b(string) && zP) {
                        com.facebook.ads.internal.k.e.b(string);
                    }
                } else if (i2 >= 1000 && i2 < 2000) {
                    a(string);
                    z = false;
                } else if (i2 >= 2000 && i2 < 3000 && !this.c.b(string) && zP) {
                    com.facebook.ads.internal.k.e.b(string);
                }
            } catch (JSONException e) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.facebook.ads.internal.s.b.a
    public void b() {
        this.c.g();
        this.c.b();
        com.facebook.ads.internal.k.e.d(this.b);
    }

    @Override // com.facebook.ads.internal.s.b.a
    public void b(JSONArray jSONArray) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                a(jSONArray.getJSONObject(i).getString("id"));
            } catch (JSONException e) {
            }
        }
    }

    @Override // com.facebook.ads.internal.s.b.a
    public void c() {
        this.c.h();
        com.facebook.ads.internal.k.e.b(this.b);
    }

    @Override // com.facebook.ads.internal.s.b.a
    public boolean d() throws Throwable {
        Cursor cursor;
        int iX = com.facebook.ads.internal.r.a.x(this.b);
        if (iX < 1) {
            return false;
        }
        try {
            Cursor cursorD = this.c.d();
            try {
                boolean z = (cursorD.moveToFirst() ? cursorD.getInt(0) : 0) + com.facebook.ads.internal.k.e.c(this.b) > iX;
                if (cursorD != null) {
                    cursorD.close();
                }
                return z;
            } catch (Throwable th) {
                th = th;
                cursor = cursorD;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }
}
