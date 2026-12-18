package com.outfit7.funnetworks.ui.videogallery;

import android.app.Activity;
import android.support.annotation.NonNull;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;

/* JADX INFO: loaded from: classes3.dex */
abstract class VideoGalleryBase implements EventListener {
    private static final String TAG = VideoGalleryBase.class.getSimpleName();
    Activity mActivity;
    private BigQueryTracker mBigQueryTracker;

    abstract boolean canOpenUrl(String str);

    VideoGalleryBase(@NonNull Activity activity, @NonNull BigQueryTracker bigQueryTracker, @NonNull final EventBus eventBus) {
        this.mActivity = activity;
        this.mBigQueryTracker = bigQueryTracker;
        Util.postOnMainThread(new Runnable() { // from class: com.outfit7.funnetworks.ui.videogallery.VideoGalleryBase.1
            @Override // java.lang.Runnable
            public void run() {
                eventBus.addListener(-1, VideoGalleryBase.this);
                eventBus.addListener(-9, VideoGalleryBase.this);
            }
        });
    }

    final void sendEvent(String event) {
        sendEvent(event, null, null);
    }

    final void sendEvent(String event, String url, String room) {
        if (this.mBigQueryTracker != null) {
            BigQueryEvent.Builder bqEvent = BigQueryEvent.Builder.createBuilder(BigQueryCommonEventParams.GroupId.VideoGallery, event);
            bqEvent.setElapsedTime(GridManager.getGts(this.mActivity.getBaseContext()));
            if (event.equals(BigQueryCommonEventParams.EventId.VideoGalleryEnter)) {
                if (room != null) {
                    bqEvent.setP1(room);
                }
                bqEvent.setP2(url);
            }
            this.mBigQueryTracker.addEvent(bqEvent.build(this.mActivity.getBaseContext()), false);
            boolean result = this.mBigQueryTracker.sendEventsToBackend(false, true);
            if (!result) {
                Logger.warning(TAG, "Unable to send event '%s'. Check logs with TAG: 'BigQueryTracker' for details", (Object) event);
                return;
            }
            return;
        }
        Logger.warning(TAG, "BigQueryTracker is null. Unable to send event 'ad-summary'");
    }

    final void openVideoGallery(String url, VideoGalleryCallback callback) {
        openVideoGallery(url, null, callback);
    }

    void openVideoGallery(String url, String room, VideoGalleryCallback callback) {
        sendEvent(BigQueryCommonEventParams.EventId.VideoGalleryEnter, url, room);
    }
}
