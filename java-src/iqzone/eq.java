package iqzone;

import android.content.Context;
import android.widget.ImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: NativeImageHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class eq {
    static int a;
    private static final Logger b = null;

    /* JADX INFO: compiled from: NativeImageHelper.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a();

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/eq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/eq;-><clinit>()V");
            safedk_eq_clinit_7f36e3f7ab7419f77049d71484515bf7();
            startTimeStats.stopMeasure("Liqzone/eq;-><clinit>()V");
        }
    }

    static void safedk_eq_clinit_7f36e3f7ab7419f77049d71484515bf7() {
        b = LoggerFactory.getLogger(eq.class);
    }

    public static void a(Context context, List<String> imageUrls, final a imageListener) {
        a = 0;
        for (String imageUrl : imageUrls) {
            ki.a(context).a(imageUrl).a(new js() { // from class: iqzone.eq.1
                @Override // iqzone.js
                public void a() {
                    eq.a++;
                }

                @Override // iqzone.js
                public void b() {
                    if (imageListener != null) {
                        imageListener.b();
                    }
                }
            });
        }
        if (a == imageUrls.size()) {
            if (imageListener != null) {
                imageListener.a();
            }
        } else if (imageListener != null) {
            imageListener.b();
        }
    }

    public static void a(ImageView imageView, final String url, final a imageListener) {
        ki.a(imageView.getContext().getApplicationContext()).a(url).a(imageView, new js() { // from class: iqzone.eq.2
            @Override // iqzone.js
            public void a() {
                eq.b.debug("image load success " + url);
                if (imageListener != null) {
                    imageListener.a();
                }
            }

            @Override // iqzone.js
            public void b() {
                eq.b.debug("image load failure " + url);
                if (imageListener != null) {
                    imageListener.b();
                }
            }
        });
    }
}
