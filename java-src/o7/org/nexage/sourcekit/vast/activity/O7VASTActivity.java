package o7.org.nexage.sourcekit.vast.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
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
import android.widget.SeekBar;
import com.outfit7.ads.R;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import o7.org.nexage.sourcekit.util.Assets;
import o7.org.nexage.sourcekit.util.HttpTools;
import o7.org.nexage.sourcekit.vast.VASTPlayer;
import o7.org.nexage.sourcekit.vast.model.TRACKING_EVENTS_TYPE;
import o7.org.nexage.sourcekit.vast.model.VASTModel;

/* JADX INFO: loaded from: classes4.dex */
public class O7VASTActivity extends Activity implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, SurfaceHolder.Callback, SeekBar.OnSeekBarChangeListener {
    private static final float ASPECT_RATIO = 1.7777778f;
    private static final int CLOSE_BTN = 22;
    private static final int INFO_BTN = 24;
    private static final int LABEL_ID = 1224;
    private static final int PLAY_BTN = 23;
    private static final long QUARTILE_TIMER_INTERVAL = 250;
    private static final double SKIP_INFO_PADDING_SCALE = 0.1d;
    private static final double SKIP_INFO_SCALE = 0.15d;
    private static final int SURFACE_VIEW_ID = 1222;
    private static final String TAG = Logger.createTag(O7VASTActivity.class, "VASTActivity");
    private static final long TOOLBAR_HIDE_DELAY = 3000;
    private static final int VC_ID = 1223;
    private static final long VIDEO_PROGRESS_TIMER_INTERVAL = 250;
    private boolean isForcedFullScreen;
    private boolean isFullScreen;
    private boolean isLandscape;
    private boolean isTablet;
    private boolean isTrackingTouch;
    private RelativeLayout label;
    private long lastOrientationChangeRequestTimestamp;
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
    private Timer mTrackingEventTimer;
    private int mVideoHeight;
    private int mVideoWidth;
    private int nPlayed;
    private VASTPlayer player;
    private SeekBar seekBar;
    private RelativeLayout videoContainer;
    private RelativeLayout videoList;
    private LinkedList<Integer> mVideoProgressTracker = null;
    private final int mMaxProgressTrackingPoints = 20;
    private VASTModel mVastModel = null;
    private boolean mIsVideoPaused = false;
    private boolean mIsPlayBackError = false;
    private boolean mIsProcessedImpressions = false;
    private boolean mIsCompleted = false;
    private int mQuartile = 0;

