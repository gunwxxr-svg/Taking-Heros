package com.safedk.android.utils;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final String a = c.class.getSimpleName();

    /* JADX WARN: Code duplicated, block: B:22:0x0083 A[Catch: Throwable -> 0x003f, IOException -> 0x0087, TRY_LEAVE, TryCatch #1 {IOException -> 0x0087, blocks: (B:20:0x007e, B:22:0x0083), top: B:45:0x007e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab A[Catch: Throwable -> 0x003f, IOException -> 0x00af, TRY_LEAVE, TryCatch #7 {IOException -> 0x00af, blocks: (B:30:0x00a6, B:32:0x00ab), top: B:52:0x00a6, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0021 A[Catch: IOException -> 0x0025, Throwable -> 0x003f, TRY_LEAVE, TryCatch #3 {IOException -> 0x0025, blocks: (B:7:0x001c, B:9:0x0021), top: B:48:0x001c, outer: #2 }] */
    public static String a(Object obj) {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        String strEncodeToString = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        try {
                            objectOutputStream.writeObject(obj);
                            objectOutputStream.flush();
                            strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                } catch (IOException e) {
                                    Logger.e(a, "failed during closing serialization streams with object: " + obj, e);
                                }
                            } else if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                        } catch (IOException e2) {
                            e = e2;
                            Logger.e(a, "failed during serialization object: " + obj, e);
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                } catch (IOException e3) {
                                    Logger.e(a, "failed during closing serialization streams with object: " + obj, e3);
                                }
                            } else if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (objectOutputStream != null) {
                            try {
                                objectOutputStream.close();
                            } catch (IOException e4) {
                                Logger.e(a, "failed during closing serialization streams with object: " + obj, e4);
                                throw th;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    objectOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = null;
                    if (objectOutputStream != null) {
                        objectOutputStream.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                Logger.e(a, "failed during serializing object: " + obj, th3);
                new com.safedk.android.analytics.a.c().b(th3);
            }
        } catch (IOException e6) {
            e = e6;
            objectOutputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            objectOutputStream = null;
            byteArrayOutputStream = null;
        }
        return strEncodeToString;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[Catch: IOException -> 0x0035, TRY_LEAVE, TryCatch #1 {IOException -> 0x0035, blocks: (B:16:0x002c, B:18:0x0031), top: B:28:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:9:0x001b A[Catch: IOException -> 0x001f, TRY_LEAVE, TryCatch #3 {IOException -> 0x001f, blocks: (B:7:0x0016, B:9:0x001b), top: B:32:0x0016 }] */
    public static Object a(String str) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        ObjectInputStream objectInputStream = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 2));
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream2.readObject();
                    if (objectInputStream2 != null) {
                        try {
                            objectInputStream2.close();
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        } catch (IOException e) {
                            Logger.e(a, "failed while closing serialization stream", e);
                        }
                    } else if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    return object;
                } catch (Throwable th) {
                    th = th;
                    objectInputStream = objectInputStream2;
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        } catch (IOException e2) {
                            Logger.e(a, "failed while closing serialization stream", e2);
                            throw th;
                        }
                    } else if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
        }
    }
}
