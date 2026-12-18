package iqzone;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: EmptyOverlayInflator.java */
/* JADX INFO: loaded from: classes5.dex */
public class k {
    private static final Logger b = null;
    public final Executor a;
    private final Context c;
    private int e = 70;
    private final boolean d = true;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/k;-><clinit>()V");
            safedk_k_clinit_67a2f898407c61a726767b2705ddc69b();
            startTimeStats.stopMeasure("Liqzone/k;-><clinit>()V");
        }
    }

    static void safedk_k_clinit_67a2f898407c61a726767b2705ddc69b() {
        b = LoggerFactory.getLogger(k.class);
    }

    public k(Context context, Executor bulkThreads) {
        this.a = new lf(bulkThreads);
        this.c = context;
    }

    public ViewGroup a() {
        final ex drawables = new ex(new al(this.c.getApplicationContext(), new lc(Executors.newFixedThreadPool(10))));
        final Handler handler = new af(Looper.getMainLooper());
        RelativeLayout top = new RelativeLayout(this.c);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        top.setLayoutParams(params);
        top.setBackgroundColor(-16777216);
        top.setId(ey.a);
        top.setClickable(false);
        top.setFocusable(false);
        top.setFocusableInTouchMode(false);
        LinearLayout holder = new LinearLayout(this.c);
        RelativeLayout.LayoutParams holderParams = new RelativeLayout.LayoutParams(-1, -1);
        holder.setId(ey.b);
        holderParams.addRule(13, -1);
        holder.setClickable(true);
        holder.setFocusable(true);
        holder.setFocusableInTouchMode(true);
        holder.setOrientation(1);
        if (holder != null) {
            top.addView(holder, holderParams);
        }
        if (this.d) {
            final ImageButton button = new ImageButton(this.c);
            button.setId(ey.c);
            RelativeLayout.LayoutParams buttonParams = new RelativeLayout.LayoutParams(nd.a(this.c.getResources(), this.e), nd.a(this.c.getResources(), this.e));
            buttonParams.addRule(11, -1);
            buttonParams.addRule(10, -1);
            button.setBackgroundColor(0);
            button.setFocusable(false);
            button.setFocusableInTouchMode(false);
            button.setPadding(nd.a(this.c.getResources(), 15), 0, 0, nd.a(this.c.getResources(), 15));
            button.setScaleType(ImageView.ScaleType.FIT_XY);
            IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.k.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final ag closeIcon = (ag) drawables.b.b();
                        handler.post(new Runnable() { // from class: iqzone.k.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                button.setImageDrawable(closeIcon.a());
                            }
                        });
                    } catch (lp e) {
                        k.b.error("<EmptyOverlayInflator><1>, couldn't load close", (Throwable) e);
                    }
                }
            });
            if (button != null) {
                top.addView(button, buttonParams);
            }
        }
        return top;
    }
}
