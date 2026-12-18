package com.my.target.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.b;
import com.my.target.common.BaseAd;
import com.my.target.common.MyTargetActivity;
import com.my.target.core.engines.g;
import com.my.target.ds;
import com.my.target.dw;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class InterstitialSliderAd extends BaseAd {

    @NonNull
    private final Context context;

    @Nullable
    private g engine;
    private boolean hideStatusBarInDialog;

    @Nullable
    private InterstitialSliderAdListener listener;

    public interface InterstitialSliderAdListener {
        void onClick(@NonNull InterstitialSliderAd interstitialSliderAd);

        void onDismiss(@NonNull InterstitialSliderAd interstitialSliderAd);

        void onDisplay(@NonNull InterstitialSliderAd interstitialSliderAd);

        void onLoad(@NonNull InterstitialSliderAd interstitialSliderAd);

        void onNoAd(@NonNull String str, @NonNull InterstitialSliderAd interstitialSliderAd);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.my.target");
        myTargetCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public final boolean isHideStatusBarInDialog() {
        return this.hideStatusBarInDialog;
    }

    public final void setHideStatusBarInDialog(boolean hideStatusBarInDialog) {
        this.hideStatusBarInDialog = hideStatusBarInDialog;
    }

    @Nullable
    public final InterstitialSliderAdListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable InterstitialSliderAdListener listener) {
        this.listener = listener;
    }

    public InterstitialSliderAd(int slotId, @NonNull Context context) {
        super(slotId, b.a.j);
        this.hideStatusBarInDialog = false;
        this.context = context;
        com.my.target.g.c("InterstitialSliderAd created. Version: 5.1.0");
    }

    public final void load() {
        ds.newFactory(this.adConfig).a(new ds.b() { // from class: com.my.target.ads.InterstitialSliderAd.1
            @Override // com.my.target.c.b
            /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
            public void b(@Nullable dw result, @Nullable String error) {
                InterstitialSliderAd.this.handleResult(result, error);
            }
        }).a(this.context);
    }

    public final void show() {
        if (this.engine == null) {
            com.my.target.g.c("InterstitialSliderAd.show: No ad");
            return;
        }
        g gVar = this.engine;
        Context context = this.context;
        MyTargetActivity.activityEngine = gVar;
        Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
        if (!(context instanceof Activity)) {
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    public final void showDialog() {
        if (this.engine == null) {
            com.my.target.g.c("InterstitialSliderAd.showDialog: No ad");
        } else {
            this.engine.showDialog(this.context);
        }
    }

    public final void dismiss() {
        if (this.engine != null) {
            this.engine.dismiss();
        }
    }

    public final void destroy() {
        if (this.engine != null) {
            this.engine.dismiss();
            this.engine = null;
        }
        this.listener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable dw result, @Nullable String error) {
        if (this.listener != null) {
            if (result == null) {
                InterstitialSliderAdListener interstitialSliderAdListener = this.listener;
                if (error == null) {
                    error = "no ad";
                }
                interstitialSliderAdListener.onNoAd(error, this);
                return;
            }
            this.engine = g.a(this, result);
            this.listener.onLoad(this);
        }
    }
}
