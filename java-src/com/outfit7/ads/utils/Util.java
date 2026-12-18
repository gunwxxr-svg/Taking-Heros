package com.outfit7.ads.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.interfaces.O7ShowFailStatus;
import com.outfit7.ads.models.GridAdShowTimeoutPayload;
import com.outfit7.ads.utils.lifecycle.ActivityCallbacks;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class Util {
    private static final String TAG = Logger.createTag(Util.class);
    private static Map<String, Lock> dataFileLocks = new HashMap();

    public static String getMd5(String s) {
        try {
            MessageDigest algorithm = MessageDigest.getInstance(CommonMD5.TAG);
            algorithm.reset();
            algorithm.update(s.getBytes("UTF-8"));
            byte[] messageDigest = algorithm.digest();
            StringBuffer sigHex = new StringBuffer();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(b & 255);
                if (hex.length() == 1) {
                    sigHex.append('0');
                }
                sigHex.append(hex);
            }
            return sigHex.toString();
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    public static String textStreamAsString(InputStream is) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
            while (true) {
                try {
                    String str = br.readLine();
                    if (str != null) {
                        sb.append(str).append('\n');
                    } else {
                        br.close();
                        return sb.toString();
                    }
                } catch (Throwable th) {
                    br.close();
                    throw th;
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new IOException(e);
        }
    }

    public static String SHA1(String text) {
        try {
            return SHA1(text.getBytes("UTF-8"));
        } catch (Exception e) {
            return "";
        }
    }

    public static String SHA1(byte[] bytes) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] sha1Hash = md.digest(bytes);
            return convToHex(sha1Hash);
        } catch (Exception e) {
            return "";
        }
    }

    public static String convToHex(byte[] b) {
        StringBuffer sigHex = new StringBuffer();
        for (byte b2 : b) {
            String hex = Integer.toHexString(b2 & 255);
            if (hex.length() == 1) {
                sigHex.append('0');
            }
            sigHex.append(hex);
        }
        return sigHex.toString();
    }

    private static Lock initLock(String lockName) throws Throwable {
        synchronized (dataFileLocks) {
            try {
                Lock lock = dataFileLocks.get(lockName);
                if (lock == null) {
                    Lock lock2 = new ReentrantLock();
                    try {
                        dataFileLocks.put(lockName, lock2);
                        lock = lock2;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                return lock;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static String retrieveData(Context ctx, String file) throws Throwable {
        File dataFile = new File(ctx.getFilesDir(), file + ".data");
        String s = null;
        Lock lock = initLock(file);
        lock.lock();
        try {
            BufferedReader br = new BufferedReader(new FileReader(dataFile));
            try {
                s = br.readLine();
                br.close();
                lock.unlock();
            } catch (Throwable th) {
                br.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            lock.unlock();
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
        return s;
    }

    public static <T> T usePeriodicAdsOverGridAds(Context context, Class<T> cls) throws Throwable {
        long jLastModifiedData = com.outfit7.funnetworks.util.Util.lastModifiedData(context, GridManager.FILE_JSON_RESPONSE);
        Logger.debug("periodicAds", "gridLastModified = %s", (Object) Long.valueOf(jLastModifiedData));
        long jLastModifiedData2 = com.outfit7.funnetworks.util.Util.lastModifiedData(context, "periodicAdResponse");
        Logger.debug("periodicAds", "periodicLastModified = %s", (Object) Long.valueOf(jLastModifiedData2));
        if (jLastModifiedData2 <= jLastModifiedData) {
            return null;
        }
        try {
            return (T) com.outfit7.funnetworks.util.Util.JSONToObj(context, "periodicAdResponse", cls);
        } catch (IOException e) {
            return null;
        }
    }

    private static int timeToWaitForAdToShowSeconds(Context ctx) {
        try {
            GridAdShowTimeoutPayload glcp = (GridAdShowTimeoutPayload) com.outfit7.funnetworks.util.Util.JSONToObj(ctx, GridManager.FILE_JSON_RESPONSE, GridAdShowTimeoutPayload.class);
            if (glcp != null && glcp.ad != null && glcp.ad.timeToWaitForAdToShowSeconds > 0) {
                return glcp.ad.timeToWaitForAdToShowSeconds;
            }
        } catch (Exception e) {
            Logger.error(TAG, "An error occured when getting the value of timeToWaitForAdToShowSeconds", (Throwable) e);
        }
        return 3;
    }

    @Deprecated
    public static void checkIfInterstitialWillBeShown(final Activity activity, final BaseAdapter adapter) {
        if (adapter != null) {
            Logger.debug(adapter.getClass().getSimpleName(), "Checking if %s %s, was shown in %s seconds.", adapter.getAdType(), adapter.getName(), 3);
            final ActivityCallbacks activityCallbacks = ActivityCallbacks.create();
            ActivityCallbacks.register(activity, activityCallbacks);
            new Handler().postDelayed(new Runnable() { // from class: com.outfit7.ads.utils.Util.1
                @Override // java.lang.Runnable
                public void run() {
                    ActivityCallbacks.unregister(activity, activityCallbacks);
                    boolean isNewActivityStarted = activityCallbacks.isNewActivityStarted();
                    if (Logger.isDebugEnabled()) {
                        Logger.debug("checkIfInterstitialWillBeShown():" + adapter.getClass().getSimpleName(), "%s %s was shown: %s", adapter.getAdType(), adapter.getName(), Boolean.valueOf(isNewActivityStarted));
                    }
                    if (!isNewActivityStarted) {
                        activity.runOnUiThread(new Runnable() { // from class: com.outfit7.ads.utils.Util.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                adapter.setShowFailStatus(O7ShowFailStatus.TIMEOUT);
                                adapter.onAdShowFail();
                            }
                        });
                    }
                }
            }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
        }
    }
}
