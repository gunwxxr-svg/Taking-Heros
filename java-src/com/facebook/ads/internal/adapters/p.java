package com.facebook.ads.internal.adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.support.annotation.Nullable;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.ads.MediaView;
import com.facebook.ads.internal.w.b.x;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.ironsource.sdk.constants.Constants;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class p extends com.facebook.ads.internal.adapters.b {
    private final i c;
    private com.facebook.ads.internal.t.k d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private View j;

    @Nullable
    private com.facebook.ads.internal.t.f k;
    private List<View> l;
    private a m;
    private b n;

    @Nullable
    private String o;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] e = null;
        private final String d;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/p$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/p$a;-><clinit>()V");
            safedk_p$a_clinit_4a9649eb8ad4092d4f154d8177b971af();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/p$a;-><clinit>()V");
        }

        private a(String str, int i, String str2) {
            super(str, i);
            this.d = str2;
        }

        static void safedk_p$a_clinit_4a9649eb8ad4092d4f154d8177b971af() {
            a = new a(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 0, bj.gw);
            b = new a(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 1, "none");
            c = new a("MANUAL", 2, "manual");
            e = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.d;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        private static final /* synthetic */ b[] e = null;
        private final String d;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/p$b;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/p$b;-><clinit>()V");
            safedk_p$b_clinit_3dab9fcab37e4d0c4bc4e0c63a9cd6b8();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/p$b;-><clinit>()V");
        }

        private b(String str, int i, String str2) {
            super(str, i);
            this.d = str2;
        }

        static void safedk_p$b_clinit_3dab9fcab37e4d0c4bc4e0c63a9cd6b8() {
            a = new b("AVAILABLE", 0, Constants.ParametersKeys.AVAILABLE);
            b = new b("TOO_SMALL", 1, "too_small");
            c = new b("NO_NATIVE_AD_LAYOUT", 2, "no_native_ad_layout");
            e = new b[]{a, b, c};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) e.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.d;
        }
    }

    public p(Context context, c cVar, com.facebook.ads.internal.x.a aVar, i iVar) {
        super(context, cVar, aVar);
        this.m = a.a;
        this.n = null;
        this.c = iVar;
    }

    private String b(View view) {
        try {
            return c(view).toString();
        } catch (JSONException e) {
            return "Json exception";
        }
    }

    private JSONObject c(View view) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("id", Integer.valueOf(view.getId()));
        jSONObject.putOpt("class", view.getClass());
        jSONObject.putOpt(TtmlNode.ATTR_TTS_ORIGIN, String.format(Locale.US, "{x:%d, y:%d}", Integer.valueOf(view.getTop()), Integer.valueOf(view.getLeft())));
        jSONObject.putOpt("size", String.format(Locale.US, "{h:%d, w:%d}", Integer.valueOf(view.getHeight()), Integer.valueOf(view.getWidth())));
        jSONObject.putOpt(TJAdUnitConstants.String.CLICKABLE, Boolean.valueOf(this.l != null && this.l.contains(view)));
        String str = "unknown";
        if (view instanceof Button) {
            str = "button";
        } else if (view instanceof TextView) {
            str = "text";
        } else if (view instanceof ImageView) {
            str = "image";
        } else if (view instanceof MediaView) {
            str = "mediaview";
        } else if (view instanceof ViewGroup) {
            str = "viewgroup";
        }
        jSONObject.putOpt("type", str);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                jSONArray.put(c(viewGroup.getChildAt(i)));
            }
            jSONObject.putOpt(SchemaSymbols.ATTVAL_LIST, jSONArray);
        }
        return jSONObject;
    }

    private String d(View view) {
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return "";
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setDensity(view.getResources().getDisplayMetrics().densityDpi);
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, this.c.i(), byteArrayOutputStream);
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (Exception e) {
            return "";
        }
    }

    public void a(View view) {
        this.j = view;
    }

    public void a(a aVar) {
        this.m = aVar;
    }

    public void a(b bVar) {
        this.n = bVar;
    }

    public void a(com.facebook.ads.internal.t.f fVar) {
        this.k = fVar;
    }

    public void a(com.facebook.ads.internal.t.k kVar) {
        this.d = kVar;
    }

    public void a(@Nullable String str) {
        this.o = str;
    }

    public void a(List<View> list) {
        this.l = list;
    }

    @Override // com.facebook.ads.internal.adapters.b
    protected void a(Map<String, String> map) {
        if (this.c == null) {
            return;
        }
        if (this.d != null) {
            map.put("nti", String.valueOf(this.d.c()));
        }
        if (this.e) {
            map.put("nhs", Boolean.TRUE.toString());
        }
        if (this.f) {
            map.put("nmv", Boolean.TRUE.toString());
        }
        if (this.g) {
            map.put("nmvap", Boolean.TRUE.toString());
        }
        if (this.j != null && this.c.d()) {
            map.put("view", b(this.j));
        }
        if (this.j != null && this.c.h()) {
            map.put("snapshot", d(this.j));
        }
        if (this.h) {
            map.put("niv", Boolean.TRUE.toString());
        }
        if (this.m != null) {
            map.put("precache_media", this.m.toString());
        }
        if (this.i) {
            map.put("ucvr", Boolean.TRUE.toString());
        }
        if (this.k != null) {
            map.put("namw", String.valueOf((int) (this.k.getWidth() / x.b)));
            map.put("namh", String.valueOf((int) (this.k.getHeight() / x.b)));
        }
        if (this.n != null) {
            map.put("narar", this.n.toString());
        }
        if (this.o != null) {
            map.put("extra_hints", this.o);
        }
        this.c.a(map);
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void b(boolean z) {
        this.f = z;
    }

    public void c(boolean z) {
        this.g = z;
    }

    public void d(boolean z) {
        this.h = z;
    }

    public void e(boolean z) {
        this.i = z;
    }
}
