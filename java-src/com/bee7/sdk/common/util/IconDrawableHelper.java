package com.bee7.sdk.common.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bee7.sdk.common.communication.Bee7HttpClient;
import com.safedk.android.internal.partials.Bee7FilesBridge;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class IconDrawableHelper {
    public static String md5(String s) {
        try {
            return Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.MD5, s);
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    public static synchronized byte[] readFromDisk(File thumbFile) {
        byte[] ba;
        if (Bee7FilesBridge.fileExists(thumbFile)) {
            ba = null;
            try {
                InputStream is = new BufferedInputStream(Bee7FilesBridge.fileInputStreamCtor(thumbFile));
                try {
                    ba = new byte[(int) Bee7FilesBridge.fileLength(thumbFile)];
                    int offset = 0;
                    int count = ba.length;
                    while (count != 0) {
                        int read = is.read(ba, offset, count);
                        if (read == -1) {
                            break;
                        }
                        offset += read;
                        count -= read;
                    }
                } catch (Exception e) {
                    Logger.debug(Utils.class.getSimpleName(), e, "Failed to read file {0}", thumbFile.toString());
                } finally {
                    is.close();
                }
            } catch (Exception e2) {
                Logger.debug(Utils.class.getSimpleName(), e2, "Failed to read file {0}", thumbFile.toString());
            }
        } else {
            ba = null;
        }
        return ba;
    }

    public static Bitmap makeBitmap(byte[] ba, int densityDpi, Context context) throws Throwable {
        ByteArrayInputStream is = null;
        try {
            try {
                ByteArrayInputStream is2 = new ByteArrayInputStream(ba);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPurgeable = true;
                    options.inInputShareable = true;
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    options.inDither = true;
                    Bitmap bm = BitmapFactory.decodeStream(is2, null, options);
                    float r = context.getResources().getDisplayMetrics().densityDpi / densityDpi;
                    Bitmap bm2 = Bitmap.createScaledBitmap(bm, (int) (bm.getWidth() * r), (int) (bm.getHeight() * r), true);
                    if (is2 != null) {
                        try {
                            is2.close();
                        } catch (IOException e) {
                        }
                    }
                    return bm2;
                } catch (Exception e2) {
                    ex = e2;
                    is = is2;
                    Logger.debug(IconDrawableHelper.class.getSimpleName(), ex, "Failed to make bitmap", new Object[0]);
                    if (is != null) {
                        try {
                            is.close();
                        } catch (IOException e3) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    is = is2;
                    if (is != null) {
                        try {
                            is.close();
                        } catch (IOException e4) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e5) {
                ex = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static synchronized void deleteFromDisk(File cacheDir, URL thumbLink) {
        File thumbFile = new File(cacheDir, md5(thumbLink.toString()));
        Bee7FilesBridge.fileDelete(thumbFile);
    }

    public static byte[] download(URL thumbLink) {
        Bee7HttpClient httpClient = new Bee7HttpClient();
        try {
            Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(thumbLink.toString());
            Bee7HttpClient.HttpResponse response = httpClient.execute(request);
            if (response != null && response.getStatusCode() == 200) {
                return response.getByteArray();
            }
            return null;
        } catch (Exception e) {
            try {
                Logger.debug("IconDrawableHelper", e, "Failed to download url {0}", thumbLink.toString());
                return null;
            } catch (Exception e2) {
                Logger.error("IconDrawableHelper", e2, "Failed to download url {0}", thumbLink.toString());
                return null;
            }
        }
    }

    public static synchronized void storeToDisk(File cacheDir, byte[] ba, URL thumbLink) {
        if (cacheDir != null) {
            if (Bee7FilesBridge.fileExists(cacheDir) && cacheDir.isDirectory()) {
                File thumbFile = new File(cacheDir, md5(thumbLink.toString()));
                try {
                    OutputStream os = new BufferedOutputStream(Bee7FilesBridge.fileOutputStreamCtor(thumbFile));
                    try {
                        try {
                            os.write(ba);
                            os.close();
                        } catch (Exception e) {
                            Logger.debug(IconDrawableHelper.class.getSimpleName(), e, "Failed to store {0}", thumbFile.toString());
                            os.close();
                        }
                    } catch (Throwable th) {
                        os.close();
                        throw th;
                    }
                } catch (Exception e2) {
                    Logger.debug(IconDrawableHelper.class.getSimpleName(), e2, "Failed to store {0}", thumbFile.toString());
                }
            }
        }
    }
}
