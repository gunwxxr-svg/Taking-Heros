package com.x.talkingheros.ai;

import android.util.Base64;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Streaming Gemini SSE client that sends raw 16kHz mono WAV speech directly (no separate STT step)
 * with the persona loaded from assets/persona.md and emits speakable clauses in real time.
 */
public final class GeminiStreamClient {

    public interface ClauseListener {
        void onClause(String clause);
    }

    public interface StreamListener {
        /**
         * Called when a leading routing tag such as [[WHO]], [[GWAGON]], or [[DIALOG:N]] is detected.
         * @return true to keep streaming AI text clauses, false to finish reading early.
         */
        boolean onDirective(String directive, int count);
        void onClause(String clause);
    }

    private static final String TAG = "GeminiStreamClient";
    private static final String BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/";
    private static final String[] MODEL_FALLBACKS = {
            "gemini-3.1-flash-lite",
            "gemini-3.5-flash-lite",
            "gemini-flash-lite-latest"
    };
    private static final int MAX_HISTORY_TURNS = 4;

    private final String apiKey;
    private volatile String systemPersona;
    private volatile String characterId;
    private final Deque<String> recentModelReplies = new ArrayDeque<>();

    public GeminiStreamClient(String apiKey, String systemPersona) {
        this(apiKey, systemPersona, PersonaLoader.CHAR_PUNJABI);
    }

    public GeminiStreamClient(String apiKey, String systemPersona, String characterId) {
        this.apiKey = apiKey != null ? apiKey.trim() : "";
        this.systemPersona = systemPersona != null ? systemPersona : "";
        this.characterId = PersonaLoader.normalizeCharacterId(characterId);
    }

    public boolean isConfigured() {
        return !apiKey.isEmpty();
    }

    public void setSystemPersona(String persona) {
        setSystemPersona(persona, this.characterId);
    }

    public void setSystemPersona(String persona, String characterId) {
        this.systemPersona = persona != null ? persona : "";
        this.characterId = PersonaLoader.normalizeCharacterId(characterId);
        clearHistory();
    }

    public synchronized void clearHistory() {
        recentModelReplies.clear();
    }

    public String streamReplyFromWav(
            byte[] wavBytes,
            AtomicBoolean cancelled,
            ClauseListener listener
    ) throws IOException {
        return streamReplyFromWav(wavBytes, cancelled, new StreamListener() {
            @Override
            public boolean onDirective(String directive, int count) {
                return true;
            }

            @Override
            public void onClause(String clause) {
                listener.onClause(clause);
            }
        });
    }

    /**
     * Streams a conversational reply for {@code wavBytes} (16kHz mono PCM16 WAV).
     * Emits an optional leading directive via {@link StreamListener#onDirective} before clauses.
     */
    public String streamReplyFromWav(
            byte[] wavBytes,
            AtomicBoolean cancelled,
            StreamListener listener
    ) throws IOException {
        if (!isConfigured()) {
            throw new IOException("GEMINI_API_KEY not configured");
        }
        String wavB64 = Base64.encodeToString(wavBytes, Base64.NO_WRAP);
        IOException lastError = null;

        for (String model : MODEL_FALLBACKS) {
            if (cancelled.get()) return "";
            try {
                String full = attemptStream(model, wavB64, true, cancelled, listener);
                if (!full.isEmpty()) {
                    recordReply(full);
                }
                return full;
            } catch (HttpStatusException e) {
                if (e.code == 400) {
                    try {
                        String full = attemptStream(model, wavB64, false, cancelled, listener);
                        if (!full.isEmpty()) {
                            recordReply(full);
                        }
                        return full;
                    } catch (IOException inner) {
                        lastError = inner;
                    }
                } else {
                    lastError = e;
                    Log.w(TAG, "Model " + model + " failed HTTP " + e.code + ", trying fallback");
                }
            } catch (IOException e) {
                lastError = e;
                Log.w(TAG, "Model " + model + " error: " + e.getMessage());
            }
        }
        throw lastError != null ? lastError : new IOException("All Gemini models failed");
    }

    private synchronized void recordReply(String reply) {
        recentModelReplies.addLast(reply);
        while (recentModelReplies.size() > MAX_HISTORY_TURNS) {
            recentModelReplies.removeFirst();
        }
    }

