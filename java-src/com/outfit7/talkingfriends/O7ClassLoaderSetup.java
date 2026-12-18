package com.outfit7.talkingfriends;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.zip.ZipFile;
import org.springframework.util.FileCopyUtils;

/* JADX INFO: loaded from: classes3.dex */
public class O7ClassLoaderSetup {
    private static final String CACHE = "com.outfit7.dx.ads.cache";
    private static final String JAR = "com.outfit7.dx.ads.jar";
    private static ClassLoader cl;

    public static int safedk_FileCopyUtils_copy_114a599b1720ab6f90dbc8d900f3baa7(InputStream p0, OutputStream p1) throws IOException {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/InputStream;Ljava/io/OutputStream;)I");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/InputStream;Ljava/io/OutputStream;)I");
        int iCopy = FileCopyUtils.copy(p0, p1);
        startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/InputStream;Ljava/io/OutputStream;)I");
        return iCopy;
    }

    public static void init(Context ctx) {
        try {
            try {
                setupExternalJar(ctx);
                cl = Thread.currentThread().getContextClassLoader();
                com.outfit7.funnetworks.util.Logger.debug("==400==", "+ cl = %s", (Object) cl);
                if (Build.VERSION.SDK_INT <= 10) {
                    clSetupGB(ctx);
                } else {
                    clSetup(ctx);
                }
                com.outfit7.funnetworks.util.Logger.debug("==400==", "- cl = %s", (Object) cl);
            } catch (FileNotFoundException e) {
                com.outfit7.funnetworks.util.Logger.debug("==400==", "Not using custom class loading");
            }
        } catch (Throwable e2) {
            com.outfit7.funnetworks.util.Logger.error("==400==", "", e2);
            throw new RuntimeException(e2);
        }
    }

    private static void setupExternalJar(Context ctx) throws IOException {
        AssetFileDescriptor fd = ctx.getAssets().openFd("ads.jar");
        try {
            File of = new File(ctx.getFilesDir(), JAR);
            if (of.exists() && of.length() == fd.getLength()) {
                com.outfit7.funnetworks.util.Logger.debug("==400==", "Ads.jar already up-to-date");
                fd.close();
                return;
            }
            InputStream is = fd.createInputStream();
            try {
                OutputStream os = new FileOutputStream(of);
                try {
                    safedk_FileCopyUtils_copy_114a599b1720ab6f90dbc8d900f3baa7(is, os);
                    os.close();
                    is.close();
                    fd.close();
                } catch (Throwable th) {
                    os.close();
                    throw th;
                }
            } catch (Throwable th2) {
                is.close();
                throw th2;
            }
        } catch (Throwable th3) {
            fd.close();
            throw th3;
        }
    }

    private static void clSetup(Context ctx) throws Exception {
        Object o;
        Field pathList = cl.getClass().getSuperclass().getDeclaredField("pathList");
        pathList.setAccessible(true);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "pathList = %s", (Object) pathList);
        Object pathListVal = pathList.get(cl);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "pathListVal = %s", pathListVal);
        Field dexElements = pathListVal.getClass().getDeclaredField("dexElements");
        dexElements.setAccessible(true);
        Object dexElementsVal = dexElements.get(pathListVal);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "dexElementsVal = %s", dexElementsVal);
        int l = Array.getLength(dexElementsVal);
        Object dexElementsValElt = Array.get(dexElementsVal, 0);
        Object dexElementsValNew = Array.newInstance(dexElementsValElt.getClass(), l + 1);
        Constructor<?>[] declaredConstructors = dexElementsValElt.getClass().getDeclaredConstructors();
        if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
            com.outfit7.funnetworks.util.Logger.debug("==400==", "ctors = %s", (Object) Arrays.asList(declaredConstructors));
        }
        Constructor<?> constructor = declaredConstructors[0];
        File f = new File(ctx.getFilesDir(), JAR);
        DexFile dexFile = DexFile.loadDex(f.toString(), new File(ctx.getFilesDir(), CACHE).toString(), 0);
        if (Build.VERSION.SDK_INT <= 16) {
            o = constructor.newInstance(f, new ZipFile(f), dexFile);
        } else {
            o = Build.VERSION.SDK_INT == 17 ? constructor.newInstance(f, f, dexFile) : constructor.newInstance(f, false, f, dexFile);
        }
        Array.set(dexElementsValNew, l, o);
        for (int i = 0; i < l; i++) {
            Object dexElementsValElt2 = Array.get(dexElementsVal, i);
            com.outfit7.funnetworks.util.Logger.debug("==400==", "dexElementsValElt = %s", dexElementsValElt2);
            Array.set(dexElementsValNew, i, dexElementsValElt2);
        }
        dexElements.set(pathListVal, dexElementsValNew);
    }

    private static void clSetupGB(Context ctx) throws Exception {
        File f = new File(ctx.getFilesDir(), JAR);
        Field mPaths = cl.getClass().getDeclaredField("mPaths");
        mPaths.setAccessible(true);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "mPaths = %s", (Object) mPaths);
        Object mPathsVal = mPaths.get(cl);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "mPathsVal = %s", mPathsVal);
        int l = Array.getLength(mPathsVal);
        Object mPathsValNew = Array.newInstance(Array.get(mPathsVal, 0).getClass(), l + 1);
        Array.set(mPathsValNew, l, f.toString());
        for (int i = 0; i < l; i++) {
            Object mPathsValElt = Array.get(mPathsVal, i);
            com.outfit7.funnetworks.util.Logger.debug("==400==", "mPathsValElt = %s", mPathsValElt);
            Array.set(mPathsValNew, i, mPathsValElt);
        }
        mPaths.set(cl, mPathsValNew);
        Field mFiles = cl.getClass().getDeclaredField("mFiles");
        mFiles.setAccessible(true);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "mFiles = %s", (Object) mFiles);
        Object mFilesVal = mFiles.get(cl);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "mFilesVal = %s", mFilesVal);
        int l2 = Array.getLength(mFilesVal);
        Object mFilesValNew = Array.newInstance(Array.get(mFilesVal, 0).getClass(), l2 + 1);
        Array.set(mFilesValNew, l2, f);
        for (int i2 = 0; i2 < l2; i2++) {
            Object mFilesValElt = Array.get(mFilesVal, i2);
            com.outfit7.funnetworks.util.Logger.debug("==400==", "mFilesValElt = %s", mFilesValElt);
            Array.set(mFilesValNew, i2, mFilesValElt);
        }
        mFiles.set(cl, mFilesValNew);
        Field mZips = cl.getClass().getDeclaredField("mZips");
        mZips.setAccessible(true);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "mZips = %s", (Object) mZips);
        Object mZipsVal = mZips.get(cl);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "mZipsVal = %s", mZipsVal);
        int l3 = Array.getLength(mZipsVal);
        Object mZipsValNew = Array.newInstance(Array.get(mZipsVal, 0).getClass(), l3 + 1);
        Array.set(mZipsValNew, l3, new ZipFile(f));
        for (int i3 = 0; i3 < l3; i3++) {
            Object mZipsValElt = Array.get(mZipsVal, i3);
            if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
                com.outfit7.funnetworks.util.Logger.debug("==400==", "mZipsValElt = %s", (Object) ((ZipFile) mZipsValElt).getName());
            }
            Array.set(mZipsValNew, 0, mZipsValElt);
        }
        mZips.set(cl, mZipsValNew);
        Field mDexs = cl.getClass().getDeclaredField("mDexs");
        mDexs.setAccessible(true);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "mDexs = %s", (Object) mDexs);
        Object mDexsVal = mDexs.get(cl);
        com.outfit7.funnetworks.util.Logger.debug("==400==", "mDexsVal = %s", mDexsVal);
        int l4 = Array.getLength(mDexsVal);
        Object mDexsValNew = Array.newInstance(Array.get(mDexsVal, 0).getClass(), l4 + 1);
        Array.set(mDexsValNew, l4, DexFile.loadDex(f.toString(), new File(ctx.getFilesDir(), CACHE).toString(), 0));
        for (int i4 = 0; i4 < l4; i4++) {
            Object mDexsValElt = Array.get(mDexsVal, i4);
            if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
                com.outfit7.funnetworks.util.Logger.debug("==400==", "mDexsValElt = %s", (Object) ((DexFile) mDexsValElt).getName());
            }
            Array.set(mDexsValNew, i4, mDexsValElt);
        }
        mDexs.set(cl, mDexsValNew);
    }
}
