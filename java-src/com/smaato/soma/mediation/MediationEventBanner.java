package com.smaato.soma.mediation;

import android.content.Context;
import android.view.View;
import com.smaato.soma.ErrorCode;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MediationEventBanner {

    /* JADX INFO: loaded from: classes2.dex */
    public interface MediationEventBannerListener {
        void onBannerClicked();

        void onBannerCollapsed();

        void onBannerExpanded();

        void onBannerFailed(ErrorCode errorCode);

        void onLeaveApplication();

        void onReceiveAd(View view);
    }

    public abstract void onInvalidate();

    protected void loadMediationBanner(Context context, MediationEventBannerListener mediationEventBannerListener, Map<String, String> localExtras, MediationNetworkInfo mediationNetworkInfo) {
    }
}
