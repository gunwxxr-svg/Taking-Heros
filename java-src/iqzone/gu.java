package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TypeDetectionRenderEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public class gu extends gp {
    private static final Logger a = null;
    private final gq b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gu;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gu;-><clinit>()V");
            safedk_gu_clinit_e253d516a621a24b4da7804ae2fdaf7d();
            startTimeStats.stopMeasure("Liqzone/gu;-><clinit>()V");
        }
    }

    static void safedk_gu_clinit_e253d516a621a24b4da7804ae2fdaf7d() {
        a = LoggerFactory.getLogger(gu.class);
    }

    public gu(fj context, Map<String, String> properties, gr listener) throws gv {
        super(properties);
        String selectOne = d().get("SELECT_ENGINE_TYPE_URL_WEBVIEW");
        String selectVideo = d().get("SELECT_ENGINE_TYPE_URL_VIDEO");
        String selectTwo = d().get("SELECT_ENGINE_TYPE_MRAID");
        String selectVAST = d().get("SELECT_ENGINE_TYPE_VAST");
        String selectImage = d().get("SELECT_ENGINE_TYPE_IMAGE");
        String selectCustomVid = d().get("SELECT_ENGINE_TYPE_CUSTOM_VIDEO");
        if (selectOne != null && !selectOne.isEmpty()) {
            a.info("selected webview render engine " + selectOne);
            this.b = context.a(context, d(), listener);
            return;
        }
        if (selectVideo != null && !selectVideo.isEmpty()) {
            a.info("selected webview render engine " + selectOne);
            this.b = context.b(context, d(), listener);
            return;
        }
        if (selectTwo != null && !selectTwo.isEmpty()) {
            a.info("selected mraid render engine " + selectTwo);
            this.b = context.d(context, d(), listener);
            return;
        }
        if (selectVAST != null && !selectVAST.isEmpty()) {
            a.info("selected vast render engine " + selectTwo);
            this.b = context.c(context, d(), listener);
            return;
        }
        if (selectImage != null && !selectImage.isEmpty()) {
            a.info("selected image render engine " + selectTwo);
            this.b = context.e(context, d(), listener);
        } else if (selectCustomVid != null && !selectCustomVid.isEmpty()) {
            a.info("selected custom video engine " + selectCustomVid);
            this.b = context.f(context, d(), listener);
        } else {
            a.info("couldn't detect ad type");
            throw new gv("Could not render ad unit");
        }
    }

    @Override // iqzone.gj
    public void a(gd onComplete) throws gv {
        this.b.a(onComplete);
    }

    @Override // iqzone.gj
    public void a() {
        a.debug("ad view shown " + this.b);
        if (this.b != null) {
            this.b.a();
        }
    }
}
