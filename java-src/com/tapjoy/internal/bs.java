package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bs implements bp, bu {
    private HashMap a;

    public static bs a(InputStream inputStream) {
        return a.a().a(inputStream);
    }

    public static bs b(String str) {
        return a.a().a(str);
    }

    public static abstract class a {
        private static a a;

        public static a a() {
            a aVar = a;
            if (aVar == null) {
                a aVar2 = bt.a;
                a = aVar2;
                return aVar2;
            }
            return aVar;
        }

        public final bs a(InputStream inputStream) {
            return a(new InputStreamReader(inputStream, cp.c));
        }

        public bs a(Reader reader) {
            return a(db.a(reader));
        }

        public bs a(String str) {
            return a(new ByteArrayInputStream(str.getBytes(cp.c.name())));
        }
    }

    @Override // com.tapjoy.internal.bp
    public final Object a(String str) {
        if (this.a != null) {
            return this.a.get(str);
        }
        return null;
    }

    @Override // com.tapjoy.internal.bp
    public final void a(String str, Object obj) {
        if (this.a == null) {
            this.a = new HashMap();
        }
        this.a.put(str, obj);
    }

    public final boolean a() {
        return k() == bx.c;
    }

    private boolean t() {
        if (k() != bx.i) {
            return false;
        }
        o();
        return true;
    }

    public final String b() {
        if (t()) {
            return null;
        }
        return m();
    }

    public final String c(String str) {
        return t() ? str : m();
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.bs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bs$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/bs$1;-><clinit>()V");
                safedk_bs$1_clinit_5181e4dd50c4101696a4cbd002853dbd();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/bs$1;-><clinit>()V");
            }
        }

        static void safedk_bs$1_clinit_5181e4dd50c4101696a4cbd002853dbd() {
            a = new int[bx.values().length];
            try {
                a[bx.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[bx.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[bx.i.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[bx.h.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[bx.g.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[bx.f.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private Object u() {
        bx bxVarK = k();
        switch (AnonymousClass1.a[bxVarK.ordinal()]) {
            case 1:
                return c();
            case 2:
                return d();
            case 3:
                o();
                return null;
            case 4:
                return Boolean.valueOf(n());
            case 5:
                return new cn(m());
            case 6:
                return m();
            default:
                throw new IllegalStateException("Expected a value but was " + bxVarK);
        }
    }

    public final List c() {
        LinkedList linkedList = new LinkedList();
        a(linkedList);
        return linkedList;
    }

    private void a(List list) {
        f();
        while (j()) {
            list.add(u());
        }
        g();
    }

    public final Map d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a(linkedHashMap);
        return linkedHashMap;
    }

    public final void a(Map map) {
        h();
        while (j()) {
            map.put(l(), u());
        }
        i();
    }

    public final Object a(bn bnVar) {
        if (t()) {
            return null;
        }
        return bnVar.a(this);
    }

    public final void a(List list, bn bnVar) {
        f();
        while (j()) {
            list.add(bnVar.a(this));
        }
        g();
    }

    private static URI d(String str) throws ca {
        try {
            return new URI(str);
        } catch (URISyntaxException e) {
            throw new ca(e);
        }
    }

    public final URL e() {
        URI uri = (URI) a("BASE_URI");
        return uri != null ? uri.resolve(d(m())).toURL() : new URL(m());
    }
}
