package com.facebook.ads.internal.adapters;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.widget.RelativeLayout;
import com.facebook.ads.AdError;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.CacheFlag;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f extends n implements com.facebook.ads.internal.w.b.r<Bundle> {
    static final /* synthetic */ boolean e = false;

    @Nullable
    protected com.facebook.ads.internal.s.c a;

    @Nullable
    protected com.facebook.ads.internal.view.i.a b;

    @Nullable
    protected JSONObject c;

    @Nullable
    protected Context d;

    @Nullable
    private com.facebook.ads.a.a j;

    @Nullable
    private String k;

    @Nullable
    private com.facebook.ads.internal.view.i.c m;

    @Nullable
    private String n;
    private com.facebook.ads.internal.h.b p;
    private final com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.c> f = new com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.c>() { // from class: com.facebook.ads.internal.adapters.f.1
        @Override // com.facebook.ads.internal.o.f
        public Class<com.facebook.ads.internal.view.i.b.c> a() {
            return com.facebook.ads.internal.view.i.b.c.class;
        }

        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.c cVar) {
            if (f.this.j == null) {
                return;
            }
            f.this.j.d(f.this);
        }
    };
    private final com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.m> g = new com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.m>() { // from class: com.facebook.ads.internal.adapters.f.2
        @Override // com.facebook.ads.internal.o.f
        public Class<com.facebook.ads.internal.view.i.b.m> a() {
            return com.facebook.ads.internal.view.i.b.m.class;
        }

        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.m mVar) {
            f.this.l = true;
            if (f.this.j != null) {
                f.this.j.a(f.this);
            }
        }
    };
    private final com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.e> h = new com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.e>() { // from class: com.facebook.ads.internal.adapters.f.3
        @Override // com.facebook.ads.internal.o.f
        public Class<com.facebook.ads.internal.view.i.b.e> a() {
            return com.facebook.ads.internal.view.i.b.e.class;
        }

        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.e eVar) {
            if (f.this.j == null) {
                return;
            }
            f.this.j.a(f.this, AdError.internalError(AdError.INTERNAL_ERROR_2003));
        }
    };
    private final com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.b> i = new com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.b>() { // from class: com.facebook.ads.internal.adapters.f.4
        @Override // com.facebook.ads.internal.o.f
        public Class<com.facebook.ads.internal.view.i.b.b> a() {
            return com.facebook.ads.internal.view.i.b.b.class;
        }

        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.b bVar) {
            if (f.this.j != null) {
                f.this.j.b(f.this);
            }
        }
    };
    private boolean l = false;
    private boolean o = false;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/f;-><clinit>()V");
            safedk_f_clinit_851fd369eb918904345f81edaba38806();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/f;-><clinit>()V");
        }
    }

    private void a(Context context, com.facebook.ads.a.a aVar, JSONObject jSONObject, com.facebook.ads.internal.s.c cVar, @Nullable Bundle bundle, EnumSet<CacheFlag> enumSet, int i) throws JSONException {
        this.d = context;
        this.j = aVar;
        this.a = cVar;
        this.c = jSONObject;
        this.l = false;
        JSONObject jSONObject2 = jSONObject.getJSONObject("video");
        this.n = jSONObject.optString("ct");
        this.b = new com.facebook.ads.internal.view.i.a(context);
        this.b.setVideoProgressReportIntervalMs(i);
        a();
        this.b.getEventBus().a(this.f, this.g, this.h, this.i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.facebook.ads.internal.d.b(1.0E-7d, -1.0d, 0.001d, false) { // from class: com.facebook.ads.internal.adapters.f.5
            @Override // com.facebook.ads.internal.d.b
            protected void a(boolean z, boolean z2, com.facebook.ads.internal.d.c cVar2) {
                f.this.f();
            }
        });
        if (bundle != null) {
            this.m = new com.facebook.ads.internal.view.i.b(context, cVar, this.b, arrayList, this.n, bundle.getBundle("logger"), null);
        } else {
            this.m = new com.facebook.ads.internal.view.i.b(context, cVar, this.b, arrayList, this.n);
        }
        this.j.a(this, this.b);
        if (com.facebook.ads.internal.w.b.u.a(context) == com.facebook.ads.internal.w.b.u.a.c && jSONObject2.has("videoHDURL") && !jSONObject2.isNull("videoHDURL")) {
            this.k = jSONObject2.getString("videoHDURL");
        } else {
            this.k = jSONObject2.getString(AudienceNetworkActivity.VIDEO_URL);
        }
        if (!enumSet.contains(CacheFlag.VIDEO)) {
            this.b.setVideoURI(h());
            return;
        }
        this.p = new com.facebook.ads.internal.h.b(context);
        this.p.a(this.k);
        this.p.a(new com.facebook.ads.internal.h.a() { // from class: com.facebook.ads.internal.adapters.f.6
            @Override // com.facebook.ads.internal.h.a
            public void a() {
                f.this.b.setVideoURI(f.this.h());
            }

            @Override // com.facebook.ads.internal.h.a
            public void b() {
                f.this.b.setVideoURI(f.this.h());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String h() {
        String strC = "";
        if (this.p != null && this.k != null) {
            strC = this.p.c(this.k);
        }
        return TextUtils.isEmpty(strC) ? this.k : strC;
    }

    static void safedk_f_clinit_851fd369eb918904345f81edaba38806() {
        e = !f.class.desiredAssertionStatus();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected void a() throws JSONException {
        if (!e && this.d == null) {
            throw new AssertionError();
        }
        if (!e && this.c == null) {
            throw new AssertionError();
        }
        JSONObject jSONObjectOptJSONObject = this.c.optJSONObject("text");
        JSONObject jSONObject = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        this.b.a(new com.facebook.ads.internal.view.i.c.k(this.d));
        com.facebook.ads.internal.view.i.c.l lVar = new com.facebook.ads.internal.view.i.c.l(this.d);
        this.b.a(lVar);
        this.b.a(new com.facebook.ads.internal.view.i.c.d(lVar, com.facebook.ads.internal.view.i.c.d.a.b));
        this.b.a(new com.facebook.ads.internal.view.i.c.b(this.d));
        String strB = b();
        if (strB != null) {
            com.facebook.ads.internal.view.i.c.c cVar = new com.facebook.ads.internal.view.i.c.c(this.d, strB);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(12);
            layoutParams.addRule(9);
            cVar.setLayoutParams(layoutParams);
            cVar.setCountdownTextColor(-1);
            this.b.a(cVar);
        }
        if (this.c.has("cta") && !this.c.isNull("cta")) {
            JSONObject jSONObject2 = this.c.getJSONObject("cta");
            com.facebook.ads.internal.view.i.c.e eVar = new com.facebook.ads.internal.view.i.c.e(this.d, jSONObject2.getString("url"), this.a, this.n, jSONObject2.getString("text"));
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(10);
            layoutParams2.addRule(11);
            eVar.setLayoutParams(layoutParams2);
            this.b.a(eVar);
        }
        String strD = d();
        if (!TextUtils.isEmpty(strD)) {
            this.b.a(new com.facebook.ads.internal.view.i.c.a(this.d, strD, this.n, new float[]{0.0f, 0.0f, 8.0f, 0.0f}));
        }
        int iC = c();
        if (iC > 0) {
            com.facebook.ads.internal.view.i.c.i iVar = new com.facebook.ads.internal.view.i.c.i(this.d, iC, jSONObject.optString("skipAdIn", "Skip Ad in"), jSONObject.optString("skipAd", "Skip Ad"));
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(12);
            layoutParams3.addRule(11);
            iVar.setLayoutParams(layoutParams3);
            iVar.setPadding(0, 0, 0, 30);
            this.b.a(iVar);
        }
    }

    public void a(Context context, com.facebook.ads.a.a aVar, com.facebook.ads.internal.s.c cVar, Bundle bundle, EnumSet<CacheFlag> enumSet) {
        try {
            JSONObject jSONObject = new JSONObject(bundle.getString("ad_response"));
            a(context, aVar, jSONObject, cVar, bundle, enumSet, jSONObject.optInt("video_time_polling_interval", 200));
        } catch (JSONException e2) {
            aVar.a(this, AdError.INTERNAL_ERROR);
        }
    }

    public void a(Context context, com.facebook.ads.a.a aVar, Map<String, Object> map, com.facebook.ads.internal.s.c cVar, EnumSet<CacheFlag> enumSet) {
        try {
            JSONObject jSONObject = (JSONObject) map.get("data");
            com.facebook.ads.internal.m.d dVar = (com.facebook.ads.internal.m.d) map.get("definition");
            a(context, aVar, jSONObject, cVar, null, enumSet, dVar == null ? 200 : dVar.k());
        } catch (JSONException e2) {
            aVar.a(this, AdError.INTERNAL_ERROR);
        }
    }

    protected String b() {
        if (!e && this.c == null) {
            throw new AssertionError();
        }
        try {
            JSONObject jSONObject = this.c.getJSONObject("capabilities");
            if (!jSONObject.has("countdown") || jSONObject.isNull("countdown")) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("countdown");
            if (jSONObject2.has("format")) {
                return jSONObject2.optString("format");
            }
            return null;
        } catch (Exception e2) {
            Log.w(String.valueOf(f.class), "Invalid JSON", e2);
            return null;
        }
    }

    protected int c() {
        if (!e && this.c == null) {
            throw new AssertionError();
        }
        try {
            JSONObject jSONObject = this.c.getJSONObject("capabilities");
            if (!jSONObject.has("skipButton") || jSONObject.isNull("skipButton")) {
                return -1;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("skipButton");
            if (jSONObject2.has("skippableSeconds")) {
                return jSONObject2.getInt("skippableSeconds");
            }
            return -1;
        } catch (Exception e2) {
            Log.w(String.valueOf(f.class), "Invalid JSON", e2);
            return -1;
        }
    }

    @Nullable
    protected String d() {
        if (!e && this.c == null) {
            throw new AssertionError();
        }
        try {
            JSONObject jSONObject = this.c.getJSONObject("capabilities");
            if (!jSONObject.has("adChoices") || jSONObject.isNull("adChoices")) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("adChoices");
            if (jSONObject2.has("url")) {
                return jSONObject2.getString("url");
            }
            return null;
        } catch (Exception e2) {
            Log.w(String.valueOf(f.class), "Invalid JSON", e2);
            return null;
        }
    }

    @Override // com.facebook.ads.internal.adapters.n
    public boolean e() {
        if (!this.l || this.b == null) {
            return false;
        }
        if (this.m.j() > 0) {
            this.b.a(this.m.j());
        }
        this.b.a(com.facebook.ads.internal.view.i.a.a.c);
        return true;
    }

    protected void f() {
        if (this.a == null || this.o) {
            return;
        }
        this.o = true;
        this.a.a(this.n, new HashMap());
        if (this.j != null) {
            this.j.c(this);
        }
    }

    @Override // com.facebook.ads.internal.w.b.r
    public Bundle g() {
        if (this.m == null || this.c == null || this.b == null || this.b.getState() == com.facebook.ads.internal.view.i.d.d.a) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("logger", this.m.g());
        bundle.putString("ad_response", this.c.toString());
        return bundle;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public String getClientToken() {
        return this.n;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public void onDestroy() {
        if (this.b != null) {
            this.b.g();
            this.b.l();
        }
        this.j = null;
        this.a = null;
        this.k = null;
        this.l = false;
        this.n = null;
        this.b = null;
        this.m = null;
        this.c = null;
        this.d = null;
        this.o = false;
    }
}
