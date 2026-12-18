package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.UnscaledBitmapLoader;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.Util;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class SplashView extends ImageView {
    private static final String TAG = SplashView.class.getName();
    private Runnable afterRunner;
    private OnSplashDrawCallback callback;
    private boolean init;
    private long minWaitTimeMs;
    private long showTimeMs;
    private String splashImagePath;

    /* JADX INFO: loaded from: classes.dex */
    public interface OnSplashDrawCallback {
        void execute();
    }

    public SplashView(Context context) {
        super(context);
        this.minWaitTimeMs = 2500L;
        this.showTimeMs = -1L;
    }

    public SplashView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.minWaitTimeMs = 2500L;
        this.showTimeMs = -1L;
    }

    public SplashView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.minWaitTimeMs = 2500L;
        this.showTimeMs = -1L;
    }

    private void loadSplashImageFromAssets() {
        try {
            InputStream is = Util.getAssetInputStream(TalkingFriendsApplication.getSdCardAssetsDir(), getContext().getAssets(), getSplashImagePath());
            try {
                Bitmap splashBitmap = UnscaledBitmapLoader.decodeStream(is, null);
                setImageBitmap(splashBitmap);
            } finally {
                is.close();
            }
        } catch (IOException e) {
            Logger.warning(TAG, "No splash screen image");
        }
    }

    private void loadSplashImageFromRID(int splashRID) {
        setImageResource(splashRID);
    }

    public void show() {
        Logger.debug(TAG, "SplashView.show - visible=" + isVisible());
        if (!isVisible()) {
            loadSplashImageFromAssets();
            setVisibility(0);
            this.showTimeMs = System.currentTimeMillis();
        }
    }

    public void show(int splashRID) {
        Logger.debug(TAG, "SplashView.show - visible=" + isVisible());
        if (!isVisible()) {
            loadSplashImageFromRID(splashRID);
            setVisibility(0);
            this.showTimeMs = System.currentTimeMillis();
        }
    }

    public void runAfterMinWaitTime(final Runnable afterWaitRunner) {
        Logger.debug(TAG, "SplashView.runAfterMinWaitTime - visible=" + isVisible());
        Preconditions.checkNotNull(afterWaitRunner, "afterWaitRunner must not be null");
        if (isVisible()) {
            this.afterRunner = new Runnable() { // from class: com.outfit7.talkingfriends.gui.SplashView.1
                @Override // java.lang.Runnable
                public void run() {
                    Logger.debug(SplashView.TAG, "SplashView.runAfterMinWaitTime.afterRunner - visible=" + SplashView.this.isVisible());
                    if (SplashView.this.isVisible()) {
                        afterWaitRunner.run();
                    }
                }
            };
            long currentTime = System.currentTimeMillis();
            long elapsed = currentTime - this.showTimeMs;
            long millis = Math.min(getMinWaitTimeMs(), getMinWaitTimeMs() - elapsed);
            if (millis > 0) {
                postDelayed(this.afterRunner, millis);
            } else {
                this.afterRunner.run();
            }
        }
    }

    public void hideNow() {
        Logger.debug(TAG, "SplashView.hideNow - visible=" + isVisible());
        setVisibility(8);
        setImageDrawable(null);
        if (this.afterRunner != null) {
            removeCallbacks(this.afterRunner);
            this.afterRunner = null;
        }
        this.showTimeMs = -1L;
        this.init = false;
        TalkingFriendsApplication.getMainActivity().getWindow().setBackgroundDrawable(null);
    }

    public boolean isVisible() {
        return isShown();
    }

    public String getSplashImagePath() {
        return this.splashImagePath;
    }

    public void setSplashImagePath(String splashImagePath) {
        this.splashImagePath = splashImagePath;
    }

    public long getMinWaitTimeMs() {
        return this.minWaitTimeMs;
    }

    public void setMinWaitTimeMs(long minWaitTimeMs) {
        Preconditions.checkState(minWaitTimeMs >= 0, "minWaitTimeMs must be >= 0");
        this.minWaitTimeMs = minWaitTimeMs;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.init) {
            if (this.callback != null) {
                this.callback.execute();
            }
            this.init = true;
        }
    }

    public void setOnFirstDrawCallback(OnSplashDrawCallback callback) {
        this.init = false;
        this.callback = callback;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return true;
    }
}
