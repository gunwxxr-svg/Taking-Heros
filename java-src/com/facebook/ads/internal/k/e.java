package com.facebook.ads.internal.k;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.w.b.o;
import com.facebook.ads.internal.w.b.s;
import com.facebook.ads.internal.w.b.v;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static final String a = null;
    private static final Object b = null;
    private static final Set<String> c = null;
    private static final Map<String, Integer> d = null;
    private static AtomicInteger e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/k/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/k/e;-><clinit>()V");
            safedk_e_clinit_a7af13389202c4d060a6f58761933658();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/k/e;-><clinit>()V");
        }
    }

    public static d a(Exception exc, Context context, Map<String, String> map) {
        try {
            d dVar = new d(o.b(), o.c(), new b(s.a(exc), map, true).a());
            try {
                a(dVar, context);
                return dVar;
            } catch (Exception e2) {
                return dVar;
            }
        } catch (Exception e3) {
            return null;
        }
    }

    @WorkerThread
    public static JSONArray a(Context context) {
        return a(context, -1);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a4 A[Catch: all -> 0x00e3, IOException -> 0x00e6, TryCatch #13 {IOException -> 0x00e6, blocks: (B:31:0x009f, B:33:0x00a4, B:35:0x00a9), top: B:95:0x009f, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: all -> 0x00e3, IOException -> 0x00e6, TRY_LEAVE, TryCatch #13 {IOException -> 0x00e6, blocks: (B:31:0x009f, B:33:0x00a4, B:35:0x00a9), top: B:95:0x009f, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @WorkerThread
    public static JSONArray a(Context context, int i) {
        FileInputStream fileInputStreamContextOpenFileInput;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        boolean z = false;
        JSONArray jSONArray = new JSONArray();
        synchronized (b) {
            try {
                try {
                    if (FacebookAudienceNetworkFilesBridge.fileExists(new File(context.getFilesDir(), com.facebook.ads.internal.w.f.a.a("debuglogs", context)))) {
                        fileInputStreamContextOpenFileInput = FacebookAudienceNetworkFilesBridge.contextOpenFileInput(context, com.facebook.ads.internal.w.f.a.a("debuglogs", context));
                        try {
                            inputStreamReader = new InputStreamReader(fileInputStreamContextOpenFileInput);
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                                int i2 = i;
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null || i2 == 0) {
                                            break;
                                        }
                                        JSONObject jSONObject = new JSONObject(line);
                                        if (!jSONObject.has("attempt")) {
                                            jSONObject.put("attempt", String.valueOf(0));
                                        }
                                        String string = jSONObject.getString("id");
                                        if (!c.contains(string)) {
                                            int i3 = jSONObject.getInt("attempt");
                                            if (d.containsKey(string)) {
                                                jSONObject.put("attempt", String.valueOf(d.get(string)));
                                            } else {
                                                if (c.contains(string)) {
                                                    throw new RuntimeException("finished event should not be updated to OngoingEvent.");
                                                }
                                                if (d.containsKey(string)) {
                                                    d.remove(string);
                                                }
                                                d.put(string, Integer.valueOf(i3));
                                            }
                                            jSONArray.put(jSONObject);
                                            if (i2 > 0) {
                                                i2--;
                                            }
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                        Log.e(a, "Failed to read crashes", e);
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e3) {
                                                Log.e(a, "Failed to close buffers", e3);
                                            }
                                        }
                                        if (inputStreamReader != null) {
                                            inputStreamReader.close();
                                        }
                                        if (fileInputStreamContextOpenFileInput != null) {
                                            fileInputStreamContextOpenFileInput.close();
                                        }
                                    } catch (JSONException e4) {
                                        e = e4;
                                        Log.e(a, "Failed to read crashes", e);
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (inputStreamReader != null) {
                                            inputStreamReader.close();
                                        }
                                        if (fileInputStreamContextOpenFileInput != null) {
                                            fileInputStreamContextOpenFileInput.close();
                                        }
                                    }
                                }
                            } catch (IOException e5) {
                                e = e5;
                                bufferedReader = null;
                            } catch (JSONException e6) {
                                e = e6;
                                bufferedReader = null;
                            } catch (Throwable th) {
                                th = th;
                                if (z != 0) {
                                    try {
                                        z.close();
                                    } catch (IOException e7) {
                                        Log.e(a, "Failed to close buffers", e7);
                                        throw th;
                                    }
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (fileInputStreamContextOpenFileInput != null) {
                                    fileInputStreamContextOpenFileInput.close();
                                }
                                throw th;
                            }
                        } catch (IOException e8) {
                            e = e8;
                            bufferedReader = null;
                            inputStreamReader = null;
                        } catch (JSONException e9) {
                            e = e9;
                            bufferedReader = null;
                            inputStreamReader = null;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStreamReader = null;
                        }
                    } else {
                        bufferedReader = null;
                        inputStreamReader = null;
                        fileInputStreamContextOpenFileInput = null;
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e10) {
                            Log.e(a, "Failed to close buffers", e10);
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamContextOpenFileInput != null) {
                        fileInputStreamContextOpenFileInput.close();
                    }
                } catch (IOException e11) {
                    e = e11;
                    bufferedReader = null;
                    inputStreamReader = null;
                    fileInputStreamContextOpenFileInput = null;
                } catch (JSONException e12) {
                    e = e12;
                    bufferedReader = null;
                    inputStreamReader = null;
                    fileInputStreamContextOpenFileInput = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamReader = null;
                    fileInputStreamContextOpenFileInput = null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return jSONArray;
    }

    @WorkerThread
    public static void a(d dVar, Context context) {
        if (dVar == null || context == null) {
            return;
        }
        synchronized (b) {
            try {
                String strA = com.facebook.ads.internal.w.f.a.a("debuglogs", context);
                File file = new File(context.getFilesDir(), strA);
                if (FacebookAudienceNetworkFilesBridge.fileExists(file)) {
                    int iAe = com.facebook.ads.internal.r.a.ae(context);
                    long jFileLength = FacebookAudienceNetworkFilesBridge.fileLength(file);
                    if (iAe > 0 && jFileLength > iAe) {
                        boolean zFileDelete = FacebookAudienceNetworkFilesBridge.fileDelete(file);
                        b(context, 0);
                        c.clear();
                        d.clear();
                        if (zFileDelete) {
                            a(new Exception("Purge debug events file. File size: " + jFileLength + ", DropCounter: " + e.getAndIncrement()), context, new HashMap());
                            return;
                        }
                        Log.e(AudienceNetworkAds.TAG, "Can't delete debug events file.");
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", UUID.randomUUID().toString());
                jSONObject.put("type", dVar.a());
                jSONObject.put("time", v.a(dVar.b()));
                jSONObject.put("session_time", v.a(dVar.c()));
                jSONObject.put("session_id", dVar.d());
                jSONObject.put("data", dVar.e() != null ? new JSONObject(dVar.e()) : new JSONObject());
                jSONObject.put("attempt", String.valueOf(0));
                FileOutputStream fileOutputStreamContextOpenFileOutput = FacebookAudienceNetworkFilesBridge.contextOpenFileOutput(context, strA, 32768);
                FacebookAudienceNetworkFilesBridge.fileOutputStreamWrite(fileOutputStreamContextOpenFileOutput, (jSONObject.toString() + "\n").getBytes());
                fileOutputStreamContextOpenFileOutput.close();
                b(context, context.getApplicationContext().getSharedPreferences(com.facebook.ads.internal.w.f.a.a("DEBUG_PREF", context), 0).getInt("EventCount", 0) + 1);
            } catch (Exception e2) {
                Log.e(a, "Failed to store crash", e2);
            }
        }
    }

    public static void a(String str) {
        Integer num = d.get(str);
        if (num == null) {
            num = 0;
        } else {
            d.remove(str);
        }
        d.put(str, Integer.valueOf(num.intValue() + 1));
    }

    @WorkerThread
    public static void b(Context context) {
        synchronized (b) {
            File file = new File(context.getFilesDir(), com.facebook.ads.internal.w.f.a.a("debuglogs", context));
            if (FacebookAudienceNetworkFilesBridge.fileExists(file)) {
                FacebookAudienceNetworkFilesBridge.fileDelete(file);
            }
            b(context, 0);
            c.clear();
            d.clear();
        }
    }

    private static void b(Context context, int i) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(com.facebook.ads.internal.w.f.a.a("DEBUG_PREF", context), 0).edit();
        if (i < 0) {
            i = 0;
        }
        editorEdit.putInt("EventCount", i).apply();
    }

    public static void b(String str) {
        if (d.containsKey(str)) {
            d.remove(str);
        }
        c.add(str);
    }

    public static int c(Context context) {
        return context.getApplicationContext().getSharedPreferences(com.facebook.ads.internal.w.f.a.a("DEBUG_PREF", context), 0).getInt("EventCount", 0) - c.size();
    }

    public static boolean c(String str) {
        return c.contains(str) || d.containsKey(str);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:187:0x01ef
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @android.support.annotation.WorkerThread
    public static boolean d(android.content.Context r12) {
        /*
            Method dump skipped, instruction units count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.internal.k.e.d(android.content.Context):boolean");
    }

    static void safedk_e_clinit_a7af13389202c4d060a6f58761933658() {
        a = e.class.getName();
        b = new Object();
        c = Collections.synchronizedSet(new HashSet());
        d = Collections.synchronizedMap(new HashMap());
        e = new AtomicInteger();
    }
}
