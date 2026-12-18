package com.outfit7.talkingfriends.vg;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.mopub.mobileads.resource.DrawableConstants;
import com.outfit7.funnetworks.tracker.EventTrackerProvider;
import com.outfit7.funnetworks.ui.dialog.ImmersiveDialog;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.ad.AdManager;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2;

/* JADX INFO: loaded from: classes2.dex */
public class VG {
    private static final long SESSION_LENGTH_SECONDS = 180;
    private static final String TAG = Logger.createTag(VG.class);
    private Activity activity;
    private int entered;
    public boolean isInDebugMode;
    private ExecutorService pool;
    public boolean showAds;
    private Dialog shownDialog;

    /* JADX INFO: loaded from: classes4.dex */
    public interface VGCallback {
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static /* synthetic */ int access$506(VG x0) {
        int i = x0.entered - 1;
        x0.entered = i;
        return i;
    }

    public void reportVGButtonImpression() {
        this.pool.execute(new Runnable() { // from class: com.outfit7.talkingfriends.vg.VG.1
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences prefs = VG.this.activity.getSharedPreferences("com.outfit7.vg", 0);
                long lastStart = prefs.getLong("last-vg-btn-act-start", 0L);
                long lastStop = prefs.getLong("last-vg-btn-act-stop", 0L);
                Logger.debug("==984==", "lastStart = %s", (Object) Long.valueOf(lastStart));
                Logger.debug("==984==", "lastStop = %s", (Object) Long.valueOf(lastStop));
                if (lastStart < lastStop || (lastStart == 0 && lastStop == 0)) {
                    lastStart = System.currentTimeMillis();
                    SharedPreferences.Editor editor = prefs.edit();
                    editor.putLong("last-vg-btn-act-start", lastStart);
                    editor.apply();
                }
                if (lastStart - lastStop >= 180000) {
                    Logger.debug("==984==", "reporting vg btn imp");
                    O7VASTActivity2.reportVGButtonImpression();
                    SharedPreferences.Editor editor2 = prefs.edit();
                    editor2.putLong("last-vg-btn-act-stop", System.currentTimeMillis());
                    editor2.apply();
                }
            }
        });
    }

    public void initVG() {
        O7VASTActivity2.initVG(this.activity);
        if (this.activity instanceof EventTrackerProvider) {
            O7VASTActivity2.setEventTracker(((EventTrackerProvider) this.activity).getEventTracker());
        }
    }

    public VG(Activity activity, boolean isInDebugMode) {
        this(activity, isInDebugMode, false);
    }

