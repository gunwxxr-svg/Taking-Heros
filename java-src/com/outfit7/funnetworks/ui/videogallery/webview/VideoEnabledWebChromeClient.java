package com.outfit7.funnetworks.ui.videogallery.webview;

import android.app.Activity;
import android.media.MediaPlayer;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.VideoView;

/* JADX INFO: loaded from: classes3.dex */
public class VideoEnabledWebChromeClient extends WebChromeClient implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    private Activity activity;
    private boolean isVideoFullscreen = false;
    private WebChromeClient.CustomViewCallback videoViewCallback;
    private FrameLayout videoViewContainer;
    private VideoEnabledWebView webView;

    VideoEnabledWebChromeClient(VideoEnabledWebView webView, Activity activity) {
        this.webView = webView;
        this.activity = activity;
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            View focusedChild = frameLayout.getFocusedChild();
            this.isVideoFullscreen = true;
            this.videoViewContainer = frameLayout;
            this.videoViewCallback = callback;
            VideoEnabledWebView videoEnabledWebView = this.webView;
            FrameLayout frameLayout2 = this.videoViewContainer;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (frameLayout2 != null) {
                videoEnabledWebView.addView(frameLayout2, layoutParams);
            }
            this.webView.setVisibility(0);
            if (focusedChild instanceof VideoView) {
                VideoView videoView = (VideoView) focusedChild;
                videoView.setOnCompletionListener(this);
                videoView.setOnErrorListener(this);
            } else if (this.webView != null && this.webView.getSettings().getJavaScriptEnabled() && (focusedChild instanceof SurfaceView)) {
                String js = "javascript:var _ytrp_html5_video_last;";
                this.webView.loadUrl((((((((js + "var _ytrp_html5_video = document.getElementsByTagName('video')[0];") + "if (_ytrp_html5_video != undefined && _ytrp_html5_video != _ytrp_html5_video_last) {") + "_ytrp_html5_video_last = _ytrp_html5_video;") + "function _ytrp_html5_video_ended() {") + "_VideoEnabledWebView.notifyVideoEnd();") + "}") + "_ytrp_html5_video.addEventListener('ended', _ytrp_html5_video_ended);") + "}");
            }
            toggledFullscreen(true);
        }
    }

    private void toggledFullscreen(boolean fullscreen) {
        WindowManager.LayoutParams attrs = this.activity.getWindow().getAttributes();
        attrs.flags |= 1024;
        attrs.flags |= 128;
        if (fullscreen) {
            attrs.screenOrientation = 0;
        } else {
            attrs.screenOrientation = 1;
        }
        this.activity.getWindow().setAttributes(attrs);
        if (fullscreen) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(1);
            this.activity.setRequestedOrientation(0);
        } else {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(0);
            this.activity.setRequestedOrientation(1);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int requestedOrientation, WebChromeClient.CustomViewCallback callback) {
        onShowCustomView(view, callback);
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        if (this.isVideoFullscreen) {
            this.webView.removeView(this.videoViewContainer);
            if (this.videoViewCallback != null && !this.videoViewCallback.getClass().getName().contains(".chromium.")) {
                this.videoViewCallback.onCustomViewHidden();
            }
            this.isVideoFullscreen = false;
            this.videoViewCallback = null;
            this.videoViewContainer = null;
            toggledFullscreen(false);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        toggledFullscreen(false);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        return false;
    }

    boolean onBackPressed() {
        if (!this.isVideoFullscreen) {
            return false;
        }
        toggledFullscreen(false);
        return true;
    }

    boolean isVideoFullscreen() {
        return this.isVideoFullscreen;
    }
}
