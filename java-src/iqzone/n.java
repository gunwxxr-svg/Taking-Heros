package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: FileNames.java */
/* JADX INFO: loaded from: classes5.dex */
public class n {
    private static final Logger q = null;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/n;-><clinit>()V");
            safedk_n_clinit_58b1ef2965ea19e4c03918240e509cd8();
            startTimeStats.stopMeasure("Liqzone/n;-><clinit>()V");
        }
    }

    static void safedk_n_clinit_58b1ef2965ea19e4c03918240e509cd8() {
        q = LoggerFactory.getLogger(n.class);
    }

    public n(String baseDir) {
        this.a = baseDir;
        this.p = baseDir + "/termination-properties";
        this.b = baseDir + "/positial-log-impression-list-cache";
        this.c = baseDir + "/positial-log-impression-job-cache";
        this.d = baseDir + "/positial-log-suitable-list-cache";
        this.e = baseDir + "/positial-log-suitable-job-cache";
        this.f = baseDir + "/positial-log-requested-list-cache";
        this.g = baseDir + "/positial-log-requested-job-cache";
        this.h = baseDir + "/positial-log-retrieved-list-cache";
        this.i = baseDir + "/positial-log-retrieved-job-cache";
        this.j = baseDir + "/positial-log-timeout-list-cache";
        this.k = baseDir + "/positial-log-timeout-job-cache";
        this.l = baseDir + "/positial-config-job-cache-json";
        this.m = baseDir + "/positial-config-list-cache-json";
        this.n = baseDir + "/positial-log-event-job-cache-json";
        this.o = baseDir + "/positial-log-event-list-cache-json";
    }

    public static File a(String fileName, fj context) {
        q.info("getting dir for " + fileName);
        String[] split = fileName.split("/");
        q.info("root " + split[0]);
        File root = context.a(split[0]);
        int i = 1;
        while (i < split.length) {
            if (i == split.length - 1) {
                File returnVal = new File(root, split[i]);
                q.info("returning file " + returnVal.getAbsolutePath());
                return returnVal;
            }
            File root2 = new File(root, split[i]);
            i++;
            root = root2;
        }
        q.debug("returning file " + root.getAbsolutePath());
        return root;
    }
}
