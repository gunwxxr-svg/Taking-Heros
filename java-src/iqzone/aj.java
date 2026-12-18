package iqzone;

import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AndroidIQzoneViewGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class aj implements fp {
    private static final Logger a = null;
    private final ViewGroup b;
    private final fj c;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/aj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/aj;-><clinit>()V");
            safedk_aj_clinit_265df514a7364a86ab2be650fb16a23a();
            startTimeStats.stopMeasure("Liqzone/aj;-><clinit>()V");
        }
    }

    static void safedk_aj_clinit_265df514a7364a86ab2be650fb16a23a() {
        a = LoggerFactory.getLogger(aj.class);
    }

    public aj(fj context, ViewGroup returnVal) {
        this.c = context;
        this.b = returnVal;
    }

    @Override // iqzone.fp
    public void a(fo iQzoneView, fm iQzoneLayoutParams) {
        a.debug("iqzoneView " + iQzoneView + " params " + iQzoneLayoutParams);
        View androidView = ((ai) iQzoneView).b();
        if (iQzoneLayoutParams == null) {
            a.debug("was null");
            ViewGroup viewGroup = this.b;
            if (androidView != null) {
                viewGroup.addView(androidView);
                return;
            }
            return;
        }
        a.debug("1");
        ViewGroup.LayoutParams androidParams = ((ah) iQzoneLayoutParams).a();
        a.debug("2");
        if (androidParams == null) {
            a.debug("3");
            ViewGroup viewGroup2 = this.b;
            if (androidView != null) {
                viewGroup2.addView(androidView);
                return;
            }
            return;
        }
        a.debug(Values.VAST_VERSION);
        ViewGroup viewGroup3 = this.b;
        if (androidView != null) {
            viewGroup3.addView(androidView, androidParams);
        }
    }

    @Override // iqzone.fo
    public Object b() {
        return this.b;
    }
}
