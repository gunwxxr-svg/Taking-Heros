package com.mintegral.msdk.mtgjscommon.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Hack.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static InterfaceC0119a a;

    /* JADX INFO: renamed from: com.mintegral.msdk.mtgjscommon.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Hack.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC0119a {
        boolean a();
    }

    /* JADX INFO: compiled from: Hack.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class b {

        /* JADX INFO: renamed from: com.mintegral.msdk.mtgjscommon.a.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Hack.java */
        /* JADX INFO: loaded from: classes3.dex */
        public static class C0120a extends Throwable {
            private Class<?> a;
            private String b;

            /* JADX WARN: Illegal instructions before constructor call */
            public C0120a(Exception exc) {
                Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;-><init>(Ljava/lang/Exception;)V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                this(exc, startTimeStats);
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;-><init>(Ljava/lang/Exception;)V");
            }

            public final void a(Class<?> cls) {
                Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->a(Ljava/lang/Class;)V");
                if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->a(Ljava/lang/Class;)V");
                    safedk_a$b$a_a_bef128a0ca71452bb43fe180210e4edd(cls);
                    startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->a(Ljava/lang/Class;)V");
                }
            }

            public final void a(String str) {
                Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->a(Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->a(Ljava/lang/String;)V");
                    safedk_a$b$a_a_0ed22834a6443051ca4d8c67fa336559(str);
                    startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->a(Ljava/lang/String;)V");
                }
            }

            @Override // java.lang.Throwable
            public final String toString() {
                Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->toString()Ljava/lang/String;");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->toString()Ljava/lang/String;");
                String strSafedk_a$b$a_toString_b1bbb8c7f6c38c65e513b792c91ab8fd = safedk_a$b$a_toString_b1bbb8c7f6c38c65e513b792c91ab8fd();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;->toString()Ljava/lang/String;");
                return strSafedk_a$b$a_toString_b1bbb8c7f6c38c65e513b792c91ab8fd;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private C0120a(Exception p1, StartTimeStats p2) {
                super("SafeDK: SDK com.mintegral.msdk has been disabled");
                Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;-><init>(Ljava/lang/Exception;)V");
                if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/a/a$b$a;-><init>(Ljava/lang/Exception;)V")) {
                    super(p1);
                }
            }

            public String safedk_a$b$a_toString_b1bbb8c7f6c38c65e513b792c91ab8fd() {
                return getCause() != null ? getClass().getName() + ": " + getCause() : super.toString();
            }

            public void safedk_a$b$a_a_bef128a0ca71452bb43fe180210e4edd(Class<?> cls) {
                this.a = cls;
            }

            public void safedk_a$b$a_a_0ed22834a6443051ca4d8c67fa336559(String p0) {
                this.b = p0;
            }
        }
    }

    /* JADX INFO: compiled from: Hack.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static class d {
        protected final Method a;

        public final Object a(Object obj, Object... objArr) throws IllegalArgumentException, InvocationTargetException {
            try {
                return this.a.invoke(obj, objArr);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            }
        }

        d(Class<?> cls, String str, Class<?>[] clsArr) throws b.C0120a {
            Method declaredMethod = null;
            try {
                if (cls != null) {
                    declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    declaredMethod.setAccessible(true);
                } else {
                    this.a = null;
                }
            } catch (NoSuchMethodException e) {
                b.C0120a c0120a = new b.C0120a(e);
                c0120a.a(cls);
                c0120a.a(str);
                a.b(c0120a);
            } finally {
                this.a = declaredMethod;
            }
        }
    }

    /* JADX INFO: compiled from: Hack.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static class c<C> {
        protected Class<C> a;

        public final d a(String str, Class<?>... clsArr) throws b.C0120a {
            return new d(this.a, str, clsArr);
        }

        public c(Class<C> cls) {
            this.a = cls;
        }
    }

    public static <T> c<T> a(ClassLoader classLoader, String str) throws b.C0120a {
        try {
            return new c<>(classLoader.loadClass(str));
        } catch (Exception e) {
            b(new b.C0120a(e));
            return new c<>(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(b.C0120a c0120a) throws b.C0120a {
        if (a == null || !a.a()) {
            throw c0120a;
        }
    }
}
