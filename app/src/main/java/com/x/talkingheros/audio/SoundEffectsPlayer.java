package com.x.talkingheros.audio;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.AudioAttributes;
import android.media.SoundPool;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;

/**
 * Plays all 29 classic 16kHz mono WAV sound effects and exposes PCM chunks for video muxing.
 */
public final class SoundEffectsPlayer {

    public interface RecorderAudioSink {
        void onSfxPcm(short[] samples, int length);
    }

    public static final String CAKE = "Cake_F-06";
    public static final String CHILI = "Chili_F-05";
    public static final String DUMPSTER_1 = "Dumpster01";
    public static final String DUMPSTER_2 = "Dumpster02";
    public static final String FART_1 = "Fart1_F-05";
    public static final String FART_2 = "Fart2_F-05";
    public static final String FART_3 = "Fart3_F-05";
    public static final String FRENCH_SANDWICH = "FrenchSandwich_F-05";
    public static final String HUNGRY = "Hungry_F-00";
    public static final String ICE_CREAM = "iceCream_F-01";
    public static final String MILK_STRAW = "milkStraw_F-03";
    public static final String POKE_FOOT_LEFT = "pokeFootLeft_F-00";
    public static final String POKE_FOOT_RIGHT = "pokeFootRight_F-00";
    public static final String POKE_HEAD = "pokeHead_F-07";
    public static final String POKE_KNOCKOUT = "pokeKnockout_F-05";
    public static final String POKE_SLAP_1 = "pokeSlapOnly01_F-00";
    public static final String POKE_SLAP_2 = "pokeSlapOnly02_F-00";
    public static final String POKE_SLAP_3 = "pokeSlapOnly03_F-00";
    public static final String POKE_SLAP_4 = "pokeSlapOnly04_F-00";
    public static final String POKE_SLAP_5 = "pokeSlapOnly05_F-00";
    public static final String POKE_STOMACH = "pokeStomach_F-00";
    public static final String POKE_TAIL_1 = "pokeTail_F-04";
    public static final String POKE_TAIL_2 = "pokeTail2_F-04";
    public static final String SCRATCH_INTRO_1 = "skretchScreenIntro_F-03";
    public static final String SCRATCH_INTRO_2 = "skretchScreenIntroTwo_F-07";
    public static final String SCRATCH_LOOP = "skretchScreenLoop2_F-14";
    public static final String STROKE_HAPPY = "strokeHappyLong_F-00";
    public static final String WATERMELON = "watermelon_F-02";
    public static final String YAWN = "yawn_F-01";
    public static final String ARJAN_SCRATCH_ENK = "arjan_scratch_enk";
    public static final String ARJAN_INTRO_MAI = "arjan_intro_mai";
    public static final String ARJAN_PHONE_DILOG = "arjan_phone_dilog";
    public static final String ARJAN_GWAGON_DILOG = "arjan_gwagon_dilog";
    public static final String MODI_FULL_DILOG = "modi_full_dilog";
    public static final String MODI_PRIVATE_TAP = "modi_private_tap";

    private static final String[] ALL_SOUNDS = {
            CAKE, CHILI, DUMPSTER_1, DUMPSTER_2,
            FART_1, FART_2, FART_3, FRENCH_SANDWICH,
            HUNGRY, ICE_CREAM, MILK_STRAW,
            POKE_FOOT_LEFT, POKE_FOOT_RIGHT, POKE_HEAD, POKE_KNOCKOUT,
            POKE_SLAP_1, POKE_SLAP_2, POKE_SLAP_3, POKE_SLAP_4, POKE_SLAP_5,
            POKE_STOMACH, POKE_TAIL_1, POKE_TAIL_2,
            SCRATCH_INTRO_1, SCRATCH_INTRO_2, SCRATCH_LOOP,
            STROKE_HAPPY, WATERMELON, YAWN,
            ARJAN_SCRATCH_ENK, ARJAN_INTRO_MAI, ARJAN_PHONE_DILOG,
            ARJAN_GWAGON_DILOG, MODI_FULL_DILOG, MODI_PRIVATE_TAP
    };

    private final SoundPool soundPool;
    private final Map<String, Integer> soundIds = new HashMap<>();
    private final Map<String, short[]> pcmCache = new HashMap<>();
    private volatile RecorderAudioSink recorderSink;
    private volatile boolean sfxEnabled = true;

    public void setSfxEnabled(boolean enabled) {
        this.sfxEnabled = enabled;
    }

    public SoundEffectsPlayer(Context context) {
        AudioAttributes attrs = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();
        this.soundPool = new SoundPool.Builder()
                .setMaxStreams(6)
                .setAudioAttributes(attrs)
                .build();

        AssetManager am = context.getAssets();
        for (String name : ALL_SOUNDS) {
            String assetPath = "sounds/16000/" + name + ".wav";
            try (AssetFileDescriptor afd = am.openFd(assetPath)) {
                soundIds.put(name, soundPool.load(afd, 1));
            } catch (IOException ignored) {
            }
            short[] pcm = loadWavPcm(am, assetPath);
            if (pcm != null) {
                pcmCache.put(name, pcm);
            }
        }
    }

    public void setRecorderSink(RecorderAudioSink sink) {
        this.recorderSink = sink;
    }

    public long getDurationMs(String name) {
        short[] pcm = pcmCache.get(name);
        return pcm != null ? (pcm.length * 1000L) / 16000L : 800L;
    }

    public long play(String name) {
        short[] pcm = pcmCache.get(name);
        if (!sfxEnabled) {
            return pcm != null ? (pcm.length * 1000L) / 16000L : 800L;
        }
        Integer id = soundIds.get(name);
        if (id != null) {
            soundPool.play(id, 1.0f, 1.0f, 1, 0, 1.0f);
        }
        RecorderAudioSink sink = recorderSink;
        if (pcm != null && sink != null) {
            sink.onSfxPcm(pcm, pcm.length);
        }
        return pcm != null ? (pcm.length * 1000L) / 16000L : 800L;
    }

    public void release() {
        soundPool.release();
    }

    public static short[] loadSoundPcm(Context context, String name) {
        if (context == null || name == null || name.isEmpty()) return null;
        return loadWavPcm(context.getAssets(), "sounds/16000/" + name + ".wav");
    }

    private static short[] loadWavPcm(AssetManager am, String assetPath) {
        try (InputStream is = am.open(assetPath)) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int r;
            while ((r = is.read(buf)) != -1) {
                baos.write(buf, 0, r);
            }
            byte[] raw = baos.toByteArray();
            if (raw.length < 44) return null;

            // Parse RIFF chunks to find the exact "data" subchunk
            int pos = 12;
            while (pos + 8 <= raw.length) {
                String chunkId = new String(raw, pos, 4);
                int chunkSize = ByteBuffer.wrap(raw, pos + 4, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
                pos += 8;
                if ("data".equals(chunkId)) {
                    int byteCount = Math.min(chunkSize, raw.length - pos);
                    int nShorts = byteCount / 2;
                    short[] out = new short[nShorts];
                    ByteBuffer.wrap(raw, pos, nShorts * 2).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(out);
                    return out;
                }
                pos += chunkSize + (chunkSize & 1);
            }
        } catch (IOException ignored) {
        }
        return null;
    }
}
