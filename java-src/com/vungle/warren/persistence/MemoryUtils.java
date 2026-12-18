package com.vungle.warren.persistence;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MemoryUtils {
    @Deprecated
    public static void writeString(@Nullable String s, @NonNull ByteArrayOutputStream out) throws IOException {
        if (s == null) {
            out.write(toBytes(0));
            return;
        }
        byte[] bytes = s.getBytes();
        out.write(toBytes(bytes.length));
        out.write(bytes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void write(@Nullable T t, @NonNull ByteArrayOutputStream out) throws IOException {
        byte[] bytes;
        if (t == 0) {
            out.write(toBytes(0));
            return;
        }
        if (t instanceof String) {
            bytes = ((String) t).getBytes();
        } else if (t instanceof Number) {
            if (t instanceof Integer) {
                bytes = toBytes(((Integer) t).intValue());
            } else if (t instanceof Long) {
                bytes = toBytes(((Long) t).longValue());
            } else {
                throw new IllegalArgumentException("Value type not supported!");
            }
        } else if (t instanceof Boolean) {
            bytes = new byte[1];
            bytes[0] = (byte) (((Boolean) t).booleanValue() ? 1 : 0);
        } else {
            throw new IllegalArgumentException("Value type not supported!");
        }
        out.write(toBytes(bytes.length));
        out.write(bytes);
    }

    @NonNull
    public static String extractString(ByteBuffer buffy) {
        int byteCount = buffy.getInt();
        if (byteCount == 0) {
            return "";
        }
        byte[] stringBytes = new byte[byteCount];
        buffy.get(stringBytes);
        return new String(stringBytes);
    }

    @Nullable
    public static <T> T extract(ByteBuffer byteBuffer, Class<T> cls) {
        int i = byteBuffer.getInt();
        if (i == 0) {
            if (cls == String.class) {
                return "";
            }
            return null;
        }
        if (cls == String.class) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return (T) new String(bArr);
        }
        if (cls == Integer.class) {
            return (T) Integer.valueOf(byteBuffer.getInt());
        }
        if (cls == Long.class) {
            return (T) Long.valueOf(byteBuffer.getLong());
        }
        if (cls == Boolean.class) {
            return (T) Boolean.valueOf(byteBuffer.get() == 1);
        }
        throw new IllegalArgumentException("Class type " + cls.getCanonicalName() + " not supported!");
    }

    public static void writeStringArray(@NonNull String[] strings, @NonNull ByteArrayOutputStream out) throws IOException {
        out.write(toBytes(strings.length));
        for (String s : strings) {
            writeString(s, out);
        }
    }

    public static <T> void writeArray(@NonNull T[] values, @NonNull ByteArrayOutputStream out) throws IOException {
        out.write(toBytes(values.length));
        for (T t : values) {
            write(t, out);
        }
    }

    public static String[] extractStringArray(ByteBuffer buffer) {
        int stringCount = buffer.getInt();
        String[] result = new String[stringCount];
        for (int x = 0; x < stringCount; x++) {
            result[x] = extractString(buffer);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T[] extractArray(ByteBuffer byteBuffer, Class<T> cls) {
        int i = byteBuffer.getInt();
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        for (int i2 = 0; i2 < i; i2++) {
            tArr[i2] = extract(byteBuffer, cls);
        }
        return tArr;
    }

    public static void writeStringMap(@NonNull Map<String, String> map, @NonNull ByteArrayOutputStream out) throws IOException {
        int entryCount = map.size();
        String[] keys = new String[entryCount];
        String[] values = new String[entryCount];
        int x = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            keys[x] = entry.getKey();
            values[x] = entry.getValue();
            x++;
        }
        writeStringArray(keys, out);
        writeStringArray(values, out);
    }

    public static <T> void writeMap(@NonNull Map<String, T> map, @NonNull ByteArrayOutputStream out) throws IOException {
        int entryCount = map.size();
        String[] keys = new String[entryCount];
        Object[] objArr = null;
        int x = 0;
        for (Map.Entry<String, T> entry : map.entrySet()) {
            keys[x] = entry.getKey();
            if (objArr == null) {
                objArr = (Object[]) Array.newInstance(entry.getValue().getClass(), entryCount);
            }
            objArr[x] = entry.getValue();
            x++;
        }
        writeArray(keys, out);
        if (objArr == null) {
            objArr = new Object[0];
        }
        writeArray(objArr, out);
    }

    public static Map<String, String> extractStringMap(ByteBuffer buffy) {
        String[] keys = extractStringArray(buffy);
        String[] values = extractStringArray(buffy);
        Map<String, String> ret = new HashMap<>(keys.length);
        for (int x = 0; x < keys.length; x++) {
            ret.put(keys[x], values[x]);
        }
        return ret;
    }

    public static <T> Map<String, T> extractMap(ByteBuffer buffy, Class<T> clazz) {
        String[] keys = (String[]) extractArray(buffy, String.class);
        Object[] objArrExtractArray = extractArray(buffy, clazz);
        HashMap map = new HashMap(keys.length);
        for (int x = 0; x < keys.length; x++) {
            map.put(keys[x], objArrExtractArray[x]);
        }
        return map;
    }

    public static <T extends Memorable> void writeMemorable(@Nullable T memorable, ByteArrayOutputStream out) throws IOException {
        if (memorable == null) {
            out.write(toBytes(0));
            return;
        }
        byte[] bytes = memorable.toByteArray();
        out.write(toBytes(bytes.length));
        out.write(bytes);
    }

    @Nullable
    public static <T extends Memorable> T extractMemorable(ByteBuffer buffy, Class<T> clazz) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        int byteCount = buffy.getInt();
        if (byteCount == 0) {
            return null;
        }
        byte[] bytes = new byte[byteCount];
        buffy.get(bytes);
        return clazz.getDeclaredConstructor(byte[].class).newInstance(bytes);
    }

    public static byte[] toBytes(int value) {
        return new byte[]{(byte) (value >>> 24), (byte) (value >>> 16), (byte) (value >>> 8), (byte) value};
    }

    public static byte[] toBytes(long value) {
        byte[] result = new byte[8];
        for (int i = 7; i >= 0; i--) {
            result[i] = (byte) (255 & value);
            value >>= 8;
        }
        return result;
    }
}
