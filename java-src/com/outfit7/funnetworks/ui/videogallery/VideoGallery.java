package com.outfit7.funnetworks.ui.videogallery;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.HandlerFactory;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.event.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class VideoGallery {
    private static final String TAG = VideoGallery.class.getSimpleName();
    private Activity mActivity;
    private BigQueryTracker mBigQueryTracker;
    private EventBus mEventBus;

    public VideoGallery(Activity activity, BigQueryTracker bigQueryTracker, EventBus eventBus) {
        this.mActivity = activity;
        this.mBigQueryTracker = bigQueryTracker;
        this.mEventBus = eventBus;
    }

    public void openVideoGallery(VideoGalleryCallback callback) {
        openVideoGallery(null, null, callback);
    }

    public void openVideoGallery(String url, VideoGalleryCallback callback) {
        openVideoGallery(url, null, callback);
    }

    public void openVideoGallery(final String showUrl, final String room, final VideoGalleryCallback callback) {
        HandlerFactory.createHandler(VideoGallery.class).post(new Runnable() { // from class: com.outfit7.funnetworks.ui.videogallery.VideoGallery.1
            @Override // java.lang.Runnable
            public void run() {
                String url = showUrl;
                if (url == null || url.equals("") || VideoGallery.this.getVideoGalleryImplementation(url) == null) {
                    url = VideoGallery.getVideoGalleryRedirectUrl(VideoGallery.this.mActivity.getBaseContext());
                }
                VideoGalleryBase videoGallery = VideoGallery.this.getVideoGalleryImplementation(url);
                if (videoGallery == null) {
                    Logger.debug(VideoGallery.TAG, "Canceling open video gallery. Trying to open invalid url");
                } else {
                    videoGallery.openVideoGallery(url, room, callback);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VideoGalleryBase getVideoGalleryImplementation(String url) {
        VideoGalleryBase videoGallery;
        if (url == null || url.equals("")) {
            return null;
        }
        if (url.contains("o7internal")) {
            videoGallery = new VideoGalleryWebView(this.mActivity, this.mBigQueryTracker, this.mEventBus);
        } else {
            videoGallery = new VideoGalleryYoutube(this.mActivity, this.mBigQueryTracker, this.mEventBus);
        }
        if (videoGallery.canOpenUrl(url)) {
            return videoGallery;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getVideoGalleryRedirectUrl(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("prefs", 0);
        String regularURL = prefs.getString(GridManager.PREFS_VIDEO_GALLERY_REDIRECT_URL, null);
        String childUnsafeURL = prefs.getString(GridManager.PREFS_VIDEO_GALLERY_REDIRECT_URL_CHILD_UNSAFE, null);
        return ((childUnsafeURL == null || AgeGateInfo.getStoredAgeGatePassed(context)) && childUnsafeURL != null) ? childUnsafeURL : regularURL;
    }

    public static boolean isVideoGalleryUrlAvailable(Context context) {
        return getVideoGalleryRedirectUrl(context) != null;
    }
}
