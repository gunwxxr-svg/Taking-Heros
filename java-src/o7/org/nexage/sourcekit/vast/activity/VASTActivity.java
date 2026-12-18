package o7.org.nexage.sourcekit.vast.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.util.Logger;
import com.safedk.android.internal.DexBridge;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import o7.org.nexage.sourcekit.util.Assets;
import o7.org.nexage.sourcekit.util.HttpTools;
import o7.org.nexage.sourcekit.vast.model.TRACKING_EVENTS_TYPE;
import o7.org.nexage.sourcekit.vast.model.VASTModel;

/* JADX INFO: loaded from: classes3.dex */
public class VASTActivity extends Activity implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, SurfaceHolder.Callback {
    private static final long QUARTILE_TIMER_INTERVAL = 250;
    private static final double SKIP_INFO_PADDING_SCALE = 0.1d;
    private static final double SKIP_INFO_SCALE = 0.15d;
    private static final String TAG = Logger.createTag(VASTActivity.class);
    private static final long TOOLBAR_HIDE_DELAY = 3000;
    private static final long VIDEO_PROGRESS_TIMER_INTERVAL = 250;
    private RelativeLayout mButtonPanel;
    private ImageButton mCloseButton;
    private int mCurrentVideoPosition;
    private Handler mHandler;
    private ImageButton mInfoButton;
    private MediaPlayer mMediaPlayer;
    private RelativeLayout mOverlay;
    private Drawable mPauseDrawable;
    private Drawable mPlayDrawable;
    private ImageButton mPlayPauseButton;
    private ProgressBar mProgressBar;
    private RelativeLayout mRootLayout;
    private int mScreenHeight;
    private int mScreenWidth;
    private Timer mStartVideoProgressTimer;
    private SurfaceHolder mSurfaceHolder;
    private SurfaceView mSurfaceView;
    private Timer mToolBarTimer;
    private HashMap<TRACKING_EVENTS_TYPE, List<String>> mTrackingEventMap;
    private Timer mTrackingEventTimer;
    private int mVideoHeight;
    private int mVideoWidth;
    private LinkedList<Integer> mVideoProgressTracker = null;
    private final int mMaxProgressTrackingPoints = 20;
    private VASTModel mVastModel = null;
    private boolean mIsVideoPaused = false;
    private boolean mIsPlayBackError = false;
    private boolean mIsProcessedImpressions = false;
    private boolean mIsCompleted = false;
    private int mQuartile = 0;

