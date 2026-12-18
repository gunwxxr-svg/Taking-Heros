package iqzone;

import java.io.File;
import java.io.InputStream;

/* JADX INFO: compiled from: CacheFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class mc {
    public static final <Value> mb<String, Value> a(File cacheRoot) {
        File dataFolder = new File(cacheRoot, "data");
        File tempFolder = new File(cacheRoot, "temp");
        mf diskCache = new mf(dataFolder, tempFolder);
        mp<String, Value, byte[]> fileCache = new mp<>(new mp(diskCache, new lz(new lx())), new ma());
        return new mo(fileCache);
    }

    public static final mb<String, InputStream> a(File cacheRoot, int maxSize) {
        File dataFolder = new File(cacheRoot, "data");
        File tempFolder = new File(cacheRoot, "temp");
        mf diskCache = new mf(dataFolder, tempFolder);
        mb<String, InputStream> fileCache = new mo<>(diskCache);
        mb<String, InputStream> cache = new mi(dataFolder, fileCache, maxSize);
        return new mo(cache);
    }

    public static final <Value> mb<String, Value> a(File cacheRoot, lt<byte[], InputStream> valueConvertBytesToStream2, lt<Value, byte[]> valueConvertListToBytes) {
        File dataFolder = new File(cacheRoot, "data");
        File tempFolder = new File(cacheRoot, "temp");
        mf diskCache = new mf(dataFolder, tempFolder);
        mb<String, Value> listCache = new mo<>(new mp(new mp(new ml(diskCache), valueConvertBytesToStream2), valueConvertListToBytes));
        return listCache;
    }

    public static final <Value> mb<Long, Value> a(File cacheRoot, lt<Long, String> sizeConverter, lt<byte[], InputStream> valueConvertBytesToStream, lt<Long, String> keyConvertLongToString, lt<Value, byte[]> valueConvertJobToBytes) {
        File dataFolder = new File(cacheRoot, "data");
        File tempFolder = new File(cacheRoot, "temp");
        mf diskCache = new mf(dataFolder, tempFolder);
        mb<Long, Value> converted = new mo<>(new mk(new mp(new mp(diskCache, valueConvertBytesToStream), valueConvertJobToBytes), keyConvertLongToString));
        return converted;
    }
}
