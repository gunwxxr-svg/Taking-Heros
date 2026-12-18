package com.outfit7.funnetworks.ui.videogallery;

import android.app.Activity;
import android.content.DialogInterface;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.ui.videogallery.webview.VideoGalleryDialog;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.event.EventBus;

/* JADX INFO: loaded from: classes2.dex */
public class VideoGalleryWebView extends VideoGalleryBase {
    private static final String TAG = VideoGalleryWebView.class.getSimpleName();
    private boolean shownDialog;
    private VideoGalleryDialog videoGalleryDialog;

    VideoGalleryWebView(Activity activity, BigQueryTracker bigQueryTracker, EventBus eventBus) {
        super(activity, bigQueryTracker, eventBus);
        this.shownDialog = false;
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -9:
                return;
            case -1:
                Logger.debug(TAG, "Received event MAIN_ACTIVITY_ON_RESUME");
                if (this.videoGalleryDialog != null && !this.videoGalleryDialog.isShowing()) {
                    if (this.shownDialog) {
                        Logger.debug(TAG, "Sending '%s' event from onEvent()", (Object) BigQueryCommonEventParams.EventId.VideoGalleryExit);
                        sendEvent(BigQueryCommonEventParams.EventId.VideoGalleryExit);
                        this.shownDialog = false;
                    }
                    if (this.videoGalleryDialog != null) {
                        this.videoGalleryDialog.dismiss();
                    }
                    this.videoGalleryDialog = null;
                    return;
                }
                return;
            default:
                throw new IllegalStateException("Unhandled event in VideoGalleryWebView: " + eventId);
        }
    }

    @Override // com.outfit7.funnetworks.ui.videogallery.VideoGalleryBase
    void openVideoGallery(String url, String room, final VideoGalleryCallback callback) {
        super.openVideoGallery(url, room, callback);
        if (url == null) {
            Logger.debug(TAG, "Called openVideoGalleryViewWithUrl with null url");
            return;
        }
        final String url2 = url.replace("o7internal", "");
        if (callback != null) {
            callback.onVideoGalleryStart();
        }
        Util.postOnMainThread(new Runnable() { // from class: com.outfit7.funnetworks.ui.videogallery.VideoGalleryWebView.1
            @Override // java.lang.Runnable
            public void run() {
                VideoGalleryWebView.this.videoGalleryDialog = new VideoGalleryDialog(VideoGalleryWebView.this.mActivity);
                VideoGalleryWebView.this.videoGalleryDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.outfit7.funnetworks.ui.videogallery.VideoGalleryWebView.1.1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialog) {
                        Logger.debug(VideoGalleryWebView.TAG, "Dialog dismissing");
                        VideoGalleryWebView.this.sendEvent(BigQueryCommonEventParams.EventId.VideoGalleryExit);
                        VideoGalleryWebView.this.shownDialog = false;
                        if (callback != null) {
                            callback.onVideoGalleryFinish();
                        }
                    }
                });
                VideoGalleryWebView.this.videoGalleryDialog.loadUrl(url2);
                VideoGalleryWebView.this.videoGalleryDialog.show();
                VideoGalleryWebView.this.shownDialog = true;
            }
        });
    }

    @Override // com.outfit7.funnetworks.ui.videogallery.VideoGalleryBase
    boolean canOpenUrl(String url) {
        int responseCode = -1;
        try {
            MyHttpResponse response = RESTClient.getResponse(url);
            responseCode = response.getResponseCode();
            response.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return responseCode == 200;
    }
}
