package com.x.talkingheros.ai;

import android.util.Log;

import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Streaming Fish Audio TTS client (default free model: s3-pro-free with s2.1-pro-free fallback).
 * Emits 16kHz mono signed 16-bit PCM slices as soon as the first network chunk arrives,
 * guaranteeing zero resampling overhead for both AudioTrack and ScreenVideoRecorder.
 */
public final class FishTtsClient {

    public interface PcmConsumer {
        void onChunk(short[] samples, int length);
    }

    private static final String TAG = "FishTtsClient";
    private static final String ENDPOINT = "https://api.fish.audio/v1/tts";
    public static final String MODEL_FREE = "s3-pro-free";
    public static final String MODEL_LEGACY_FREE = "s2.1-pro-free";
    public static final String VOICE_ARJAN_DHILLON = "8ca3def343114226b8081439fad15496";
    public static final String VOICE_PUNJABI_GURPREET = "4353f2ba29614cadbcd76e94538bbfcc";
    public static final String VOICE_PUNJABI_VIKRAM = "25c2cfd3d6194a3aa34850dfde4b20b5";
    public static final String VOICE_PUNJABI_DILJIT = "be9729b30fe74e7ca3e96edf85cfe444";
    public static final String VOICE_PUNJABI_FAST = "3a642f544faf408a8e6c7a1c9539e052";
    public static final String VOICE_DILJEET_DHILLON = "f82f7ee6297f4d9fa26ef37d06d10777";
    public static final String VOICE_JAGDEEP_PUNJABI = "a72ab5e6c470403cbe33ed9ca0ff8399";
    public static final String VOICE_MODI = "03e679752fa54b778a189c9f4e9d1889";
    public static final int SAMPLE_RATE = 16000;

    private final String apiKey;
    private final String preferredModel;

    public FishTtsClient(String apiKey, String preferredModel) {
        this.apiKey = apiKey != null ? apiKey.trim() : "";
        String m = preferredModel != null ? preferredModel.trim() : "";
        this.preferredModel = m.isEmpty() ? MODEL_FREE : m;
    }

    public boolean isConfigured() {
        return !apiKey.isEmpty();
    }

    /**
     * Streams raw 16kHz mono PCM for {@code text}.
     * Falls back automatically to {@link #MODEL_FREE} / {@link #MODEL_LEGACY_FREE} if primary model fails.
     *
     * @return number of PCM samples emitted (> 0 on success)
     */
    public int synthesizeStream(
            String text,
            String voiceId,
            AtomicBoolean cancelled,
            PcmConsumer consumer
    ) throws IOException {
        if (!isConfigured()) {
            throw new IOException("FISH_API_KEY not configured");
        }
        String clean = text != null ? text.trim() : "";
        if (clean.isEmpty()) return 0;

        String ref = (voiceId != null && !voiceId.trim().isEmpty())
                ? voiceId.trim()
                : VOICE_ARJAN_DHILLON;

        try {
            return requestPcm(clean, ref, preferredModel, cancelled, consumer);
        } catch (IOException e) {
            if (cancelled.get()) throw e;
            String fallbackModel = MODEL_FREE.equals(preferredModel) ? MODEL_LEGACY_FREE : MODEL_FREE;
            Log.w(TAG, "Model " + preferredModel + " failed (" + e.getMessage() + "), retrying with " + fallbackModel);
            return requestPcm(clean, ref, fallbackModel, cancelled, consumer);
        }
    }

    private int requestPcm(
            String text,
            String voiceId,
            String model,
            AtomicBoolean cancelled,
            PcmConsumer consumer
    ) throws IOException {
        if (cancelled.get()) return 0;

        HttpURLConnection conn = null;
        try {
            URL url = new URL(ENDPOINT);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(8_000);
            conn.setReadTimeout(20_000);
            conn.setDoOutput(true);
            conn.setUseCaches(false);
            conn.setRequestProperty("Authorization", "Bearer " + apiKey);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setRequestProperty("User-Agent", "TalkingHeros/1.0.0");
            conn.setRequestProperty("model", model);

            JSONObject body = new JSONObject();
            body.put("text", text);
            body.put("reference_id", voiceId);
            body.put("format", "pcm");
            body.put("sample_rate", SAMPLE_RATE);
            body.put("chunk_length", 150);
            body.put("normalize", true);
            body.put("latency", "balanced");

            byte[] payload = body.toString().getBytes(StandardCharsets.UTF_8);
            conn.setFixedLengthStreamingMode(payload.length);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload);
                os.flush();
            }

            int code = conn.getResponseCode();
            if (code != HttpURLConnection.HTTP_OK) {
                String errBody = readSmall(conn.getErrorStream());
                throw new HttpStatusException(code, "Fish TTS HTTP " + code + ": " + errBody);
            }

            float gain = (VOICE_JAGDEEP_PUNJABI.equals(voiceId) || VOICE_MODI.equals(voiceId)) ? 1.45f : 1.0f;
            byte[] buf = new byte[4096];
            byte carry = 0;
            boolean hasCarry = false;
            int totalSamples = 0;

            try (InputStream is = conn.getInputStream()) {
                int read;
                while (!cancelled.get() && (read = is.read(buf)) != -1) {
                    if (read <= 0) continue;
                    int offset = 0;
                    int available = read + (hasCarry ? 1 : 0);
                    int sampleCount = available / 2;
                    if (sampleCount <= 0) {
                        carry = buf[0];
                        hasCarry = true;
                        continue;
                    }

                    short[] out = new short[sampleCount];
                    int outIdx = 0;
                    if (hasCarry) {
                        int lo = carry & 0xFF;
                        int hi = buf[0] & 0xFF;
                        out[outIdx++] = applyGain((short) ((hi << 8) | lo), gain);
                        offset = 1;
                        hasCarry = false;
                    }
                    while (offset + 1 < read) {
                        int lo = buf[offset] & 0xFF;
                        int hi = buf[offset + 1] & 0xFF;
                        out[outIdx++] = applyGain((short) ((hi << 8) | lo), gain);
                        offset += 2;
                    }
                    if (offset < read) {
                        carry = buf[offset];
                        hasCarry = true;
                    }
                    if (outIdx > 0) {
                        consumer.onChunk(out, outIdx);
                        totalSamples += outIdx;
                    }
                }
            }
            return totalSamples;
        } catch (org.json.JSONException e) {
            throw new IOException("Failed to build Fish TTS payload", e);
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    private static short applyGain(short sample, float gain) {
        if (gain == 1.0f) return sample;
        int v = Math.round(sample * gain);
        if (v > 32767) return 32767;
        if (v < -32768) return -32768;
        return (short) v;
    }

    private static String readSmall(InputStream es) {
        if (es == null) return "";
        try (InputStream in = es) {
            byte[] b = new byte[512];
            int n = in.read(b);
            return n > 0 ? new String(b, 0, n, StandardCharsets.UTF_8) : "";
        } catch (IOException ignored) {
            return "";
        }
    }

    public static final class HttpStatusException extends IOException {
        public final int code;

        public HttpStatusException(int code, String message) {
            super(message);
            this.code = code;
        }
    }
}
