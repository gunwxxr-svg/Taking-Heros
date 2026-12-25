package com.x.talkingheros.engine;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/**
 * High-precision 10fps Pixar Cycles WebP stage engine matching all 23 animations (1,147 frames)
 * over the rebranded brick alleyway background, featuring an outfit7-style memory-budgeted
 * LRU frame cache, background pre-warming of common clips, and thread-safe canvas rendering
 * for both UI display and MediaCodec MP4 recording.
 */
public final class HeroStageView extends View {

    public interface ReadyListener {
        void onStageReady();
    }

    public interface TouchCallback {
        void onZoneTapped(HeroAction zoneAction);
        void onStrokeProgress(float screenX, float screenY);
        void onStrokeEnded();
    }

    private static final float STAGE_W = 682f;
    private static final float STAGE_H = 1024f;
    private static final long FRAME_MS = 100L; // Exact original 10fps timing
    private static final long TICK_MS = 33L;   // 30fps UI refresh cadence
    private static final int PREFETCH_AHEAD = 8;

    private static final String[] TALK_CLIPS = {
            "18_talk02_DC", "19_talk02_IC", "20_talk04_DC", "21_talk04_IC"
    };

    private static final String[] PREWARM_CLIPS = {
            "04_fart",
            "12_pokeHead",
            "14_pokeTail",
            "16_stomach",
            "10_pokeFootLeft",
            "11_pokeFootRight",
            "15_skretchScreen",
            "17_strokeHappyLong",
            "19_talk02_IC",
            "20_talk04_DC",
            "21_talk04_IC",
            "03_chilli",
            "05_frenchSandwich",
            "09_milk",
            "02_cake",
            "07_iceCream",
            "22_watermelon"
    };

    private ReadyListener readyListener;
    private TouchCallback touchCallback;

    private final Paint drawPaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Object frameLock = new Object();
    private final LruCache<String, Bitmap> frameCache;
    private final SparseArray<Bitmap> activeClipFrames = new SparseArray<>();

    private volatile Bitmap alleyBitmap;
    private volatile Bitmap idleBitmap;
    private volatile Bitmap listenBitmap;
    private final Bitmap[] blinkFrames = new Bitmap[3];
    private final Bitmap[] talkLoopFrames = new Bitmap[17];

    private HandlerThread decodeThread;
    private Handler decodeHandler;
    private volatile boolean released = false;

    private volatile HeroAction currentAction = HeroAction.IDLE;
    private volatile String activeCharacter = "punjabi";
    private volatile String activeClipDir = "01_blink";
    private volatile int activeClipCount = 3;
    private volatile long actionStartMs = 0L;
    private volatile long actionDurationMs = 0L;
    private volatile int clipSessionGen = 0;

    private volatile float talkAmplitude = 0f;
    private volatile int talkClipIdx = 0;
    private float talkPhase = 0f;
    private long lastTickMs = 0L;

    private long nextBlinkAtMs = 0L;
    private long blinkStartMs = 0L;

    // Touch zone tracking
    private float touchSlop;
    private float downX, downY;
    private boolean draggingStroke;
    private long lastStrokeSampleMs;
    private final RectF lastStageRect = new RectF(0, 0, STAGE_W, STAGE_H);

    private final Runnable tickRunnable = new Runnable() {
        @Override
        public void run() {
            if (released) return;
            stepAnimation();
            invalidate();
            postDelayed(this, TICK_MS);
        }
    };

    public HeroStageView(Context context) {
        super(context);
        this.frameCache = createFrameCache();
        init();
    }

