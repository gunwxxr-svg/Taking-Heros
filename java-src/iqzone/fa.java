package iqzone;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VideoAdInflater.java */
/* JADX INFO: loaded from: classes3.dex */
public class fa {
    private static final Logger a = null;
    private final Context b;
    private final fj c;
    private int d;
    private lf e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fa;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/fa;-><clinit>()V");
            safedk_fa_clinit_9fe149b1c871d6b9dfcc7876936634e8();
            startTimeStats.stopMeasure("Liqzone/fa;-><clinit>()V");
        }
    }

    static void safedk_fa_clinit_9fe149b1c871d6b9dfcc7876936634e8() {
        a = LoggerFactory.getLogger(fa.class);
    }

    public fa(fj iqzoneContext, Context context, int marginTop, Executor bulkThreads) {
        this.b = context;
        this.c = iqzoneContext;
        this.d = marginTop;
        this.e = new lf(new lb(bulkThreads));
    }

    public View a() {
        final ex drawables = new ex(this.c);
        final Handler handler = new ku();
        RelativeLayout relativeLayout = new RelativeLayout(this.b);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -2);
        params.rightMargin = nd.a(this.b.getResources(), 5);
        relativeLayout.setLayoutParams(params);
        relativeLayout.setId(ey.a);
        relativeLayout.setClickable(true);
        relativeLayout.setFocusable(false);
        relativeLayout.setFocusableInTouchMode(false);
        RelativeLayout someOtherLayout = new RelativeLayout(this.b);
        ViewGroup.LayoutParams paramsForSomeOtherLayout = new RelativeLayout.LayoutParams(-1, -1);
        someOtherLayout.setClickable(true);
        someOtherLayout.setFocusable(false);
        someOtherLayout.setFocusableInTouchMode(false);
        nj video = new nj(this.b);
        video.setId(ey.d);
        video.setBackgroundColor(0);
        RelativeLayout.LayoutParams paramsForVideo = new RelativeLayout.LayoutParams(-2, -2);
        paramsForVideo.addRule(13);
        video.setClickable(true);
        video.setFocusable(true);
        video.setFocusableInTouchMode(true);
        video.setKeepScreenOn(true);
        if (video != null) {
            someOtherLayout.addView(video, paramsForVideo);
        }
        if (someOtherLayout != null) {
            relativeLayout.addView(someOtherLayout, paramsForSomeOtherLayout);
        }
        final ImageButton button = new ImageButton(this.b);
        button.setId(ey.e);
        RelativeLayout.LayoutParams paramsForButton = new RelativeLayout.LayoutParams(nd.a(this.b.getResources(), 70), nd.a(this.b.getResources(), 70));
        paramsForButton.addRule(9);
        paramsForButton.addRule(10);
        if (Build.VERSION.SDK_INT > 10) {
            paramsForButton.setMargins(0, nd.a(this.b.getResources(), this.d), 0, 0);
        }
        button.setBackgroundColor(0);
        button.setFocusable(false);
        button.setFocusableInTouchMode(false);
        button.setPadding(0, 0, nd.a(this.b.getResources(), 15), nd.a(this.b.getResources(), 15));
        button.setScaleType(ImageView.ScaleType.FIT_XY);
        this.e.execute(new Runnable() { // from class: iqzone.fa.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Drawable closeIcon = ((ag) drawables.c.b()).a();
                    handler.post(new Runnable() { // from class: iqzone.fa.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            button.setImageDrawable(closeIcon);
                        }
                    });
                } catch (lp e) {
                    fa.a.error("<VideoAdInflater><1>, couldn't load close", (Throwable) e);
                }
            }
        });
        if (button != null) {
            relativeLayout.addView(button, paramsForButton);
        }
        SeekBar volume = new SeekBar(this.b);
        volume.setId(ey.s);
        RelativeLayout.LayoutParams paramsForVolume = new RelativeLayout.LayoutParams(nd.a(this.b.getResources(), 150), -2);
        paramsForVolume.addRule(1, ey.e);
        if (volume != null) {
            relativeLayout.addView(volume, paramsForVolume);
        }
        LinearLayout linearLayout = new LinearLayout(this.b);
        RelativeLayout.LayoutParams paramsLinear = new RelativeLayout.LayoutParams(-1, -2);
        paramsLinear.addRule(12);
        linearLayout.setFocusable(false);
        linearLayout.setFocusableInTouchMode(false);
        linearLayout.setOrientation(1);
        final ImageButton infoButton = new ImageButton(this.b);
        infoButton.setId(ey.f);
        LinearLayout.LayoutParams infoButtonParams = new LinearLayout.LayoutParams(nd.a(this.b.getResources(), 70), nd.a(this.b.getResources(), 70));
        infoButtonParams.gravity = 5;
        infoButton.setBackgroundColor(0);
        infoButton.setFocusable(false);
        infoButton.setFocusableInTouchMode(false);
        infoButton.setPadding(nd.a(this.b.getResources(), 15), nd.a(this.b.getResources(), 15), 0, 0);
        infoButton.setScaleType(ImageView.ScaleType.FIT_XY);
        this.e.execute(new Runnable() { // from class: iqzone.fa.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Drawable closeIcon = ((ag) drawables.a.b()).a();
                    handler.post(new Runnable() { // from class: iqzone.fa.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            infoButton.setImageDrawable(closeIcon);
                        }
                    });
                } catch (lp e) {
                    fa.a.error("<VideoAdInflater><2>, couldn't load close", (Throwable) e);
                }
            }
        });
        if (infoButton != null) {
            linearLayout.addView(infoButton, infoButtonParams);
        }
        RelativeLayout relativeLayout2 = new RelativeLayout(this.b);
        relativeLayout2.setId(ey.g);
        ViewGroup.LayoutParams paramsbuttonsBottom = new LinearLayout.LayoutParams(-1, nd.a(this.b.getResources(), 85));
        relativeLayout2.setFocusable(false);
        relativeLayout2.setFocusableInTouchMode(false);
        relativeLayout2.setBackgroundColor(1717986918);
        if (relativeLayout2 != null) {
            linearLayout.addView(relativeLayout2, paramsbuttonsBottom);
        }
        LinearLayout buttonsHolder = new LinearLayout(this.b);
        buttonsHolder.setId(ey.i);
        RelativeLayout.LayoutParams buttonsHolderParams = new RelativeLayout.LayoutParams(nd.a(this.b.getResources(), 200), nd.a(this.b.getResources(), 55));
        buttonsHolderParams.addRule(10);
        buttonsHolderParams.addRule(14);
        buttonsHolderParams.setMargins(0, 0, 0, 0);
        buttonsHolder.setFocusable(false);
        buttonsHolder.setFocusableInTouchMode(false);
        if (buttonsHolder != null) {
            relativeLayout2.addView(buttonsHolder, buttonsHolderParams);
        }
        final ImageButton restartButton = new ImageButton(this.b);
        restartButton.setId(ey.j);
        LinearLayout.LayoutParams restartButtonParams = new LinearLayout.LayoutParams(-1, -1);
        restartButtonParams.setMargins(nd.a(this.b.getResources(), 3), 0, nd.a(this.b.getResources(), 3), 0);
        restartButtonParams.weight = 1.0f;
        restartButton.setBackgroundColor(0);
        restartButton.setFocusable(false);
        restartButton.setFocusableInTouchMode(false);
        this.e.execute(new Runnable() { // from class: iqzone.fa.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Drawable closeIcon = ((ag) drawables.d.b()).a();
                    handler.post(new Runnable() { // from class: iqzone.fa.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            restartButton.setImageDrawable(closeIcon);
                        }
                    });
                } catch (lp e) {
                    fa.a.error("<VideoAdInflater><3>, couldn't load close", (Throwable) e);
                }
            }
        });
        restartButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (restartButton != null) {
            buttonsHolder.addView(restartButton, restartButtonParams);
        }
        final ImageButton pauseButton = new ImageButton(this.b);
        pauseButton.setId(ey.k);
        LinearLayout.LayoutParams pauseButtonParams = new LinearLayout.LayoutParams(-1, -1);
        pauseButtonParams.setMargins(nd.a(this.b.getResources(), 3), 0, nd.a(this.b.getResources(), 3), 0);
        pauseButtonParams.weight = 1.0f;
        pauseButton.setBackgroundColor(0);
        pauseButton.setFocusable(false);
        pauseButton.setFocusableInTouchMode(false);
        this.e.execute(new Runnable() { // from class: iqzone.fa.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Drawable closeIcon = ((ag) drawables.e.b()).a();
                    handler.post(new Runnable() { // from class: iqzone.fa.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            pauseButton.setImageDrawable(closeIcon);
                        }
                    });
                } catch (lp e) {
                    fa.a.error("<VideoAdInflater><4>, couldn't load close", (Throwable) e);
                }
            }
        });
        pauseButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (pauseButton != null) {
            buttonsHolder.addView(pauseButton, pauseButtonParams);
        }
        final ImageButton forwardButton = new ImageButton(this.b);
        forwardButton.setId(ey.l);
        LinearLayout.LayoutParams forwardButtonParams = new LinearLayout.LayoutParams(-1, -1);
        forwardButtonParams.setMargins(nd.a(this.b.getResources(), 3), 0, nd.a(this.b.getResources(), 3), 0);
        forwardButtonParams.weight = 1.0f;
        forwardButton.setBackgroundColor(0);
        forwardButton.setFocusable(false);
        forwardButton.setFocusableInTouchMode(false);
        this.e.execute(new Runnable() { // from class: iqzone.fa.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Drawable closeIcon = ((ag) drawables.f.b()).a();
                    handler.post(new Runnable() { // from class: iqzone.fa.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            forwardButton.setImageDrawable(closeIcon);
                        }
                    });
                } catch (lp e) {
                    fa.a.error("<VideoAdInflater><5>, couldn't load close", (Throwable) e);
                }
            }
        });
        forwardButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (forwardButton != null) {
            buttonsHolder.addView(forwardButton, forwardButtonParams);
        }
        SeekBar videoProgress = new SeekBar(this.b);
        videoProgress.setId(ey.h);
        RelativeLayout.LayoutParams videoProgressParams = new RelativeLayout.LayoutParams(-1, -2);
        videoProgressParams.addRule(3, ey.i);
        videoProgressParams.setMargins(nd.a(this.b.getResources(), 35), 0, nd.a(this.b.getResources(), 35), 0);
        videoProgress.setFocusable(false);
        videoProgress.setFocusableInTouchMode(false);
        if (videoProgress != null) {
            relativeLayout2.addView(videoProgress, videoProgressParams);
        }
        TextView progressTime = new TextView(this.b);
        progressTime.setId(ey.m);
        RelativeLayout.LayoutParams progressTimeParams = new RelativeLayout.LayoutParams(-2, -2);
        progressTimeParams.addRule(8, ey.h);
        progressTimeParams.addRule(5, ey.h);
        progressTimeParams.addRule(9);
        progressTimeParams.setMargins(nd.a(this.b.getResources(), 3), 0, 0, 0);
        progressTime.setText("0:00");
        progressTime.setFocusable(false);
        progressTime.setFocusableInTouchMode(false);
        if (progressTime != null) {
            relativeLayout2.addView(progressTime, progressTimeParams);
        }
        if (linearLayout != null) {
            relativeLayout.addView(linearLayout, paramsLinear);
        }
        return relativeLayout;
    }
}
