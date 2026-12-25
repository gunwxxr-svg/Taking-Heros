package com.x.talkingheros.ai;

import android.content.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Loads per-character system personas from assets/personas/{charId}.md (falling back to assets/persona.md).
 */
public final class PersonaLoader {

    public static final String CHAR_PUNJABI = "punjabi";
    public static final String CHAR_MODI = "modi";

    private static final String FALLBACK_ASSET_PATH = "persona.md";
    private static final String FALLBACK_PUNJABI =
            "ਤੂੰ X INC ਦਾ ਬਣਾਇਆ ਹੋਇਆ ਮਜ਼ੇਦਾਰ ਪੰਜਾਬੀ ਗੱਭਰੂ AI ਕਿਰਦਾਰ ਏਂ। "
                    + "ਹਰ ਜਵਾਬ 2 ਛੋਟੇ ਠੇਠ ਗੁਰਮੁਖੀ ਪੰਜਾਬੀ ਵਾਕਾਂ ਵਿੱਚ ਦੇ, ਹਿੰਦੀ ਸ਼ਬਦ ਨਾ ਵਰਤ। ਕੋਈ ਇਮੋਜੀ ਜਾਂ ਮਾਰਕਡਾਊਨ ਨਾ ਲਿਖ।";
    private static final String FALLBACK_MODI =
            "Tum X INC ke banaye hue mazedaar Chai Wala (Modi parody) entertainment AI character ho. "
                    + "Har jawab 2 se 3 chhote Devanagari Hindi sentences mein do. Koi emoji ya markdown mat likho.";

    private static final Map<String, String> CACHE = new HashMap<>();

    private PersonaLoader() {}

    public static void prewarmAll(Context context) {
        load(context, CHAR_PUNJABI);
        load(context, CHAR_MODI);
    }

    public static String normalizeCharacterId(String characterId) {
        return CHAR_MODI.equalsIgnoreCase(characterId) ? CHAR_MODI : CHAR_PUNJABI;
    }

    public static String load(Context context) {
        return load(context, CHAR_PUNJABI);
    }

    public static String load(Context context, String characterId) {
        String id = normalizeCharacterId(characterId);
        synchronized (PersonaLoader.class) {
            String existing = CACHE.get(id);
            if (existing != null) return existing;

            String text = readAssetText(context, "personas/" + id + ".md");
            if (text.isEmpty() && CHAR_PUNJABI.equals(id)) {
                text = readAssetText(context, FALLBACK_ASSET_PATH);
            }
            if (text.isEmpty()) {
                text = CHAR_MODI.equals(id) ? FALLBACK_MODI : FALLBACK_PUNJABI;
            }
            CACHE.put(id, text);
            return text;
        }
    }

    private static String readAssetText(Context context, String assetPath) {
        StringBuilder sb = new StringBuilder(2048);
        try (InputStream is = context.getAssets().open(assetPath);
             BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append('\n');
            }
            return sb.toString().trim();
        } catch (IOException ignored) {
            return "";
        }
    }
}