    public VG(Activity activity, boolean isInDebugMode, boolean showAds) {
        this.pool = Executors.newFixedThreadPool(1);
        this.activity = activity;
        this.showAds = showAds;
        this.isInDebugMode = isInDebugMode;
        O7VASTActivity2.isInDebugMode = isInDebugMode;
        initVG();
        Application app = activity.getApplication();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.outfit7.talkingfriends.vg.VG.2
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity2, Bundle savedInstanceState) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(final Activity activity2) {
                VG.this.pool.execute(new Runnable() { // from class: com.outfit7.talkingfriends.vg.VG.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (activity2 == VG.this.activity) {
                            Logger.debug("==984==", "onActivityStarted = %s", (Object) activity2);
                            long now = System.currentTimeMillis();
                            SharedPreferences prefs = activity2.getSharedPreferences("com.outfit7.vg", 0);
                            SharedPreferences.Editor editor = prefs.edit();
                            editor.putLong("last-vg-btn-act-start", now);
                            editor.apply();
                        }
                    }
                });
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(final Activity activity2) {
                VG.this.pool.execute(new Runnable() { // from class: com.outfit7.talkingfriends.vg.VG.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (activity2 == VG.this.activity) {
                            Logger.debug("==984==", "onActivityStopped = %s", (Object) activity2);
                            long now = System.currentTimeMillis();
                            SharedPreferences prefs = activity2.getSharedPreferences("com.outfit7.vg", 0);
                            SharedPreferences.Editor editor = prefs.edit();
                            editor.putLong("last-vg-btn-act-stop", now);
                            editor.apply();
                        }
                    }
                });
            }
        };
        if (activityLifecycleCallbacks != null) {
            app.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
        precacheAd();
    }

    public void show(Runnable fallback) {
        show(fallback, null);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class DlgState {
        boolean interrupted;

        private DlgState() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0065  */
    public void showProgress(final DlgState dlgState) {
        this.shownDialog = new ImmersiveDialog(this.activity, R.style.Theme.Translucent.NoTitleBar.Fullscreen) { // from class: com.outfit7.talkingfriends.vg.VG.3
            @Override // android.app.Dialog
            public void onBackPressed() {
                Logger.debug("==921==", "onBackPressed");
            }

            @Override // android.app.Dialog, android.view.Window.Callback
            public void onDetachedFromWindow() {
                Logger.debug("==921==", "onDetachedFromWindow");
                dlgState.interrupted = true;
            }

            @Override // android.app.Dialog, android.view.Window.Callback
            public void onWindowFocusChanged(boolean hasFocus) {
                Logger.debug("==921==", "onWindowFocusChanged = %s", (Object) Boolean.valueOf(hasFocus));
                dlgState.interrupted = !hasFocus;
            }
        };
        RelativeLayout relativeLayout = new RelativeLayout(this.activity);
        relativeLayout.setBackgroundColor(0);
        FrameLayout frameLayout = new FrameLayout(this.activity);
        frameLayout.setBackgroundColor(DrawableConstants.TRANSPARENT_GRAY);
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, -1);
        lp.addRule(13);
        frameLayout.setLayoutParams(lp);
        if (frameLayout != null) {
            relativeLayout.addView(frameLayout);
        }
        RelativeLayout relativeLayout2 = new RelativeLayout(this.activity);
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ProgressBar pb = new ProgressBar(this.activity);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
        params.addRule(13);
        pb.setLayoutParams(params);
        if (pb != null) {
            relativeLayout2.addView(pb);
            if (relativeLayout2 != null) {
                frameLayout.addView(relativeLayout2);
            }
        } else {
            frameLayout.addView(relativeLayout2);
        }
        this.shownDialog.setContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        this.shownDialog.setCancelable(false);
        this.shownDialog.setOwnerActivity(this.activity);
        this.shownDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.outfit7.talkingfriends.vg.VG.4
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                return keyCode == 84 && event.getRepeatCount() == 0;
            }
        });
        try {
            this.shownDialog.show();
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideProgress() {
        try {
            this.shownDialog.dismiss();
        } catch (Exception e) {
        }
    }

    public void show(Runnable fallback, String scene) {
        synchronized (this) {
            if (this.entered != 0) {
                Logger.debug("==921==", "already running");
                return;
            }
            this.entered++;
            long delay = 1000;
            try {
                O7VASTActivity2.reportVGButtonClick(scene);
                if (!O7VASTActivity2.isValid()) {
                    new Handler(Looper.getMainLooper()).post(fallback);
                    O7VASTActivity2.reportYTRedirect();
                    return;
                }
                new Object() { // from class: com.outfit7.talkingfriends.vg.VG.1C
                    RelativeLayout cover;
                };
                final DlgState dlgState = new DlgState();
                this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.vg.VG.5
                    @Override // java.lang.Runnable
                    public void run() {
                        VG.this.showProgress(dlgState);
                    }
                });
                boolean useVG = !O7VASTActivity2.forceOldVG() && (O7VASTActivity2.forceNewVG() || !this.showAds || O7VASTActivity2.havePaidAd() || O7VASTActivity2.fetchAd());
                if (dlgState.interrupted) {
                    Logger.debug("==921==", "interrupted");
                    O7VASTActivity2.reportWaitCancelled();
                } else if (useVG) {
                    Logger.debug("==921==", "have ad, starting the new VG");
                    Intent vastPlayerIntent = new Intent(this.activity, (Class<?>) O7VASTActivity2.class);
                    safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(vastPlayerIntent, "showAds", this.showAds);
                    O7VASTActivity2.reportVGRedirect();
                    safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.activity, vastPlayerIntent, 193);
                } else {
                    Logger.debug("==921==", "no ad, falling back to the old VG");
                    new Handler(Looper.getMainLooper()).post(fallback);
                    delay = 0;
                    O7VASTActivity2.reportYTRedirect();
                }
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.vg.VG.6
                    @Override // java.lang.Runnable
                    public void run() {
                        VG.this.hideProgress();
                    }
                }, delay);
            } finally {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.vg.VG.7
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (VG.this) {
                            VG.access$506(VG.this);
                        }
                    }
                }, 1000L);
            }
        }
    }

    public void precacheAd() {
        if (this.showAds) {
            AdManager.getAdManagerCallback().getAdManager().addRunAfterSetupTask(new Runnable() { // from class: com.outfit7.talkingfriends.vg.VG.8
                @Override // java.lang.Runnable
                public void run() {
                    O7VASTActivity2.precacheAd();
                }
            });
        }
    }
}
