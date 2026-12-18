package com.facebook.ads.internal.adapters;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.w.b.z;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class i implements com.facebook.ads.internal.a.e.a, AdAdapter {
    private static final String a = null;
    private int A;
    private String B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;

    @Nullable
    private com.facebook.ads.internal.s.c H;
    private com.facebook.ads.internal.t.e.c I;
    private Context b;
    private q c;
    private Uri d;
    private com.facebook.ads.internal.t.g f;
    private com.facebook.ads.internal.t.g g;
    private com.facebook.ads.internal.t.i h;
    private String i;
    private com.facebook.ads.internal.a.d j;
    private Collection<String> k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private int p;
    private int q;
    private String r;
    private String s;
    private com.facebook.ads.internal.t.l t;
    private com.facebook.ads.internal.t.g v;
    private String w;
    private com.facebook.ads.internal.t.j x;
    private List<com.facebook.ads.internal.t.e> y;
    private HashMap<String, String> e = new HashMap<>();
    private int u = 200;
    private int z = -1;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/i;-><clinit>()V");
            safedk_i_clinit_e322420a589b570ae092d5bfc9294d14();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/i;-><clinit>()V");
        }
    }

    private void C() {
        if (this.G) {
            return;
        }
        if (this.H != null) {
            this.H.a(this.i);
        }
        this.G = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0106  */
    private void a(JSONObject jSONObject, String str) {
        com.facebook.ads.internal.t.j jVar;
        JSONArray jSONArray = null;
        if (this.D) {
            throw new IllegalStateException("Adapter already loaded data");
        }
        if (jSONObject == null) {
            return;
        }
        com.facebook.ads.internal.w.b.c.a(this.b, "Audience Network Loaded");
        this.B = str;
        String strA = com.facebook.ads.internal.w.b.k.a(jSONObject, "fbad_command");
        this.d = TextUtils.isEmpty(strA) ? null : Uri.parse(strA);
        for (String str2 : new String[]{"advertiser_name", "title", "subtitle", "headline", TtmlNode.TAG_BODY, "social_context", "link_description", "sponsored_translation", "ad_translation", "promoted_translation"}) {
            this.e.put(str2, com.facebook.ads.internal.w.b.k.a(jSONObject, str2));
        }
        String strA2 = com.facebook.ads.internal.w.b.k.a(jSONObject, "call_to_action");
        if (!TextUtils.isEmpty(strA2)) {
            this.e.put("call_to_action", strA2);
        }
        this.f = com.facebook.ads.internal.t.g.a(jSONObject.optJSONObject("icon"));
        this.g = com.facebook.ads.internal.t.g.a(jSONObject.optJSONObject("image"));
        this.h = com.facebook.ads.internal.t.i.a(jSONObject.optJSONObject("star_rating"));
        this.i = com.facebook.ads.internal.w.b.k.a(jSONObject, "used_report_url");
        this.l = jSONObject.optBoolean("enable_view_log");
        this.m = jSONObject.optBoolean("enable_snapshot_log");
        this.n = jSONObject.optInt("snapshot_log_delay_second", 4);
        this.o = jSONObject.optInt("snapshot_compress_quality", 0);
        this.p = jSONObject.optInt("viewability_check_initial_delay", 0);
        this.q = jSONObject.optInt("viewability_check_interval", 1000);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_choices_icon");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("native_ui_config");
        if (jSONObjectOptJSONObject2 != null) {
            try {
                if (jSONObjectOptJSONObject2.length() == 0) {
                    jVar = null;
                } else {
                    jVar = new com.facebook.ads.internal.t.j(jSONObjectOptJSONObject2);
                }
                this.x = jVar;
            } catch (JSONException e) {
                this.x = null;
            }
        } else {
            jVar = null;
            this.x = jVar;
        }
        if (jSONObjectOptJSONObject != null) {
            this.v = com.facebook.ads.internal.t.g.a(jSONObjectOptJSONObject);
        }
        this.w = com.facebook.ads.internal.w.b.k.a(jSONObject, "ad_choices_link_url");
        this.j = com.facebook.ads.internal.a.d.a(jSONObject.optString("invalidation_behavior"));
        try {
            jSONArray = new JSONArray(jSONObject.optString("detection_strings"));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.k = com.facebook.ads.internal.a.e.a(jSONArray);
        this.r = com.facebook.ads.internal.w.b.k.a(jSONObject, "video_url");
        this.s = com.facebook.ads.internal.w.b.k.a(jSONObject, "video_mpd");
        if (jSONObject.has("video_autoplay_enabled")) {
            this.t = jSONObject.optBoolean("video_autoplay_enabled") ? com.facebook.ads.internal.t.l.b : com.facebook.ads.internal.t.l.c;
        } else {
            this.t = com.facebook.ads.internal.t.l.a;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("carousel");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    i iVar = new i();
                    Context context = this.b;
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    com.facebook.ads.internal.s.c cVar = this.H;
                    iVar.C = true;
                    iVar.b = context;
                    iVar.H = cVar;
                    iVar.z = i;
                    iVar.A = length;
                    iVar.a(jSONObject2, str);
                    arrayList.add(new com.facebook.ads.internal.t.e(this.b, iVar, null, this.I));
                }
                this.y = arrayList;
            }
        } catch (JSONException e3) {
            Log.e(a, "Unable to parse carousel data.", e3);
        }
        this.D = true;
        this.E = (!(this.C || TextUtils.isEmpty(this.e.get("advertiser_name"))) || (!TextUtils.isEmpty(this.e.get("title")) && this.C)) && (this.f != null || this.C) && (this.g != null || getPlacementType() == AdPlacementType.NATIVE_BANNER);
    }

    static void safedk_i_clinit_e322420a589b570ae092d5bfc9294d14() {
        a = i.class.getSimpleName();
    }

    public boolean A() {
        return this.D && this.E;
    }

    public boolean B() {
        return this.C;
    }

    @Override // com.facebook.ads.internal.a.e.a
    public com.facebook.ads.internal.a.d a() {
        return this.j;
    }

    @Nullable
    public String a(String str) {
        if (!A()) {
            return null;
        }
        C();
        return this.e.get(str);
    }

    public void a(int i) {
    }

    public void a(Context context, q qVar, com.facebook.ads.internal.s.c cVar, Map<String, Object> map, com.facebook.ads.internal.t.e.c cVar2) {
        this.b = context;
        this.c = qVar;
        this.H = cVar;
        this.I = cVar2;
        JSONObject jSONObject = (JSONObject) map.get("data");
        com.facebook.ads.internal.m.d dVar = (com.facebook.ads.internal.m.d) map.get("definition");
        this.u = dVar != null ? dVar.k() : 200;
        a(jSONObject, com.facebook.ads.internal.w.b.k.a(jSONObject, "ct"));
        if (com.facebook.ads.internal.a.e.a(context, this, cVar)) {
            qVar.a(this, new com.facebook.ads.internal.protocol.a(AdErrorType.NO_FILL, "No Fill"));
        } else if (qVar != null) {
            qVar.a(this);
        }
    }

    public void a(View view, List<View> list) {
    }

    public void a(q qVar) {
        this.c = qVar;
    }

    public void a(Map<String, String> map) {
        if (A() && !this.F) {
            if (this.c != null) {
                this.c.b(this);
            }
            final HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            if (this.C) {
                map2.put("cardind", String.valueOf(this.z));
                map2.put("cardcnt", String.valueOf(this.A));
            }
            if (!TextUtils.isEmpty(getClientToken()) && this.H != null) {
                this.H.a(getClientToken(), map2);
            }
            if (d() || h()) {
                try {
                    final HashMap map3 = new HashMap();
                    if (map.containsKey("view")) {
                        map3.put("view", map.get("view"));
                    }
                    if (map.containsKey("snapshot")) {
                        map3.put("snapshot", map.get("snapshot"));
                    }
                    new Handler().postDelayed(new Runnable() { // from class: com.facebook.ads.internal.adapters.i.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TextUtils.isEmpty(i.this.B)) {
                                return;
                            }
                            HashMap map4 = new HashMap();
                            map4.putAll(map2);
                            map4.putAll(map3);
                            if (i.this.H != null) {
                                i.this.H.f(i.this.B, map4);
                            }
                        }
                    }, this.n * 1000);
                } catch (Exception e) {
                }
            }
            this.F = true;
        }
    }

    @Override // com.facebook.ads.internal.a.e.a
    public Collection<String> b() {
        return this.k;
    }

    public void b(Map<String, String> map) {
        if (this.H != null) {
            this.H.k(this.B, map);
        }
    }

    public void c() {
        if (this.y == null || this.y.isEmpty()) {
            return;
        }
        Iterator<com.facebook.ads.internal.t.e> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().z();
        }
    }

    public void c(Map<String, String> map) {
        if (this.H != null) {
            this.H.j(this.B, map);
        }
    }

    public void d(Map<String, String> map) {
        if (this.H != null) {
            this.H.i(this.B, map);
        }
    }

    public boolean d() {
        return A() && this.l;
    }

    public void e(Map<String, String> map) {
        if (A()) {
            if (com.facebook.ads.internal.r.a.j(this.b) && z.a(map)) {
                Log.e(a, "Click happened on lockscreen ad");
                return;
            }
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            com.facebook.ads.internal.w.b.c.a(this.b, "Click logged");
            if (this.c != null) {
                this.c.c(this);
            }
            if (this.C) {
                map2.put("cardind", String.valueOf(this.z));
                map2.put("cardcnt", String.valueOf(this.A));
            }
            com.facebook.ads.internal.a.b bVarA = com.facebook.ads.internal.a.c.a(this.b, this.H, this.B, this.d, map2);
            if (bVarA != null) {
                try {
                    bVarA.a();
                } catch (Exception e) {
                    Log.e(a, "Error executing action", e);
                }
            }
        }
    }

    public boolean e() {
        return A() && this.x != null;
    }

    public boolean f() {
        return A() && this.d != null;
    }

    public boolean g() {
        return true;
    }

    @Override // com.facebook.ads.internal.a.e.a, com.facebook.ads.internal.adapters.AdAdapter
    public String getClientToken() {
        return this.B;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public AdPlacementType getPlacementType() {
        return AdPlacementType.NATIVE;
    }

    public boolean h() {
        return A() && this.m;
    }

    public int i() {
        if (this.o < 0 || this.o > 100) {
            return 0;
        }
        return this.o;
    }

    public int j() {
        return this.p;
    }

    public int k() {
        return this.q;
    }

    public com.facebook.ads.internal.t.g l() {
        if (A()) {
            return this.f;
        }
        return null;
    }

    public com.facebook.ads.internal.t.g m() {
        if (A()) {
            return this.g;
        }
        return null;
    }

    public com.facebook.ads.internal.t.j n() {
        if (A()) {
            return this.x;
        }
        return null;
    }

    public String o() {
        if (!A()) {
            return null;
        }
        C();
        String str = this.e.get(TtmlNode.TAG_BODY);
        if (str == null) {
            return str;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, true);
        if (str.length() <= 90) {
            return str;
        }
        if (str.length() <= 93 && str.endsWith("...")) {
            return str;
        }
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            int length = stringTokenizer.nextToken().length();
            if (i + length < 90) {
                i += length;
            }
        }
        return i == 0 ? str.substring(0, 90) + "..." : str.substring(0, i) + "...";
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public void onDestroy() {
    }

    public com.facebook.ads.internal.t.i p() {
        if (!A()) {
            return null;
        }
        C();
        return this.h;
    }

    public com.facebook.ads.internal.t.g q() {
        if (A()) {
            return this.v;
        }
        return null;
    }

    public String r() {
        if (A()) {
            return this.w;
        }
        return null;
    }

    public String s() {
        if (A()) {
            return "AdChoices";
        }
        return null;
    }

    public String t() {
        if (A()) {
            return this.r;
        }
        return null;
    }

    public String u() {
        if (A()) {
            return this.s;
        }
        return null;
    }

    public com.facebook.ads.internal.t.l v() {
        return !A() ? com.facebook.ads.internal.t.l.a : this.t;
    }

    public int w() {
        return this.u;
    }

    public List<com.facebook.ads.internal.t.e> x() {
        if (A()) {
            return this.y;
        }
        return null;
    }

    public int y() {
        return this.z;
    }

    public int z() {
        return this.A;
    }
}
