package com.mopub.nativeads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class MediaViewHolder {

    @VisibleForTesting
    static final MediaViewHolder EMPTY_MEDIA_VIEW_HOLDER = null;

    @Nullable
    TextView callToActionView;

    @Nullable
    ImageView iconImageView;

    @Nullable
    View mainView;

    @Nullable
    MediaLayout mediaLayout;

    @Nullable
    ImageView privacyInformationIconImageView;

    @Nullable
    TextView textView;

    @Nullable
    TextView titleView;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaViewHolder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaViewHolder;-><clinit>()V");
            safedk_MediaViewHolder_clinit_d39635fc3ce0bba6f2dab596d8315502();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaViewHolder;-><clinit>()V");
        }
    }

    static void safedk_MediaViewHolder_clinit_d39635fc3ce0bba6f2dab596d8315502() {
        EMPTY_MEDIA_VIEW_HOLDER = new MediaViewHolder();
    }

    private MediaViewHolder() {
    }

    @NonNull
    static MediaViewHolder fromViewBinder(@NonNull View view, @NonNull MediaViewBinder mediaViewBinder) {
        MediaViewHolder mediaViewHolder = new MediaViewHolder();
        mediaViewHolder.mainView = view;
        try {
            mediaViewHolder.titleView = (TextView) view.findViewById(mediaViewBinder.titleId);
            mediaViewHolder.textView = (TextView) view.findViewById(mediaViewBinder.textId);
            mediaViewHolder.callToActionView = (TextView) view.findViewById(mediaViewBinder.callToActionId);
            mediaViewHolder.mediaLayout = (MediaLayout) view.findViewById(mediaViewBinder.mediaLayoutId);
            mediaViewHolder.iconImageView = (ImageView) view.findViewById(mediaViewBinder.iconImageId);
            mediaViewHolder.privacyInformationIconImageView = (ImageView) view.findViewById(mediaViewBinder.privacyInformationIconImageId);
            return mediaViewHolder;
        } catch (ClassCastException exception) {
            MoPubLog.w("Could not cast from id in MediaViewBinder to expected View type", exception);
            return EMPTY_MEDIA_VIEW_HOLDER;
        }
    }
}
