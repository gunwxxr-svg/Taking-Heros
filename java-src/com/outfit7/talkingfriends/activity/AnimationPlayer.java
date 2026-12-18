package com.outfit7.talkingfriends.activity;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import com.outfit7.engine.Engine;
import com.outfit7.engine.animation.BitmapProxy;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.gui.ActivityWithBackground;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AnimationPlayer extends Activity implements ActivityWithBackground {
    private boolean isBackgroundVisible;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.play);
        this.isBackgroundVisible = true;
        setVolumeControlStream(3);
        List<BitmapProxy> bmps = Engine.getEngine().getRecorder().getFirstFrameImages();
        Bitmap bitmap = TalkingFriendsApplication.getMainActivity().setupBackground(bmps, true);
        if (bitmap != null) {
            ((ImageView) findViewById(R.id.background)).setImageBitmap(bitmap);
        }
        ButtonOnActionTouchListener stopListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.activity.AnimationPlayer.1
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                AnimationPlayer.this.stop();
            }
        };
        findViewById(R.id.stopbtn).setOnTouchListener(stopListener);
        findViewById(R.id.surface).setKeepScreenOn(true);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (getResources().getBoolean(R.bool.immersiveMode)) {
            Util.enableImmersiveMode(this);
        }
        Analytics.startSession(this);
        TalkingFriendsApplication.startUsageTimer();
        Analytics.logEvent("ShareMenuClicked", "video", "play");
        SurfaceView surface = (SurfaceView) findViewById(R.id.surface);
        Engine.getEngine().startDrawing(surface);
        Engine.getEngine().getRecorder().playback(this);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        List<BitmapProxy> bmps = Engine.getEngine().getRecorder().getLastFrameImages();
        TalkingFriendsApplication.getMainActivity().setupBackground(bmps, true);
        stop();
        TalkingFriendsApplication.stopUsageTimer();
        Analytics.endSession(this);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stop() {
        Engine.getEngine().getRecorder().stopPlayback(this);
    }

    public void onPlaybackStop() {
        setResult(2);
        finish();
    }

    @Override // com.outfit7.talkingfriends.gui.ActivityWithBackground
    public void setBackgroundVisible(boolean isVisible) {
        this.isBackgroundVisible = isVisible;
    }

    @Override // com.outfit7.talkingfriends.gui.ActivityWithBackground
    public boolean isBackgroundVisible() {
        return this.isBackgroundVisible;
    }
}
