package com.x.talkingheros.ui;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.x.talkingheros.R;
import com.x.talkingheros.recorder.VideoShareHelper;

import java.io.File;
import java.util.Locale;

/**
 * Dedicated full-screen MP4 player with scrub SeekBar, Play/Pause overlay, Share, and Save to Gallery.
 */
public final class VideoPlayerActivity extends AppCompatActivity {

    public static final String EXTRA_VIDEO_PATH = "video_path";

    private VideoView videoView;
    private ImageButton btnCenterPlay;
    private SeekBar seekBar;
    private TextView tvTimeCur;
    private TextView tvTimeTot;
    private final Handler uiHandler = new Handler(Looper.getMainLooper());
    private boolean userSeeking = false;

    private final Runnable progressTick = new Runnable() {
        @Override
        public void run() {
            if (videoView != null && videoView.isPlaying() && !userSeeking) {
                int pos = videoView.getCurrentPosition();
                seekBar.setProgress(pos);
                tvTimeCur.setText(formatMs(pos));
            }
            if (!isFinishing()) {
                uiHandler.postDelayed(this, 120L);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        View topBar = findViewById(R.id.playerTopBar);
        View botBar = findViewById(R.id.playerBottomBar);
        int tPad = topBar.getPaddingTop(), bPad = botBar.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(topBar, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            topBar.setPadding(topBar.getPaddingLeft(), tPad + bars.top, topBar.getPaddingRight(), topBar.getPaddingBottom());
            botBar.setPadding(botBar.getPaddingLeft(), botBar.getPaddingTop(), botBar.getPaddingRight(), bPad + bars.bottom);
            return insets;
        });

        String path = getIntent().getStringExtra(EXTRA_VIDEO_PATH);
        if (path == null) {
            finish();
            return;
        }
        File videoFile = new File(path);
        if (!videoFile.exists()) {
            finish();
            return;
        }

        videoView = findViewById(R.id.fullscreenVideoView);
        btnCenterPlay = findViewById(R.id.btnCenterPlayPause);
        seekBar = findViewById(R.id.seekVideo);
        tvTimeCur = findViewById(R.id.tvTimeCurrent);
        tvTimeTot = findViewById(R.id.tvTimeTotal);

        TextView tvTitle = findViewById(R.id.tvPlayerTitle);
        tvTitle.setText(videoFile.getName().replace(".mp4", ""));

        findViewById(R.id.btnPlayerClose).setOnClickListener(v -> finish());
        findViewById(R.id.btnPlayerShare).setOnClickListener(v -> VideoShareHelper.shareVideo(this, videoFile));
        findViewById(R.id.btnPlayerSave).setOnClickListener(v -> VideoShareHelper.saveToDeviceGallery(this, videoFile));

        videoView.setVideoURI(Uri.fromFile(videoFile));
        videoView.setOnPreparedListener(mp -> {
            int dur = mp.getDuration();
            seekBar.setMax(Math.max(1, dur));
            tvTimeTot.setText(formatMs(dur));
            startPlayback();
        });
        videoView.setOnCompletionListener(mp -> {
            seekBar.setProgress(seekBar.getMax());
            btnCenterPlay.setVisibility(View.VISIBLE);
        });

        btnCenterPlay.setOnClickListener(v -> togglePlayback());
        videoView.setOnClickListener(v -> togglePlayback());

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                if (fromUser) {
                    tvTimeCur.setText(formatMs(progress));
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar bar) {
                userSeeking = true;
            }

            @Override
            public void onStopTrackingTouch(SeekBar bar) {
                userSeeking = false;
                videoView.seekTo(bar.getProgress());
            }
        });
    }

    private void startPlayback() {
        videoView.start();
        btnCenterPlay.setVisibility(View.GONE);
        uiHandler.removeCallbacks(progressTick);
        uiHandler.post(progressTick);
    }

    private void togglePlayback() {
        if (videoView.isPlaying()) {
            videoView.pause();
            btnCenterPlay.setVisibility(View.VISIBLE);
        } else {
            startPlayback();
        }
    }

    private static String formatMs(int ms) {
        int sec = Math.max(0, ms / 1000);
        return String.format(Locale.US, "%d:%02d", sec / 60, sec % 60);
    }

    @Override
    protected void onPause() {
        uiHandler.removeCallbacks(progressTick);
        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        uiHandler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
