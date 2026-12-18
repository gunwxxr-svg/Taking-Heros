package iqzone;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CachedSchemaParserFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class fr {
    public static mt<String, Map<v, fy>> a(fj context) {
        List<mb<String, Map<v, fy>>> listOfCaches = new ArrayList<>();
        mb<String, byte[]> fileToBytes = new mp<>(mc.a(new File(context.a("imd-cache"), "schema_cache_new"), 1000000), new lz(new lx()));
        mn<String, byte[]> memoryCacheBytes = new mn<>(new lr(), 500000);
        mb<String, Map<v, fy>> serializedMemoryCache = new mp<>(memoryCacheBytes, new ma());
        mb<String, Map<v, fy>> serializedFileCache = new mp<>(fileToBytes, new ma());
        listOfCaches.add(serializedMemoryCache);
        listOfCaches.add(serializedFileCache);
        mb<String, Map<v, fy>> listCache = new mm<>(listOfCaches, true);
        mq<String, Map<v, fy>> cachedLoader = new mq<>(new fu(), listCache, new mn());
        return new mu(cachedLoader);
    }
}
