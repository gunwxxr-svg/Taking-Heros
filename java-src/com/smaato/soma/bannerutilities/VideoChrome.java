package com.smaato.soma.bannerutilities;

import android.R;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.VideoView;
import com.smaato.soma.ActivityIntentHandler;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;

/* JADX INFO: loaded from: classes3.dex */
public class VideoChrome {
    private static final String TAG = "Banner Client";
    AbstractBannerPackage mBannerPackage;

    public VideoChrome(AbstractBannerPackage mBannerPackage) {
        this.mBannerPackage = mBannerPackage;
    }

    protected VideoChromeClient getWebChromeClient() {
        return new VideoChromeClientImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        return this.mBannerPackage.getContext();
    }

    /* JADX INFO: loaded from: classes4.dex */
    class VideoSubView implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
        private VideoView mVideoView = null;
        private FrameLayout mNewParent = null;

        VideoSubView() {
        }

        private FrameLayout findRootLayout(View view) {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.1
            });
            View rootView = view.getRootView();
            return (FrameLayout) rootView.findViewById(R.id.content);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getOpenLogMessage(String clickUrl) {
            return "Opening URL " + clickUrl + " in external browser.";
        }

        public void closeVideo() {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.2
            });
            Debugger.showLog(new LogMessage("VideoSubView", "closeVideo", 1, DebugCategory.DEBUG));
            if (this.mVideoView != null) {
                this.mVideoView.stopPlayback();
                this.mNewParent.removeView(this.mVideoView);
                this.mVideoView = null;
            }
        }

        public void startVideo(View currentView, String videoUrl, final String clickUrl) {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.3
            });
            this.mVideoView = new VideoView(VideoChrome.this.getContext());
            this.mNewParent = findRootLayout(currentView);
            FrameLayout frameLayout = this.mNewParent;
            VideoView videoView = this.mVideoView;
            if (videoView != null) {
                frameLayout.addView(videoView);
            }
            this.mVideoView.setVideoURI(Uri.parse(videoUrl));
            this.mVideoView.setOnCompletionListener(this);
            this.mVideoView.setOnErrorListener(this);
            this.mVideoView.setOnKeyListener(new View.OnKeyListener() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.4
                @Override // android.view.View.OnKeyListener
                public boolean onKey(final View currentView2, final int keyCode, final KeyEvent event) {
                    return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.4.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Boolean process() throws Exception {
                            if (currentView2 == null) {
                                return false;
                            }
                            if (keyCode == 4 && event.getAction() == 1) {
                                Debugger.showLog(new LogMessage("VideoTest", "Back key pressed", 1, DebugCategory.DEBUG));
                                VideoSubView.this.closeVideo();
                                return true;
                            }
                            return false;
                        }
                    }.execute().booleanValue();
                }
            });
            this.mVideoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.5
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(final MediaPlayer mediaPlayer) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.5.1
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            mediaPlayer.start();
                            return null;
                        }
                    }.execute();
                }
            });
            currentView.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.6
                @Override // android.view.View.OnClickListener
                public void onClick(View clickedView) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.6.1
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            Debugger.showLog(new LogMessage(VideoChrome.TAG, VideoSubView.this.getOpenLogMessage(clickUrl), 1, DebugCategory.DEBUG));
                            ActivityIntentHandler.openBrowserApp(clickUrl, VideoChrome.this.getContext());
                            return null;
                        }
                    }.execute();
                }
            });
            this.mVideoView.setOnTouchListener(new View.OnTouchListener() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.7
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View touchedView, final MotionEvent event) {
                    return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.7.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Boolean process() throws Exception {
                            if (event.getAction() == 1) {
                                Debugger.showLog(new LogMessage(VideoChrome.TAG, VideoSubView.this.getOpenLogMessage(clickUrl), 1, DebugCategory.DEBUG));
                                ActivityIntentHandler.openBrowserApp(clickUrl, VideoChrome.this.getContext());
                            }
                            return false;
                        }
                    }.execute().booleanValue();
                }
            });
            this.mVideoView.requestFocus();
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mp, int what, int extra) {
            return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.8
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.smaato.soma.CrashReportTemplate
                public Boolean process() throws Exception {
                    VideoSubView.this.closeVideo();
                    return false;
                }
            }.execute().booleanValue();
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoSubView.9
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    VideoSubView.this.closeVideo();
                    return null;
                }
            }.execute();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public class VideoChromeClient extends WebChromeClient {
        protected VideoChromeDelegate delegate = null;

        VideoChromeClient() {
        }

        public VideoChromeDelegate getDelegate() {
            return this.delegate;
        }

        public void setDelegate(VideoChromeDelegate delegate) {
            this.delegate = delegate;
        }

        public void closeVideo() {
        }
    }

    class VideoChromeClientImpl extends VideoChromeClient implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
        private static final int PROGRESS_COMPLETE = 100;
        private FrameLayout mNewParent;
        private VideoView mVideoView;
        private WebChromeClient.CustomViewCallback mViewCallback;

        VideoChromeClientImpl() {
            super();
            this.mViewCallback = null;
            this.mVideoView = null;
            this.mNewParent = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public FrameLayout findRootLayout(View view) {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClientImpl.1
            });
            View rootView = view.getRootView();
            return (FrameLayout) rootView.findViewById(R.id.content);
        }

        @Override // com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClient
        public void closeVideo() {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClientImpl.2
            });
            if (this.mVideoView != null) {
                Debugger.showLog(new LogMessage("VideoChromeClient", "closeVideo", 1, DebugCategory.DEBUG));
                this.mVideoView.stopPlayback();
                this.mNewParent.removeView(this.mVideoView);
                this.mViewCallback.onCustomViewHidden();
                this.mVideoView = null;
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View v, WebChromeClient.CustomViewCallback callback) {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClientImpl.3
            });
            super.onShowCustomView(v, callback);
            new AnonymousClass4(callback, v, this).execute();
        }

        /* JADX INFO: renamed from: com.smaato.soma.bannerutilities.VideoChrome$VideoChromeClientImpl$4, reason: invalid class name */
        class AnonymousClass4 extends CrashReportTemplate<Void> {
            final /* synthetic */ WebChromeClient.CustomViewCallback val$callback;
            final /* synthetic */ VideoChromeClientImpl val$temp;
            final /* synthetic */ View val$v;

            AnonymousClass4(WebChromeClient.CustomViewCallback customViewCallback, View view, VideoChromeClientImpl videoChromeClientImpl) {
                this.val$callback = customViewCallback;
                this.val$v = view;
                this.val$temp = videoChromeClientImpl;
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Debugger.showLog(new LogMessage(VideoChrome.TAG, "onShowCustomView()", 1, DebugCategory.ERROR));
                VideoChromeClientImpl.this.mViewCallback = this.val$callback;
                if (this.val$v instanceof FrameLayout) {
                    FrameLayout frame = (FrameLayout) this.val$v;
                    if (frame.getFocusedChild() instanceof VideoView) {
                        VideoChromeClientImpl.this.mVideoView = (VideoView) frame.getFocusedChild();
                        frame.removeView(VideoChromeClientImpl.this.mVideoView);
                        VideoChromeClientImpl.this.mNewParent = VideoChromeClientImpl.this.findRootLayout(VideoChromeClientImpl.this.getView());
                        FrameLayout frameLayout = VideoChromeClientImpl.this.mNewParent;
                        VideoView videoView = VideoChromeClientImpl.this.mVideoView;
                        if (videoView != null) {
                            frameLayout.addView(videoView);
                        }
                        VideoChromeClientImpl.this.mVideoView.setOnCompletionListener(this.val$temp);
                        VideoChromeClientImpl.this.mVideoView.setOnErrorListener(this.val$temp);
                        VideoChromeClientImpl.this.mVideoView.setOnKeyListener(new View.OnKeyListener() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClientImpl.4.1
                            @Override // android.view.View.OnKeyListener
                            public boolean onKey(final View v, final int keyCode, final KeyEvent event) {
                                return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClientImpl.4.1.1
                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // com.smaato.soma.CrashReportTemplate
                                    public Boolean process() throws Exception {
                                        if (v == null) {
                                            return false;
                                        }
                                        if (keyCode == 4 && event.getAction() == 1) {
                                            Debugger.showLog(new LogMessage("VideoTest", "Back key pressed", 1, DebugCategory.DEBUG));
                                            VideoChromeClientImpl.this.closeVideo();
                                            return true;
                                        }
                                        return false;
                                    }
                                }.execute().booleanValue();
                            }
                        });
                        VideoChromeClientImpl.this.mVideoView.start();
                        return null;
                    }
                    return null;
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public View getView() {
            return VideoChrome.this.mBannerPackage.getView();
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClientImpl.5
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    VideoChromeClientImpl.this.closeVideo();
                    return null;
                }
            }.execute();
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mp, int what, int extra) {
            return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClientImpl.6
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.smaato.soma.CrashReportTemplate
                public Boolean process() throws Exception {
                    VideoChromeClientImpl.this.mNewParent.removeView(VideoChromeClientImpl.this.mVideoView);
                    VideoChromeClientImpl.this.mViewCallback.onCustomViewHidden();
                    return false;
                }
            }.execute().booleanValue();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
            Debugger.showLog(new LogMessage("Javascript", "JSAlert " + message, 1, DebugCategory.INFO));
            return super.onJsAlert(view, url, message, result);
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView window) {
            super.onCloseWindow(window);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView view, String title) {
            if (this.delegate != null) {
                this.delegate.onTitleReceived(title);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(final WebView view, final int newProgress) {
            super.onProgressChanged(view, newProgress);
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.VideoChrome.VideoChromeClientImpl.7
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    if (VideoChromeClientImpl.this.delegate != null) {
                        VideoChromeClientImpl.this.delegate.onProgressChanged(view, newProgress);
                        return null;
                    }
                    return null;
                }
            }.execute();
        }
    }
}
