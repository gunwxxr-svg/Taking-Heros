package com.vungle.warren.model;

import android.support.annotation.NonNull;
import android.util.Log;
import com.vungle.warren.persistence.Memorable;
import com.vungle.warren.persistence.MemoryUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Cookie implements Memorable {
    public static final String APP_ID = "appId";
    public static final String CONFIG_COOKIE = "configSettings";
    public static final String CONSENT_COOKIE = "consentIsImportantToVungle";
    public static final String GOOGLE_AD_ID_COOKIE = "googleAdId";
    public static final String INCENTIVIZED_TEXT_COOKIE = "incentivizedTextSetByPub";
    private Map<String, Boolean> booleans;
    private String identifier;
    private Map<String, Integer> integers;
    private Map<String, Long> longs;
    private Map<String, String> strings;

    public Cookie(String identifier) {
        this.strings = new HashMap();
        this.booleans = new HashMap();
        this.integers = new HashMap();
        this.longs = new HashMap();
        this.identifier = identifier;
    }

    public Cookie(byte[] array) {
        this.strings = new HashMap();
        this.booleans = new HashMap();
        this.integers = new HashMap();
        this.longs = new HashMap();
        if (array.length == 0) {
            throw new IllegalArgumentException("Cannot recreated from empty array!");
        }
        ByteBuffer buffy = ByteBuffer.wrap(array);
        this.identifier = (String) MemoryUtils.extract(buffy, String.class);
        this.strings = MemoryUtils.extractMap(buffy, String.class);
        this.booleans = MemoryUtils.extractMap(buffy, Boolean.class);
        this.integers = MemoryUtils.extractMap(buffy, Integer.class);
        this.longs = MemoryUtils.extractMap(buffy, Long.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void putValue(String key, T t) {
        if (t instanceof String) {
            this.strings.put(key, (String) t);
            return;
        }
        if (t instanceof Boolean) {
            this.booleans.put(key, (Boolean) t);
        } else if (t instanceof Integer) {
            this.integers.put(key, (Integer) t);
        } else {
            if (t instanceof Long) {
                this.longs.put(key, (Long) t);
                return;
            }
            throw new IllegalArgumentException("Value type is not supported!");
        }
    }

    public Integer getInt(String key) {
        return this.integers.get(key);
    }

    public String getString(String key) {
        return this.strings.get(key);
    }

    public Boolean getBoolean(String key) {
        return Boolean.valueOf(this.booleans.get(key) != null ? this.booleans.get(key).booleanValue() : false);
    }

    public Long getLong(String key) {
        return Long.valueOf(this.longs.get(key) != null ? this.longs.get(key).longValue() : 0L);
    }

    @Override // com.vungle.warren.persistence.Memorable
    public byte[] toByteArray() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            MemoryUtils.write(this.identifier, out);
            MemoryUtils.writeMap(this.strings, out);
            MemoryUtils.writeMap(this.booleans, out);
            MemoryUtils.writeMap(this.integers, out);
            MemoryUtils.writeMap(this.longs, out);
            return out.toByteArray();
        } catch (IOException e) {
            Log.e("Cookie#toByteArray()", "Failed to write " + this + " to a byte array");
            return new byte[0];
        }
    }

    @Override // com.vungle.warren.persistence.Memorable
    @NonNull
    public String getId() {
        return this.identifier;
    }

    public static Cookie restore(int oldVersion, int newVersion, byte[] data) {
        if (data == null || data.length <= 0) {
            return null;
        }
        return new Cookie(Arrays.copyOfRange(data, 1, data.length));
    }
}
