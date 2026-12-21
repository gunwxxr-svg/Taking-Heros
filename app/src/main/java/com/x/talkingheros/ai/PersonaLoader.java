package com.x.talkingheros.ai;

import android.content.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Loads the character system persona from assets/persona.md once and caches it.
 */
public final class PersonaLoader {

    private static final String ASSET_PATH = "persona.md";
    private static final String FALLBACK_PERSONA =
            "Tu X INC da banaya hoya stylish funny Punjabi entertainment AI character hain. "
                    + "Har jawab 2 ton 3 chhote Gurmukhi Punjabi sentences vich de. Koi emoji ya markdown na likh.";

    private static volatile String cached;

    private PersonaLoader() {}

    public static String load(Context context) {
        String existing = cached;
        if (existing != null) return existing;
        synchronized (PersonaLoader.class) {
            if (cached != null) return cached;
            StringBuilder sb = new StringBuilder(2048);
            try (InputStream is = context.getAssets().open(ASSET_PATH);
                 BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line).append('\n');
                }
                String text = sb.toString().trim();
                cached = text.isEmpty() ? FALLBACK_PERSONA : text;
            } catch (IOException ignored) {
                cached = FALLBACK_PERSONA;
            }
            return cached;
        }
    }
}
