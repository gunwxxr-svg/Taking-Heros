package com.x.talkingheros;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.x.talkingheros.audio.SoundEffectsPlayer;
import com.x.talkingheros.audio.VoiceEngine;
import com.x.talkingheros.engine.HeroAction;
import com.x.talkingheros.engine.HeroGLSurfaceView;
import com.x.talkingheros.engine.OverlayEffectsView;
import com.x.talkingheros.recorder.ScreenVideoRecorder;
import com.x.talkingheros.ui.InfoDialogFragment;
import com.x.talkingheros.ui.VideoGalleryActivity;

import java.io.File;
import java.util.Locale;
import java.util.Random;

/**
 * Talking Heros (com.x.talkingheros) by X LLC.
 * Interactive 3D Chai Wala stage with 64-bit SoundTouch voice repeater,
 * classic actions, food items, and MP4 video recording.
 */
public final class MainActivity extends AppCompatActivity {

    private static final int REQ_RECORD_AUDIO = 101;
    private static final long IDLE_EVENT_DELAY_MS = 24_000L;

    private HeroGLSurfaceView glView;
    private OverlayEffectsView overlayView;
    private View splashOverlay;
    private View foodTray;
    private ImageButton btnRecord;
    private TextView tvRecordTimer;
    private TextView tvMicBadge;

    private SoundEffectsPlayer sfxPlayer;
    private VoiceEngine voiceEngine;
    private ScreenVideoRecorder videoRecorder;

    private final Handler uiHandler = new Handler(Looper.getMainLooper());
    private final Random random = new Random();

    private int headPokeCount = 0;
    private boolean tailAlternate = false;
    private boolean foodTrayOpen = false;
    private long lastInteractionMs = System.currentTimeMillis();
    private long recordStartMs = 0L;

    private final Runnable unsuppressMicRunnable = () -> {
        if (voiceEngine != null) voiceEngine.setSuppressed(false);
    };

    private final Runnable idleRunnable = new Runnable() {
        @Override
        public void run() {
            if (!isFinishing() && voiceEngine != null && !voiceEngine.isPlaybackActive()) {
                long idleFor = System.currentTimeMillis() - lastInteractionMs;
                if (idleFor >= IDLE_EVENT_DELAY_MS && glView.getHeroRenderer().getCurrentAction() == HeroAction.IDLE) {
                    HeroAction act = random.nextBoolean() ? HeroAction.YAWN : HeroAction.HUNGRY;
                    playCharacterAction(act);
                }
            }
            uiHandler.postDelayed(this, 8_000L);
        }
    };

