package com.x.talkingheros;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

import com.x.talkingheros.ads.AdConfig;
import com.x.talkingheros.ads.AdManager;
import com.x.talkingheros.ai.AiVoiceEngine;
import com.x.talkingheros.ai.PersonaLoader;
import com.x.talkingheros.audio.SoundEffectsPlayer;
import com.x.talkingheros.engine.HeroAction;
import com.x.talkingheros.engine.HeroStageView;
import com.x.talkingheros.engine.OverlayEffectsView;
import com.x.talkingheros.game.FoodManager;
import com.x.talkingheros.game.GamePreferences;
import com.x.talkingheros.game.LauncherIconRotator;
import com.x.talkingheros.recorder.ScreenVideoRecorder;
import com.x.talkingheros.ui.AgeGateDialogFragment;
import com.x.talkingheros.ui.ConsentDialogFragment;
import com.x.talkingheros.ui.FoodShopDialogFragment;
import com.x.talkingheros.ui.InfoActivity;
import com.x.talkingheros.ui.RateAppDialogFragment;
import com.x.talkingheros.ui.RecorderShareDialogFragment;
import com.x.talkingheros.ui.VideoGalleryActivity;

import java.io.File;
import java.util.Locale;
import java.util.Random;

/**
 * Talking Heros (com.x.talkingheros.punjabi) by X INC.
 * Dual 3D Heroes (Arjan Dhillon + Modi), 64-bit SoundTouch voice repeater, Streaming AI Voice,
 * 23 actions (1,147 frames each), food economy, AdMob App Open / Banner / Rewarded / Interstitial,
 * age gate + privacy consent + 5-star rate prompts, and MP4 recording/sharing.
 */
public final class MainActivity extends AppCompatActivity {

    private static final int REQ_RECORD_AUDIO = 101;
    private static final long IDLE_EVENT_DELAY_MS = 22_000L;
    private static final long SPLASH_MIN_WAIT_MS = 2_200L;
    private static final long APP_OPEN_COLD_GRACE_MS = 2_000L;
    private static final long APP_OPEN_BG_RETURN_MIN_MS = 4_000L;

    private HeroStageView stageView;
    private OverlayEffectsView overlayView;
    private View controlsOverlay;
    private View splashOverlay;
    private View foodTray;
    private ImageButton btnRecord;
    private ImageButton btnMicMode;
    private TextView tvRecordTimer;
    private TextView tvMicBadge;
    private TextView tvFoodBadge;
    private View foodRewardHand;
    private View rewardBubbleLayout;
    private TextView tvRewardBubble;
    private ViewGroup bannerAdContainer;
    private long splashStartMs = 0L;

    private GamePreferences prefs;
    private FoodManager foodManager;
    private AdManager adManager;
    private SoundEffectsPlayer sfxPlayer;
    private AiVoiceEngine voiceEngine;
    private ScreenVideoRecorder videoRecorder;

    private final Handler uiHandler = new Handler(Looper.getMainLooper());
    private final Object sfxToken = new Object();
    private final Object postActionToken = new Object();
    private final Random random = new Random();

    private int headPokeCount = 0;
    private boolean tailAlternate = false;
    private boolean foodTrayOpen = false;
    private boolean stageReady = false;
    private boolean onboardingDone = false;
    private boolean activeTurnIsAi = false;
    private int aiRepliesSinceAd = 0;
    private long lastTalkAdAnchorMs = 0L;
    private long onboardingDoneAtMs = 0L;
    private long backgroundedAtMs = 0L;
    private boolean subActivityOpen = false;
    private boolean userHasInteracted = false;
    private long lastInteractionMs = System.currentTimeMillis();
    private long recordStartMs = 0L;
    private String currentAppliedCharacter = PersonaLoader.CHAR_PUNJABI;
    private boolean pendingIntroGreeting = false;

