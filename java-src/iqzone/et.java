package iqzone;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: NativeViewHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class et {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/et;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/et;-><clinit>()V");
            safedk_et_clinit_f3d535336bc82c8a44356a6ecb4cc2b3();
            startTimeStats.stopMeasure("Liqzone/et;-><clinit>()V");
        }
    }

    static void safedk_et_clinit_f3d535336bc82c8a44356a6ecb4cc2b3() {
        a = LoggerFactory.getLogger(et.class);
    }

    public static void a(@Nullable TextView textView, @Nullable String contents) {
        if (textView == null) {
            a.debug("Attempted to add text (" + contents + ") to null TextView.");
            return;
        }
        textView.setText((CharSequence) null);
        if (contents == null) {
            a.debug("Attempted to set TextView contents to null.");
        } else {
            textView.setText(contents);
        }
    }

    public static void a(ImageView privacyInformationIconImageView, String privacyInformationImageUrl, String privacyInformationClickthroughUrl, final Runnable clicked) {
        if (privacyInformationIconImageView != null) {
            if (clicked != null) {
                privacyInformationIconImageView.setOnClickListener(new View.OnClickListener() { // from class: iqzone.et.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        clicked.run();
                    }
                });
            }
            if (privacyInformationClickthroughUrl == null) {
                privacyInformationIconImageView.setImageDrawable(null);
                privacyInformationIconImageView.setOnClickListener(null);
                privacyInformationIconImageView.setVisibility(4);
                return;
            }
            Context context = privacyInformationIconImageView.getContext();
            if (context != null) {
                if (privacyInformationImageUrl == null) {
                    privacyInformationIconImageView.setImageBitmap(es.a());
                } else {
                    eq.a(privacyInformationIconImageView, privacyInformationImageUrl, (eq.a) null);
                }
                privacyInformationIconImageView.setVisibility(0);
            }
        }
    }
}
