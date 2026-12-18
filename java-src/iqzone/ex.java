package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: StaticDrawables.java */
/* JADX INFO: loaded from: classes3.dex */
public class ex {
    private static final Logger i = null;
    public final mz<fk> a = new mx<fk>() { // from class: iqzone.ex.1
        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fk b() throws lp {
            return ex.b(ex.this.j, "info_demo", true);
        }
    };
    public final mz<fk> b = new mx<fk>() { // from class: iqzone.ex.2
        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fk b() throws lp {
            return ex.b(ex.this.j, "close", false);
        }
    };
    public final mz<fk> c = new mx<fk>() { // from class: iqzone.ex.3
        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fk b() throws lp {
            return ex.b(ex.this.j, "sound_demo", false);
        }
    };
    public final mz<fk> d = new mx<fk>() { // from class: iqzone.ex.4
        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fk b() throws lp {
            return ex.b(ex.this.j, "rewind_demo", false);
        }
    };
    public final mz<fk> e = new mx<fk>() { // from class: iqzone.ex.5
        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fk b() throws lp {
            return ex.b(ex.this.j, "pause_demo", false);
        }
    };
    public final mz<fk> f = new mx<fk>() { // from class: iqzone.ex.6
        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fk b() throws lp {
            return ex.b(ex.this.j, "forward_demo", false);
        }
    };
    public final mz<fk> g = new mx<fk>() { // from class: iqzone.ex.7
        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fk b() throws lp {
            return ex.b(ex.this.j, "sound_on_demo", false);
        }
    };
    public final mz<fk> h = new mx<fk>() { // from class: iqzone.ex.8
        @Override // iqzone.mz
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public fk b() throws lp {
            return ex.b(ex.this.j, "play_demo", false);
        }
    };
    private final fj j;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ex;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ex;-><clinit>()V");
            safedk_ex_clinit_d8faf4df2436c61ac4929e9848790525();
            startTimeStats.stopMeasure("Liqzone/ex;-><clinit>()V");
        }
    }

    static void safedk_ex_clinit_d8faf4df2436c61ac4929e9848790525() {
        i = LoggerFactory.getLogger(ex.class);
    }

    public ex(fj context) {
        this.j = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static fk b(fj context, String name, boolean useExternal) throws lp {
        File cacheDir;
        if (context.b() && useExternal) {
            cacheDir = new File(IQzoneFilesBridge.fileGetPath(context.c()) + "/postitial/images");
        } else {
            cacheDir = n.a("postitial-configuration/postitial-assets", context);
        }
        if (!cacheDir.isDirectory()) {
            boolean success = IQzoneFilesBridge.fileMkdirs(cacheDir);
            if (!success) {
                throw new lp("could not create path: " + IQzoneFilesBridge.fileGetPath(cacheDir));
            }
        }
        File imageFile = new File(cacheDir, name);
        try {
            i.debug("can canRead: " + IQzoneFilesBridge.fileCanRead(imageFile));
            i.debug("can canWrite: " + IQzoneFilesBridge.fileCanWrite(imageFile));
            i.debug("can canExecute: " + IQzoneFilesBridge.fileCanExecute(imageFile));
        } catch (Exception e) {
            i.error("Exception file: " + e);
        }
        fk bitmap = context.a(imageFile);
        if (bitmap == null) {
            throw new lp("Could not load image: " + name);
        }
        return bitmap;
    }
}
