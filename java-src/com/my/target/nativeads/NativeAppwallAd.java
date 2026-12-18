package com.my.target.nativeads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.widget.ImageView;
import com.my.target.aq;
import com.my.target.b;
import com.my.target.ce;
import com.my.target.ch;
import com.my.target.cl;
import com.my.target.common.BaseAd;
import com.my.target.common.MyTargetActivity;
import com.my.target.common.models.ImageData;
import com.my.target.core.engines.h;
import com.my.target.core.models.banners.i;
import com.my.target.fd;
import com.my.target.fg;
import com.my.target.fi;
import com.my.target.g;
import com.my.target.nativeads.banners.NativeAppwallBanner;
import com.my.target.nativeads.views.AppwallAdView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetCameraBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class NativeAppwallAd extends BaseAd {
    private static final String DEFAULT_TITLE = "Apps";
    private static final int DEFAULT_TITLE_BACKGROUND_COLOR = -12232093;
    private static final int DEFAULT_TITLE_SUPPLEMENTARY_COLOR = -13220531;
    private static final int DEFAULT_TITLE_TEXT_COLOR = -1;

    @NonNull
    private final ArrayList<NativeAppwallBanner> banners;

    @NonNull
    private final HashMap<NativeAppwallBanner, i> bannersMap;

    @NonNull
    private final ce clickHandler;

    @NonNull
    private final Context context;

    @Nullable
    private h engine;
    private boolean hideStatusBarInDialog;

    @Nullable
    private AppwallAdListener listener;

    @Nullable
    private fg section;

    @NonNull
    private String title;
    private int titleBackgroundColor;
    private int titleSupplementaryColor;
    private int titleTextColor;

    @Nullable
    private WeakReference<AppwallAdView> viewWeakReference;

    public interface AppwallAdListener {
        void onClick(@NonNull NativeAppwallBanner nativeAppwallBanner, @NonNull NativeAppwallAd nativeAppwallAd);

        void onDismiss(@NonNull NativeAppwallAd nativeAppwallAd);

        void onDisplay(@NonNull NativeAppwallAd nativeAppwallAd);

        void onLoad(@NonNull NativeAppwallAd nativeAppwallAd);

        void onNoAd(@NonNull String str, @NonNull NativeAppwallAd nativeAppwallAd);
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

    public static void loadImageToView(@NonNull ImageData imageData, @NonNull ImageView view) {
        ch.a(imageData, view);
    }

    public NativeAppwallAd(int slotId, @NonNull Context context) {
        super(slotId, b.a.l);
        this.clickHandler = ce.bw();
        this.bannersMap = new HashMap<>();
        this.banners = new ArrayList<>();
        this.title = DEFAULT_TITLE;
        this.titleBackgroundColor = DEFAULT_TITLE_BACKGROUND_COLOR;
        this.titleSupplementaryColor = DEFAULT_TITLE_SUPPLEMENTARY_COLOR;
        this.titleTextColor = -1;
        this.hideStatusBarInDialog = false;
        this.context = context;
        this.adConfig.setAutoLoadImages(true);
        g.c("NativeAppwallAd created. Version: 5.1.0");
    }

    @Nullable
    public final AppwallAdListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable AppwallAdListener listener) {
        this.listener = listener;
    }

    public final boolean isHideStatusBarInDialog() {
        return this.hideStatusBarInDialog;
    }

    public final void setHideStatusBarInDialog(boolean hideStatusBarInDialog) {
        this.hideStatusBarInDialog = hideStatusBarInDialog;
    }

    public final void setAutoLoadImages(boolean autoLoadImages) {
        this.adConfig.setAutoLoadImages(autoLoadImages);
    }

    public final boolean isAutoLoadImages() {
        return this.adConfig.isAutoLoadImages();
    }

    public final long getCachePeriod() {
        return this.adConfig.getCachePeriod();
    }

    public final void setCachePeriod(long cachePeriod) {
        this.adConfig.setCachePeriod(cachePeriod);
    }

    @NonNull
    public final ArrayList<NativeAppwallBanner> getBanners() {
        return this.banners;
    }

    @NonNull
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@NonNull String title) {
        this.title = title;
    }

    public final int getTitleBackgroundColor() {
        return this.titleBackgroundColor;
    }

    public final void setTitleBackgroundColor(int titleBackgroundColor) {
        this.titleBackgroundColor = titleBackgroundColor;
    }

    public final int getTitleSupplementaryColor() {
        return this.titleSupplementaryColor;
    }

    public final void setTitleSupplementaryColor(int titleSupplementaryColor) {
        this.titleSupplementaryColor = titleSupplementaryColor;
    }

    public final int getTitleTextColor() {
        return this.titleTextColor;
    }

    public final void setTitleTextColor(int titleTextColor) {
        this.titleTextColor = titleTextColor;
    }

    public final void load() {
        fd.newFactory(this.adConfig).a(new fd.b() { // from class: com.my.target.nativeads.NativeAppwallAd.1
            @Override // com.my.target.c.b
            /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
            public void b(@Nullable fg result, @Nullable String error) {
                NativeAppwallAd.this.handleResult(result, error);
            }
        }).a(this.context);
    }

    public final boolean hasNotifications() {
        Iterator<NativeAppwallBanner> it = this.bannersMap.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().isHasNotification()) {
                return true;
            }
        }
        return false;
    }

    public final void registerAppwallAdView(@NonNull AppwallAdView view) {
        unregisterAppwallAdView();
        this.viewWeakReference = new WeakReference<>(view);
        view.setAppwallAdViewListener(new AppwallAdView.AppwallAdViewListener() { // from class: com.my.target.nativeads.NativeAppwallAd.2
            @Override // com.my.target.nativeads.views.AppwallAdView.AppwallAdViewListener
            public void onBannersShow(@NonNull List<NativeAppwallBanner> banners) {
                NativeAppwallAd.this.handleBannersShow(banners);
            }

            @Override // com.my.target.nativeads.views.AppwallAdView.AppwallAdViewListener
            public void onBannerClick(@NonNull NativeAppwallBanner banner) {
                AppwallAdView appwallAdView;
                NativeAppwallAd.this.handleBannerClick(banner);
                if (NativeAppwallAd.this.viewWeakReference != null && (appwallAdView = (AppwallAdView) NativeAppwallAd.this.viewWeakReference.get()) != null) {
                    appwallAdView.notifyDataSetChanged();
                }
            }
        });
    }

    public final void unregisterAppwallAdView() {
        if (this.viewWeakReference != null) {
            AppwallAdView appwallAdView = this.viewWeakReference.get();
            if (appwallAdView != null) {
                appwallAdView.setAppwallAdViewListener(null);
            }
            this.viewWeakReference.clear();
            this.viewWeakReference = null;
        }
    }

    public final void show() {
        if (this.section != null && this.banners.size() > 0) {
            if (this.engine == null) {
                this.engine = h.a(this);
            }
            h hVar = this.engine;
            Context context = this.context;
            MyTargetActivity.activityEngine = hVar;
            Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
            if (!(context instanceof Activity)) {
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return;
        }
        g.c("NativeAppwallAd.show: No ad");
    }

    public final void showDialog() {
        if (this.section != null && this.banners.size() > 0) {
            if (this.engine == null) {
                this.engine = h.a(this);
            }
            this.engine.showDialog(this.context);
            return;
        }
        g.c("NativeAppwallAd.show: No ad");
    }

    public final void dismiss() {
        if (this.engine != null) {
            this.engine.dismiss();
        }
    }

    public final void destroy() {
        unregisterAppwallAdView();
        if (this.engine != null) {
            this.engine.destroy();
            this.engine = null;
        }
        this.listener = null;
    }

    public final void handleBannerClick(NativeAppwallBanner banner) {
        i iVar = this.bannersMap.get(banner);
        if (iVar != null) {
            this.clickHandler.a(iVar, this.context);
            if (this.section != null) {
                banner.setHasNotification(false);
                fi.a(this.section, this.adConfig).a(iVar, this.context);
            }
            if (this.listener != null) {
                this.listener.onClick(banner, this);
                return;
            }
            return;
        }
        g.a("unable to handle banner click: no internal banner for id " + banner.getId());
    }

    @Nullable
    public final String prepareBannerClickLink(NativeAppwallBanner banner) {
        i iVar = this.bannersMap.get(banner);
        if (iVar != null) {
            cl.a(iVar.getStatHolder().w("click"), this.context);
            if (this.section != null) {
                fi.a(this.section, this.adConfig).a(iVar, this.context);
            }
            return iVar.getTrackingLink();
        }
        g.a("unable to handle banner click: no internal banner for id " + banner.getId());
        return null;
    }

    public final void handleBannersShow(@NonNull List<NativeAppwallBanner> banners) {
        ArrayList arrayList = new ArrayList();
        for (NativeAppwallBanner nativeAppwallBanner : banners) {
            i iVar = this.bannersMap.get(nativeAppwallBanner);
            if (iVar != null) {
                arrayList.addAll(iVar.getStatHolder().w(aq.a.dn));
            } else {
                g.a("unable to handle banner show: no internal banner for id " + nativeAppwallBanner.getId());
            }
        }
        if (arrayList.size() > 0) {
            cl.a(arrayList, this.context);
        }
    }

    public final void handleBannerShow(@NonNull NativeAppwallBanner banner) {
        i iVar = this.bannersMap.get(banner);
        if (iVar != null) {
            cl.a(iVar.getStatHolder().w(aq.a.dn), this.context);
        } else {
            g.a("unable to handle banner show: no internal banner for id " + banner.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable fg result, @Nullable String error) {
        if (this.listener != null) {
            if (result == null) {
                AppwallAdListener appwallAdListener = this.listener;
                if (error == null) {
                    error = "no ad";
                }
                appwallAdListener.onNoAd(error, this);
                return;
            }
            this.section = result;
            for (i iVar : result.R()) {
                NativeAppwallBanner nativeAppwallBannerNewBanner = NativeAppwallBanner.newBanner(iVar);
                this.banners.add(nativeAppwallBannerNewBanner);
                this.bannersMap.put(nativeAppwallBannerNewBanner, iVar);
            }
            this.listener.onLoad(this);
        }
    }
}
