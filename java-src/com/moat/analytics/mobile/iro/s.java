package com.moat.analytics.mobile.iro;

import android.support.annotation.VisibleForTesting;
import com.moat.analytics.mobile.iro.base.asserts.Asserts;
import com.moat.analytics.mobile.iro.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class s<T> implements InvocationHandler {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static final Object[] f388 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final LinkedList<s<T>.e> f389;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final Class<T> f390;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f391;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final a<T> f392;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private T f393;

    /* JADX INFO: loaded from: classes2.dex */
    interface a<T> {
        /* JADX INFO: renamed from: ˏ */
        Optional<T> mo212() throws o;
    }

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/s;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/s;-><clinit>()V");
            safedk_s_clinit_c7315fc72c0bbe9a8887f1fa2c4884e8();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/s;-><clinit>()V");
        }
    }

    static void safedk_s_clinit_c7315fc72c0bbe9a8887f1fa2c4884e8() {
        f388 = new Object[0];
    }

    /* JADX INFO: loaded from: classes2.dex */
    class e {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private final Method f395;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private final LinkedList<Object> f396;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private final WeakReference[] f397;

        /* synthetic */ e(s sVar, Method method, Object[] objArr, byte b) {
            this(method, objArr);
        }

        private e(Method method, Object... objArr) {
            this.f396 = new LinkedList<>();
            objArr = objArr == null ? s.f388 : objArr;
            WeakReference[] weakReferenceArr = new WeakReference[objArr.length];
            int length = objArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                Object obj = objArr[i];
                if ((obj instanceof Map) || (obj instanceof Integer) || (obj instanceof Double)) {
                    this.f396.add(obj);
                }
                weakReferenceArr[i2] = new WeakReference(obj);
                i++;
                i2++;
            }
            this.f397 = weakReferenceArr;
            this.f395 = method;
        }
    }

    @VisibleForTesting
    private s(a<T> aVar, Class<T> cls) throws o {
        Asserts.checkNotNull(aVar);
        Asserts.checkNotNull(cls);
        this.f392 = aVar;
        this.f390 = cls;
        this.f389 = new LinkedList<>();
        t.m366().m376(new t.a() { // from class: com.moat.analytics.mobile.iro.s.1
            @Override // com.moat.analytics.mobile.iro.t.a
            /* JADX INFO: renamed from: ॱ */
            public final void mo308() throws o {
                s.this.m359();
            }
        });
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static <T> T m357(a<T> aVar, Class<T> cls) throws o {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new s(aVar, cls));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Boolean m356(Method method) {
        try {
            if (Boolean.TYPE.equals(method.getReturnType())) {
                return true;
            }
        } catch (Exception e2) {
            o.m337(e2);
        }
        return null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            Class<?> declaringClass = method.getDeclaringClass();
            t tVarM366 = t.m366();
            if (Object.class.equals(declaringClass)) {
                String name = method.getName();
                if ("getClass".equals(name)) {
                    return this.f390;
                }
                if ("toString".equals(name)) {
                    Object objInvoke = method.invoke(this, objArr);
                    return String.valueOf(objInvoke).replace(s.class.getName(), this.f390.getName());
                }
                return method.invoke(this, objArr);
            }
            if (this.f391 && this.f393 == null) {
                this.f389.clear();
                return m356(method);
            }
            if (tVarM366.f404 == t.c.f421) {
                m359();
                if (this.f393 != null) {
                    return method.invoke(this.f393, objArr);
                }
            }
            if (tVarM366.f404 == t.c.f420 && (!this.f391 || this.f393 != null)) {
                if (this.f389.size() >= 15) {
                    this.f389.remove(5);
                }
                this.f389.add(new e(this, method, objArr, (byte) 0));
            }
            return m356(method);
        } catch (Exception e2) {
            o.m337(e2);
            return m356(method);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m359() throws o {
        if (!this.f391) {
            try {
                this.f393 = this.f392.mo212().orElse(null);
            } catch (Exception e2) {
                b.m221("OnOffTrackerProxy", this, "Could not create instance", e2);
                o.m337(e2);
            }
            this.f391 = true;
        }
        if (this.f393 != null) {
            for (s<T>.e eVar : this.f389) {
                try {
                    Object[] objArr = new Object[((e) eVar).f397.length];
                    WeakReference[] weakReferenceArr = ((e) eVar).f397;
                    int length = weakReferenceArr.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        objArr[i2] = weakReferenceArr[i].get();
                        i++;
                        i2++;
                    }
                    ((e) eVar).f395.invoke(this.f393, objArr);
                } catch (Exception e3) {
                    o.m337(e3);
                }
            }
            this.f389.clear();
        }
    }
}