    public static void safedk_O7VASTActivity_startActivity_51c3c02b5d0af45f548ce673b6997e12(O7VASTActivity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Lo7/org/nexage/sourcekit/vast/activity/O7VASTActivity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    static /* synthetic */ int access$1008(O7VASTActivity x0) {
        int i = x0.mQuartile;
        x0.mQuartile = i + 1;
        return i;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [o7.org.nexage.sourcekit.vast.activity.O7VASTActivity$1] */
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.debug(TAG, "in onCreate");
        super.onCreate(savedInstanceState);
        hideTitleStatusBars();
        this.mHandler = new Handler();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        createUIComponents();
        this.isTablet = Math.max(((float) this.mScreenWidth) * 1.0f, ((float) this.mScreenHeight) * 1.0f) > 800.0f * displayMetrics.density;
        if (this.mScreenWidth > this.mScreenHeight) {
            enterLandscape();
        }
        setupLayout(this.mScreenWidth, this.mScreenHeight);
        new Thread() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                O7VASTActivity.this.play();
            }
        }.start();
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
        createVideoContainer();
        createLabel();
        createVideoList();
        createSurface(params);
        createMediaPlayer();
        createOverlay(params);
        createButtonPanel(this.mScreenWidth, this.mScreenHeight);
        int size = (int) (SKIP_INFO_SCALE * ((double) Math.min(this.mScreenWidth, this.mScreenHeight)));
        createPlayPauseButton(size);
        createCloseButton(size);
        createInfoButton(size);
        createSeekBar();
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
        this.mRootLayout.setBackgroundColor(-7829368);
    }

    private void createVideoContainer() {
        this.videoContainer = new RelativeLayout(this);
        this.videoContainer.setId(VC_ID);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(0, 0);
        this.videoContainer.setLayoutParams(params);
        this.videoContainer.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout = this.mRootLayout;
        RelativeLayout relativeLayout2 = this.videoContainer;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
    }

    private void createLabel() {
        this.label = new RelativeLayout(this);
        this.label.setId(LABEL_ID);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, 200);
        params.addRule(3, VC_ID);
        this.label.setLayoutParams(params);
        this.label.setBackgroundColor(-16776961);
        RelativeLayout relativeLayout = this.mRootLayout;
        RelativeLayout relativeLayout2 = this.label;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
    }

    private void createVideoList() {
        this.videoList = new RelativeLayout(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(3, LABEL_ID);
        this.videoList.setLayoutParams(params);
        this.videoList.setBackgroundColor(-1);
        RelativeLayout relativeLayout = this.mRootLayout;
        RelativeLayout relativeLayout2 = this.videoList;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configSetup() {
        this.lastOrientationChangeRequestTimestamp = 0L;
        if (this.mMediaPlayer != null) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            this.mScreenWidth = displayMetrics.widthPixels;
            this.mScreenHeight = displayMetrics.heightPixels;
            if (this.mScreenWidth > this.mScreenHeight) {
                enterLandscape();
            } else if (!this.isForcedFullScreen) {
                leaveLandscape();
            }
            setupLayout(this.mScreenWidth, this.mScreenHeight);
            calculateAspectRatio();
            this.mMediaPlayer.setDisplay(this.mSurfaceHolder);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        Logger.debug("==950==", "onConfigurationChanged");
        configSetup();
    }

    private void setupLayout(int w, int h) {
        if (this.isTablet && this.isLandscape && !this.isFullScreen) {
            w = (int) (w * 0.66f);
            h = (int) (h * 0.66f);
        }
        RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) this.videoContainer.getLayoutParams();
        float sar = (1.0f * w) / h;
        if (sar >= ASPECT_RATIO) {
            lp.height = h;
            lp.width = (int) (h * ASPECT_RATIO);
        } else {
            lp.width = w;
            lp.height = (int) (w / ASPECT_RATIO);
        }
        if (this.isFullScreen) {
            lp.addRule(13);
        } else {
            lp.addRule(13, 0);
        }
        this.videoContainer.setLayoutParams(lp);
    }

    private void enterFullScreen() {
        if (!this.isFullScreen) {
            this.isFullScreen = true;
            this.label.setVisibility(8);
            this.videoList.setVisibility(8);
        }
    }

    private void leaveFullScreen() {
        if (this.isFullScreen) {
            this.isFullScreen = false;
            this.label.setVisibility(0);
            this.videoList.setVisibility(0);
        }
    }

    private void enterLandscape() {
        if (!this.isTablet || this.isForcedFullScreen) {
            enterFullScreen();
        }
        if (this.isTablet && !this.isForcedFullScreen) {
            leaveFullScreen();
        }
        this.isLandscape = true;
        if (this.isTablet && !this.isForcedFullScreen) {
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.videoList.getLayoutParams();
            params.addRule(3, 0);
            params.addRule(1, VC_ID);
            this.videoList.setLayoutParams(params);
            RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) this.label.getLayoutParams();
            params2.height = -1;
            this.label.setLayoutParams(params2);
            this.mRootLayout.requestLayout();
        }
    }

    private void leaveLandscape() {
        if (this.isLandscape) {
            this.isLandscape = false;
            leaveFullScreen();
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.videoList.getLayoutParams();
            params.addRule(1, 0);
            params.addRule(3, LABEL_ID);
            this.videoList.setLayoutParams(params);
            RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) this.label.getLayoutParams();
            params2.height = 200;
            this.label.setLayoutParams(params2);
        }
    }

    private void createSurface(RelativeLayout.LayoutParams params) {
        this.mSurfaceView = new SurfaceView(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.2
            @Override // android.view.SurfaceView, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                int surfaceWidth = O7VASTActivity.this.videoContainer.getLayoutParams().width;
                int surfaceHeight = O7VASTActivity.this.videoContainer.getLayoutParams().height;
                setMeasuredDimension(surfaceWidth, surfaceHeight);
            }
        };
        this.mSurfaceView.setId(SURFACE_VIEW_ID);
        this.mSurfaceView.setLayoutParams(params);
        this.mSurfaceHolder = this.mSurfaceView.getHolder();
        this.mSurfaceHolder.addCallback(this);
        this.mSurfaceHolder.setType(3);
        RelativeLayout relativeLayout = this.videoContainer;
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
        this.mOverlay.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity.this.overlayClicked();
            }
        });
        RelativeLayout relativeLayout = this.videoContainer;
        RelativeLayout relativeLayout2 = this.mOverlay;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
    }

    private void createButtonPanel(int screenWidth, int screenHeight) {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -2);
        params.addRule(8, this.mSurfaceView.getId());
        this.mButtonPanel = new RelativeLayout(this);
        this.mButtonPanel.setLayoutParams(params);
        int padding = Math.min(screenWidth, screenHeight);
        this.mButtonPanel.setBackgroundColor(855638016);
        this.mButtonPanel.setVisibility(8);
        RelativeLayout relativeLayout = this.videoContainer;
        RelativeLayout relativeLayout2 = this.mButtonPanel;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
    }

    private void createInfoButton(int size) {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(size, size);
        params.addRule(0, 22);
        this.mInfoButton = new ImageButton(this);
        this.mInfoButton.setId(24);
        Drawable drawable = Assets.getDrawableFromBase64(getResources(), Assets.info);
        this.mInfoButton.setImageDrawable(drawable);
        this.mInfoButton.setLayoutParams(params);
        this.mInfoButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mInfoButton.setPadding(0, 0, 0, 0);
        this.mInfoButton.setBackgroundColor(0);
        this.mInfoButton.setEnabled(true);
        this.mInfoButton.setVisibility(0);
        this.mInfoButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity.this.infoClicked();
            }
        });
        RelativeLayout relativeLayout = this.mButtonPanel;
        ImageButton imageButton = this.mInfoButton;
        if (imageButton != null) {
            relativeLayout.addView(imageButton);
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
        this.mCloseButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity.this.closeClicked();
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
        this.mPlayPauseButton.setId(23);
        this.mPlayPauseButton.setImageDrawable(this.mPauseDrawable);
        this.mPlayPauseButton.setLayoutParams(params);
        this.mPlayPauseButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mPlayPauseButton.setPadding(0, 0, 0, 0);
        this.mPlayPauseButton.setBackgroundColor(0);
        this.mPlayPauseButton.setEnabled(true);
        this.mPlayPauseButton.setVisibility(0);
        this.mPlayPauseButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity.this.playPauseButtonClicked();
            }
        });
        RelativeLayout relativeLayout = this.mButtonPanel;
        ImageButton imageButton = this.mPlayPauseButton;
        if (imageButton != null) {
            relativeLayout.addView(imageButton);
        }
    }

    private void createSeekBar() {
        this.seekBar = new SeekBar(this);
        this.seekBar.setOnSeekBarChangeListener(this);
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, -2);
        lp.addRule(1, 23);
        lp.addRule(0, 24);
        lp.addRule(15);
        this.seekBar.setLayoutParams(lp);
        RelativeLayout relativeLayout = this.mButtonPanel;
        SeekBar seekBar = this.seekBar;
        if (seekBar != null) {
            relativeLayout.addView(seekBar);
        }
    }

    private void toggleOrientation() {
        this.lastOrientationChangeRequestTimestamp = System.currentTimeMillis();
        if (this.isForcedFullScreen) {
            this.isForcedFullScreen = false;
            setRequestedOrientation(1);
            setRequestedOrientation(4);
            this.mRootLayout.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    Logger.debug("==950==", "Leaving full screen");
                    if (O7VASTActivity.this.lastOrientationChangeRequestTimestamp != 0) {
                        O7VASTActivity.this.configSetup();
                    }
                }
            });
            return;
        }
        this.isForcedFullScreen = true;
        setRequestedOrientation(6);
        this.mRootLayout.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.8
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug("==950==", "Entering full screen");
                if (O7VASTActivity.this.lastOrientationChangeRequestTimestamp != 0) {
                    O7VASTActivity.this.configSetup();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void infoClicked() {
        Logger.debug(TAG, "entered infoClicked:");
        toggleOrientation();
    }

    private void activateButtons(boolean active) {
        Logger.debug(TAG, "entered activateButtons:");
        if (active) {
            this.mButtonPanel.setVisibility(0);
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
            safedk_O7VASTActivity_startActivity_51c3c02b5d0af45f548ce673b6997e12(this, intent);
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
            this.mMediaPlayer.setDisplay(this.mSurfaceHolder);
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
        Math.min(widthRatio, heightRatio);
        int surfaceWidth = this.videoContainer.getLayoutParams().width;
        int surfaceHeight = this.videoContainer.getLayoutParams().height;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        this.mSurfaceView.setLayoutParams(params);
        this.mSurfaceHolder.setFixedSize(surfaceWidth, surfaceHeight);
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, " screen size: %sx%s", Integer.valueOf(this.mScreenWidth), Integer.valueOf(this.mScreenHeight));
            Logger.debug(TAG, " video size:  %sx%s", Integer.valueOf(this.mVideoWidth), Integer.valueOf(this.mVideoHeight));
            Logger.debug(TAG, " widthRatio:   %s", (Object) Double.valueOf(widthRatio));
            Logger.debug(TAG, " heightRatio:   %s", (Object) Double.valueOf(heightRatio));
            Logger.debug(TAG, "surface size: %sx%s", Integer.valueOf(surfaceWidth), Integer.valueOf(surfaceHeight));
        }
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

    /* JADX WARN: Type inference failed for: r0v5, types: [o7.org.nexage.sourcekit.vast.activity.O7VASTActivity$9] */
    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Logger.debug(TAG, "entered onCOMPLETION -- (MediaPlayer callback)");
        stopVideoProgressTimer();
        stopToolBarTimer();
        this.mButtonPanel.setVisibility(0);
        this.mPlayPauseButton.setImageDrawable(this.mPlayDrawable);
        this.seekBar.setProgress(this.mMediaPlayer.getDuration());
        if (!this.mIsPlayBackError && !this.mIsCompleted) {
            this.mIsCompleted = true;
            processEvent(TRACKING_EVENTS_TYPE.complete);
        }
        new Thread() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.9
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                O7VASTActivity.this.play();
            }
        }.start();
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
                this.mToolBarTimer.schedule(new TimerTask() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.10
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        O7VASTActivity.this.mHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.10.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Logger.debug(O7VASTActivity.TAG, "hiding buttons");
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
        this.seekBar.setMax(this.mMediaPlayer.getDuration());
        this.seekBar.setProgress(0);
        if (this.mIsCompleted) {
            Logger.debug(TAG, "ending quartileTimer becuase the video has been replayed");
            return;
        }
        final int videoDuration = this.mMediaPlayer.getDuration();
        this.mTrackingEventTimer = new Timer();
        this.mTrackingEventTimer.scheduleAtFixedRate(new TimerTask() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.11
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int percentage;
                try {
                    int curPos = O7VASTActivity.this.mMediaPlayer.getCurrentPosition();
                    if (curPos != 0 && (percentage = (curPos * 100) / videoDuration) >= O7VASTActivity.this.mQuartile * 25) {
                        if (O7VASTActivity.this.mQuartile == 0) {
                            Logger.info(O7VASTActivity.TAG, "Video at start: (%s%)", (Object) Integer.valueOf(percentage));
                            O7VASTActivity.this.processEvent(TRACKING_EVENTS_TYPE.start);
                        } else if (O7VASTActivity.this.mQuartile == 1) {
                            Logger.info(O7VASTActivity.TAG, "Video at first quartile: (%s%)", (Object) Integer.valueOf(percentage));
                            O7VASTActivity.this.processEvent(TRACKING_EVENTS_TYPE.firstQuartile);
                        } else if (O7VASTActivity.this.mQuartile == 2) {
                            Logger.info(O7VASTActivity.TAG, "Video at midpoint: (%s%)", (Object) Integer.valueOf(percentage));
                            O7VASTActivity.this.processEvent(TRACKING_EVENTS_TYPE.midpoint);
                        } else if (O7VASTActivity.this.mQuartile == 3) {
                            Logger.info(O7VASTActivity.TAG, "Video at third quartile: (%s%)", (Object) Integer.valueOf(percentage));
                            O7VASTActivity.this.processEvent(TRACKING_EVENTS_TYPE.thirdQuartile);
                            O7VASTActivity.this.stopQuartileTimer();
                        }
                        O7VASTActivity.access$1008(O7VASTActivity.this);
                    }
                } catch (Exception e) {
                    Logger.warning(O7VASTActivity.TAG, "mediaPlayer.getCurrentPosition exception", (Throwable) e);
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
        this.mStartVideoProgressTimer.schedule(new TimerTask() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.12
            int maxAmountInList = 19;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (O7VASTActivity.this.mMediaPlayer != null) {
                    if (O7VASTActivity.this.mVideoProgressTracker.size() == this.maxAmountInList) {
                        int firstPosition = ((Integer) O7VASTActivity.this.mVideoProgressTracker.getFirst()).intValue();
                        int lastPosition = ((Integer) O7VASTActivity.this.mVideoProgressTracker.getLast()).intValue();
                        if (lastPosition <= firstPosition) {
                        }
                        Logger.verbose(O7VASTActivity.TAG, "video progressing (position:%s)", (Object) Integer.valueOf(lastPosition));
                        O7VASTActivity.this.mVideoProgressTracker.removeFirst();
                    }
                    try {
                        final int curPos = O7VASTActivity.this.mMediaPlayer.getCurrentPosition();
                        O7VASTActivity.this.mVideoProgressTracker.addLast(Integer.valueOf(curPos));
                        O7VASTActivity.this.seekBar.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.12.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!O7VASTActivity.this.isTrackingTouch) {
                                    O7VASTActivity.this.seekBar.setProgress(curPos);
                                }
                            }
                        });
                    } catch (Exception e) {
                    }
                }
            }
        }, 0L, 250L);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        Logger.debug("==950==", "onStartTrackingTouch");
        this.isTrackingTouch = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        Logger.debug("==950==", "onStopTrackingTouch");
        this.mMediaPlayer.seekTo(seekBar.getProgress());
        this.isTrackingTouch = false;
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
        List<String> urls = this.mVastModel.getTrackingUrls().get(eventName);
        fireUrls(urls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishVAST() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupVastModel() {
        String url = this.mVastModel.getPickedMediaFileURL();
        try {
            Logger.debug("==950==", "setupVastModel 010");
            if (this.mMediaPlayer.isPlaying()) {
                this.mMediaPlayer.stop();
            }
            this.mMediaPlayer.reset();
            Logger.debug("==950==", "setupVastModel 020");
            this.mMediaPlayer.setDataSource(url);
            Logger.debug("==950==", "setupVastModel 030");
            this.mMediaPlayer.prepareAsync();
            Logger.debug("==950==", "setupVastModel 040");
        } catch (IOException e) {
        }
    }

    public void play() {
        String vast;
        this.player = new VASTPlayer(this, new VASTPlayer.VASTPlayerListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.13
            @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
            public void vastReady() {
                O7VASTActivity.this.mVastModel = O7VASTActivity.this.player.getVastModel();
                O7VASTActivity.this.setupVastModel();
            }

            @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
            public void vastError(int error) {
            }

            @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
            public void vastClick() {
            }

            @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
            public void vastComplete() {
            }

            @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
            public void vastDismiss() {
            }
        });
        Logger.debug("==950==", "+ get vast");
        int i = this.nPlayed;
        this.nPlayed = i + 1;
        if (i % 2 == 0) {
            vast = new C1VastProvider("http://ad5.liverail.com/?LR_IDFA_FLAG=1&iapu=0&LR_APPNAME=TestApp&wifi=true&LR_ADTYPE=3&LR_IDFA=1&os=8.3&lc=en&LR_VIDEO_POSITION=0&LR_AUTOPLAY=1&v=1.0&model=iPhone7%2C2&LR_HEIGHT=284&uid=4uT61f2yPWYD_emyE5T7yWfrBh1T_zLxO4SguN2RzD5oIK1XuEwiWfSEo8nK1gjC&LR_DURATION=3600&LR_PUBLISHER_ID=51027&lv=2.23.2&LR_FORMAT=video%2Fmp4&LR_WIDTH=320&LR_BUNDLE=com.outfit7.gridtestapp&LR_MUTED=0&o7msg=1&LR_SCHEMA=vast2") { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.1UrlVastProvider
                String url;

                {
                    super();
                    this.url = url;
                }

                @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.C1VastProvider
                String getVastAsString() {
                    MyHttpResponse response = null;
                    try {
                        try {
                            MyHttpResponse response2 = RESTClient.getResponse(this.url.toString(), null, RESTClient.RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), null, null);
                            Logger.debug("==960==", "statusLine = %s", (Object) Integer.valueOf(response2.getResponseCode()));
                            if (response2.getResponseCode() != 200) {
                                if (response2 != null) {
                                    response2.closeConnection();
                                }
                                return null;
                            }
                            if (response2.getResponse() == null) {
                                if (response2 != null) {
                                    response2.closeConnection();
                                }
                                return null;
                            }
                            ByteArrayOutputStream baos = new ByteArrayOutputStream();
                            try {
                                byte[] buf = new byte[16384];
                                InputStream is = response2.getResponse();
                                while (true) {
                                    int nRead = is.read(buf, 0, buf.length);
                                    if (nRead == -1) {
                                        break;
                                    }
                                    baos.write(buf, 0, nRead);
                                }
                                String content = baos.toString("UTF-8");
                                Logger.debug("==960==", "content = %s", (Object) content);
                                baos.close();
                                if (response2 == null) {
                                    return content;
                                }
                                response2.closeConnection();
                                return content;
                            } catch (Throwable th) {
                                baos.close();
                                throw th;
                            }
                        } catch (Exception e) {
                            Logger.debug("==950==", "", (Throwable) e);
                            if (0 != 0) {
                                response.closeConnection();
                            }
                            return null;
                        }
                    } catch (Throwable th2) {
                        if (0 != 0) {
                            response.closeConnection();
                        }
                        throw th2;
                    }
                }
            }.getVastAsString();
        } else {
            vast = new C1VastProvider(R.raw.template) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.1ResourceVastProvider
                int resource;

                {
                    super();
                    this.resource = resource;
                }

                @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity.C1VastProvider
                String getVastAsString() {
                    StringBuilder sb = new StringBuilder();
                    BufferedReader br = new BufferedReader(new InputStreamReader(O7VASTActivity.this.getResources().openRawResource(this.resource)));
                    while (true) {
                        try {
                            try {
                                String line = br.readLine();
                                if (line != null) {
                                    sb.append(line);
                                } else {
                                    try {
                                        break;
                                    } catch (IOException e) {
                                        Logger.error("==100==", "", (Throwable) e);
                                    }
                                }
                            } catch (IOException e2) {
                                Logger.error("==100==", "", (Throwable) e2);
                                try {
                                    br.close();
                                } catch (IOException e3) {
                                    Logger.error("==100==", "", (Throwable) e3);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                br.close();
                            } catch (IOException e4) {
                                Logger.error("==100==", "", (Throwable) e4);
                            }
                            throw th;
                        }
                    }
                    br.close();
                    return sb.toString();
                }
            }.getVastAsString();
        }
        Logger.debug("==950==", "- get vast");
        this.player.loadVideoWithData(vast);
    }

    /* JADX INFO: renamed from: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity$1VastProvider, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    abstract class C1VastProvider {
        abstract String getVastAsString();

        C1VastProvider() {
        }
    }
}
