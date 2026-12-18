package com.my.target.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.BaseAd;
import com.my.target.common.MyTargetActivity;
import com.my.target.core.engines.c;
import com.my.target.core.models.banners.d;
import com.my.target.dp;
import com.my.target.dv;
import com.my.target.g;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class InterstitialAd extends BaseAd {

    @NonNull
    private final Context context;

    @Nullable
    private c engine;
    private boolean hideStatusBarInDialog;

    @Nullable
    private InterstitialAdListener listener;

    /* JADX INFO: loaded from: classes4.dex */
    public interface InterstitialAdListener {
        void onClick(@NonNull InterstitialAd interstitialAd);

        void onDismiss(@NonNull InterstitialAd interstitialAd);

        void onDisplay(@NonNull InterstitialAd interstitialAd);

        void onLoad(@NonNull InterstitialAd interstitialAd);

        void onNoAd(@NonNull String str, @NonNull InterstitialAd interstitialAd);

        void onVideoCompleted(@NonNull InterstitialAd interstitialAd);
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

    public InterstitialAd(int slotId, @NonNull Context context) {
        super(slotId, "fullscreen");
        this.hideStatusBarInDialog = false;
        this.context = context;
        g.c("InterstitialAd created. Version: 5.1.0");
    }

    public final boolean isHideStatusBarInDialog() {
        return this.hideStatusBarInDialog;
    }

    public final void setHideStatusBarInDialog(boolean hideStatusBarInDialog) {
        this.hideStatusBarInDialog = hideStatusBarInDialog;
    }

    @Nullable
    public final InterstitialAdListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable InterstitialAdListener listener) {
        this.listener = listener;
    }

    public final void load() {
        dp.newFactory(this.adConfig).a(new dp.b() { // from class: com.my.target.ads.InterstitialAd.1
            @Override // com.my.target.c.b
            /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
            public void b(@Nullable dv result, @Nullable String error) {
                InterstitialAd.this.handleResult(result, error);
            }
        }).a(this.context);
    }

    public final void show() {
        if (this.engine == null) {
            g.c("InterstitialAd.show: No ad");
            return;
        }
        c cVar = this.engine;
        Context context = this.context;
        MyTargetActivity.activityEngine = cVar;
        Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
        if (!(context instanceof Activity)) {
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    public final void showDialog() {
        if (this.engine == null) {
            g.c("InterstitialAd.showDialog: No ad");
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
    public void handleResult(@Nullable dv result, @Nullable String error) {
        if (this.listener != null) {
            d dVarJ = result == null ? null : result.j();
            if (dVarJ == null) {
                InterstitialAdListener interstitialAdListener = this.listener;
                if (error == null) {
                    error = "no ad";
                }
                interstitialAdListener.onNoAd(error, this);
                return;
            }
            this.engine = c.a(this, dVarJ, result);
            if (this.engine != null) {
                this.listener.onLoad(this);
            } else {
                this.listener.onNoAd("no ad", this);
            }
        }
    }
}