    public static Serializable safedk_Intent_getSerializableExtra_8470776bf5024f28d3fb01678048e0a3(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    public static void safedk_VASTActivity_startActivity_f9ae706b64834b07f898a91e9df04d32(VASTActivity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Lo7/org/nexage/sourcekit/vast/activity/VASTActivity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    static /* synthetic */ int access$808(VASTActivity x0) {
        int i = x0.mQuartile;
        x0.mQuartile = i + 1;
        return i;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.debug(TAG, "in onCreate");
        super.onCreate(savedInstanceState);
        int currentOrientation = getResources().getConfiguration().orientation;
        Logger.debug(TAG, "currentOrientation:%s", (Object) Integer.valueOf(currentOrientation));
        if (currentOrientation != 2) {
            Logger.debug(TAG, "Orientation is not landscape.....forcing landscape");
            setRequestedOrientation(0);
            return;
        }
        Logger.debug(TAG, "orientation is landscape");
        Intent i = getIntent();
        this.mVastModel = (VASTModel) safedk_Intent_getSerializableExtra_8470776bf5024f28d3fb01678048e0a3(i, "com.nexage.android.vast.player.vastModel");
        if (this.mVastModel == null) {
            Logger.error(TAG, "vastModel is null. Stopping activity");
            finishVAST();
            return;
        }
        hideTitleStatusBars();
        this.mHandler = new Handler();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        this.mTrackingEventMap = this.mVastModel.getTrackingUrls();
        createUIComponents();
    }

    @Override // android.app.Activity
    protected void onStart() {
        Logger.debug(TAG, "entered onStart --(life cycle event)");
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onResume() {
        Logger.debug(TAG, "entered on onResume --(life cycle event)");
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onStop() {
        Logger.debug(TAG, "entered on onStop --(life cycle event)");
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        Logger.debug(TAG, "entered on onRestart --(life cycle event)");
        super.onRestart();
        createMediaPlayer();
    }

    @Override // android.app.Activity
    protected void onPause() {
        Logger.debug(TAG, "entered on onPause --(life cycle event)");
        super.onPause();
        if (this.mMediaPlayer != null) {
            this.mCurrentVideoPosition = this.mMediaPlayer.getCurrentPosition();
        }
        cleanActivityUp();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.debug(TAG, "entered on onDestroy --(life cycle event)");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle savedInstanceState) {
        Logger.debug(TAG, "entered onSaveInstanceState ");
        super.onSaveInstanceState(savedInstanceState);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Logger.debug(TAG, "in onRestoreInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
    }

    private void hideTitleStatusBars() {
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
    }

    private void createUIComponents() {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        createRootLayout(params);
        createSurface(params);
        createMediaPlayer();
        createOverlay(params);
        createButtonPanel(this.mScreenWidth, this.mScreenHeight);
        int size = (int) (SKIP_INFO_SCALE * ((double) Math.min(this.mScreenWidth, this.mScreenHeight)));
        createPlayPauseButton(size);
        createCloseButton(size);
        createInfoButton(size);
        setContentView(this.mRootLayout);
        createProgressBar();
    }

    private void createProgressBar() {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -2);
        params.addRule(13);
        this.mProgressBar = new ProgressBar(this);
        this.mProgressBar.setLayoutParams(params);
        RelativeLayout relativeLayout = this.mRootLayout;
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar != null) {
            relativeLayout.addView(progressBar);
        }
        this.mProgressBar.setVisibility(8);
    }

    private void showProgressBar() {
        this.mProgressBar.setVisibility(0);
    }

    private void hideProgressBar() {
        this.mProgressBar.setVisibility(8);
    }

    private void createRootLayout(RelativeLayout.LayoutParams params) {
        this.mRootLayout = new RelativeLayout(this);
        this.mRootLayout.setLayoutParams(params);
        this.mRootLayout.setPadding(0, 0, 0, 0);
        this.mRootLayout.setBackgroundColor(-16777216);
    }

    private void createSurface(RelativeLayout.LayoutParams params) {
        this.mSurfaceView = new SurfaceView(this);
        this.mSurfaceView.setLayoutParams(params);
        this.mSurfaceHolder = this.mSurfaceView.getHolder();
        this.mSurfaceHolder.addCallback(this);
        this.mSurfaceHolder.setType(3);
        RelativeLayout relativeLayout = this.mRootLayout;
        SurfaceView surfaceView = this.mSurfaceView;
        if (surfaceView != null) {
            relativeLayout.addView(surfaceView);
        }
    }

    private void createMediaPlayer() {
        this.mMediaPlayer = new MediaPlayer();
        this.mMediaPlayer.setOnCompletionListener(this);
        this.mMediaPlayer.setOnErrorListener(this);
        this.mMediaPlayer.setOnPreparedListener(this);
        this.mMediaPlayer.setOnVideoSizeChangedListener(this);
        this.mMediaPlayer.setAudioStreamType(3);
    }

    private void createOverlay(RelativeLayout.LayoutParams params) {
        this.mOverlay = new RelativeLayout(this);
        this.mOverlay.setLayoutParams(params);
        this.mOverlay.setPadding(0, 0, 0, 0);
        this.mOverlay.setBackgroundColor(0);
        this.mOverlay.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.VASTActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VASTActivity.this.overlayClicked();
            }
        });
        RelativeLayout relativeLayout = this.mRootLayout;
        RelativeLayout relativeLayout2 = this.mOverlay;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
    }

