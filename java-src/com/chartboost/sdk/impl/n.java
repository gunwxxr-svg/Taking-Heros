package com.chartboost.sdk.impl;

import com.safedk.android.internal.partials.ChartboostFilesBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class n {
    /* JADX WARN: Code duplicated, block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String a(File file, Map<String, String> map) throws Exception {
        BufferedReader bufferedReader;
        FileReader fileReaderFileReaderCtor;
        BufferedReader bufferedReader2;
        int iMax;
        try {
            fileReaderFileReaderCtor = ChartboostFilesBridge.fileReaderCtor(file);
            try {
                bufferedReader = new BufferedReader(fileReaderFileReaderCtor);
                try {
                    HashMap map2 = new HashMap();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        if (key.startsWith("{{") || key.startsWith("{%")) {
                            map2.put(key, entry.getValue());
                        }
                    }
                    Set<Map.Entry> setEntrySet = map2.entrySet();
                    Iterator it = setEntrySet.iterator();
                    int length = 0;
                    while (it.hasNext()) {
                        length = (((String) ((Map.Entry) it.next()).getValue()).length() * 3) + length;
                    }
                    StringBuilder sb = new StringBuilder(((int) ChartboostFilesBridge.fileLength(file)) + length);
                    StringBuilder sb2 = new StringBuilder(2048);
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        int iIndexOf = line.indexOf("{{");
                        int iIndexOf2 = line.indexOf("{%");
                        if (iIndexOf != -1 && iIndexOf2 != -1) {
                            iMax = Math.min(iIndexOf, iIndexOf2);
                        } else {
                            iMax = Math.max(iIndexOf, iIndexOf2);
                        }
                        if (iMax == -1) {
                            sb.append(line);
                        } else {
                            sb2.setLength(0);
                            sb2.append(line);
                            for (Map.Entry entry2 : setEntrySet) {
                                String str = (String) entry2.getKey();
                                String str2 = (String) entry2.getValue();
                                int length2 = str.length();
                                while (true) {
                                    iMax = sb2.indexOf(str, iMax);
                                    if (-1 != iMax) {
                                        sb2.replace(iMax, iMax + length2, str2);
                                        iMax += str2.length();
                                    }
                                }
                            }
                            sb.append((CharSequence) sb2);
                        }
                        sb.append("\n");
                    }
                    String string = sb.toString();
                    if (string.contains("{{")) {
                        throw new IllegalArgumentException("Missing required template parameter");
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e) {
                        }
                    }
                    if (fileReaderFileReaderCtor != null) {
                        try {
                            fileReaderFileReaderCtor.close();
                        } catch (IOException e2) {
                        }
                    }
                    return string;
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    bufferedReader2 = bufferedReader;
                    try {
                        throw new Exception(e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                            }
                        }
                        if (fileReaderFileReaderCtor != null) {
                            try {
                                fileReaderFileReaderCtor.close();
                                throw th;
                            } catch (IOException e5) {
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileReaderFileReaderCtor != null) {
                        fileReaderFileReaderCtor.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (OutOfMemoryError e6) {
                e = e6;
                bufferedReader2 = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (OutOfMemoryError e7) {
            e = e7;
            bufferedReader2 = null;
            fileReaderFileReaderCtor = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            fileReaderFileReaderCtor = null;
        }
    }
}
