package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IQZoneServiceDAO.java */
/* JADX INFO: loaded from: classes4.dex */
public interface jg {
    i a(d dVar) throws jl;

    j a(e eVar) throws jl;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: IQZoneServiceDAO.java */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        public static final a g = null;
        public static final a h = null;
        public static final a i = null;
        public static final a j = null;
        public static final a k = null;
        public static final a l = null;
        private static final /* synthetic */ a[] m = null;

        static {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/jg$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/jg$a;-><clinit>()V");
            safedk_jg$a_clinit_234fb47dad51673112f04e019cad1c1c();
            startTimeStats.stopMeasure("Liqzone/jg$a;-><clinit>()V");
        }

        private a(String str, int i2) {
            super(str, i2);
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) m.clone();
        }

        static void safedk_jg$a_clinit_234fb47dad51673112f04e019cad1c1c() {
            a = new a("PING", 0);
            b = new a("GET_CLIENT_CONFIG", 1);
            c = new a("GET_POST_CONFIG", 2);
            d = new a("CREATE_ACCOUNT", 3);
            e = new a("LOG_EVENT", 4);
            f = new a("LOG_ERROR", 5);
            g = new a("GET_ALL_COUNTRIES", 6);
            h = new a("GET_ALL_CULTURES", 7);
            i = new a("GET_OWNED_PROF", 8);
            j = new a("SAVE_MAN_ASS", 9);
            k = new a("SET_PRIM_PIC", 10);
            l = new a("VALIDATE_CREDS", 11);
            m = new a[]{a, b, c, d, e, f, g, h, i, j, k, l};
        }
    }
}
