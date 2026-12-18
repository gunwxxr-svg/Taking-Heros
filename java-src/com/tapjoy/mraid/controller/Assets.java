package com.tapjoy.mraid.controller;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Environment;
import android.os.StatFs;
import android.webkit.JavascriptInterface;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyFilesBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.TapjoyLog;
import com.tapjoy.internal.da;
import com.tapjoy.internal.em;
import com.tapjoy.mraid.view.MraidView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.jar.JarFile;
import org.springframework.util.ResourceUtils;

/* JADX INFO: loaded from: classes.dex */
public class Assets extends Abstract {
    private static final char[] d = null;
    private int c;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/controller/Assets;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/controller/Assets;-><clinit>()V");
            safedk_Assets_clinit_5c648a62fa902bfcd728d52180bf6a23();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/controller/Assets;-><clinit>()V");
        }
    }

    public Assets(MraidView adView, Context c) {
        super(adView, c);
        this.c = 0;
    }

    @JavascriptInterface
    public void storePictureInit(final String URI) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.b);
        builder.setMessage("Are you sure you want to save file from " + URI + " to your SD card?");
        builder.setCancelable(false);
        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() { // from class: com.tapjoy.mraid.controller.Assets.1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int id) {
                Assets.this.storePicture(URI);
            }
        });
        builder.setNegativeButton("No", (DialogInterface.OnClickListener) null);
        builder.show();
    }

    public void storePicture(String URI) {
        TapjoyLog.d("MRAID Assets", "Storing media from " + URI + " to device photo album.  Output directory: " + Environment.getExternalStorageDirectory() + " state: " + Environment.getExternalStorageState());
        this.c++;
        try {
            URL url = new URL(URI);
            String str = "MraidMedia" + this.c + DefaultSpeechAnimation.DOT_JPG;
            File file = new File(Environment.getExternalStorageDirectory().toString() + "/" + str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            TapjoyLog.d("MRAID Assets", "download beginning");
            TapjoyLog.d("MRAID Assets", "download url:" + url);
            TapjoyLog.d("MRAID Assets", "downloaded file name:" + str);
            InputStream inputStreamUrlConnectionGetInputStream = TapJoyNetworkBridge.urlConnectionGetInputStream(em.a(url));
            FileOutputStream fileOutputStreamFileOutputStreamCtor = TapJoyFilesBridge.fileOutputStreamCtor(file);
            da.a(inputStreamUrlConnectionGetInputStream, fileOutputStreamFileOutputStreamCtor);
            fileOutputStreamFileOutputStreamCtor.close();
            TapjoyLog.d("MRAID Assets", "download ready in" + ((System.currentTimeMillis() - jCurrentTimeMillis) / 1000) + " sec");
        } catch (IOException e) {
            TapjoyLog.d("MRAID Assets", "Error: " + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public String copyTextFromJarIntoAssetDir(String alias, String source) throws Throwable {
        InputStream inputStream;
        String strWriteToDisk = null;
        try {
            URL resource = Assets.class.getClassLoader().getResource(source);
            if (resource == null) {
                inputStream = this.b.getAssets().open(source);
            } else {
                String file = resource.getFile();
                if (file.startsWith("jar:")) {
                    file = file.substring(4);
                }
                if (file.startsWith(ResourceUtils.FILE_URL_PREFIX)) {
                    file = file.substring(5);
                }
                int iIndexOf = file.indexOf("!");
                if (iIndexOf > 0) {
                    file = file.substring(0, iIndexOf);
                }
                JarFile jarFile = new JarFile(file);
                inputStream = jarFile.getInputStream(jarFile.getJarEntry(source));
            }
            try {
                try {
                    strWriteToDisk = writeToDisk(inputStream, alias, false);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception e) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    TapjoyLog.e("MRAID Assets", "copyTextFromJarIntoAssetDir: " + e.toString());
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception e3) {
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e4) {
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
        return strWriteToDisk;
    }

    public void addAsset(String alias, String url) {
        InputStream inputStreamA = null;
        try {
            inputStreamA = em.a(url);
            writeToDisk(inputStreamA, alias, false);
            this.a.injectMraidJavaScript("MraidAdController.addedAsset('" + alias + "' )");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (inputStreamA != null) {
                try {
                    inputStreamA.close();
                } catch (Exception e2) {
                }
            }
        }
    }

    public int cacheRemaining() {
        StatFs statFs = new StatFs(TapJoyFilesBridge.fileGetPath(this.b.getFilesDir()));
        return statFs.getFreeBlocks() * statFs.getBlockSize();
    }

    public String writeToDisk(InputStream in, String file, boolean storeInHashedDirectory) {
        MessageDigest messageDigest;
        String str;
        FileOutputStream assetOutputString = null;
        int i = 0;
        byte[] bArr = new byte[1024];
        if (storeInHashedDirectory) {
            try {
                messageDigest = MessageDigest.getInstance(CommonMD5.TAG);
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                messageDigest = null;
            }
        } else {
            messageDigest = null;
        }
        try {
            assetOutputString = getAssetOutputString(file);
            while (true) {
                int i2 = in.read(bArr);
                if (i2 <= 0) {
                    break;
                }
                if (storeInHashedDirectory && messageDigest != null) {
                    messageDigest.update(bArr);
                }
                TapJoyFilesBridge.fileOutputStreamWrite(assetOutputString, bArr, 0, i2);
            }
            assetOutputString.flush();
            if (assetOutputString != null) {
                try {
                    assetOutputString.close();
                } catch (Exception e2) {
                }
            }
            String strA = a();
            if (!storeInHashedDirectory || messageDigest == null) {
                str = strA;
            } else {
                byte[] bArrDigest = messageDigest.digest();
                char[] cArr = new char[bArrDigest.length * 2];
                int i3 = 0;
                while (true) {
                    int i4 = i;
                    if (i4 >= bArrDigest.length) {
                        break;
                    }
                    int i5 = i3 + 1;
                    cArr[i3] = d[(bArrDigest[i4] >>> 4) & 15];
                    i3 = i5 + 1;
                    cArr[i5] = d[bArrDigest[i4] & 15];
                    i = i4 + 1;
                }
                String str2 = new String(cArr);
                File file2 = new File(strA + File.separator + file);
                TapJoyFilesBridge.fileMkdir(new File(strA + File.separator + AppleConstantsExtended.kEventSmsOpenedAd));
                File file3 = new File(strA + File.separator + AppleConstantsExtended.kEventSmsOpenedAd + File.separator + str2);
                TapJoyFilesBridge.fileMkdir(file3);
                TapJoyFilesBridge.fileRenameTo(file2, new File(file3, TapJoyFilesBridge.fileGetName(file2)));
                str = TapJoyFilesBridge.fileGetPath(file3) + File.separator;
            }
            return str + file;
        } catch (Throwable th) {
            if (assetOutputString != null) {
                try {
                    assetOutputString.close();
                } catch (Exception e3) {
                }
            }
            throw th;
        }
    }

    static void safedk_Assets_clinit_5c648a62fa902bfcd728d52180bf6a23() {
        d = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    private String a() {
        return TapJoyFilesBridge.fileGetPath(this.b.getFilesDir());
    }

    public FileOutputStream getAssetOutputString(String asset) {
        File fileA = a(b(asset));
        TapJoyFilesBridge.fileMkdirs(fileA);
        return TapJoyFilesBridge.fileOutputStreamCtor(new File(fileA, c(asset)));
    }

    public void removeAsset(String asset) {
        File fileA = a(b(asset));
        TapJoyFilesBridge.fileMkdirs(fileA);
        TapJoyFilesBridge.fileDelete(new File(fileA, c(asset)));
        this.a.injectMraidJavaScript("MraidAdController.assetRemoved('" + asset + "' )");
    }

    private File a(String str) {
        return new File(TapJoyFilesBridge.fileGetPath(this.b.getFilesDir()) + File.separator + str);
    }

    private static String b(String str) {
        if (str.lastIndexOf(File.separatorChar) < 0) {
            return "/";
        }
        return str.substring(0, str.lastIndexOf(File.separatorChar));
    }

    private static String c(String str) {
        if (str.lastIndexOf(File.separatorChar) >= 0) {
            return str.substring(str.lastIndexOf(File.separatorChar) + 1);
        }
        return str;
    }

    public String getAssetPath() {
        return "file://" + this.b.getFilesDir() + "/";
    }

    public static boolean deleteDirectory(String path) {
        if (path != null) {
            return deleteDirectory(new File(path));
        }
        return false;
    }

    public static boolean deleteDirectory(File path) {
        if (TapJoyFilesBridge.fileExists(path)) {
            File[] fileArrFileListFiles = TapJoyFilesBridge.fileListFiles(path);
            for (int i = 0; i < fileArrFileListFiles.length; i++) {
                if (fileArrFileListFiles[i].isDirectory()) {
                    deleteDirectory(fileArrFileListFiles[i]);
                } else {
                    TapJoyFilesBridge.fileDelete(fileArrFileListFiles[i]);
                }
            }
        }
        return TapJoyFilesBridge.fileDelete(path);
    }

    public void deleteOldAds() {
        deleteDirectory(new File(a() + File.separator + AppleConstantsExtended.kEventSmsOpenedAd));
    }

    @Override // com.tapjoy.mraid.controller.Abstract
    public void stopAllListeners() {
    }
}
