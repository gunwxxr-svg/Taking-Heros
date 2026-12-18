package com.ironsource.sdk.utils;

import android.content.Context;
import com.ironsource.environment.DeviceStatus;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.data.SSAEnums;
import com.ironsource.sdk.data.SSAFile;
import com.safedk.android.internal.partials.ironSourceFilesBridge;
import com.safedk.android.internal.partials.ironSourceThreadBridge;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class IronSourceStorageUtils {
    private static final String SSA_DIRECTORY_NAME = "supersonicads";

    public static String initializeCacheDirectory(Context context) {
        createRootDirectory(context);
        String result = refreshRootDirectory(context);
        return result;
    }

    private static String refreshRootDirectory(Context context) {
        String storedVerison = IronSourceSharedPrefHelper.getSupersonicPrefHelper().getCurrentSDKVersion();
        String sdkVer = DeviceProperties.getSupersonicSdkVersion();
        if (!storedVerison.equalsIgnoreCase(sdkVer)) {
            IronSourceSharedPrefHelper.getSupersonicPrefHelper().setCurrentSDKVersion(sdkVer);
            File cacheDir = DeviceStatus.getExternalCacheDir(context);
            if (cacheDir != null) {
                deleteAllFiles(cacheDir.getAbsolutePath() + File.separator + SSA_DIRECTORY_NAME + File.separator);
            }
            deleteAllFiles(DeviceStatus.getInternalCacheDirPath(context) + File.separator + SSA_DIRECTORY_NAME + File.separator);
            String cacheDirectoryPath = createRootDirectory(context);
            return cacheDirectoryPath;
        }
        String cacheDirectoryPath2 = ironSourceFilesBridge.fileGetPath(getDiskCacheDir(context, SSA_DIRECTORY_NAME));
        return cacheDirectoryPath2;
    }

    private static void deleteAllFiles(String path) {
        File root = new File(path);
        File[] files = ironSourceFilesBridge.fileListFiles(root);
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    deleteAllFiles(file.getAbsolutePath());
                    ironSourceFilesBridge.fileDelete(file);
                } else {
                    ironSourceFilesBridge.fileDelete(file);
                }
            }
        }
    }

    private static File getDiskCacheDir(Context context, String cacheDirName) {
        if (SDKUtils.isExternalStorageAvailable()) {
            File externalCacheDir = DeviceStatus.getExternalCacheDir(context);
            if (externalCacheDir != null) {
                String cachePath = ironSourceFilesBridge.fileGetPath(externalCacheDir);
                return new File(cachePath + File.separator + cacheDirName);
            }
            String cachePath2 = DeviceStatus.getInternalCacheDirPath(context);
            return new File(cachePath2 + File.separator + cacheDirName);
        }
        String cachePath3 = DeviceStatus.getInternalCacheDirPath(context);
        return new File(cachePath3 + File.separator + cacheDirName);
    }

    private static String createRootDirectory(Context context) {
        File rootDirectory = getDiskCacheDir(context, SSA_DIRECTORY_NAME);
        if (!ironSourceFilesBridge.fileExists(rootDirectory)) {
            ironSourceFilesBridge.fileMkdir(rootDirectory);
        }
        return ironSourceFilesBridge.fileGetPath(rootDirectory);
    }

    public static String makeDir(String cacheRootDirectory, String directory) {
        File dir = new File(cacheRootDirectory, directory);
        if (!ironSourceFilesBridge.fileExists(dir)) {
            boolean isCreated = ironSourceFilesBridge.fileMkdirs(dir);
            if (!isCreated) {
                return null;
            }
        }
        return ironSourceFilesBridge.fileGetPath(dir);
    }

    public static synchronized boolean deleteFile(String rootCacheDir, String filePath, String fileName) {
        File[] files;
        boolean zFileDelete = false;
        synchronized (IronSourceStorageUtils.class) {
            File dir = new File(rootCacheDir, filePath);
            if (ironSourceFilesBridge.fileExists(dir) && (files = ironSourceFilesBridge.fileListFiles(dir)) != null) {
                for (File entry : files) {
                    if (entry.isFile() && ironSourceFilesBridge.fileGetName(entry).equalsIgnoreCase(fileName)) {
                        zFileDelete = ironSourceFilesBridge.fileDelete(entry);
                        break;
                    }
                }
            }
        }
        return zFileDelete;
    }

    public static synchronized boolean isFileCached(String rootDirPath, SSAFile ssaFile) {
        boolean z = false;
        synchronized (IronSourceStorageUtils.class) {
            File dir = new File(rootDirPath, ssaFile.getPath());
            if (ironSourceFilesBridge.fileListFiles(dir) != null) {
                for (File entry : ironSourceFilesBridge.fileListFiles(dir)) {
                    if (entry.isFile() && ironSourceFilesBridge.fileGetName(entry).equalsIgnoreCase(SDKUtils.getFileName(ssaFile.getFile()))) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    public static boolean isPathExist(String cachRootPath, String path) {
        File file = new File(cachRootPath, path);
        return ironSourceFilesBridge.fileExists(file);
    }

    public static synchronized boolean deleteFolder(String cacheRootDir, String path) {
        File folder;
        folder = new File(cacheRootDir, path);
        return deleteFolderContentRecursive(folder) && ironSourceFilesBridge.fileDelete(folder);
    }

    private static boolean deleteFolderContentRecursive(File dir) {
        File[] files = ironSourceFilesBridge.fileListFiles(dir);
        boolean success = true;
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    success &= deleteFolderContentRecursive(file);
                }
                if (!ironSourceFilesBridge.fileDelete(file)) {
                    success = false;
                }
            }
        }
        return success;
    }

    public static String getCachedFilesMap(String cacheRootPath, String path) {
        JSONObject jsnObj = buildFilesMap(cacheRootPath, path);
        try {
            jsnObj.put("path", path);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jsnObj.toString();
    }

    private static JSONObject buildFilesMap(String cacheRootPath, String path) {
        File dir = new File(cacheRootPath, path);
        JSONObject jsnObj = new JSONObject();
        File[] fileList = ironSourceFilesBridge.fileListFiles(dir);
        if (fileList != null) {
            for (File entry : fileList) {
                try {
                    Object obj = looping(entry);
                    if (obj instanceof JSONArray) {
                        jsnObj.put("files", looping(entry));
                    } else if (obj instanceof JSONObject) {
                        jsnObj.put(ironSourceFilesBridge.fileGetName(entry), looping(entry));
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), Constants.NATIVE_EXCEPTION_BASE_URL + e.getStackTrace()[0].getMethodName());
                }
            }
        }
        return jsnObj;
    }

    private static Object looping(File file) {
        String lastUpdate;
        JSONObject arr = new JSONObject();
        JSONArray tempArr = new JSONArray();
        try {
            if (file.isFile()) {
                tempArr.put(ironSourceFilesBridge.fileGetName(file));
                return tempArr;
            }
            for (File fileEntry : ironSourceFilesBridge.fileListFiles(file)) {
                if (fileEntry.isDirectory()) {
                    arr.put(ironSourceFilesBridge.fileGetName(fileEntry), looping(fileEntry));
                } else {
                    tempArr.put(ironSourceFilesBridge.fileGetName(fileEntry));
                    arr.put("files", tempArr);
                }
            }
            if (file.isDirectory() && (lastUpdate = IronSourceSharedPrefHelper.getSupersonicPrefHelper().getCampaignLastUpdate(ironSourceFilesBridge.fileGetName(file))) != null) {
                arr.put("lastUpdateTime", lastUpdate);
            }
            String product = ironSourceFilesBridge.fileGetName(file).toLowerCase();
            SSAEnums.ProductType type = null;
            if (product.startsWith(SSAEnums.ProductType.RewardedVideo.toString().toLowerCase())) {
                type = SSAEnums.ProductType.RewardedVideo;
            } else if (product.startsWith(SSAEnums.ProductType.OfferWall.toString().toLowerCase())) {
                type = SSAEnums.ProductType.OfferWall;
            } else if (product.startsWith(SSAEnums.ProductType.Interstitial.toString().toLowerCase())) {
                type = SSAEnums.ProductType.Interstitial;
            }
            if (type != null) {
                arr.put(SDKUtils.encodeString(Constants.RequestParameters.APPLICATION_USER_ID), SDKUtils.encodeString(IronSourceSharedPrefHelper.getSupersonicPrefHelper().getUniqueId(type)));
                arr.put(SDKUtils.encodeString(Constants.RequestParameters.APPLICATION_KEY), SDKUtils.encodeString(IronSourceSharedPrefHelper.getSupersonicPrefHelper().getApplicationKey(type)));
            }
            return arr;
        } catch (JSONException e) {
            e.printStackTrace();
            ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), Constants.NATIVE_EXCEPTION_BASE_URL + e.getStackTrace()[0].getMethodName());
        }
    }

    public static boolean renameFile(String fromName, String toName) throws Exception {
        File srcFile = new File(fromName);
        File destFile = new File(toName);
        return ironSourceFilesBridge.fileRenameTo(srcFile, destFile);
    }

    public static int saveFile(byte[] data, String destFileName) throws Exception {
        int totalBytesRead = 0;
        File tmpOutputFile = new File(destFileName);
        FileOutputStream fos = ironSourceFilesBridge.fileOutputStreamCtor(tmpOutputFile);
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        try {
            byte[] buffer = new byte[102400];
            while (true) {
                int bytesRead = bais.read(buffer);
                if (bytesRead != -1) {
                    ironSourceFilesBridge.fileOutputStreamWrite(fos, buffer, 0, bytesRead);
                    totalBytesRead += bytesRead;
                } else {
                    fos.close();
                    bais.close();
                    return totalBytesRead;
                }
            }
        } catch (Throwable th) {
            fos.close();
            bais.close();
            throw th;
        }
    }
}