    private final Runnable recordTimerRunnable = new Runnable() {
        @Override
        public void run() {
            if (videoRecorder != null && videoRecorder.isRecording()) {
                long sec = (System.currentTimeMillis() - recordStartMs) / 1000L;
                tvRecordTimer.setText(String.format(Locale.US, "● %02d:%02d", sec / 60, sec % 60));
                if (sec >= 45) {
                    toggleRecording();
                    return;
                }
                uiHandler.postDelayed(this, 500L);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        glView = findViewById(R.id.heroGlView);
        overlayView = findViewById(R.id.overlayEffectsView);
        splashOverlay = findViewById(R.id.splashOverlay);
        foodTray = findViewById(R.id.foodTray);
        btnRecord = findViewById(R.id.btnRecord);
        tvRecordTimer = findViewById(R.id.tvRecordTimer);
        tvMicBadge = findViewById(R.id.tvMicBadge);

        sfxPlayer = new SoundEffectsPlayer(this);
        voiceEngine = new VoiceEngine(new VoiceEngine.Listener() {
            @Override
            public void onListeningStarted() {
                uiHandler.post(() -> {
                    lastInteractionMs = System.currentTimeMillis();
                    if (glView.getHeroRenderer() != null) {
                        glView.getHeroRenderer().triggerAction(HeroAction.LISTEN, 12_000L);
                    }
                    tvMicBadge.setText("Listening…");
                });
            }

            @Override
            public void onListeningCancelled() {
                uiHandler.post(() -> {
                    if (glView.getHeroRenderer() != null && glView.getHeroRenderer().getCurrentAction() == HeroAction.LISTEN) {
                        glView.getHeroRenderer().triggerAction(HeroAction.IDLE, 100L);
                    }
                    updateMicBadge();
                });
            }

            @Override
            public void onTalkingStarted() {
                uiHandler.post(() -> {
                    lastInteractionMs = System.currentTimeMillis();
                    if (glView.getHeroRenderer() != null) {
                        glView.getHeroRenderer().triggerAction(HeroAction.TALK, 15_000L);
                    }
                    tvMicBadge.setText("Speaking");
                });
            }

            @Override
            public void onTalkingAmplitude(float normalizedAmp) {
                if (glView.getHeroRenderer() != null) {
                    glView.getHeroRenderer().setTalkAmplitude(normalizedAmp);
                }
            }

            @Override
            public void onTalkingFinished() {
                uiHandler.post(() -> {
                    lastInteractionMs = System.currentTimeMillis();
                    if (glView.getHeroRenderer() != null) {
                        glView.getHeroRenderer().setTalkAmplitude(0f);
                        glView.getHeroRenderer().triggerAction(HeroAction.IDLE, 100L);
                    }
                    updateMicBadge();
                });
            }

            @Override
            public void onPlaybackAudioChunk(short[] pcm, int length) {
                if (videoRecorder != null && videoRecorder.isRecording()) {
                    videoRecorder.pushAudioPcm(pcm, length);
                }
            }
        });

        videoRecorder = new ScreenVideoRecorder(this, findViewById(R.id.rootContainer), new ScreenVideoRecorder.Callback() {
            @Override
            public void onRecordingFinished(File outputFile) {
                btnRecord.setImageResource(R.drawable.button_rec0);
                tvRecordTimer.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, R.string.recording_saved, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onRecordingFailed(String error) {
                btnRecord.setImageResource(R.drawable.button_rec0);
                tvRecordTimer.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, R.string.recording_failed, Toast.LENGTH_SHORT).show();
            }
        });
        sfxPlayer.setRecorderSink((samples, length) -> {
            if (videoRecorder != null && videoRecorder.isRecording()) {
                videoRecorder.pushAudioPcm(samples, length);
            }
        });

        glView.initRenderer(
                () -> uiHandler.postDelayed(() -> splashOverlay.animate()
                        .alpha(0f)
                        .setDuration(380L)
                        .withEndAction(() -> splashOverlay.setVisibility(View.GONE))
                        .start(), 350L),
                new HeroGLSurfaceView.TouchCallback() {
                    @Override
                    public void onZoneTapped(HeroAction zoneAction) {
                        if (foodTrayOpen) toggleFoodTray(false);
                        playCharacterAction(zoneAction);
                    }

                    @Override
                    public void onStroke(float screenX, float screenY) {
                        if (foodTrayOpen) toggleFoodTray(false);
                        lastInteractionMs = System.currentTimeMillis();
                        overlayView.triggerStrokeSparkles(screenX, screenY);
                        if (glView.getHeroRenderer().getCurrentAction() != HeroAction.STROKE) {
                            playCharacterAction(HeroAction.STROKE);
                        }
                    }
                });

        wireButtons();
        ensureMicPermission();
        uiHandler.postDelayed(idleRunnable, 8_000L);
    }

    private void wireButtons() {
        btnRecord.setOnClickListener(v -> toggleRecording());
        findViewById(R.id.btnGallery).setOnClickListener(v ->
                startActivity(new Intent(this, VideoGalleryActivity.class)));
        findViewById(R.id.btnInfo).setOnClickListener(v ->
                new InfoDialogFragment().show(getSupportFragmentManager(), "info"));

        tvMicBadge.setOnClickListener(v -> {
            if (!hasMicPermission()) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECORD_AUDIO}, REQ_RECORD_AUDIO);
            }
        });

        findViewById(R.id.btnFart).setOnClickListener(v -> {
            toggleFoodTray(false);
            playCharacterAction(HeroAction.FART);
        });
        findViewById(R.id.btnScratch).setOnClickListener(v -> {
            toggleFoodTray(false);
            playCharacterAction(HeroAction.SCRATCH);
        });
        findViewById(R.id.btnFood).setOnClickListener(v -> toggleFoodTray(!foodTrayOpen));