    private final ActivityResultLauncher<Intent> infoLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                applyUserSettings();
                if (result.getResultCode() == InfoActivity.RESULT_OPEN_FOOD_SHOP && !isFinishing()) {
                    openFoodShop(false);
                }
            });

    private final Runnable unsuppressMicRunnable = () -> {
        if (voiceEngine != null && (adManager == null || !adManager.isShowingFullScreenAd())) {
            voiceEngine.setSuppressed(false);
        }
    };

    private final Runnable breakAdRunnable = () -> tryShowBreakInterstitial(false);

    private final Runnable hideRewardBubbleRunnable = () -> {
        if (rewardBubbleLayout != null && rewardBubbleLayout.getVisibility() == View.VISIBLE) {
            rewardBubbleLayout.animate()
                    .alpha(0f)
                    .setDuration(240L)
                    .withEndAction(() -> rewardBubbleLayout.setVisibility(View.GONE))
                    .start();
        }
    };

    private final Runnable idleRunnable = new Runnable() {
        @Override
        public void run() {
            if (!isFinishing() && onboardingDone && voiceEngine != null && !voiceEngine.isBusy()) {
                long idleFor = System.currentTimeMillis() - lastInteractionMs;
                if (idleFor >= IDLE_EVENT_DELAY_MS && stageView.getCurrentAction() == HeroAction.IDLE) {
                    HeroAction[] idleActions = {
                            HeroAction.YAWN,
                            HeroAction.HUNGRY
                    };
                    playCharacterAction(idleActions[random.nextInt(idleActions.length)]);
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
        splashStartMs = SystemClock.uptimeMillis();
        setContentView(R.layout.activity_main);

        prefs = new GamePreferences(this);
        foodManager = new FoodManager(this);
        adManager = new AdManager(this);
        adManager.setFullScreenAdListener(new AdManager.FullScreenAdListener() {
            @Override
            public void onFullScreenAdOpened() {
                uiHandler.post(() -> {
                    uiHandler.removeCallbacks(unsuppressMicRunnable);
                    uiHandler.removeCallbacks(breakAdRunnable);
                    if (voiceEngine != null) {
                        if (voiceEngine.isBusy()) {
                            voiceEngine.cancelCurrentTurn();
                        }
                        voiceEngine.setSuppressed(true);
                    }
                });
            }

            @Override
            public void onFullScreenAdClosed() {
                uiHandler.post(() -> {
                    if (voiceEngine != null) {
                        voiceEngine.suppressFor(850L);
                        voiceEngine.setSuppressed(false);
                    }
                    updateMicBadge();
                    if (pendingIntroGreeting) {
                        pendingIntroGreeting = false;
                        triggerArjanIntroIfSelected();
                    }
                });
            }
        });

        currentAppliedCharacter = prefs.getCharacterId();

        // Preload App Open & Ad Units during splash when privacy onboarding is already completed
        if (prefs.hasCompletedAgeGate() && (prefs.hasCompletedConsent() || prefs.isUnderAge13())) {
            adManager.applyPrivacySettings(prefs.isUnderAge13(), prefs.isPersonalizedAdsAllowed());
            adManager.initialize();
        }

        stageView = findViewById(R.id.heroStageView);
        overlayView = findViewById(R.id.overlayEffectsView);
        controlsOverlay = findViewById(R.id.controlsOverlay);
        splashOverlay = findViewById(R.id.splashOverlay);
        foodTray = findViewById(R.id.foodTray);
        btnRecord = findViewById(R.id.btnRecord);
        btnMicMode = findViewById(R.id.btnMicMode);
        tvRecordTimer = findViewById(R.id.tvRecordTimer);
        tvMicBadge = findViewById(R.id.tvMicBadge);
        tvFoodBadge = findViewById(R.id.tvFoodBadge);
        foodRewardHand = findViewById(R.id.foodRewardHand);
        rewardBubbleLayout = findViewById(R.id.rewardBubbleLayout);
        tvRewardBubble = findViewById(R.id.tvRewardBubble);
        bannerAdContainer = findViewById(R.id.bannerAdContainer);

        int baseCtrlPad = (int) (14f * getResources().getDisplayMetrics().density);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rootContainer), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            bannerAdContainer.setPadding(bars.left, bars.top, bars.right, 0);
            int topExtra = (bannerAdContainer.getVisibility() == View.VISIBLE) ? 0 : bars.top;
            controlsOverlay.setPadding(
                    baseCtrlPad + bars.left,
                    baseCtrlPad + topExtra,
                    baseCtrlPad + bars.right,
                    baseCtrlPad + bars.bottom
            );
            return insets;
        });

        new Thread(() -> PersonaLoader.prewarmAll(this), "PersonaPrewarm").start();
        sfxPlayer = new SoundEffectsPlayer(this);
        voiceEngine = new AiVoiceEngine(
                this,
                BuildConfig.GEMINI_API_KEY,
                BuildConfig.FISH_API_KEY,
                prefs.getCharacterId(),
                prefs.getAiVoiceId(),
                prefs.getAiTtsModel(),
                new AiVoiceEngine.Listener() {
                    @Override
                    public void onListeningStarted() {
                        uiHandler.post(() -> {
                            lastInteractionMs = System.currentTimeMillis();
                            uiHandler.removeCallbacks(breakAdRunnable);
                            stageView.triggerAction(HeroAction.LISTEN, 12_000L);
                            tvMicBadge.setText("Listening…");
                        });
                    }

                    @Override
                    public void onListeningCancelled() {
                        uiHandler.post(() -> {
                            activeTurnIsAi = false;
                            if (stageView.getCurrentAction() == HeroAction.LISTEN) {
                                stageView.triggerAction(HeroAction.IDLE, 100L);
                            }
                            updateMicBadge();
                        });
                    }

                    @Override
                    public void onThinkingStarted() {
                        uiHandler.post(() -> {
                            lastInteractionMs = System.currentTimeMillis();
                            userHasInteracted = true;
                            activeTurnIsAi = true;
                            uiHandler.removeCallbacks(breakAdRunnable);
                            stageView.triggerAction(HeroAction.LISTEN, 30_000L);
                            tvMicBadge.setText(R.string.mic_thinking);
                        });
                    }

                    @Override
                    public void onTalkingStarted() {
                        uiHandler.post(() -> {
                            lastInteractionMs = System.currentTimeMillis();
                            uiHandler.removeCallbacks(breakAdRunnable);
                            stageView.triggerAction(HeroAction.TALK, 90_000L);
                            tvMicBadge.setText(R.string.mic_speaking);
                        });
                    }

                    @Override
                    public void onTalkingAmplitude(float normalizedAmp) {
                        stageView.setTalkAmplitude(normalizedAmp);
                    }

                    @Override
                    public void onTalkingFinished() {
                        uiHandler.post(() -> {
                            lastInteractionMs = System.currentTimeMillis();
                            stageView.setTalkAmplitude(0f);
                            stageView.triggerAction(HeroAction.IDLE, 100L);
                            updateMicBadge();

                            boolean wasAiTurn = activeTurnIsAi;
                            activeTurnIsAi = false;
                            if (wasAiTurn) {
                                aiRepliesSinceAd++;
                            }
                            scheduleBreakInterstitialCheck(380L);
                        });
                    }

                    @Override
                    public void onPlaybackAudioChunk(short[] pcm, int length) {
                        if (videoRecorder != null && videoRecorder.isRecording()) {
                            videoRecorder.pushAudioPcm(pcm, length);
                        }
                    }

                    @Override
                    public void onAiStatusNotice(String message) {
                        uiHandler.post(() -> {
                            if (!isFinishing() && message != null && !message.isEmpty()) {
                                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                });

        applyUserSettings();
        updateFoodBadge(foodManager.getFoodCount());
        foodManager.setListener(count -> uiHandler.post(() -> {
            updateFoodBadge(count);
            refreshRewardHandVisibility();
        }));
        adManager.setReadyListener(available -> uiHandler.post(this::refreshRewardHandVisibility));

        videoRecorder = new ScreenVideoRecorder(this, stageView, overlayView, new ScreenVideoRecorder.Callback() {
            @Override
            public void onRecordingFinished(File outputFile) {
                btnRecord.setImageResource(R.drawable.button_rec0);
                tvRecordTimer.setVisibility(View.GONE);
                if (!isFinishing() && outputFile != null && outputFile.exists()) {
                    RecorderShareDialogFragment.newInstance(outputFile)
                            .show(getSupportFragmentManager(), "recorder_share");
                }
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

        stageView.initStage(
                prefs.getCharacterId(),
                () -> {
                    long elapsed = android.os.SystemClock.uptimeMillis() - splashStartMs;
                    long waitMs = Math.max(0L, SPLASH_MIN_WAIT_MS - elapsed);
                    uiHandler.postDelayed(() -> {
                        if (isFinishing()) return;
                        stageReady = true;
                        splashOverlay.animate()
                                .alpha(0f)
                                .setDuration(260L)
                                .withEndAction(() -> {
                                    splashOverlay.setVisibility(View.GONE);
                                    getWindow().setBackgroundDrawable(null);
                                })
                                .start();
                        controlsOverlay.animate()
                                .alpha(1f)
                                .setStartDelay(120L)
                                .setDuration(420L)
                                .withEndAction(this::runPostSplashOnboarding)
                                .start();
                    }, waitMs);
                },
                new HeroStageView.TouchCallback() {
                    @Override
                    public void onZoneTapped(HeroAction zoneAction) {
                        userHasInteracted = true;
                        if (foodTrayOpen) toggleFoodTray(false);
                        playCharacterAction(zoneAction);
                    }

                    @Override
                    public void onStrokeProgress(float screenX, float screenY) {
                        userHasInteracted = true;
                        if (foodTrayOpen) toggleFoodTray(false);
                        lastInteractionMs = System.currentTimeMillis();
                        overlayView.triggerStrokeSparkles(screenX, screenY);
                        if (stageView.getCurrentAction() != HeroAction.STROKE) {
                            playCharacterAction(HeroAction.STROKE);
                        }
                    }

                    @Override
                    public void onStrokeEnded() {
                        // Let strokeHappyLong finish naturally with purr sound.
                    }
                });

        wireButtons();
        uiHandler.postDelayed(idleRunnable, 8_000L);
    }

    private void runPostSplashOnboarding() {
        if (isFinishing() || !stageReady) return;
        FragmentManager fm = getSupportFragmentManager();
        if (!prefs.hasCompletedAgeGate()) {
            if (fm.findFragmentByTag("age_gate") == null) {
                new AgeGateDialogFragment().show(fm, "age_gate");
            }
            return;
        }
        if (!prefs.hasCompletedConsent() && !prefs.isUnderAge13()) {
            if (fm.findFragmentByTag("consent") == null) {
                new ConsentDialogFragment().show(fm, "consent");
            }
            return;
        }
        onOnboardingCompleted();
    }

    public void onOnboardingStepCompleted() {
        uiHandler.post(this::runPostSplashOnboarding);
    }

    public void onOnboardingHeroPreviewChanged() {
        String activeChar = prefs.getCharacterId();
        currentAppliedCharacter = activeChar;
        if (stageView != null) {
            stageView.setCharacter(activeChar);
        }
        if (voiceEngine != null) {
            voiceEngine.setCharacterProfile(activeChar, prefs.getVoiceIdForCharacter(activeChar));
        }
    }

    private void triggerArjanIntroIfSelected() {
        if (isFinishing() || !onboardingDone || hasBlockingDialogOpen()) return;
        if (adManager != null && adManager.isShowingFullScreenAd()) {
            pendingIntroGreeting = true;
            return;
        }
        if (PersonaLoader.CHAR_PUNJABI.equals(prefs.getCharacterId()) && voiceEngine != null) {
            voiceEngine.playClipImmediate(SoundEffectsPlayer.ARJAN_INTRO_MAI);
        }
    }

    private void onOnboardingCompleted() {
        if (onboardingDone || isFinishing()) return;
        onboardingDone = true;
        onboardingDoneAtMs = SystemClock.uptimeMillis();
        lastTalkAdAnchorMs = onboardingDoneAtMs;

        adManager.applyPrivacySettings(prefs.isUnderAge13(), prefs.isPersonalizedAdsAllowed());
        adManager.initialize();
        adManager.attachBanner(this, bannerAdContainer);
        bannerAdContainer.post(() -> ViewCompat.requestApplyInsets(findViewById(R.id.rootContainer)));
        refreshRewardHandVisibility();
        LauncherIconRotator.syncAndSchedule(this);

        boolean hadMic = hasMicPermission();
        ensureMicPermission();

        boolean showingRate = false;
        if (foodManager.getAppStartCount() >= 4 && !prefs.isRatePromptDone()) {
            if (getSupportFragmentManager().findFragmentByTag("rate") == null) {
                new RateAppDialogFragment().show(getSupportFragmentManager(), "rate");
                showingRate = true;
            }
        }

        boolean adOpenedNow = false;
        if (!showingRate) {
            adOpenedNow = tryShowLaunchAppOpen();
            if (!adOpenedNow) {
                adManager.setOneShotAppOpenLoadedListener(() -> uiHandler.post(() -> {
                    if (!isFinishing() && !userHasInteracted && !hasBlockingDialogOpen()
                            && (videoRecorder == null || !videoRecorder.isRecording())
                            && SystemClock.uptimeMillis() - onboardingDoneAtMs <= APP_OPEN_COLD_GRACE_MS) {
                        adManager.maybeShowAppOpen(MainActivity.this);
                    }
                }));
            }
        }

        if (PersonaLoader.CHAR_PUNJABI.equals(prefs.getCharacterId())) {
            if (!hadMic || adOpenedNow || showingRate) {
                pendingIntroGreeting = true;
            } else {
                uiHandler.postDelayed(this::triggerArjanIntroIfSelected, 320L);
            }
        }
    }

    private boolean tryShowLaunchAppOpen() {
        if (isFinishing() || !onboardingDone || hasBlockingDialogOpen()) return false;
        if (videoRecorder != null && videoRecorder.isRecording()) return false;
        return adManager.maybeShowAppOpen(this);
    }

    private boolean hasBlockingDialogOpen() {
        FragmentManager fm = getSupportFragmentManager();
        return fm.findFragmentByTag("age_gate") != null
                || fm.findFragmentByTag("consent") != null
                || fm.findFragmentByTag("rate") != null
                || fm.findFragmentByTag("food_shop") != null
                || fm.findFragmentByTag("recorder_share") != null;
    }

    private void scheduleBreakInterstitialCheck(long delayMs) {
        uiHandler.removeCallbacks(breakAdRunnable);
        uiHandler.postDelayed(breakAdRunnable, Math.max(0L, delayMs));
    }

    private void tryShowBreakInterstitial(boolean forceTrigger) {
        if (isFinishing() || !onboardingDone || hasBlockingDialogOpen()) return;
        if (videoRecorder != null && videoRecorder.isRecording()) return;
        if (voiceEngine != null && (voiceEngine.isBusy() || voiceEngine.isPlaybackActive())) return;

        long now = SystemClock.uptimeMillis();
        boolean hitAiCount = aiRepliesSinceAd >= AdConfig.AI_REPLIES_PER_INTERSTITIAL;
        boolean hitFiveMin = (now - lastTalkAdAnchorMs) >= AdConfig.TALK_INTERSTITIAL_INTERVAL_MS;
        if (!forceTrigger && !hitAiCount && !hitFiveMin) return;

        if (adManager.maybeShowInterstitial(this)) {
            aiRepliesSinceAd = 0;
            lastTalkAdAnchorMs = now;
        }
    }

    public FoodManager getFoodManager() {
        return foodManager;
    }

    public AdManager getAdManager() {
        return adManager;
    }

    public void onFoodRewardEarned(int foodAmount) {
        foodManager.addFood(foodAmount);
        showFoodRewardCelebration(foodAmount, true);
    }

    public void showFoodRewardCelebration(int addedAmount, boolean isAdReward) {
        if (isFinishing()) return;
        uiHandler.removeCallbacks(hideRewardBubbleRunnable);
        tvRewardBubble.setText(getString(R.string.reward_earned_fmt, addedAmount));
        rewardBubbleLayout.setAlpha(0f);
        rewardBubbleLayout.setVisibility(View.VISIBLE);
        rewardBubbleLayout.animate().alpha(1f).setDuration(220L).start();
        uiHandler.postDelayed(hideRewardBubbleRunnable, 2_500L);

        playCharacterAction(HeroAction.STROKE);

        if (isAdReward && adManager.isRewardedReady()) {
            uiHandler.postDelayed(() -> {
                if (!isFinishing()) {
                    new AlertDialog.Builder(this)
                            .setTitle(R.string.watch_another_title)
                            .setMessage(getString(R.string.watch_another_msg, addedAmount))
                            .setPositiveButton(R.string.watch_another_yes, (d, w) -> openFoodShop(false))
                            .setNegativeButton(R.string.close, null)
                            .show();
                }
            }, 1_100L);
        }
    }

    private void applyUserSettings() {
        String activeChar = prefs.getCharacterId();
        boolean switchedToArjan = onboardingDone
                && PersonaLoader.CHAR_PUNJABI.equals(activeChar)
                && !activeChar.equals(currentAppliedCharacter);
        currentAppliedCharacter = activeChar;

        if (sfxPlayer != null) {
            sfxPlayer.setSfxEnabled(prefs.isSfxEnabled());
        }
        if (stageView != null) {
            stageView.setCharacter(activeChar);
        }
        if (voiceEngine != null) {
            voiceEngine.setPitchProfile(prefs.getVoicePitchSemitones(), prefs.getVoiceRateChange());
            voiceEngine.setMicMode(prefs.getMicMode());
            voiceEngine.setCharacterProfile(activeChar, prefs.getVoiceIdForCharacter(activeChar));
            voiceEngine.setFishModel(prefs.getAiTtsModel());
        }
        updateMicModeButton();
        updateMicBadge();
        refreshRewardHandVisibility();

        if (switchedToArjan && voiceEngine != null && !hasBlockingDialogOpen()) {
            uiHandler.postDelayed(this::triggerArjanIntroIfSelected, 280L);
        }
    }

    private void updateMicModeButton() {
        if (btnMicMode == null) return;
        int mode = prefs.getMicMode();
        if (mode == AiVoiceEngine.MODE_OFF) {
            btnMicMode.setImageResource(R.drawable.btn_mic_mode_off);
            btnMicMode.setContentDescription(getString(R.string.mic_mode_off));
        } else if (mode == AiVoiceEngine.MODE_ECHO) {
            btnMicMode.setImageResource(R.drawable.btn_mic_mode_echo);
            btnMicMode.setContentDescription(getString(R.string.mic_mode_echo));
        } else {
            btnMicMode.setImageResource(R.drawable.btn_mic_mode_ai);
            btnMicMode.setContentDescription(getString(R.string.mic_mode_ai));
        }
    }

    private void cycleMicMode() {
        int cur = prefs.getMicMode();
        int next;
        int labelRes;
        if (cur == AiVoiceEngine.MODE_AI) {
            next = AiVoiceEngine.MODE_OFF;
            labelRes = R.string.mic_mode_off;
        } else if (cur == AiVoiceEngine.MODE_OFF) {
            next = AiVoiceEngine.MODE_ECHO;
            labelRes = R.string.mic_mode_echo;
        } else {
            next = AiVoiceEngine.MODE_AI;
            labelRes = R.string.mic_mode_ai;
        }
        prefs.setMicMode(next);
        if (voiceEngine != null) {
            voiceEngine.setMicMode(next);
        }
        updateMicModeButton();
        updateMicBadge();
        if (stageView.getCurrentAction() == HeroAction.LISTEN && next == AiVoiceEngine.MODE_OFF) {
            stageView.triggerAction(HeroAction.IDLE, 100L);
        }
        Toast.makeText(this, labelRes, Toast.LENGTH_SHORT).show();
    }

    private void updateFoodBadge(int count) {
        if (tvFoodBadge != null) {
            tvFoodBadge.setText(String.valueOf(Math.max(0, count)));
        }
    }

    private void refreshRewardHandVisibility() {
        if (foodRewardHand == null) return;
        boolean show = onboardingDone
                && prefs.isRewardHandEnabled()
                && (adManager.isRewardedReady() || !foodManager.hasFood());
        foodRewardHand.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    private void openFoodShop(boolean outOfFood) {
        if (isFinishing()) return;
        FragmentManager fm = getSupportFragmentManager();
        if (fm.findFragmentByTag("food_shop") == null) {
            FoodShopDialogFragment.newInstance(outOfFood).show(fm, "food_shop");
        }
    }

    private void animateBounce(@NonNull View v) {
        v.animate().scaleX(0.88f).scaleY(0.88f).setDuration(75L).withEndAction(() ->
                v.animate().scaleX(1f).scaleY(1f).setDuration(140L)
                        .setInterpolator(new OvershootInterpolator(1.6f)).start()).start();
    }

    private void wireButtons() {
        btnRecord.setOnClickListener(v -> {
            userHasInteracted = true;
            uiHandler.removeCallbacks(breakAdRunnable);
            animateBounce(v);
            toggleRecording();
        });
        findViewById(R.id.btnGallery).setOnClickListener(v -> {
            userHasInteracted = true;
            uiHandler.removeCallbacks(breakAdRunnable);
            subActivityOpen = true;
            animateBounce(v);
            startActivity(new Intent(this, VideoGalleryActivity.class));
        });
        findViewById(R.id.btnInfo).setOnClickListener(v -> {
            userHasInteracted = true;
            uiHandler.removeCallbacks(breakAdRunnable);
            subActivityOpen = true;
            animateBounce(v);
            infoLauncher.launch(new Intent(this, InfoActivity.class));
        });

        tvMicBadge.setOnClickListener(v -> {
            if (!hasMicPermission()) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECORD_AUDIO}, REQ_RECORD_AUDIO);
            } else if (voiceEngine != null && voiceEngine.isBusy()) {
                voiceEngine.cancelCurrentTurn();
            } else {
                cycleMicMode();
            }
        });

        foodRewardHand.setOnClickListener(v -> {
            animateBounce(v);
            toggleFoodTray(false);
            openFoodShop(false);
        });

        btnMicMode.setOnClickListener(v -> {
            animateBounce(v);
            toggleFoodTray(false);
            if (!hasMicPermission()) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECORD_AUDIO}, REQ_RECORD_AUDIO);
                return;
            }
            cycleMicMode();
        });

        findViewById(R.id.btnFart).setOnClickListener(v -> {
            animateBounce(v);
            toggleFoodTray(false);
            playCharacterAction(HeroAction.FART);
        });
        findViewById(R.id.btnScratch).setOnClickListener(v -> {
            animateBounce(v);
            toggleFoodTray(false);
            playCharacterAction(HeroAction.SCRATCH);
        });
        findViewById(R.id.btnFood).setOnClickListener(v -> {
            animateBounce(v);
            if (!foodTrayOpen && !foodManager.hasFood()) {
                sfxPlayer.play(SoundEffectsPlayer.HUNGRY);
                openFoodShop(true);
                return;
            }
            toggleFoodTray(!foodTrayOpen);
        });

        findViewById(R.id.foodChilli).setOnClickListener(v -> onFoodChosen(HeroAction.CHILLI));
        findViewById(R.id.foodSandwich).setOnClickListener(v -> onFoodChosen(HeroAction.SANDWICH));
        findViewById(R.id.foodMilk).setOnClickListener(v -> onFoodChosen(HeroAction.MILK));
        findViewById(R.id.foodCake).setOnClickListener(v -> onFoodChosen(HeroAction.CAKE));
        findViewById(R.id.foodIceCream).setOnClickListener(v -> onFoodChosen(HeroAction.ICE_CREAM));
        findViewById(R.id.foodWatermelon).setOnClickListener(v -> onFoodChosen(HeroAction.WATERMELON));
    }

    private void onFoodChosen(HeroAction foodAction) {
        toggleFoodTray(false);
        if (!foodManager.consumeOne()) {
            playCharacterAction(HeroAction.HUNGRY);
            openFoodShop(true);
            return;
        }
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
                    .withEndAction(() -> {
                        foodTray.setVisibility(View.GONE);
                        if (!foodManager.hasFood() && foodManager.shouldTriggerHungryOnFoodExit()) {
                            playCharacterAction(HeroAction.HUNGRY);
                        }
                    })
                    .start();
        }
    }

    private long playSfxDelayed(String sfxName, long delayMs) {
        if (delayMs <= 0L) {
            return sfxPlayer.play(sfxName);
        }
        uiHandler.postAtTime(() -> {
            if (!isFinishing()) {
                sfxPlayer.play(sfxName);
            }
        }, sfxToken, android.os.SystemClock.uptimeMillis() + delayMs);
        return delayMs + sfxPlayer.getDurationMs(sfxName);
    }

    private void playCharacterAction(HeroAction requested) {
        lastInteractionMs = System.currentTimeMillis();
        uiHandler.removeCallbacksAndMessages(sfxToken);
        uiHandler.removeCallbacksAndMessages(postActionToken);
        uiHandler.removeCallbacks(unsuppressMicRunnable);
        uiHandler.removeCallbacks(breakAdRunnable);

        if (voiceEngine != null) {
            if (voiceEngine.isBusy()) {
                voiceEngine.cancelCurrentTurn();
            }
            voiceEngine.setSuppressed(true);
            voiceEngine.suppressFor(1_200L);
        }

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

        long durMs = Math.max(600L, stageView.getRecommendedDurationMs(action));
        long sfxEndMs = durMs;
        switch (action) {
            case POKE_HEAD:
                sfxEndMs = Math.max(sfxEndMs, sfxPlayer.play(pickRandomSlap()));
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.POKE_HEAD, 600L));
                break;
            case KNOCKOUT:
                sfxEndMs = Math.max(sfxEndMs, sfxPlayer.play(pickRandomSlap()));
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.POKE_KNOCKOUT, 450L));
                uiHandler.postAtTime(() -> {
                    if (isFinishing()) return;
                    if (!prefs.isRatePromptDone()) {
                        if (getSupportFragmentManager().findFragmentByTag("rate") == null) {
                            new RateAppDialogFragment().show(getSupportFragmentManager(), "rate");
                        }
                    } else {
                        tryShowBreakInterstitial(true);
                    }
                }, postActionToken, SystemClock.uptimeMillis() + durMs + 400L);
                break;
            case POKE_BELLY:
            case POKE_SIDE:
                durMs = Math.max(durMs, sfxPlayer.play(SoundEffectsPlayer.POKE_STOMACH));
                sfxEndMs = durMs;
                break;
            case POKE_LEFT_FOOT:
                durMs = Math.max(durMs, sfxPlayer.play(SoundEffectsPlayer.POKE_FOOT_LEFT));
                sfxEndMs = durMs;
                break;
            case POKE_RIGHT_FOOT:
                durMs = Math.max(durMs, sfxPlayer.play(SoundEffectsPlayer.POKE_FOOT_RIGHT));
                sfxEndMs = durMs;
                break;
            case POKE_TAIL:
                if (PersonaLoader.CHAR_MODI.equals(prefs.getCharacterId())) {
                    sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.MODI_PRIVATE_TAP, 100L));
                    durMs = Math.max(durMs, sfxEndMs);
                } else {
                    tailAlternate = !tailAlternate;
                    sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(
                            tailAlternate ? SoundEffectsPlayer.POKE_TAIL_1 : SoundEffectsPlayer.POKE_TAIL_2, 300L));
                }
                break;
            case STROKE:
                durMs = Math.max(durMs, sfxPlayer.play(SoundEffectsPlayer.STROKE_HAPPY));
                sfxEndMs = durMs;
                break;
            case FART: {
                String[] farts = {SoundEffectsPlayer.FART_1, SoundEffectsPlayer.FART_2, SoundEffectsPlayer.FART_3};
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(farts[random.nextInt(farts.length)], 350L));
                overlayView.triggerFart();
                break;
            }
            case SCRATCH:
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(
                        random.nextBoolean() ? SoundEffectsPlayer.SCRATCH_INTRO_1 : SoundEffectsPlayer.SCRATCH_INTRO_2, 200L));
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.SCRATCH_LOOP, 1100L));
                if (!PersonaLoader.CHAR_MODI.equals(prefs.getCharacterId())) {
                    sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.ARJAN_SCRATCH_ENK, 260L));
                }
                overlayView.triggerScratch(durMs);
                break;
            case CHILLI:
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.CHILI, 400L));
                break;
            case SANDWICH:
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.FRENCH_SANDWICH, 400L));
                break;
            case MILK:
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.MILK_STRAW, 200L));
                break;
            case CAKE:
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.CAKE, 500L));
                break;
            case ICE_CREAM:
                durMs = Math.max(durMs, sfxPlayer.play(SoundEffectsPlayer.ICE_CREAM));
                sfxEndMs = durMs;
                break;
            case WATERMELON:
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.WATERMELON, 100L));
                break;
            case YAWN:
                sfxEndMs = Math.max(sfxEndMs, playSfxDelayed(SoundEffectsPlayer.YAWN, 100L));
                break;
            case HUNGRY:
                durMs = Math.max(durMs, sfxPlayer.play(SoundEffectsPlayer.HUNGRY));
                sfxEndMs = durMs;
                break;
            case DUMPSTER:
                durMs = Math.max(1000L, sfxPlayer.play(random.nextBoolean() ? SoundEffectsPlayer.DUMPSTER_1 : SoundEffectsPlayer.DUMPSTER_2));
                sfxEndMs = durMs;
                break;
            default:
                break;
        }

        long muteWindowMs = Math.max(durMs, sfxEndMs) + 750L;
        if (voiceEngine != null) {
            voiceEngine.suppressFor(muteWindowMs);
            uiHandler.postDelayed(unsuppressMicRunnable, muteWindowMs);
        }

        if (action != HeroAction.IDLE
                && action != HeroAction.KNOCKOUT
                && action != HeroAction.YAWN
                && action != HeroAction.HUNGRY) {
            scheduleBreakInterstitialCheck(Math.max(durMs, sfxEndMs) + 320L);
        }

        stageView.triggerAction(action, durMs);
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
        if (!hasMicPermission()) {
            tvMicBadge.setText(R.string.mic_disabled);
        } else if (prefs.getMicMode() == AiVoiceEngine.MODE_OFF) {
            tvMicBadge.setText(R.string.mic_off);
        } else if (voiceEngine != null && voiceEngine.isAiModeEnabled() && voiceEngine.isAiConfigured()) {
            tvMicBadge.setText(R.string.mic_listening);
        } else {
            tvMicBadge.setText(R.string.echo_listening);
        }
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
            if (pendingIntroGreeting) {
                pendingIntroGreeting = false;
                uiHandler.postDelayed(this::triggerArjanIntroIfSelected, 280L);
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        LauncherIconRotator.setForegroundActive(true);
        LauncherIconRotator.syncAndSchedule(this);

        long awayMs = (backgroundedAtMs > 0L) ? (SystemClock.uptimeMillis() - backgroundedAtMs) : 0L;
        backgroundedAtMs = 0L;
        boolean returningFromInternal = subActivityOpen;
        subActivityOpen = false;

        if (adManager != null) {
            adManager.onResume();
            adManager.retryPreloadsIfNeeded();
        }
        stageView.onResume();
        if (onboardingDone && hasMicPermission()) {
            voiceEngine.start();
        }
        if (!returningFromInternal
                && onboardingDone
                && awayMs >= APP_OPEN_BG_RETURN_MIN_MS
                && !hasBlockingDialogOpen()
                && (videoRecorder == null || !videoRecorder.isRecording())) {
            uiHandler.post(() -> {
                if (!isFinishing()) {
                    adManager.maybeShowAppOpen(MainActivity.this);
                }
            });
        }
    }

    @Override
    protected void onPause() {
        uiHandler.removeCallbacks(breakAdRunnable);
        if (videoRecorder != null && videoRecorder.isRecording()) {
            uiHandler.removeCallbacks(recordTimerRunnable);
            videoRecorder.stop();
        }
        if (adManager != null) adManager.onPause();
        voiceEngine.stop();
        stageView.onPause();
        super.onPause();
    }

    @Override
    protected void onStop() {
        LauncherIconRotator.setForegroundActive(false);
        if (!subActivityOpen
                && (adManager == null || !adManager.isShowingFullScreenAd())
                && !isChangingConfigurations()) {
            backgroundedAtMs = SystemClock.uptimeMillis();
        }
        LauncherIconRotator.applyPendingWhenBackgrounded(this);
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        uiHandler.removeCallbacksAndMessages(null);
        if (adManager != null) adManager.destroy();
        voiceEngine.release();
        sfxPlayer.release();
        if (stageView != null) stageView.release();
        super.onDestroy();
    }
}
