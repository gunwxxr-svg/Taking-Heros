package com.x.talkingheros.game;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Persisted settings corresponding to the classic Talking Settings & Info screen.
 */
public final class GamePreferences {

    private static final String PREFS = "talking_heros_settings";
    private static final String KEY_SFX_ENABLED = "sfx_enabled";
    private static final String KEY_REWARD_HAND_ENABLED = "reward_hand_enabled";
    private static final String KEY_VOICE_PITCH = "voice_pitch_semitones";
    private static final String KEY_VOICE_RATE = "voice_rate_pct";
    private static final String KEY_BIRTH_YEAR = "birth_year";
    private static final String KEY_CONSENT_DONE = "consent_done";
    private static final String KEY_PERSONALIZED_ADS = "personalized_ads";
    private static final String KEY_ANALYTICS_OK = "analytics_enabled";
    private static final String KEY_RATE_DONE = "rate_prompt_done";
    private static final String KEY_AI_MODE = "ai_reply_mode";
    private static final String KEY_AI_VOICE_ID = "ai_fish_voice_id";
    private static final String KEY_AI_TTS_MODEL = "ai_fish_tts_model";

    private final SharedPreferences prefs;

    public GamePreferences(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public boolean isSfxEnabled() {
        return prefs.getBoolean(KEY_SFX_ENABLED, true);
    }

    public void setSfxEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_SFX_ENABLED, enabled).apply();
    }

    public boolean isRewardHandEnabled() {
        return prefs.getBoolean(KEY_REWARD_HAND_ENABLED, true);
    }

    public void setRewardHandEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_REWARD_HAND_ENABLED, enabled).apply();
    }

    public float getVoicePitchSemitones() {
        return prefs.getFloat(KEY_VOICE_PITCH, 6.0f);
    }

    public float getVoiceRateChange() {
        return prefs.getFloat(KEY_VOICE_RATE, 15.0f);
    }

    public void setVoicePreset(float pitchSemitones, float ratePct) {
        prefs.edit()
                .putFloat(KEY_VOICE_PITCH, pitchSemitones)
                .putFloat(KEY_VOICE_RATE, ratePct)
                .apply();
    }

    public boolean hasCompletedAgeGate() {
        return prefs.getInt(KEY_BIRTH_YEAR, 0) > 0;
    }

    public int getBirthYear() {
        return prefs.getInt(KEY_BIRTH_YEAR, 0);
    }

    public boolean isUnderAge13() {
        int year = getBirthYear();
        if (year <= 0) return false;
        int nowYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
        return (nowYear - year) < 13;
    }

    public void setBirthYear(int year) {
        prefs.edit().putInt(KEY_BIRTH_YEAR, year).apply();
    }

    public boolean hasCompletedConsent() {
        return prefs.getBoolean(KEY_CONSENT_DONE, false);
    }

    public boolean isPersonalizedAdsAllowed() {
        return !isUnderAge13() && prefs.getBoolean(KEY_PERSONALIZED_ADS, false);
    }

    public boolean isAnalyticsAllowed() {
        return prefs.getBoolean(KEY_ANALYTICS_OK, false);
    }

    public void saveConsentChoices(boolean personalizedAds, boolean analyticsAllowed) {
        prefs.edit()
                .putBoolean(KEY_CONSENT_DONE, true)
                .putBoolean(KEY_PERSONALIZED_ADS, personalizedAds)
                .putBoolean(KEY_ANALYTICS_OK, analyticsAllowed)
                .apply();
    }

    public boolean isRatePromptDone() {
        return prefs.getBoolean(KEY_RATE_DONE, false);
    }

    public void setRatePromptDone(boolean done) {
        prefs.edit().putBoolean(KEY_RATE_DONE, done).apply();
    }

    private static final String KEY_MIC_MODE = "mic_mode_state";
    private static final String KEY_CHARACTER_ID = "active_character_id";
    private static final String KEY_ARJAN_VOICE_V2_DONE = "arjan_voice_v2_migrated";
    private static final String KEY_LAUNCHER_ICON_IDX = "launcher_icon_idx";
    private static final String KEY_WAS_CHARGING = "was_charging_connected";
    private static final String KEY_PENDING_ICON_IDX = "pending_launcher_icon_idx";

    public boolean isAiModeEnabled() {
        return getMicMode() == com.x.talkingheros.ai.AiVoiceEngine.MODE_AI;
    }

    public void setAiModeEnabled(boolean enabled) {
        setMicMode(enabled
                ? com.x.talkingheros.ai.AiVoiceEngine.MODE_AI
                : com.x.talkingheros.ai.AiVoiceEngine.MODE_ECHO);
    }

    public int getMicMode() {
        return prefs.getInt(KEY_MIC_MODE, com.x.talkingheros.ai.AiVoiceEngine.MODE_AI);
    }

    public void setMicMode(int mode) {
        prefs.edit().putInt(KEY_MIC_MODE, mode).apply();
    }

    public String getCharacterId() {
        String raw = prefs.getString(KEY_CHARACTER_ID, com.x.talkingheros.ai.PersonaLoader.CHAR_PUNJABI);
        return com.x.talkingheros.ai.PersonaLoader.normalizeCharacterId(raw);
    }

    public void setCharacterId(String characterId) {
        prefs.edit().putString(KEY_CHARACTER_ID, com.x.talkingheros.ai.PersonaLoader.normalizeCharacterId(characterId)).apply();
    }

    public String getPunjabiVoiceId() {
        String saved = prefs.getString(KEY_AI_VOICE_ID, null);
        if (!prefs.getBoolean(KEY_ARJAN_VOICE_V2_DONE, false)) {
            if (saved == null || saved.trim().isEmpty()
                    || com.x.talkingheros.ai.FishTtsClient.VOICE_PUNJABI_GURPREET.equals(saved.trim())) {
                prefs.edit()
                        .putString(KEY_AI_VOICE_ID, com.x.talkingheros.ai.FishTtsClient.VOICE_ARJAN_DHILLON)
                        .putBoolean(KEY_ARJAN_VOICE_V2_DONE, true)
                        .apply();
                return com.x.talkingheros.ai.FishTtsClient.VOICE_ARJAN_DHILLON;
            }
            prefs.edit().putBoolean(KEY_ARJAN_VOICE_V2_DONE, true).apply();
        }
        if (saved == null || saved.trim().isEmpty()) {
            return com.x.talkingheros.ai.FishTtsClient.VOICE_ARJAN_DHILLON;
        }
        return saved.trim();
    }

    public String getVoiceIdForCharacter(String characterId) {
        if (com.x.talkingheros.ai.PersonaLoader.CHAR_MODI.equals(com.x.talkingheros.ai.PersonaLoader.normalizeCharacterId(characterId))) {
            return com.x.talkingheros.ai.FishTtsClient.VOICE_MODI;
        }
        return getPunjabiVoiceId();
    }

    public String getAiVoiceId() {
        return getVoiceIdForCharacter(getCharacterId());
    }

    public void setAiVoiceId(String voiceId) {
        if (voiceId != null && !voiceId.trim().isEmpty()) {
            prefs.edit()
                    .putString(KEY_AI_VOICE_ID, voiceId.trim())
                    .putBoolean(KEY_ARJAN_VOICE_V2_DONE, true)
                    .apply();
        }
    }

    public String getAiTtsModel() {
        String stored = prefs.getString(KEY_AI_TTS_MODEL, com.x.talkingheros.ai.FishTtsClient.MODEL_FREE);
        if (stored == null || stored.trim().isEmpty()
                || com.x.talkingheros.ai.FishTtsClient.MODEL_LEGACY_FREE.equals(stored)) {
            return com.x.talkingheros.ai.FishTtsClient.MODEL_FREE;
        }
        return stored;
    }

    public void setAiTtsModel(String model) {
        prefs.edit().putString(KEY_AI_TTS_MODEL, model).apply();
    }

    public int getLauncherIconIndex() {
        return prefs.getInt(KEY_LAUNCHER_ICON_IDX, 0);
    }

    public void setLauncherIconIndex(int idx) {
        prefs.edit().putInt(KEY_LAUNCHER_ICON_IDX, idx).apply();
    }

    public boolean wasChargingConnected() {
        return prefs.getBoolean(KEY_WAS_CHARGING, false);
    }

    public void setWasChargingConnected(boolean charging) {
        prefs.edit().putBoolean(KEY_WAS_CHARGING, charging).apply();
    }

    public int getPendingLauncherIconIndex() {
        return prefs.getInt(KEY_PENDING_ICON_IDX, -1);
    }

    public void setPendingLauncherIconIndex(int idx) {
        prefs.edit().putInt(KEY_PENDING_ICON_IDX, idx).apply();
    }
}
