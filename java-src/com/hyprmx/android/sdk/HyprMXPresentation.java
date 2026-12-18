package com.hyprmx.android.sdk;

import android.app.Activity;
import android.content.Context;
import com.hyprmx.android.sdk.api.data.OffersAvailableResponse;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.OfferHolder;
import com.hyprmx.android.sdk.utility.OnCanShowAdImpl;
import com.hyprmx.android.sdk.utility.OnOffersAvailableBaseImpl;
import com.hyprmx.android.sdk.utility.OnOffersAvailableResponseImpl;
import com.hyprmx.android.sdk.utility.OnOffersAvailableResponseListener;
import com.hyprmx.android.sdk.utility.OnOffersAvailableResponseReceivedImpl;
import com.hyprmx.android.sdk.utility.Utils;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HyprMXPresentation {
    protected boolean a = true;
    private List<HyprMXReward> b = null;
    private OnOffersAvailableBaseImpl c;

    public void setRewards(List<HyprMXReward> rewards) {
        Utils.checkRunningOnMainThread();
        this.b = rewards;
    }

    public void prepare(OnOffersAvailableResponseListener listener) {
        Utils.checkRunningOnMainThread();
        if (Utils.isBuildVersionUnsupported()) {
            if (listener != null) {
                HyprMXLog.d("No offers available because HyprMX SDK supports api 19 and above.");
                listener.onNoOffersAvailable(new OffersAvailableResponse());
                return;
            }
            return;
        }
        if (HyprMXHelper.getInstance() == null) {
            HyprMXLog.w("HyprMXHelper instance is null.");
            Context contextA = AppHolder.a();
            if (contextA != null) {
                HyprMXHelper.a(contextA);
            }
            listener.onError(0, new Exception("Request failed because HyprMXHelper had to be reinitialized"));
            return;
        }
        HyprMXLog.resetLoggedMessages();
        HyprMXLog.d("Prepare called.");
        this.c = new OnOffersAvailableResponseImpl(listener);
        DependencyHolder.a().a.requestOffers(this.c, this.b, ApiHelperImpl.INVENTORY_CHECK);
    }

    @Deprecated
    public void prepare(OfferHolder.OnOffersAvailableResponseReceivedListener listener) {
        Utils.checkRunningOnMainThread();
        if (Utils.isBuildVersionUnsupported()) {
            if (listener != null) {
                HyprMXLog.d("No offers available because HyprMX SDK supports api 19 and above.");
                listener.onNoOffersAvailable(new OffersAvailableResponse());
                return;
            }
            return;
        }
        if (HyprMXHelper.getInstance() == null) {
            HyprMXLog.w("HyprMXHelper instance is null. Reinitializing HyprMXHelper.");
            Context contextA = AppHolder.a();
            if (contextA != null) {
                HyprMXHelper.a(contextA);
            }
            listener.onError(0);
            return;
        }
        HyprMXLog.resetLoggedMessages();
        this.c = new OnOffersAvailableResponseReceivedImpl(listener);
        DependencyHolder.a().a.requestOffers(this.c, this.b, ApiHelperImpl.INVENTORY_CHECK);
    }

    public void show(Activity activity) {
        Utils.checkRunningOnMainThread();
        HyprMXLog.d("show method called.");
        if (HyprMXHelper.getInstance() == null) {
            HyprMXLog.w("HyprMXHelper instance is null. Reinitializing HyprMXHelper.");
            HyprMXHelper.a(activity);
            return;
        }
        if (DependencyHolder.a().a.isOfferAvailable() && this.a) {
            HyprMXLog.d("show");
            this.a = false;
            HyprMXHelper.a = new WeakReference<>(this);
            DependencyHolder.a().b.sendTrackImpression(ApiHelperImpl.IMPRESSION_TYPE_OFFER_IMPRESSION_ATTEMPT, null, null, 0, 0, 0, 0);
            HyprMXViewUtilities.handleTransition(activity, null, false);
            return;
        }
        if (!DependencyHolder.a().a.isOfferAvailable() && this.a) {
            HyprMXLog.w("No offers available");
        }
    }

    public void canShowAd(HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
        Utils.assertRunningOnMainThread();
        DependencyHolder.a().a.canShowAd(new OnCanShowAdImpl(onCanShowAdListener));
    }
}