        findViewById(R.id.foodChilli).setOnClickListener(v -> onFoodChosen(HeroAction.CHILLI));
        findViewById(R.id.foodSandwich).setOnClickListener(v -> onFoodChosen(HeroAction.SANDWICH));
        findViewById(R.id.foodMilk).setOnClickListener(v -> onFoodChosen(HeroAction.MILK));
        findViewById(R.id.foodCake).setOnClickListener(v -> onFoodChosen(HeroAction.CAKE));
        findViewById(R.id.foodIceCream).setOnClickListener(v -> onFoodChosen(HeroAction.ICE_CREAM));
        findViewById(R.id.foodWatermelon).setOnClickListener(v -> onFoodChosen(HeroAction.WATERMELON));
    }

    private void onFoodChosen(HeroAction foodAction) {
        toggleFoodTray(false);
        playCharacterAction(foodAction);
    }

    private void toggleFoodTray(boolean open) {
        if (foodTrayOpen == open) return;
        foodTrayOpen = open;
        if (open) {
            foodTray.setVisibility(View.VISIBLE);
            foodTray.setAlpha(0f);
            foodTray.setTranslationY(40f);
            foodTray.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(240L)
                    .setInterpolator(new OvershootInterpolator(1.1f))
                    .start();
        } else {
            foodTray.animate()
                    .alpha(0f)
                    .translationY(30f)
                    .setDuration(180L)
                    .withEndAction(() -> foodTray.setVisibility(View.GONE))
                    .start();
        }
    }

    private void playCharacterAction(HeroAction requested) {
        lastInteractionMs = System.currentTimeMillis();
        HeroAction action = requested;

        if (action == HeroAction.POKE_HEAD) {
            headPokeCount++;
            if (headPokeCount >= 3) {
                headPokeCount = 0;
                action = HeroAction.KNOCKOUT;
            }
        } else if (action != HeroAction.IDLE && action != HeroAction.LISTEN && action != HeroAction.TALK) {
            headPokeCount = 0;
        }

        long durMs;
        switch (action) {
            case POKE_HEAD: {
                sfxPlayer.play(pickRandomSlap());
                durMs = sfxPlayer.play(SoundEffectsPlayer.POKE_HEAD);
                break;
            }
            case KNOCKOUT: {
                sfxPlayer.play(pickRandomSlap());
                durMs = Math.max(2800L, sfxPlayer.play(SoundEffectsPlayer.POKE_KNOCKOUT));
                overlayView.triggerKnockout(durMs);
                break;
            }
            case POKE_BELLY:
                durMs = sfxPlayer.play(SoundEffectsPlayer.POKE_STOMACH);
                break;
            case POKE_LEFT_FOOT:
                durMs = sfxPlayer.play(SoundEffectsPlayer.POKE_FOOT_LEFT);
                break;
            case POKE_RIGHT_FOOT:
                durMs = sfxPlayer.play(SoundEffectsPlayer.POKE_FOOT_RIGHT);
                break;
            case POKE_SIDE:
                tailAlternate = !tailAlternate;
                durMs = sfxPlayer.play(tailAlternate ? SoundEffectsPlayer.POKE_TAIL_1 : SoundEffectsPlayer.POKE_TAIL_2);
                break;
            case STROKE:
                durMs = sfxPlayer.play(SoundEffectsPlayer.STROKE_HAPPY);
                break;
            case FART: {
                String[] farts = {SoundEffectsPlayer.FART_1, SoundEffectsPlayer.FART_2, SoundEffectsPlayer.FART_3};
                durMs = Math.max(1200L, sfxPlayer.play(farts[random.nextInt(farts.length)]));
                overlayView.triggerFart();
                break;
            }
            case SCRATCH: {
                sfxPlayer.play(random.nextBoolean() ? SoundEffectsPlayer.SCRATCH_INTRO_1 : SoundEffectsPlayer.SCRATCH_INTRO_2);
                durMs = Math.max(2200L, sfxPlayer.play(SoundEffectsPlayer.SCRATCH_LOOP));
                overlayView.triggerScratch(durMs);
                break;
            }
            case CHILLI:
                durMs = Math.max(2800L, sfxPlayer.play(SoundEffectsPlayer.CHILI));
                overlayView.triggerFood(action, durMs);
                break;
            case SANDWICH:
                durMs = Math.max(2400L, sfxPlayer.play(SoundEffectsPlayer.FRENCH_SANDWICH));
                overlayView.triggerFood(action, durMs);
                break;
            case MILK:
                durMs = Math.max(2500L, sfxPlayer.play(SoundEffectsPlayer.MILK_STRAW));
                overlayView.triggerFood(action, durMs);
                break;
            case CAKE:
                durMs = Math.max(2500L, sfxPlayer.play(SoundEffectsPlayer.CAKE));
                overlayView.triggerFood(action, durMs);
                break;
            case ICE_CREAM:
                durMs = Math.max(2600L, sfxPlayer.play(SoundEffectsPlayer.ICE_CREAM));
                overlayView.triggerFood(action, durMs);
                break;
            case WATERMELON:
                durMs = Math.max(2600L, sfxPlayer.play(SoundEffectsPlayer.WATERMELON));
                overlayView.triggerFood(action, durMs);
                break;
            case YAWN:
                durMs = Math.max(1800L, sfxPlayer.play(SoundEffectsPlayer.YAWN));
                break;
            case HUNGRY:
                durMs = Math.max(1800L, sfxPlayer.play(SoundEffectsPlayer.HUNGRY));
                break;
            default:
                durMs = 600L;
                break;
        }

        // Temporarily suppress mic VAD while character SFX plays so speaker doesn't trigger echo
        voiceEngine.setSuppressed(true);
        uiHandler.removeCallbacks(unsuppressMicRunnable);
        uiHandler.postDelayed(unsuppressMicRunnable, durMs + 280L);

        glView.getHeroRenderer().triggerAction(action, durMs);
    }

    private String pickRandomSlap() {
        String[] slaps = {
                SoundEffectsPlayer.POKE_SLAP_1,
                SoundEffectsPlayer.POKE_SLAP_2,
                SoundEffectsPlayer.POKE_SLAP_3,
                SoundEffectsPlayer.POKE_SLAP_4,
                SoundEffectsPlayer.POKE_SLAP_5
        };
        return slaps[random.nextInt(slaps.length)];
    }

    private void toggleRecording() {
        if (videoRecorder.isRecording()) {
            uiHandler.removeCallbacks(recordTimerRunnable);
            videoRecorder.stop();
        } else {
            if (videoRecorder.start()) {
                recordStartMs = System.currentTimeMillis();
                btnRecord.setImageResource(R.drawable.button_rec_stop);
                tvRecordTimer.setText("● 00:00");
                tvRecordTimer.setVisibility(View.VISIBLE);
                Toast.makeText(this, R.string.recording_started, Toast.LENGTH_SHORT).show();
                uiHandler.postDelayed(recordTimerRunnable, 500L);
            }
        }
    }

    private boolean hasMicPermission() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                == PackageManager.PERMISSION_GRANTED;
    }

    private void ensureMicPermission() {
        updateMicBadge();
        if (!hasMicPermission()) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECORD_AUDIO}, REQ_RECORD_AUDIO);
        } else {
            voiceEngine.start();
        }
    }

    private void updateMicBadge() {
        tvMicBadge.setText(hasMicPermission() ? R.string.mic_listening : R.string.mic_disabled);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_RECORD_AUDIO) {
            updateMicBadge();
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                voiceEngine.start();
            } else {
                Toast.makeText(this, R.string.mic_permission_rationale, Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        glView.onResume();
        if (hasMicPermission()) {
            voiceEngine.start();
        }
    }

    @Override
    protected void onPause() {
        if (videoRecorder != null && videoRecorder.isRecording()) {
            uiHandler.removeCallbacks(recordTimerRunnable);
            videoRecorder.stop();
        }
        voiceEngine.stop();
        glView.onPause();
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        uiHandler.removeCallbacksAndMessages(null);
        voiceEngine.release();
        sfxPlayer.release();
        super.onDestroy();
    }
}