    private void createButtonPanel(int screenWidth, int screenHeight) {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -2);
        params.addRule(12);
        this.mButtonPanel = new RelativeLayout(this);
        this.mButtonPanel.setLayoutParams(params);
        int padding = (int) (SKIP_INFO_PADDING_SCALE * ((double) Math.min(screenWidth, screenHeight)));
        this.mButtonPanel.setPadding(padding, 0, padding, 0);
        this.mButtonPanel.setBackgroundColor(-16777216);
        this.mButtonPanel.setVisibility(8);
        RelativeLayout relativeLayout = this.mOverlay;
        RelativeLayout relativeLayout2 = this.mButtonPanel;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
    }

    private void createInfoButton(int size) {
        String clickThroughUrl = this.mVastModel.getVideoClicks().getClickThrough();
        if (clickThroughUrl != null && clickThroughUrl.length() > 0) {
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(size, size);
            params.addRule(0, 22);
            this.mInfoButton = new ImageButton(this);
            Drawable drawable = Assets.getDrawableFromBase64(getResources(), Assets.info);
            this.mInfoButton.setImageDrawable(drawable);
            this.mInfoButton.setLayoutParams(params);
            this.mInfoButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.mInfoButton.setPadding(0, 0, 0, 0);
            this.mInfoButton.setBackgroundColor(0);
            this.mInfoButton.setEnabled(true);
            this.mInfoButton.setVisibility(0);
            this.mInfoButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.VASTActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    VASTActivity.this.infoClicked();
                }
            });
            RelativeLayout relativeLayout = this.mButtonPanel;
            ImageButton imageButton = this.mInfoButton;
            if (imageButton != null) {
                relativeLayout.addView(imageButton);
            }
        }
    }

    private void createCloseButton(int size) {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(size, size);
        params.addRule(11);
        this.mCloseButton = new ImageButton(this);
        this.mCloseButton.setId(22);
        Drawable drawable = Assets.getDrawableFromBase64(getResources(), Assets.exit);
        this.mCloseButton.setImageDrawable(drawable);
        this.mCloseButton.setLayoutParams(params);
        this.mCloseButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mCloseButton.setPadding(0, 0, 0, 0);
        this.mCloseButton.setBackgroundColor(0);
        this.mCloseButton.setVisibility(0);
        this.mCloseButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.VASTActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VASTActivity.this.closeClicked();
            }
        });
        RelativeLayout relativeLayout = this.mButtonPanel;
        ImageButton imageButton = this.mCloseButton;
        if (imageButton != null) {
            relativeLayout.addView(imageButton);
        }
    }

    private void createPlayPauseButton(int size) {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(size, size);
        params.addRule(9);
        this.mPauseDrawable = Assets.getDrawableFromBase64(getResources(), Assets.pause);
        this.mPlayDrawable = Assets.getDrawableFromBase64(getResources(), Assets.play);
        this.mPlayPauseButton = new ImageButton(this);
        this.mPlayPauseButton.setImageDrawable(this.mPauseDrawable);
        this.mPlayPauseButton.setLayoutParams(params);
        this.mPlayPauseButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mPlayPauseButton.setPadding(0, 0, 0, 0);
        this.mPlayPauseButton.setBackgroundColor(0);
        this.mPlayPauseButton.setEnabled(true);
        this.mPlayPauseButton.setVisibility(0);
        this.mPlayPauseButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.VASTActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VASTActivity.this.playPauseButtonClicked();
            }
        });
        RelativeLayout relativeLayout = this.mButtonPanel;
        ImageButton imageButton = this.mPlayPauseButton;
        if (imageButton != null) {
            relativeLayout.addView(imageButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void infoClicked() {
        Logger.debug(TAG, "entered infoClicked:");
        activateButtons(false);
        boolean isPlaying = this.mMediaPlayer.isPlaying();
        if (isPlaying) {
            this.mMediaPlayer.pause();
            this.mCurrentVideoPosition = this.mMediaPlayer.getCurrentPosition();
        }
        processClickThroughEvent();
    }

    private void activateButtons(boolean active) {
        Logger.debug(TAG, "entered activateButtons:");
        if (active) {
            this.mButtonPanel.setVisibility(0);
        } else {
            this.mButtonPanel.setVisibility(8);
        }
    }

    private void processClickThroughEvent() {
        Logger.debug(TAG, "entered processClickThroughEvent:");
        String clickThroughUrl = this.mVastModel.getVideoClicks().getClickThrough();
        Logger.debug(TAG, "clickThrough url: %s", (Object) clickThroughUrl);
        List<String> urls = this.mVastModel.getVideoClicks().getClickTracking();
        fireUrls(urls);
        try {
            Uri uri = Uri.parse(clickThroughUrl);
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            ResolveInfo resolvable = getPackageManager().resolveActivity(intent, 32);
            if (resolvable == null) {
                Logger.error(TAG, "Clickthrough error occured, uri unresolvable");
                if (this.mCurrentVideoPosition >= ((double) this.mMediaPlayer.getCurrentPosition()) * 0.99d) {
                    this.mMediaPlayer.start();
                }
                activateButtons(true);
                return;
            }
            safedk_VASTActivity_startActivity_f9ae706b64834b07f898a91e9df04d32(this, intent);
        } catch (NullPointerException e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeClicked() {
        Logger.debug(TAG, "entered closeClicked()");
        cleanActivityUp();
        if (!this.mIsPlayBackError) {
            processEvent(TRACKING_EVENTS_TYPE.close);
        }
        finishVAST();
        Logger.debug(TAG, "leaving closeClicked()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playPauseButtonClicked() {
        Logger.debug(TAG, "entered playPauseClicked");
        if (this.mMediaPlayer == null) {
            Logger.error(TAG, "mMediaPlayer is null when playPauseButton was clicked");
            return;
        }
        boolean isPlaying = this.mMediaPlayer.isPlaying();
        Logger.debug(TAG, "isPlaying:%s", (Object) Boolean.valueOf(isPlaying));
        if (isPlaying) {
            processPauseSteps();
            return;
        }
        if (this.mIsVideoPaused) {
            processPlaySteps();
            if (!this.mIsCompleted) {
                processEvent(TRACKING_EVENTS_TYPE.resume);
                return;
            }
            return;
        }
        processPlaySteps();
        this.mQuartile = 0;
        startQuartileTimer();
    }

    private void processPauseSteps() {
        this.mIsVideoPaused = true;
        this.mMediaPlayer.pause();
        stopVideoProgressTimer();
        stopToolBarTimer();
        this.mPlayPauseButton.setImageDrawable(this.mPlayDrawable);
        if (!this.mIsCompleted) {
            processEvent(TRACKING_EVENTS_TYPE.pause);
        }
    }

    private void processPlaySteps() {
        this.mIsVideoPaused = false;
        this.mMediaPlayer.start();
        this.mPlayPauseButton.setImageDrawable(this.mPauseDrawable);
        startToolBarTimer();
        startVideoProgressTimer();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Logger.debug(TAG, "entered onBackPressed");
        closeClicked();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        Logger.debug(TAG, "surfaceCreated -- (SurfaceHolder callback)");
        try {
            if (this.mMediaPlayer == null) {
                createMediaPlayer();
            }
            showProgressBar();
            this.mMediaPlayer.setDisplay(this.mSurfaceHolder);
            String url = this.mVastModel.getPickedMediaFileURL();
            Logger.debug(TAG, "URL for media file:%s", (Object) url);
            this.mMediaPlayer.setDataSource(url);
            this.mMediaPlayer.prepareAsync();
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int arg1, int arg2, int arg3) {
        Logger.debug(TAG, "entered surfaceChanged -- (SurfaceHolder callback)");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Logger.debug(TAG, "entered surfaceDestroyed -- (SurfaceHolder callback)");
        cleanUpMediaPlayer();
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mp, int width, int height) {
        Logger.debug(TAG, "entered onVideoSizeChanged -- (MediaPlayer callback)");
        this.mVideoWidth = width;
        this.mVideoHeight = height;
        Logger.debug(TAG, "video size: %sx%s", Integer.valueOf(this.mVideoWidth), Integer.valueOf(this.mVideoHeight));
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Logger.debug(TAG, "entered onPrepared called --(MediaPlayer callback) ....about to play");
        calculateAspectRatio();
        this.mMediaPlayer.start();
        hideProgressBar();
        if (this.mIsVideoPaused) {
            Logger.debug(TAG, "pausing video");
            this.mMediaPlayer.pause();
        } else {
            startVideoProgressTimer();
        }
        Logger.debug(TAG, "current location in video:%s", (Object) Integer.valueOf(this.mCurrentVideoPosition));
        if (this.mCurrentVideoPosition > 0) {
            Logger.debug(TAG, "seeking to location:%s", (Object) Integer.valueOf(this.mCurrentVideoPosition));
            this.mMediaPlayer.seekTo(this.mCurrentVideoPosition);
        }
        if (!this.mIsProcessedImpressions) {
            processImpressions();
        }
        startQuartileTimer();
        startToolBarTimer();
        if (!this.mMediaPlayer.isPlaying() && !this.mIsVideoPaused) {
            this.mMediaPlayer.start();
        }
    }

    private void calculateAspectRatio() {
        Logger.debug(TAG, "entered calculateAspectRatio");
        if (this.mVideoWidth == 0 || this.mVideoHeight == 0) {
            Logger.warning(TAG, "mVideoWidth or mVideoHeight is 0, skipping calculateAspectRatio");
            return;
        }
        Logger.debug(TAG, "calculating aspect ratio");
        double widthRatio = (1.0d * ((double) this.mScreenWidth)) / ((double) this.mVideoWidth);
        double heightRatio = (1.0d * ((double) this.mScreenHeight)) / ((double) this.mVideoHeight);
        double scale = Math.min(widthRatio, heightRatio);
        int surfaceWidth = (int) (((double) this.mVideoWidth) * scale);
        int surfaceHeight = (int) (((double) this.mVideoHeight) * scale);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(surfaceWidth, surfaceHeight);
        params.addRule(13);
        this.mSurfaceView.setLayoutParams(params);
        this.mSurfaceHolder.setFixedSize(surfaceWidth, surfaceHeight);
        Logger.debug(TAG, " screen size: %sx%s", Integer.valueOf(this.mScreenWidth), Integer.valueOf(this.mScreenHeight));
        Logger.debug(TAG, " video size:  %sx%s", Integer.valueOf(this.mVideoWidth), Integer.valueOf(this.mVideoHeight));
        Logger.debug(TAG, " widthRatio:   %s", (Object) Double.valueOf(widthRatio));
        Logger.debug(TAG, " heightRatio:   %s", (Object) Double.valueOf(heightRatio));
        Logger.debug(TAG, "surface size: %sx%s", Integer.valueOf(surfaceWidth), Integer.valueOf(surfaceHeight));
    }

    private void cleanActivityUp() {
        cleanUpMediaPlayer();
        stopQuartileTimer();
        stopVideoProgressTimer();
        stopToolBarTimer();
    }

    private void cleanUpMediaPlayer() {
        Logger.debug(TAG, "entered cleanUpMediaPlayer ");
        if (this.mMediaPlayer != null) {
            if (this.mMediaPlayer.isPlaying()) {
                this.mMediaPlayer.stop();
            }
            this.mMediaPlayer.setOnCompletionListener(null);
            this.mMediaPlayer.setOnErrorListener(null);
            this.mMediaPlayer.setOnPreparedListener(null);
            this.mMediaPlayer.setOnVideoSizeChangedListener(null);
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        Logger.error(TAG, "entered onError -- (MediaPlayer callback)");
        this.mIsPlayBackError = true;
        Logger.error(TAG, "Shutting down Activity due to Media Player errors: WHAT:%s: EXTRA:%s:", Integer.valueOf(what), Integer.valueOf(extra));
        processErrorEvent();
        closeClicked();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processErrorEvent() {
        Logger.debug(TAG, "entered processErrorEvent");
        List<String> errorUrls = this.mVastModel.getErrorUrl();
        fireUrls(errorUrls);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Logger.debug(TAG, "entered onCOMPLETION -- (MediaPlayer callback)");
        stopVideoProgressTimer();
        stopToolBarTimer();
        this.mButtonPanel.setVisibility(0);
        this.mPlayPauseButton.setImageDrawable(this.mPlayDrawable);
        if (!this.mIsPlayBackError && !this.mIsCompleted) {
            this.mIsCompleted = true;
            processEvent(TRACKING_EVENTS_TYPE.complete);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void overlayClicked() {
        startToolBarTimer();
    }

    private void processImpressions() {
        Logger.debug(TAG, "entered processImpressions");
        this.mIsProcessedImpressions = true;
        List<String> impressions = this.mVastModel.getImpressions();
        fireUrls(impressions);
    }

    private void fireUrls(List<String> urls) {
        Logger.debug(TAG, "entered fireUrls");
        if (urls != null) {
            for (String url : urls) {
                Logger.verbose(TAG, "\tfiring url:%s", (Object) url);
                HttpTools.httpGetURL(url);
            }
            return;
        }
        Logger.debug(TAG, "\turl list is null");
    }

    private void startToolBarTimer() {
        Logger.debug(TAG, "entered startToolBarTimer");
        if (this.mQuartile != 4) {
            if (this.mMediaPlayer != null && this.mMediaPlayer.isPlaying()) {
                stopToolBarTimer();
                this.mToolBarTimer = new Timer();
                this.mToolBarTimer.schedule(new TimerTask() { // from class: o7.org.nexage.sourcekit.vast.activity.VASTActivity.5
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        VASTActivity.this.mHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.VASTActivity.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Logger.debug(VASTActivity.TAG, "hiding buttons");
                                VASTActivity.this.mButtonPanel.setVisibility(8);
                            }
                        });
                    }
                }, 3000L);
                this.mButtonPanel.setVisibility(0);
            }
            if (this.mIsVideoPaused) {
                activateButtons(true);
            }
        }
    }

    private void stopToolBarTimer() {
        Logger.debug(TAG, "entered stopToolBarTimer");
        if (this.mToolBarTimer != null) {
            this.mToolBarTimer.cancel();
            this.mToolBarTimer = null;
        }
    }

    private void startQuartileTimer() {
        Logger.debug(TAG, "entered startQuartileTimer");
        stopQuartileTimer();
        if (this.mIsCompleted) {
            Logger.debug(TAG, "ending quartileTimer becuase the video has been replayed");
            return;
        }
        final int videoDuration = this.mMediaPlayer.getDuration();
        this.mTrackingEventTimer = new Timer();
        this.mTrackingEventTimer.scheduleAtFixedRate(new TimerTask() { // from class: o7.org.nexage.sourcekit.vast.activity.VASTActivity.6
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int percentage;
                try {
                    int curPos = VASTActivity.this.mMediaPlayer.getCurrentPosition();
                    if (curPos != 0 && (percentage = (curPos * 100) / videoDuration) >= VASTActivity.this.mQuartile * 25) {
                        if (VASTActivity.this.mQuartile == 0) {
                            Logger.info(VASTActivity.TAG, "Video at start: (%s%%)", (Object) Integer.valueOf(percentage));
                            VASTActivity.this.processEvent(TRACKING_EVENTS_TYPE.start);
                        } else if (VASTActivity.this.mQuartile == 1) {
                            Logger.info(VASTActivity.TAG, "Video at first quartile: (%s%%)", (Object) Integer.valueOf(percentage));
                            VASTActivity.this.processEvent(TRACKING_EVENTS_TYPE.firstQuartile);
                        } else if (VASTActivity.this.mQuartile == 2) {
                            Logger.info(VASTActivity.TAG, "Video at midpoint: (%s%%)", (Object) Integer.valueOf(percentage));
                            VASTActivity.this.processEvent(TRACKING_EVENTS_TYPE.midpoint);
                        } else if (VASTActivity.this.mQuartile == 3) {
                            Logger.info(VASTActivity.TAG, "Video at third quartile: (%s%%)", (Object) Integer.valueOf(percentage));
                            VASTActivity.this.processEvent(TRACKING_EVENTS_TYPE.thirdQuartile);
                            VASTActivity.this.stopQuartileTimer();
                        }
                        VASTActivity.access$808(VASTActivity.this);
                    }
                } catch (Exception e) {
                    Logger.warning(VASTActivity.TAG, "mediaPlayer.getCurrentPosition exception", (Throwable) e);
                    cancel();
                }
            }
        }, 0L, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopQuartileTimer() {
        if (this.mTrackingEventTimer != null) {
            this.mTrackingEventTimer.cancel();
            this.mTrackingEventTimer = null;
        }
    }

    private void startVideoProgressTimer() {
        Logger.debug(TAG, "entered startVideoProgressTimer");
        this.mStartVideoProgressTimer = new Timer();
        this.mVideoProgressTracker = new LinkedList<>();
        this.mStartVideoProgressTimer.schedule(new TimerTask() { // from class: o7.org.nexage.sourcekit.vast.activity.VASTActivity.7
            int maxAmountInList = 19;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (VASTActivity.this.mMediaPlayer != null) {
                    if (VASTActivity.this.mVideoProgressTracker.size() == this.maxAmountInList) {
                        int firstPosition = ((Integer) VASTActivity.this.mVideoProgressTracker.getFirst()).intValue();
                        int lastPosition = ((Integer) VASTActivity.this.mVideoProgressTracker.getLast()).intValue();
                        if (lastPosition > firstPosition) {
                            Logger.verbose(VASTActivity.TAG, "video progressing (position:%s)", (Object) Integer.valueOf(lastPosition));
                            VASTActivity.this.mVideoProgressTracker.removeFirst();
                        } else {
                            Logger.error(VASTActivity.TAG, "detected video hang");
                            VASTActivity.this.mIsPlayBackError = true;
                            VASTActivity.this.stopVideoProgressTimer();
                            VASTActivity.this.processErrorEvent();
                            VASTActivity.this.closeClicked();
                            VASTActivity.this.finishVAST();
                        }
                    }
                    try {
                        int curPos = VASTActivity.this.mMediaPlayer.getCurrentPosition();
                        VASTActivity.this.mVideoProgressTracker.addLast(Integer.valueOf(curPos));
                    } catch (Exception e) {
                    }
                }
            }
        }, 0L, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopVideoProgressTimer() {
        Logger.debug(TAG, "entered stopVideoProgressTimer");
        if (this.mStartVideoProgressTimer != null) {
            this.mStartVideoProgressTimer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processEvent(TRACKING_EVENTS_TYPE eventName) {
        Logger.info(TAG, "entered Processing Event: %s", (Object) eventName);
        List<String> urls = this.mTrackingEventMap.get(eventName);
        fireUrls(urls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishVAST() {
        finish();
    }
}
