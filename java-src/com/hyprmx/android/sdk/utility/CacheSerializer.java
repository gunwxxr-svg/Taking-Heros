package com.hyprmx.android.sdk.utility;

import android.content.Context;
import com.hyprmx.android.sdk.CacheManager;
import com.hyprmx.android.sdk.api.data.AssetCacheEntity;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CacheSerializer<T> {
    public static final String HYPRMX_ASSET_CACHE_NAME = "hyprmx_cache_journal_internal_asset";
    public static final String HYPRMX_VAST_CACHE_NAME = "hyprmx_cache_journal_internal_vast";
    private final Context a;
    private final String b;
    private final Class<T> c;

    public CacheSerializer(Class<T> tClass, Context context, String journalName) {
        Utils.assertRunningOnMainThread();
        this.a = context;
        this.b = journalName;
        this.c = tClass;
    }

    public void writeCacheJournalToInternalStorage(String string) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        try {
            outputStreamWriter = new OutputStreamWriter(HyprMXFilesBridge.contextOpenFileOutput(this.a, this.b, 0));
            try {
                outputStreamWriter.write(string);
                outputStreamWriter.close();
            } catch (Throwable th) {
                th = th;
                if (outputStreamWriter != null) {
                    outputStreamWriter.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStreamWriter = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    public JSONObject loadCacheJournalFromDisk(Context context) throws Throwable {
        BufferedReader bufferedReader;
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        BufferedReader bufferedReader2 = null;
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(HyprMXFilesBridge.contextOpenFileInput(context, this.b)));
                try {
                    jSONObject = a(bufferedReader);
                    bufferedReader.close();
                } catch (FileNotFoundException e) {
                    HyprMXLog.d("File not found while attempting to load cache journal.");
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                throw th;
            }
        } catch (FileNotFoundException e2) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            throw th;
        }
        return jSONObject;
    }

    public LinkedHashMap<String, OfferCacheEntity> populateOfferCacheJournal(JSONObject jsonObject) throws JSONException {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        LinkedHashMap<String, OfferCacheEntity> linkedHashMap = new LinkedHashMap<>();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, OfferCacheEntity.fromJson(jsonObject.getString(next)));
        }
        return linkedHashMap;
    }

    public LinkedHashMap<String, AssetCacheEntity> populateAssetCacheJournal(JSONObject jsonObject) throws JSONException {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        LinkedHashMap<String, AssetCacheEntity> linkedHashMap = new LinkedHashMap<>();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, AssetCacheEntity.fromJson(jsonObject.getString(next)));
        }
        return linkedHashMap;
    }

    public boolean deleteCacheFile() {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        return HyprMXFilesBridge.fileDelete(new File(this.a.getFilesDir(), this.b));
    }

    private static JSONObject a(BufferedReader bufferedReader) throws JSONException, IOException {
        Utils.assertRunningOnThreadName(CacheManager.DISK_IO_THREAD_NAME);
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
            } else {
                return new JSONObject(sb.toString());
            }
        }
    }
}