    private String buildEffectiveSystemInstruction() {
        String base = systemPersona != null ? systemPersona : "";
        if (PersonaLoader.CHAR_MODI.equals(characterId)) {
            return base + "\n\n## Special Voice Clip Routing (Mandatory)\n"
                    + "- If user asks you to speak a dialogue/quote/shlok (e.g. 'dialogue suna', 'koi dialog bol', '2 dialogues suna', '3 dialogue'): "
                    + "detect requested count N (integer 1 to 5, default 1 if unspecified) and start output EXACTLY with [[DIALOG:N]] "
                    + "followed immediately by fresh witty Modi-style Hindi dialogues (one single sentence per line, each line separate dialogue, up to N lines). "
                    + "Otherwise reply normally WITHOUT any bracket tag.";
        }
        return base + "\n\n## Special Voice Clip Routing (Mandatory)\n"
                + "Check user audio carefully:\n"
                + "1. If user asks who you are / 'tu kaun hai' / 'tera naam kya' / 'tu kon' -> start output EXACTLY with [[WHO]] followed by a 1-sentence Punjabi intro.\n"
                + "2. If user asks why you didn't buy black G-Wagon / 'kaali G-Wagon kyun nahi li' / 'black g wagon' / 'G-Wagon rang' -> start output EXACTLY with [[GWAGON]] followed by a 1-sentence Punjabi reply.\n"
                + "3. If user asks you to speak dialogue(s) (e.g. 'dialogue suna', 'koyi dialog bol', '2 dialogues', '3 dialogues suna') -> detect requested count N (integer 1 to 5, default 1 if unspecified) and start output EXACTLY with [[DIALOG:N]] followed immediately by fresh Arjan Dhillon style Gurmukhi Punjabi dialogues (1 punchy sentence per line, each dialogue on its own line, up to N lines).\n"
                + "4. For all other normal chat/questions, reply normally WITHOUT any bracket tag.";
    }

    private synchronized JSONArray buildContents(String wavB64) throws JSONException {
        JSONArray contents = new JSONArray();
        for (String pastReply : recentModelReplies) {
            contents.put(new JSONObject()
                    .put("role", "user")
                    .put("parts", new JSONArray().put(new JSONObject().put("text", "(previous voice message)"))));
            contents.put(new JSONObject()
                    .put("role", "model")
                    .put("parts", new JSONArray().put(new JSONObject().put("text", pastReply))));
        }

        JSONArray userParts = new JSONArray();
        userParts.put(new JSONObject().put("inlineData", new JSONObject()
                .put("mimeType", "audio/wav")
                .put("data", wavB64)));
        String turnPrompt = PersonaLoader.CHAR_MODI.equals(characterId)
                ? "User ne upar audio mein jo kaha uska direct spoken reply do. "
                        + "Apna pehla chhota punchy sentence turant bolo. Koi emoji ya markdown mat likho."
                : "ਯੂਜ਼ਰ ਨੇ ਉੱਪਰ ਆਡੀਓ ਵਿੱਚ ਜੋ ਕਿਹਾ ਹੈ, ਉਸ ਦਾ Arjan Dhillon ਅੰਦਾਜ਼ ਵਿੱਚ ਠੇਠ ਗੁਰਮੁਖੀ ਪੰਜਾਬੀ ਵਿੱਚ ਜਵਾਬ ਦਿਓ। "
                        + "ਪਹਿਲਾ ਛੋਟਾ ਤੇ ਦਮਦਾਰ ਵਾਕ ਤੁਰੰਤ ਬੋਲੋ, ਕੋਈ ਇਮੋਜੀ ਜਾਂ ਮਾਰਕਡਾਊਨ ਨਾ ਲਿਖੋ।";
        userParts.put(new JSONObject().put("text", turnPrompt));
        contents.put(new JSONObject()
                .put("role", "user")
                .put("parts", userParts));
        return contents;
    }

    private String attemptStream(
            String model,
            String wavB64,
            boolean includeMinimalThinking,
            AtomicBoolean cancelled,
            StreamListener listener
    ) throws IOException {
        HttpURLConnection conn = null;
        try {
            String endpoint = BASE_URL + model + ":streamGenerateContent?alt=sse&key=" + apiKey;
            conn = (HttpURLConnection) new URL(endpoint).openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(8_000);
            conn.setReadTimeout(25_000);
            conn.setDoOutput(true);
            conn.setUseCaches(false);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setRequestProperty("Accept", "text/event-stream");

            JSONObject genCfg = new JSONObject()
                    .put("temperature", 0.85)
                    .put("maxOutputTokens", 240);
            if (includeMinimalThinking) {
                genCfg.put("thinkingConfig", new JSONObject().put("thinkingLevel", "MINIMAL"));
            }

            JSONObject body = new JSONObject()
                    .put("systemInstruction", new JSONObject()
                            .put("parts", new JSONArray().put(new JSONObject().put("text", buildEffectiveSystemInstruction()))))
                    .put("contents", buildContents(wavB64))
                    .put("generationConfig", genCfg);

            byte[] payload = body.toString().getBytes(StandardCharsets.UTF_8);
            conn.setFixedLengthStreamingMode(payload.length);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload);
                os.flush();
            }

