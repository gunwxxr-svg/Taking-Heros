package com.moat.analytics.mobile.sup;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.VisibleForTesting;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ironsource.sdk.constants.LocationConst;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class y {

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private static int f655;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f656;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private JSONObject f658;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private JSONObject f659;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Rect f660;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject f662;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Rect f663;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private Location f665;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Map<String, Object> f657 = new HashMap();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    String f661 = "{}";

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private a f664 = new a();

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/y;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/y;-><clinit>()V");
            safedk_y_clinit_036fba904480c143ce15e1e25f4d6a55();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/y;-><clinit>()V");
        }
    }

    static void safedk_y_clinit_036fba904480c143ce15e1e25f4d6a55() {
        f656 = 0;
        f655 = 1;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ Rect m563(View view) {
        int i = f656 + 65;
        f655 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                Rect rectM564 = m564(view);
                Object[] objArr = null;
                int length = objArr.length;
                return rectM564;
            default:
                return m564(view);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class a {

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        Rect f668 = new Rect(0, 0, 0, 0);

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        double f667 = 0.0d;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        double f666 = 0.0d;

        a() {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class b {

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final View f669;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final Rect f670;

        b(View view, b bVar) {
            this.f669 = view;
            if (bVar != null) {
                int i = bVar.f670.left;
                int i2 = bVar.f670.top;
                int left = i + view.getLeft();
                int top = i2 + view.getTop();
                this.f670 = new Rect(left, top, view.getWidth() + left, view.getHeight() + top);
                return;
            }
            this.f670 = y.m563(view);
        }
    }

    y() {
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0264 A[Catch: Exception -> 0x0323, TryCatch #0 {Exception -> 0x0323, blocks: (B:4:0x000c, B:9:0x001e, B:11:0x0022, B:13:0x002c, B:14:0x003d, B:17:0x0044, B:19:0x0049, B:23:0x0053, B:36:0x0077, B:39:0x009b, B:42:0x00a7, B:45:0x00b3, B:49:0x00dc, B:50:0x00e1, B:61:0x0109, B:64:0x011c, B:136:0x02d1, B:138:0x02dc, B:139:0x02e4, B:141:0x02ec, B:143:0x02f8, B:148:0x030b, B:150:0x0313, B:151:0x031b, B:65:0x011f, B:67:0x0125, B:69:0x0131, B:71:0x013f, B:74:0x0167, B:77:0x017a, B:78:0x017d, B:81:0x019d, B:83:0x01a3, B:86:0x01c3, B:89:0x01cb, B:90:0x01ce, B:91:0x01d3, B:96:0x01f2, B:98:0x01f8, B:105:0x024c, B:108:0x0254, B:110:0x0258, B:162:0x0380, B:161:0x0343, B:111:0x025b, B:155:0x032d, B:158:0x0339, B:166:0x0393, B:85:0x01ad, B:80:0x0187, B:73:0x014b, B:135:0x02c5, B:131:0x02b4, B:128:0x02aa, B:116:0x0279, B:113:0x0264), top: B:179:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0284  */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m571(String str, View view) {
        DisplayMetrics displayMetrics;
        boolean z;
        boolean z2;
        boolean z3;
        float fM567;
        Rect rect;
        boolean z4;
        HashMap map;
        JSONObject jSONObject;
        Activity activity;
        HashMap map2 = new HashMap();
        String string = "{}";
        boolean z5 = false;
        if (view != null) {
            try {
                if (Build.VERSION.SDK_INT >= 17) {
                    int i = f655 + 57;
                    f656 = i % 128;
                    if (i % 2 != 0) {
                    }
                    if (c.f477 == null || (activity = c.f477.get()) == null) {
                        displayMetrics = view.getContext().getResources().getDisplayMetrics();
                    } else {
                        DisplayMetrics displayMetrics2 = new DisplayMetrics();
                        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics2);
                        displayMetrics = displayMetrics2;
                    }
                } else {
                    displayMetrics = view.getContext().getResources().getDisplayMetrics();
                }
                switch (Build.VERSION.SDK_INT >= 19 ? (char) 1 : (char) 0) {
                    case 0:
                        if (view == null) {
                            z = false;
                            break;
                        } else {
                            switch (view.getWindowToken() != null ? 'T' : (char) 2) {
                                case 'T':
                                    int i2 = f655 + 89;
                                    f656 = i2 % 128;
                                    if (i2 % 2 != 0) {
                                    }
                                    z = true;
                                    break;
                                default:
                                    z = false;
                                    break;
                            }
                        }
                        break;
                    default:
                        z = view != null && view.isAttachedToWindow();
                        break;
                }
                if (view == null || !view.hasWindowFocus()) {
                    z2 = false;
                } else {
                    int i3 = f656 + 61;
                    f655 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    z2 = true;
                }
                switch (view != null ? (char) 0 : (char) 1) {
                    case 0:
                        int i4 = f655 + 31;
                        f656 = i4 % 128;
                        if (i4 % 2 != 0) {
                        }
                        if (view.isShown()) {
                            z3 = false;
                            break;
                        }
                    default:
                        z3 = true;
                        break;
                }
                switch (view == null ? (char) 0 : (char) 1) {
                    case 1:
                        fM567 = m567(view);
                        break;
                    default:
                        fM567 = 0.0f;
                        break;
                }
                map2.put("dr", Float.valueOf(displayMetrics.density));
                map2.put("dv", Double.valueOf(s.m547()));
                map2.put("adKey", str);
                map2.put("isAttached", Integer.valueOf(z ? 1 : 0));
                map2.put("inFocus", Integer.valueOf(z2 ? 1 : 0));
                map2.put("isHidden", Integer.valueOf(z3 ? 1 : 0));
                map2.put("opacity", Float.valueOf(fM567));
                Rect rect2 = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
                if (view != null) {
                    int i5 = f656 + 19;
                    f655 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    rect = m564(view);
                } else {
                    rect = new Rect(0, 0, 0, 0);
                }
                a aVar = new a();
                int iHeight = rect.height() * rect.width();
                if (view != null) {
                    int i6 = f655 + 9;
                    f656 = i6 % 128;
                    if (i6 % 2 != 0) {
                    }
                    if (z && z2) {
                        switch (!z3 ? (char) 0 : (char) 1) {
                            case 1:
                                break;
                            default:
                                if (iHeight > 0) {
                                    Rect rect3 = new Rect(0, 0, 0, 0);
                                    switch (m566(view, rect3) ? '-' : '8') {
                                        case '-':
                                            int iWidth = rect3.width() * rect3.height();
                                            if (iWidth < iHeight) {
                                                com.moat.analytics.mobile.sup.a.AnonymousClass5.m409("VisibilityInfo", null, "Ad is clipped");
                                            }
                                            if (view.getRootView() instanceof ViewGroup) {
                                                aVar.f668 = rect3;
                                                d dVarM570 = m570(rect3, view);
                                                if (!dVarM570.f672) {
                                                    int iM561 = m561(rect3, dVarM570.f671);
                                                    if (iM561 > 0) {
                                                        aVar.f666 = ((double) iM561) / ((double) iWidth);
                                                    }
                                                    aVar.f667 = ((double) (iWidth - iM561)) / ((double) iHeight);
                                                    break;
                                                } else {
                                                    aVar.f666 = 1.0d;
                                                    int i7 = f655 + 103;
                                                    f656 = i7 % 128;
                                                    if (i7 % 2 != 0) {
                                                    }
                                                }
                                            }
                                    }
                                }
                                break;
                        }
                    }
                }
                if (this.f662 == null || aVar.f667 != this.f664.f667 || !aVar.f668.equals(this.f664.f668) || aVar.f666 != this.f664.f666) {
                    this.f664 = aVar;
                    this.f662 = new JSONObject(m565(m562(this.f664.f668, displayMetrics)));
                    z5 = true;
                }
                map2.put("coveredPercent", Double.valueOf(aVar.f666));
                switch (this.f659 != null ? 'S' : (char) 14) {
                    default:
                        if (!rect2.equals(this.f660)) {
                        }
                    case 14:
                        this.f660 = rect2;
                        this.f659 = new JSONObject(m565(m562(rect2, displayMetrics)));
                        z5 = true;
                        break;
                }
                if (this.f658 == null || !rect.equals(this.f663)) {
                    this.f663 = rect;
                    this.f658 = new JSONObject(m565(m562(rect, displayMetrics)));
                    z5 = true;
                }
                switch (this.f657 != null ? '-' : '[') {
                    case '-':
                        int i8 = f655 + 89;
                        f656 = i8 % 128;
                        if (i8 % 2 != 0) {
                            int i9 = 89 / 0;
                            if (map2.equals(this.f657)) {
                                z4 = z5;
                            }
                            break;
                        } else {
                            switch (!map2.equals(this.f657) ? 'c' : (char) 7) {
                                case 'c':
                                    break;
                                default:
                                    z4 = z5;
                                    break;
                            }
                        }
                    default:
                        this.f657 = map2;
                        z4 = true;
                        break;
                }
                Location locationM512 = m.m503().m512();
                if (!m.m501(locationM512, this.f665)) {
                    int i10 = f655 + 55;
                    f656 = i10 % 128;
                    if (i10 % 2 != 0) {
                    }
                    z4 = true;
                    this.f665 = locationM512;
                }
                if (z4) {
                    JSONObject jSONObject2 = new JSONObject(this.f657);
                    jSONObject2.accumulate("screen", this.f659);
                    jSONObject2.accumulate("view", this.f658);
                    jSONObject2.accumulate(TJAdUnitConstants.String.VISIBLE, this.f662);
                    jSONObject2.accumulate("maybe", this.f662);
                    jSONObject2.accumulate("visiblePercent", Double.valueOf(this.f664.f667));
                    if (locationM512 != null) {
                        if (locationM512 == null) {
                            int i11 = f655 + 79;
                            f656 = i11 % 128;
                            if (i11 % 2 != 0) {
                                Object obj = null;
                                super.hashCode();
                                map = null;
                            } else {
                                map = null;
                            }
                        } else {
                            HashMap map3 = new HashMap();
                            map3.put(LocationConst.LATITUDE, Double.toString(locationM512.getLatitude()));
                            map3.put(LocationConst.LONGITUDE, Double.toString(locationM512.getLongitude()));
                            map3.put("timestamp", Long.toString(locationM512.getTime()));
                            map3.put("horizontalAccuracy", Float.toString(locationM512.getAccuracy()));
                            map = map3;
                        }
                        switch (map == null ? (char) 28 : '0') {
                            case '0':
                                jSONObject = new JSONObject(map);
                                break;
                            default:
                                jSONObject = null;
                                break;
                        }
                        jSONObject2.accumulate(com.my.target.i.LOCATION, jSONObject);
                    }
                    string = jSONObject2.toString();
                    this.f661 = string;
                }
            } catch (Exception e) {
                l.m495(e);
                this.f661 = string;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static float m567(View view) {
        int i;
        char c;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i2 = f656 + 49;
        f655 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        float alpha = view.getAlpha();
        while (view != null) {
            int i3 = f655 + 119;
            f656 = i3 % 128;
            switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
                case 0:
                    ViewParent parent = view.getParent();
                    super.hashCode();
                    switch (parent != null ? (char) 0 : (char) 1) {
                        case 0:
                            break;
                        default:
                            i = f656 + 93;
                            f655 = i % 128;
                            if (i % 2 == 0) {
                                c = ':';
                            } else {
                                c = 'U';
                            }
                            switch (c) {
                                case 'U':
                                    break;
                                default:
                                    int length = objArr.length;
                                    break;
                            }
                            return alpha;
                    }
                    break;
                default:
                    if (view.getParent() != null) {
                    }
                    i = f656 + 93;
                    f655 = i % 128;
                    if (i % 2 == 0) {
                        c = ':';
                    } else {
                        c = 'U';
                    }
                    switch (c) {
                        case 'U':
                            break;
                        default:
                            int length2 = objArr.length;
                            break;
                    }
                    return alpha;
            }
            switch (((double) alpha) != 0.0d ? (char) 0 : (char) 1) {
                case 0:
                    int i4 = f655 + 123;
                    f656 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    if (!(view.getParent() instanceof View)) {
                        i = f656 + 93;
                        f655 = i % 128;
                        if (i % 2 == 0) {
                            c = ':';
                        } else {
                            c = 'U';
                        }
                        switch (c) {
                            case 'U':
                                break;
                            default:
                                int length3 = objArr.length;
                                break;
                        }
                        return alpha;
                    }
                    int i5 = f655 + 87;
                    f656 = i5 % 128;
                    if (i5 % 2 != 0) {
                    }
                    alpha *= ((View) view.getParent()).getAlpha();
                    view = (View) view.getParent();
                    break;
                    break;
                default:
                    i = f656 + 93;
                    f655 = i % 128;
                    if (i % 2 == 0) {
                        c = ':';
                    } else {
                        c = 'U';
                    }
                    switch (c) {
                        case 'U':
                            break;
                        default:
                            int length4 = objArr.length;
                            break;
                    }
                    return alpha;
            }
        }
        i = f656 + 93;
        f655 = i % 128;
        if (i % 2 == 0) {
            c = ':';
        } else {
            c = 'U';
        }
        switch (c) {
            case 'U':
                break;
            default:
                int length5 = objArr.length;
                break;
        }
        return alpha;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static Rect m569(View view) {
        int i = f655 + 33;
        f656 = i % 128;
        if (i % 2 != 0) {
        }
        switch (view != null ? (char) 1 : (char) 0) {
            case 0:
                return new Rect(0, 0, 0, 0);
            default:
                int i2 = f656 + 7;
                f655 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                    case 0:
                        Rect rectM564 = m564(view);
                        Object obj = null;
                        super.hashCode();
                        return rectM564;
                    default:
                        return m564(view);
                }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class d {

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        int f673 = 0;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final Set<Rect> f671 = new HashSet();

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        boolean f672 = false;

        d() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    @VisibleForTesting
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static d m570(Rect rect, @NonNull View view) {
        boolean z;
        d dVar = new d();
        try {
            ArrayDeque arrayDeque = new ArrayDeque();
            int i = 0;
            View view2 = view;
            while (true) {
                if (view2.getParent() == null && view2 != view.getRootView()) {
                    break;
                }
                i++;
                if (i > 50) {
                    com.moat.analytics.mobile.sup.a.AnonymousClass5.m408(3, "VisibilityInfo", null, "Short-circuiting chain retrieval, reached max");
                    break;
                }
                arrayDeque.add(view2);
                if (!(view2.getParent() instanceof View)) {
                    break;
                }
                view2 = (View) view2.getParent();
            }
            if (arrayDeque.isEmpty()) {
                return dVar;
            }
            com.moat.analytics.mobile.sup.a.AnonymousClass5.m409("VisibilityInfo", view, "starting covering rect search");
            b bVar = null;
            while (!arrayDeque.isEmpty()) {
                View view3 = (View) arrayDeque.pollLast();
                bVar = new b(view3, bVar);
                switch (view3.getParent() != null ? '\\' : (char) 18) {
                    case '\\':
                        if (view3.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view3.getParent();
                            int childCount = viewGroup.getChildCount();
                            boolean z2 = false;
                            int i2 = 0;
                            while (true) {
                                if (i2 < childCount) {
                                    if (dVar.f673 >= 500) {
                                        com.moat.analytics.mobile.sup.a.AnonymousClass5.m408(3, "VisibilityInfo", null, "Short-circuiting cover retrieval, reached max");
                                    } else {
                                        View childAt = viewGroup.getChildAt(i2);
                                        if (childAt == view3) {
                                            int i3 = f656 + 77;
                                            f655 = i3 % 128;
                                            z2 = i3 % 2 == 0 ? true : true;
                                        } else {
                                            dVar.f673++;
                                            if (z2) {
                                                int i4 = f655 + 11;
                                                f656 = i4 % 128;
                                                if (i4 % 2 != 0) {
                                                }
                                                if (Build.VERSION.SDK_INT >= 21) {
                                                    switch (childAt.getZ() >= view3.getZ() ? (char) 2 : 'E') {
                                                        case 2:
                                                            z = true;
                                                            break;
                                                        default:
                                                            z = false;
                                                            break;
                                                    }
                                                } else {
                                                    z = true;
                                                }
                                            } else {
                                                z = Build.VERSION.SDK_INT >= 21 && childAt.getZ() > view3.getZ();
                                            }
                                            if (z) {
                                                m568(new b(childAt, bVar), rect, dVar);
                                                switch (dVar.f672 ? (char) 1 : (char) 0) {
                                                    case 1:
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                        i2++;
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        break;
                }
                return dVar;
            }
        } catch (Exception e) {
            l.m495(e);
        }
        int i5 = f655 + 75;
        f656 = i5 % 128;
        if (i5 % 2 == 0) {
            return dVar;
        }
        int i6 = 44 / 0;
        return dVar;
    }

    /* JADX WARN: Switch 'out' block B:19:0x0081 for B:22:0x008b already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:29:0x00d3 for B:32:0x00db already processed. Defaulting to fallback option. */
    @VisibleForTesting
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int m561(Rect rect, Set<Rect> set) {
        int i = 0;
        int i2 = f656 + 99;
        f655 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        if (set.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(set);
        Collections.sort(arrayList, new Comparator<Rect>() { // from class: com.moat.analytics.mobile.sup.y.3
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Rect rect2, Rect rect3) {
                return Integer.valueOf(rect2.top).compareTo(Integer.valueOf(rect3.top));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i3 = f655 + 59;
            f656 = i3 % 128;
            switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                case 0:
                    Rect rect2 = (Rect) it.next();
                    arrayList2.add(Integer.valueOf(rect2.left));
                    arrayList2.add(Integer.valueOf(rect2.right));
                    break;
                default:
                    Rect rect3 = (Rect) it.next();
                    arrayList2.add(Integer.valueOf(rect3.left));
                    arrayList2.add(Integer.valueOf(rect3.right));
                    int i4 = 12 / 0;
                    break;
            }
        }
        Collections.sort(arrayList2);
        int i5 = 0;
        while (true) {
            int iMax = i;
            switch (i5 < arrayList2.size() + (-1) ? 'W' : 'E') {
                case 'W':
                    int i6 = f656 + 97;
                    f655 = i6 % 128;
                    if (i6 % 2 == 0) {
                    }
                    if (!((Integer) arrayList2.get(i5)).equals(arrayList2.get(i5 + 1))) {
                        Rect rect4 = new Rect(((Integer) arrayList2.get(i5)).intValue(), rect.top, ((Integer) arrayList2.get(i5 + 1)).intValue(), rect.bottom);
                        int i7 = rect.top;
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            int i8 = i7;
                            switch (it2.hasNext() ? 'I' : 'Q') {
                                case 'Q':
                                    continue;
                                    break;
                                default:
                                    int i9 = f656 + 67;
                                    f655 = i9 % 128;
                                    if (i9 % 2 == 0) {
                                    }
                                    Rect rect5 = (Rect) it2.next();
                                    switch (Rect.intersects(rect5, rect4) ? (char) 28 : '6') {
                                        case '6':
                                            i7 = i8;
                                            break;
                                        default:
                                            if (rect5.bottom > i8) {
                                                iMax += (rect5.bottom - Math.max(i8, rect5.top)) * rect4.width();
                                                i8 = rect5.bottom;
                                            }
                                            if (rect5.bottom == rect4.bottom) {
                                            }
                                            i7 = i8;
                                            break;
                                            break;
                                    }
                                    break;
                            }
                        }
                    }
                    i = iMax;
                    i5++;
                    break;
            }
            return iMax;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Map<String, String> m565(Rect rect) {
        HashMap map = new HashMap();
        map.put("x", String.valueOf(rect.left));
        map.put("y", String.valueOf(rect.top));
        map.put(com.my.target.i.WIDTH, String.valueOf(rect.right - rect.left));
        map.put(com.my.target.i.HEIGHT, String.valueOf(rect.bottom - rect.top));
        int i = f656 + 111;
        f655 = i % 128;
        switch (i % 2 == 0 ? 'b' : (char) 1) {
            default:
                Object obj = null;
                super.hashCode();
            case 1:
                return map;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Rect m562(Rect rect, DisplayMetrics displayMetrics) {
        int i = f656 + 99;
        f655 = i % 128;
        if (i % 2 == 0) {
        }
        float f = displayMetrics.density;
        switch (f == 0.0f ? 'P' : 'E') {
            case 'E':
                return new Rect(Math.round(rect.left / f), Math.round(rect.top / f), Math.round(rect.right / f), Math.round(rect.bottom / f));
            default:
                int i2 = f656 + 1;
                f655 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                int i3 = f655 + 7;
                f656 = i3 % 128;
                switch (i3 % 2 != 0 ? '-' : (char) 20) {
                    case '-':
                        Object obj = null;
                        super.hashCode();
                        return rect;
                    default:
                        return rect;
                }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean m566(View view, Rect rect) {
        int i = f656 + 15;
        f655 = i % 128;
        if (i % 2 == 0) {
        }
        switch (view.getGlobalVisibleRect(rect) ? (char) 30 : '_') {
            case 30:
                int[] iArr = {Integer.MIN_VALUE, Integer.MIN_VALUE};
                view.getLocationInWindow(iArr);
                int[] iArr2 = {Integer.MIN_VALUE, Integer.MIN_VALUE};
                view.getLocationOnScreen(iArr2);
                rect.offset(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                int i2 = f655 + 65;
                f656 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 0:
                        return true;
                    default:
                        Object[] objArr = null;
                        int length = objArr.length;
                        return true;
                }
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Rect m564(View view) {
        int[] iArr = {Integer.MIN_VALUE, Integer.MIN_VALUE};
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        Rect rect = new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
        int i3 = f655 + 27;
        f656 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return rect;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:84:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static void m568(b bVar, Rect rect, d dVar) {
        boolean z;
        boolean z2;
        int i = f655 + 99;
        f656 = i % 128;
        if (i % 2 != 0) {
        }
        View view = bVar.f669;
        if (view.isShown() && ((double) view.getAlpha()) > 0.0d) {
            if (bVar.f669 instanceof ViewGroup) {
                boolean zEquals = ViewGroup.class.equals(bVar.f669.getClass().getSuperclass());
                View view2 = bVar.f669;
                if (Build.VERSION.SDK_INT >= 19) {
                    int i2 = f656 + 67;
                    f655 = i2 % 128;
                    if (i2 % 2 != 0) {
                        switch (view2.getBackground() != null ? (char) 1 : (char) 0) {
                            case 0:
                                z2 = true;
                                break;
                            default:
                                if (view2.getBackground().getAlpha() != 0) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                break;
                        }
                    } else {
                        Drawable background = view2.getBackground();
                        Object[] objArr = null;
                        int length = objArr.length;
                        if (background == null) {
                            z2 = true;
                        } else if (view2.getBackground().getAlpha() != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                } else {
                    z2 = true;
                }
                switch (zEquals ? (char) 0 : (char) 1) {
                    case 0:
                        if (!z2) {
                            z = true;
                        } else {
                            int i3 = f655 + 87;
                            f656 = i3 % 128;
                            if (i3 % 2 != 0) {
                            }
                            z = false;
                        }
                        break;
                    default:
                        z = true;
                        break;
                }
                ViewGroup viewGroup = (ViewGroup) bVar.f669;
                int childCount = viewGroup.getChildCount();
                int i4 = 0;
                while (true) {
                    switch (i4 < childCount ? (char) 0 : (char) 1) {
                        case 0:
                            int i5 = dVar.f673 + 1;
                            dVar.f673 = i5;
                            if (i5 > 500) {
                                return;
                            }
                            m568(new b(viewGroup.getChildAt(i4), bVar), rect, dVar);
                            if (dVar.f672) {
                                int i6 = f656 + 79;
                                f655 = i6 % 128;
                                if (i6 % 2 == 0) {
                                }
                                return;
                            }
                            i4++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                Rect rect2 = bVar.f670;
                if (rect2.setIntersect(rect, rect2)) {
                    if (Build.VERSION.SDK_INT >= 22) {
                        Rect rect3 = new Rect(0, 0, 0, 0);
                        if (!m566(bVar.f669, rect3)) {
                            return;
                        }
                        rect2 = bVar.f670;
                        if (!rect2.setIntersect(rect3, rect2)) {
                            return;
                        }
                    }
                    switch (p.m522().f596 ? (char) 0 : (char) 1) {
                        case 1:
                            break;
                        default:
                            int i7 = f656 + 105;
                            f655 = i7 % 128;
                            if (i7 % 2 == 0) {
                            }
                            com.moat.analytics.mobile.sup.a.AnonymousClass5.m409("VisibilityInfo", bVar.f669, String.format(Locale.ROOT, "Covered by %s-%s alpha=%f", bVar.f669.getClass().getName(), rect2.toString(), Float.valueOf(bVar.f669.getAlpha())));
                            break;
                    }
                    dVar.f671.add(rect2);
                    switch (rect2.contains(rect) ? '/' : 'G') {
                        case 'G':
                            break;
                        default:
                            dVar.f672 = true;
                            break;
                    }
                }
            }
        }
    }
}