    public HeroStageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.frameCache = createFrameCache();
        init();
    }

    private static LruCache<String, Bitmap> createFrameCache() {
        long maxKb = Runtime.getRuntime().maxMemory() / 1024L;
        int budgetKb = (int) Math.max(24_576L, Math.min(98_304L, maxKb / 4L));
        return new LruCache<String, Bitmap>(budgetKb) {
            @Override
            protected int sizeOf(String key, Bitmap value) {
                if (value == null || value.isRecycled()) return 0;
                return Math.max(1, value.getAllocationByteCount() / 1024);
            }
        };
    }

    private static String cacheKey(String charId, String dir, int frameIdx) {
        return charId + "/" + dir + "/" + frameIdx;
    }

    private void init() {
        touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        decodeThread = new HandlerThread("StageFrameDecoder");
        decodeThread.start();
        decodeHandler = new Handler(decodeThread.getLooper());
        nextBlinkAtMs = SystemClock.uptimeMillis() + 2800L;
    }

    public void initStage(ReadyListener readyListener, TouchCallback touchCallback) {
        initStage(activeCharacter, readyListener, touchCallback);
    }

    public void initStage(String characterId, ReadyListener readyListener, TouchCallback touchCallback) {
        this.activeCharacter = normalizeCharacter(characterId);
        this.readyListener = readyListener;
        this.touchCallback = touchCallback;
        decodeHandler.post(() -> preloadBaseAssets(this.activeCharacter, true));
        removeCallbacks(tickRunnable);
        post(tickRunnable);
    }

    public void setCharacter(String characterId) {
        String norm = normalizeCharacter(characterId);
        if (norm.equals(this.activeCharacter)) return;
        this.activeCharacter = norm;
        synchronized (frameLock) {
            clipSessionGen++;
            currentAction = HeroAction.IDLE;
            activeClipDir = "01_blink";
            activeClipCount = 3;
            activeClipFrames.clear();
        }
        if (decodeHandler != null && !released) {
            decodeHandler.post(() -> preloadBaseAssets(norm, false));
        }
    }

    public String getActiveCharacter() {
        return activeCharacter;
    }

    private static String normalizeCharacter(String id) {
        return "modi".equalsIgnoreCase(id) ? "modi" : "punjabi";
    }

    private void preloadBaseAssets(String charId, boolean notifyReady) {
        if (released) return;
        AssetManager am = getContext().getAssets();
        if (alleyBitmap == null || alleyBitmap.isRecycled()) {
            alleyBitmap = decodeAsset(am, "alley_orig_clean.webp", Bitmap.Config.RGB_565);
        }
        String prefix = "frames/" + charId + "/";
        Bitmap b0 = decodeAsset(am, prefix + "01_blink/0001.webp", Bitmap.Config.ARGB_8888);
        Bitmap b1 = decodeAsset(am, prefix + "01_blink/0002.webp", Bitmap.Config.ARGB_8888);
        Bitmap b2 = decodeAsset(am, prefix + "01_blink/0003.webp", Bitmap.Config.ARGB_8888);
        Bitmap lb = decodeAsset(am, prefix + "08_listen/0001.webp", Bitmap.Config.ARGB_8888);
        Bitmap[] talk = new Bitmap[17];
        for (int i = 0; i < 17 && !released; i++) {
            String p = String.format(Locale.US, "%s18_talk02_DC/%04d.webp", prefix, i + 1);
            Bitmap tb = frameCache.get(cacheKey(charId, "18_talk02_DC", i + 1));
            if (tb == null || tb.isRecycled()) {
                tb = decodeAsset(am, p, Bitmap.Config.ARGB_8888);
                if (tb != null) {
                    frameCache.put(cacheKey(charId, "18_talk02_DC", i + 1), tb);
                }
            }
            talk[i] = tb;
        }
        synchronized (frameLock) {
            if (released || !charId.equals(activeCharacter)) return;
            blinkFrames[0] = b0;
            blinkFrames[1] = b1;
            blinkFrames[2] = b2;
            idleBitmap = b0;
            listenBitmap = lb;
            System.arraycopy(talk, 0, talkLoopFrames, 0, 17);
        }
        if (notifyReady && readyListener != null && !released) {
            post(() -> {
                if (readyListener != null) readyListener.onStageReady();
            });
        }
        postInvalidate();
        schedulePrewarmPass(charId, 0, 1);
    }

    /**
     * Background Tom-style pre-warming: caches initial lead frames of frequent tap/food/talk clips
     * one step at a time while IDLE so every tap responds instantaneously without stalling UI.
     */
    private void schedulePrewarmPass(final String charId, final int clipIdx, final int frameIdx) {
        if (released || decodeHandler == null || clipIdx >= PREWARM_CLIPS.length) return;
        decodeHandler.postDelayed(() -> {
            if (released || !charId.equals(activeCharacter)) return;
            if (currentAction != HeroAction.IDLE) {
                // Pause prewarming while an active animation needs decoder bandwidth
                schedulePrewarmPass(charId, clipIdx, frameIdx);
                return;
            }
            String dir = PREWARM_CLIPS[clipIdx];
            int maxLeadFrames = "04_fart".equals(dir) ? 14 : 4;
            if (frameIdx <= maxLeadFrames) {
                String k = cacheKey(charId, dir, frameIdx);
                Bitmap existing = frameCache.get(k);
                if (existing == null || existing.isRecycled()) {
                    String path = String.format(Locale.US, "frames/%s/%s/%04d.webp", charId, dir, frameIdx);
                    Bitmap bmp = decodeAsset(getContext().getAssets(), path, Bitmap.Config.ARGB_8888);
                    if (bmp != null) {
                        frameCache.put(k, bmp);
                    }
                }
                schedulePrewarmPass(charId, clipIdx, frameIdx + 1);
            } else {
                schedulePrewarmPass(charId, clipIdx + 1, 1);
            }
        }, 16L);
    }

    public long getRecommendedDurationMs(HeroAction action) {
        return clipFrameCount(action) * FRAME_MS;
    }

    public void triggerAction(HeroAction action, long durationMs) {
        long now = SystemClock.uptimeMillis();
        HeroAction target = (action == null) ? HeroAction.IDLE : action;
        String dir = clipDirFor(target);
        int count = clipFrameCount(target);
        long effDur = durationMs > 0 ? durationMs : Math.max(1200L, count * FRAME_MS);

        if (target == HeroAction.TALK && currentAction != HeroAction.TALK) {
            talkClipIdx = (talkClipIdx + 1) % TALK_CLIPS.length;
            talkPhase = 0f;
            String tDir = TALK_CLIPS[talkClipIdx];
            final int gen;
            synchronized (frameLock) {
                clipSessionGen++;
                gen = clipSessionGen;
                currentAction = target;
                activeClipDir = tDir;
                activeClipCount = 17;
                actionStartMs = now;
                actionDurationMs = effDur;
                activeClipFrames.clear();
                hydrateFromCacheLocked(activeCharacter, tDir, 1, 17);
            }
            scheduleClipPrefetch(tDir, 17, 1, 17, gen);
            return;
        }

        if (target == HeroAction.IDLE || target == HeroAction.LISTEN || target == HeroAction.DUMPSTER) {
            synchronized (frameLock) {
                clipSessionGen++;
                currentAction = target;
                activeClipDir = (target == HeroAction.LISTEN) ? "08_listen" : "01_blink";
                activeClipCount = (target == HeroAction.LISTEN) ? 1 : 3;
                actionStartMs = now;
                actionDurationMs = effDur;
                activeClipFrames.clear();
            }
            return;
        }

        final int gen;
        synchronized (frameLock) {
            clipSessionGen++;
            gen = clipSessionGen;
            currentAction = target;
            activeClipDir = dir;
            activeClipCount = count;
            actionStartMs = now;
            actionDurationMs = effDur;
            activeClipFrames.clear();
            hydrateFromCacheLocked(activeCharacter, dir, 1, Math.min(count, 1 + PREFETCH_AHEAD));
        }
        scheduleClipPrefetch(dir, count, 1, Math.min(count, 1 + PREFETCH_AHEAD), gen);
    }

    private void hydrateFromCacheLocked(String charId, String dir, int fromFrame, int toFrame) {
        for (int f = fromFrame; f <= toFrame; f++) {
            Bitmap cached = frameCache.get(cacheKey(charId, dir, f));
            if (cached != null && !cached.isRecycled()) {
                activeClipFrames.put(f, cached);
            }
        }
    }

    public void setTalkAmplitude(float amp) {
        this.talkAmplitude = Math.max(0f, Math.min(1f, amp));
    }

    public HeroAction getCurrentAction() {
        return currentAction;
    }

    private void stepAnimation() {
        long now = SystemClock.uptimeMillis();
        float dt = (lastTickMs == 0L) ? 0.033f : Math.min(0.1f, (now - lastTickMs) / 1000f);
        lastTickMs = now;

        HeroAction act = currentAction;
        if (act == HeroAction.TALK) {
            if (talkAmplitude > 0.06f) {
                talkPhase += dt * (8.5f + talkAmplitude * 7.5f);
            }
            return;
        }

        if (act == HeroAction.IDLE) {
            if (now >= nextBlinkAtMs) {
                blinkStartMs = now;
                nextBlinkAtMs = now + 2600L + (now % 2200L);
            }
            return;
        }

        if (act == HeroAction.LISTEN) {
            return;
        }

        if (act == HeroAction.DUMPSTER) {
            if (now - actionStartMs >= actionDurationMs) {
                currentAction = HeroAction.IDLE;
            }
            return;
        }

        long elapsed = Math.max(0L, now - actionStartMs);
        if (elapsed >= actionDurationMs) {
            synchronized (frameLock) {
                clipSessionGen++;
                currentAction = HeroAction.IDLE;
                activeClipFrames.clear();
            }
            return;
        }

        int count = activeClipCount;
        int curFrame = Math.min(count, (int) (elapsed / FRAME_MS) + 1);
        int endFrame = Math.min(count, curFrame + PREFETCH_AHEAD);
        scheduleClipPrefetch(activeClipDir, count, curFrame, endFrame, clipSessionGen);
    }

    private void scheduleClipPrefetch(final String dir, final int totalCount,
                                      final int fromFrame, final int toFrame, final int gen) {
        if (released || decodeHandler == null) return;
        final String charId = activeCharacter;
        decodeHandler.post(() -> {
            if (released) return;
            AssetManager am = getContext().getAssets();
            for (int f = fromFrame; f <= toFrame && f <= totalCount; f++) {
                synchronized (frameLock) {
                    if (gen != clipSessionGen || released || !charId.equals(activeCharacter)) return;
                    Bitmap cur = activeClipFrames.get(f);
                    if (cur != null && !cur.isRecycled()) continue;
                }
                String cKey = cacheKey(charId, dir, f);
                Bitmap bmp = frameCache.get(cKey);
                if (bmp == null || bmp.isRecycled()) {
                    String path = String.format(Locale.US, "frames/%s/%s/%04d.webp", charId, dir, f);
                    bmp = decodeAsset(am, path, Bitmap.Config.ARGB_8888);
                    if (bmp != null) {
                        frameCache.put(cKey, bmp);
                    }
                }
                if (bmp == null) continue;
                synchronized (frameLock) {
                    if (gen != clipSessionGen || released || !charId.equals(activeCharacter)) return;
                    activeClipFrames.put(f, bmp);
                    for (int i = activeClipFrames.size() - 1; i >= 0; i--) {
                        int key = activeClipFrames.keyAt(i);
                        if (key < fromFrame - 6) {
                            activeClipFrames.removeAt(i);
                        }
                    }
                }
            }
        });
    }

    private Bitmap decodeAsset(AssetManager am, String assetPath, Bitmap.Config config) {
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inPreferredConfig = config;
        try (InputStream is = am.open(assetPath)) {
            return BitmapFactory.decodeStream(is, null, opts);
        } catch (IOException e) {
            return null;
        }
    }

    private Bitmap selectCurrentForegroundLocked() {
        long now = SystemClock.uptimeMillis();
        HeroAction act = currentAction;
        if (act == HeroAction.LISTEN) {
            return listenBitmap != null ? listenBitmap : idleBitmap;
        }
        if (act == HeroAction.TALK) {
            if (talkAmplitude <= 0.06f) {
                return idleBitmap;
            }
            int f = ((int) talkPhase) % 17 + 1;
            Bitmap bm = activeClipFrames.get(f);
            if (bm != null && !bm.isRecycled()) return bm;
            Bitmap cached = frameCache.get(cacheKey(activeCharacter, activeClipDir, f));
            if (cached != null && !cached.isRecycled()) return cached;
            Bitmap loop = talkLoopFrames[f - 1];
            return loop != null ? loop : idleBitmap;
        }
        if (act == HeroAction.IDLE || act == HeroAction.DUMPSTER) {
            long bElapsed = now - blinkStartMs;
            if (bElapsed >= 0L && bElapsed < 260L) {
                int bi = Math.min(2, (int) (bElapsed / 90L));
                if (blinkFrames[bi] != null) return blinkFrames[bi];
            }
            return idleBitmap;
        }

        long elapsed = Math.max(0L, now - actionStartMs);
        int count = activeClipCount;
        int targetIdx = Math.max(1, Math.min(count, (int) (elapsed / FRAME_MS) + 1));
        Bitmap exact = activeClipFrames.get(targetIdx);
        if (exact != null && !exact.isRecycled()) return exact;
        Bitmap cachedExact = frameCache.get(cacheKey(activeCharacter, activeClipDir, targetIdx));
        if (cachedExact != null && !cachedExact.isRecycled()) {
            activeClipFrames.put(targetIdx, cachedExact);
            return cachedExact;
        }
        // Fallback to closest already-decoded frame in this clip (never flash blank or jump to idle!)
        for (int off = 1; off <= 6; off++) {
            int idx = targetIdx - off;
            if (idx < 1) break;
            Bitmap prev = activeClipFrames.get(idx);
            if (prev != null && !prev.isRecycled()) return prev;
            Bitmap prevCached = frameCache.get(cacheKey(activeCharacter, activeClipDir, idx));
            if (prevCached != null && !prevCached.isRecycled()) return prevCached;
        }
        return idleBitmap;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawStage(canvas, getWidth(), getHeight(), true);
    }

    /**
     * Thread-safe stage draw used by both UI onDraw and background ScreenVideoRecorder H.264 encoder.
     */
    public void drawStage(Canvas canvas, int dstW, int dstH) {
        drawStage(canvas, dstW, dstH, false);
    }

    private void drawStage(Canvas canvas, int dstW, int dstH, boolean updateTouchRect) {
        if (canvas == null || dstW <= 0 || dstH <= 0) return;
        float scale = Math.max(dstW / STAGE_W, dstH / STAGE_H);
        float sw = STAGE_W * scale;
        float sh = STAGE_H * scale;
        float left = (dstW - sw) * 0.5f;
        float top = (dstH - sh) * 0.56f;
        RectF dst = new RectF(left, top, left + sw, top + sh);
        if (updateTouchRect) {
            lastStageRect.set(dst);
        }

        canvas.drawColor(Color.rgb(20, 14, 10));
        Bitmap bg = alleyBitmap;
        if (bg != null && !bg.isRecycled()) {
            canvas.drawBitmap(bg, null, dst, drawPaint);
        }
        Bitmap fg;
        synchronized (frameLock) {
            fg = selectCurrentForegroundLocked();
            if (fg != null && !fg.isRecycled()) {
                HeroAction act = currentAction;
                if (act == HeroAction.IDLE || act == HeroAction.LISTEN) {
                    float t = (SystemClock.uptimeMillis() % 3200L) / 3200f;
                    float breath = (float) Math.sin(t * Math.PI * 2.0);
                    float sy = 1f + breath * 0.008f;
                    float sx = 1f - breath * 0.003f;
                    float pivotX = dst.centerX();
                    float pivotY = dst.top + dst.height() * 0.92f;
                    canvas.save();
                    canvas.scale(sx, sy, pivotX, pivotY);
                    canvas.drawBitmap(fg, null, dst, drawPaint);
                    canvas.restore();
                } else {
                    canvas.drawBitmap(fg, null, dst, drawPaint);
                }
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (touchCallback == null) return super.onTouchEvent(event);
        int act = event.getActionMasked();
        float x = event.getX();
        float y = event.getY();

        if (act == MotionEvent.ACTION_DOWN) {
            downX = x;
            downY = y;
            draggingStroke = false;
            lastStrokeSampleMs = 0L;
            return true;
        }
        if (act == MotionEvent.ACTION_MOVE) {
            float dx = x - downX;
            float dy = y - downY;
            if (!draggingStroke && (dx * dx + dy * dy) > touchSlop * touchSlop * 2.5f) {
                draggingStroke = true;
            }
            if (draggingStroke) {
                float u = (x - lastStageRect.left) / Math.max(1f, lastStageRect.width());
                float v = (y - lastStageRect.top) / Math.max(1f, lastStageRect.height());
                if (u >= 0.24f && u <= 0.76f && v >= 0.22f && v <= 0.66f) {
                    long now = SystemClock.uptimeMillis();
                    if (now - lastStrokeSampleMs >= 65L) {
                        lastStrokeSampleMs = now;
                        touchCallback.onStrokeProgress(x, y);
                    }
                }
            }
            return true;
        }
        if (act == MotionEvent.ACTION_UP) {
            if (draggingStroke) {
                touchCallback.onStrokeEnded();
            } else {
                float u = (x - lastStageRect.left) / Math.max(1f, lastStageRect.width());
                float v = (y - lastStageRect.top) / Math.max(1f, lastStageRect.height());
                HeroAction zone = resolveZone(u, v);
                if (zone != null) {
                    touchCallback.onZoneTapped(zone);
                }
            }
            draggingStroke = false;
            return true;
        }
        if (act == MotionEvent.ACTION_CANCEL) {
            if (draggingStroke) touchCallback.onStrokeEnded();
            draggingStroke = false;
            return true;
        }
        return super.onTouchEvent(event);
    }

    private static HeroAction resolveZone(float u, float v) {
        if (u >= 0.77f && v >= 0.42f && v <= 0.76f) {
            return HeroAction.DUMPSTER;
        }
        if (v >= 0.22f && v < 0.44f && u >= 0.30f && u <= 0.70f) {
            return HeroAction.POKE_HEAD;
        }
        if (v >= 0.44f && v < 0.68f && u >= 0.25f && u <= 0.75f) {
            return (u < 0.35f || u > 0.65f) ? HeroAction.POKE_SIDE : HeroAction.POKE_BELLY;
        }
        if (v >= 0.68f && v < 0.80f && u >= 0.28f && u <= 0.72f) {
            return HeroAction.POKE_TAIL;
        }
        if (v >= 0.80f && v <= 0.98f && u >= 0.20f && u <= 0.80f) {
            return (u < 0.50f) ? HeroAction.POKE_RIGHT_FOOT : HeroAction.POKE_LEFT_FOOT;
        }
        return null;
    }

    private static String clipDirFor(HeroAction action) {
        switch (action) {
            case CAKE: return "02_cake";
            case CHILLI: return "03_chilli";
            case FART: return "04_fart";
            case SANDWICH: return "05_frenchSandwich";
            case HUNGRY: return "06_hungry";
            case ICE_CREAM: return "07_iceCream";
            case LISTEN: return "08_listen";
            case MILK: return "09_milk";
            case POKE_LEFT_FOOT: return "10_pokeFootLeft";
            case POKE_RIGHT_FOOT: return "11_pokeFootRight";
            case POKE_HEAD: return "12_pokeHead";
            case KNOCKOUT: return "13_pokeKnockout";
            case POKE_TAIL: return "14_pokeTail";
            case SCRATCH: return "15_skretchScreen";
            case POKE_BELLY:
            case POKE_SIDE: return "16_stomach";
            case STROKE: return "17_strokeHappyLong";
            case WATERMELON: return "22_watermelon";
            case YAWN: return "23_yawn";
            default: return "01_blink";
        }
    }

    private static int clipFrameCount(HeroAction action) {
        switch (action) {
            case CAKE: return 110;
            case CHILLI: return 125;
            case FART: return 14;
            case SANDWICH: return 69;
            case HUNGRY: return 31;
            case ICE_CREAM: return 112;
            case MILK: return 106;
            case POKE_LEFT_FOOT: return 40;
            case POKE_RIGHT_FOOT: return 39;
            case POKE_HEAD: return 22;
            case KNOCKOUT: return 83;
            case POKE_TAIL: return 22;
            case SCRATCH: return 43;
            case POKE_BELLY:
            case POKE_SIDE: return 47;
            case STROKE: return 69;
            case TALK: return 17;
            case WATERMELON: return 113;
            case YAWN: return 30;
            case LISTEN: return 1;
            default: return 3;
        }
    }

    public void onResume() {
        removeCallbacks(tickRunnable);
        post(tickRunnable);
    }

    public void onPause() {
        removeCallbacks(tickRunnable);
    }

    public void release() {
        released = true;
        removeCallbacks(tickRunnable);
        synchronized (frameLock) {
            clipSessionGen++;
            activeClipFrames.clear();
            frameCache.evictAll();
        }
        if (decodeThread != null) {
            decodeThread.quitSafely();
        }
    }
}