            int code = conn.getResponseCode();
            if (code != HttpURLConnection.HTTP_OK) {
                String err = readSmall(conn.getErrorStream());
                throw new HttpStatusException(code, "Gemini HTTP " + code + ": " + err);
            }

            StringBuilder fullText = new StringBuilder(256);
            StringBuilder headerBuf = new StringBuilder(32);
            final boolean[] headerResolved = {false};
            final boolean[] keepStreamingBody = {true};

            ClauseSplitter splitter = new ClauseSplitter(clause -> {
                if (!cancelled.get() && keepStreamingBody[0]) {
                    listener.onClause(clause);
                }
            });

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while (!cancelled.get() && keepStreamingBody[0] && (line = br.readLine()) != null) {
                    if (!line.startsWith("data:")) continue;
                    String jsonStr = line.substring(5).trim();
                    if (jsonStr.isEmpty() || "[DONE]".equals(jsonStr)) continue;
                    try {
                        JSONObject evt = new JSONObject(jsonStr);
                        JSONArray cands = evt.optJSONArray("candidates");
                        if (cands == null || cands.length() == 0) continue;
                        JSONObject content = cands.getJSONObject(0).optJSONObject("content");
                        if (content == null) continue;
                        JSONArray parts = content.optJSONArray("parts");
                        if (parts == null) continue;
                        for (int i = 0; i < parts.length() && keepStreamingBody[0]; i++) {
                            JSONObject part = parts.getJSONObject(i);
                            if (part.optBoolean("thought", false)) continue;
                            String delta = part.optString("text", "");
                            if (delta.isEmpty()) continue;

                            if (headerResolved[0]) {
                                fullText.append(delta);
                                splitter.append(delta);
                                continue;
                            }

                            for (int ci = 0; ci < delta.length(); ci++) {
                                char c = delta.charAt(ci);
                                if (headerBuf.length() == 0 && Character.isWhitespace(c)) {
                                    continue;
                                }
                                if (headerBuf.length() == 0 && c != '[') {
                                    headerResolved[0] = true;
                                    String rest = delta.substring(ci);
                                    fullText.append(rest);
                                    splitter.append(rest);
                                    break;
                                }
                                headerBuf.append(c);
                                String hb = headerBuf.toString();
                                if (hb.startsWith("[[") && hb.endsWith("]]")) {
                                    headerResolved[0] = true;
                                    keepStreamingBody[0] = dispatchDirective(hb, listener);
                                    if (!keepStreamingBody[0]) {
                                        fullText.append(hb);
                                        break;
                                    }
                                    String rest = delta.substring(ci + 1);
                                    if (!rest.isEmpty()) {
                                        fullText.append(rest);
                                        splitter.append(rest);
                                    }
                                    break;
                                }
                                if (hb.length() >= 24 || c == '\n' || (hb.length() >= 2 && !hb.startsWith("[["))) {
                                    headerResolved[0] = true;
                                    String combined = hb + delta.substring(ci + 1);
                                    fullText.append(combined);
                                    splitter.append(combined);
                                    break;
                                }
                            }
                        }
                    } catch (JSONException ignored) {
                        // Ignore malformed partial SSE frames safely
                    }
                }
            }
            if (!headerResolved[0] && headerBuf.length() > 0 && !cancelled.get()) {
                String leftover = headerBuf.toString();
                fullText.append(leftover);
                if (keepStreamingBody[0]) {
                    splitter.append(leftover);
                }
            }
            if (!cancelled.get() && keepStreamingBody[0]) {
                splitter.finish();
            }
            return fullText.toString().trim();
        } catch (JSONException e) {
            throw new IOException("Failed to build Gemini payload", e);
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    private static boolean dispatchDirective(String tagToken, StreamListener listener) {
        // tagToken is guaranteed to look like "[[...]]"
        String inner = tagToken.substring(2, tagToken.length() - 2).trim().toUpperCase(java.util.Locale.US);
        if ("WHO".equals(inner)) {
            return listener.onDirective("WHO", 1);
        }
        if ("GWAGON".equals(inner)) {
            return listener.onDirective("GWAGON", 1);
        }
        if (inner.startsWith("DIALOG")) {
            int n = 1;
            int colon = inner.indexOf(':');
            if (colon >= 0 && colon + 1 < inner.length()) {
                try {
                    n = Integer.parseInt(inner.substring(colon + 1).trim());
                } catch (NumberFormatException ignored) {
                    n = 1;
                }
            }
            n = Math.max(1, Math.min(5, n));
            return listener.onDirective("DIALOG", n);
        }
        return true;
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

    private static final class HttpStatusException extends IOException {
        final int code;

        HttpStatusException(int code, String message) {
            super(message);
            this.code = code;
        }
    }
}
