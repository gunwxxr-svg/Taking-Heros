package com.tonyodev.fetch;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.content.LocalBroadcastManager;
import com.mopub.common.Constants;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FetchFilesBridge;
import com.safedk.android.internal.partials.FetchNetworkBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.callback.FetchTask;
import com.tonyodev.fetch.exception.InvalidStatusException;
import com.tonyodev.fetch.exception.NotUsableException;
import com.tonyodev.fetch.request.Header;
import com.tonyodev.fetch.request.RequestInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class Utils {
    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static boolean safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/content/LocalBroadcastManager;->sendBroadcast(Landroid/content/Intent;)Z");
        if (p1 == null) {
            return false;
        }
        return p0.sendBroadcast(p1);
    }

    private Utils() {
    }

    static void throwIfFetchTaskNull(FetchTask fetchTask) {
        if (fetchTask == null) {
            throw new NullPointerException("FetchTask cannot be null");
        }
    }

    static void throwIfInvalidStatus(int status) {
        switch (status) {
            case -900:
            case FetchConst.STATUS_QUEUED /* 900 */:
            case FetchConst.STATUS_DOWNLOADING /* 901 */:
            case FetchConst.STATUS_PAUSED /* 902 */:
            case FetchConst.STATUS_DONE /* 903 */:
            case FetchConst.STATUS_ERROR /* 904 */:
            case FetchConst.STATUS_REMOVED /* 905 */:
                return;
            default:
                throw new InvalidStatusException(status + " is not a valid status ", -114);
        }
    }

    static boolean hasIntervalElapsed(long startTime, long stopTime, long onUpdateInterval) {
        return TimeUnit.NANOSECONDS.toMillis(stopTime - startTime) >= onUpdateInterval;
    }

    static int getProgress(long downloadedBytes, long fileSize) {
        if (fileSize < 1 || downloadedBytes < 1) {
            return 0;
        }
        if (downloadedBytes >= fileSize) {
            return 100;
        }
        return (int) ((downloadedBytes / fileSize) * 100.0d);
    }

    static String headerListToString(List<Header> headers, boolean loggingEnabled) {
        if (headers == null) {
            return "{}";
        }
        try {
            JSONObject headerObject = new JSONObject();
            for (Header header : headers) {
                headerObject.put(header.getHeader(), header.getValue());
            }
            String headerString = headerObject.toString();
            return headerString;
        } catch (JSONException e) {
            if (loggingEnabled) {
                e.printStackTrace();
            }
            return "{}";
        }
    }

    static List<Header> headerStringToList(String headers, boolean loggingEnabled) {
        List<Header> headerList = new ArrayList<>();
        try {
            JSONObject jsonObject = new JSONObject(headers);
            Iterator<String> keys = jsonObject.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                headerList.add(new Header(key, jsonObject.getString(key)));
            }
        } catch (JSONException e) {
            if (loggingEnabled) {
                e.printStackTrace();
            }
        }
        return headerList;
    }

    static boolean isOnWiFi(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = FetchNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager);
        if (activeNetworkInfo == null || !FetchNetworkBridge.networkInfoIsConnected(activeNetworkInfo)) {
            return false;
        }
        return activeNetworkInfo.getType() == 1;
    }

    static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = FetchNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager);
        return activeNetworkInfo != null && FetchNetworkBridge.networkInfoIsConnected(activeNetworkInfo);
    }

    static boolean createFileIfNotExist(String path) throws IOException, NullPointerException {
        File file = new File(path);
        if (!FetchFilesBridge.fileExists(file)) {
            boolean created = FetchFilesBridge.fileCreateNewFile(file);
            return created;
        }
        return true;
    }

    static boolean createDirIfNotExist(String path) throws NullPointerException {
        File dir = new File(path);
        if (!FetchFilesBridge.fileExists(dir)) {
            boolean created = FetchFilesBridge.fileMkdirs(dir);
            return created;
        }
        return true;
    }

    static boolean deleteFile(String filePath) {
        return FetchFilesBridge.fileDelete(new File(filePath));
    }

    static long getFileSize(String filePath) {
        return FetchFilesBridge.fileLength(new File(filePath));
    }

    static boolean fileExist(String filePath) {
        return FetchFilesBridge.fileExists(new File(filePath));
    }

    static File getFile(String filePath) {
        return new File(filePath);
    }

    static void createFileOrThrow(String filePath) throws IOException, NullPointerException {
        File file = getFile(filePath);
        boolean parentDirCreated = createDirIfNotExist(file.getParentFile().getAbsolutePath());
        boolean fileCreated = createFileIfNotExist(file.getAbsolutePath());
        if (!parentDirCreated || !fileCreated) {
            throw new IOException("File could not be created for the filePath:" + filePath);
        }
    }

    static void throwIfNotUsable(Fetch fetch) {
        if (fetch == null) {
            throw new NullPointerException("Fetch cannot be null");
        }
        if (fetch.isReleased()) {
            throw new NotUsableException("Fetch instance: " + fetch.toString() + " cannot be reused after calling its release() method.Call Fetch.getInstance() for a new instance of Fetch.", -115);
        }
    }

    static RequestInfo cursorToRequestInfo(Cursor cursor, boolean closeCursor, boolean loggingEnabled) {
        RequestInfo requestInfo = null;
        if (cursor != null) {
            try {
                try {
                    if (!cursor.isClosed() && cursor.getCount() >= 1) {
                        cursor.moveToFirst();
                        requestInfo = createRequestInfo(cursor, loggingEnabled);
                        if (cursor != null && closeCursor) {
                            cursor.close();
                        }
                        return requestInfo;
                    }
                } catch (Exception e) {
                    if (loggingEnabled) {
                        e.printStackTrace();
                    }
                    if (cursor != null && closeCursor) {
                        cursor.close();
                    }
                }
            } catch (Throwable th) {
                if (cursor != null && closeCursor) {
                    cursor.close();
                }
                throw th;
            }
        }
        if (cursor != null && closeCursor) {
            cursor.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    static List<RequestInfo> cursorToRequestInfoList(Cursor cursor, boolean closeCursor, boolean loggingEnabled) {
        List<RequestInfo> requests = new ArrayList<>();
        if (cursor != null) {
            try {
                try {
                    if (!cursor.isClosed() && cursor.getCount() >= 1) {
                        cursor.moveToFirst();
                        while (!cursor.isAfterLast()) {
                            requests.add(createRequestInfo(cursor, loggingEnabled));
                            cursor.moveToNext();
                        }
                        if (cursor != null && closeCursor) {
                            cursor.close();
                        }
                    } else if (cursor != null && closeCursor) {
                        cursor.close();
                    }
                } catch (Exception e) {
                    if (loggingEnabled) {
                        e.printStackTrace();
                    }
                    if (cursor != null && closeCursor) {
                        cursor.close();
                    }
                }
            } catch (Throwable th) {
                if (cursor != null && closeCursor) {
                    cursor.close();
                }
                throw th;
            }
        } else if (cursor != null) {
            cursor.close();
        }
        return requests;
    }

    static RequestInfo createRequestInfo(Cursor cursor, boolean loggingEnabled) {
        if (cursor == null || cursor.isClosed() || cursor.getCount() < 1) {
            return null;
        }
        long id = cursor.getLong(0);
        int status = cursor.getInt(3);
        String url = cursor.getString(1);
        String filePath = cursor.getString(2);
        int error = cursor.getInt(7);
        long fileSize = cursor.getLong(6);
        int priority = cursor.getInt(8);
        long downloadedBytes = cursor.getLong(5);
        String headers = cursor.getString(4);
        List<Header> headersList = headerStringToList(headers, loggingEnabled);
        int progress = getProgress(downloadedBytes, fileSize);
        return new RequestInfo(id, status, url, filePath, progress, downloadedBytes, fileSize, error, headersList, priority);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    static ArrayList<Bundle> cursorToQueryResultList(Cursor cursor, boolean closeCursor, boolean loggingEnabled) {
        ArrayList<Bundle> requests = new ArrayList<>();
        try {
            if (cursor != null) {
                try {
                    if (!cursor.isClosed()) {
                        cursor.moveToFirst();
                        while (!cursor.isAfterLast()) {
                            long id = cursor.getLong(0);
                            int status = cursor.getInt(3);
                            String url = cursor.getString(1);
                            String filePath = cursor.getString(2);
                            int error = cursor.getInt(7);
                            long fileSize = cursor.getLong(6);
                            int priority = cursor.getInt(8);
                            long downloadedBytes = cursor.getLong(5);
                            String headers = cursor.getString(4);
                            ArrayList<Bundle> headersList = headersToBundleList(headers, loggingEnabled);
                            int progress = getProgress(downloadedBytes, fileSize);
                            Bundle bundle = new Bundle();
                            bundle.putLong(FetchService.EXTRA_ID, id);
                            bundle.putInt(FetchService.EXTRA_STATUS, status);
                            bundle.putString(FetchService.EXTRA_URL, url);
                            bundle.putString(FetchService.EXTRA_FILE_PATH, filePath);
                            bundle.putInt(FetchService.EXTRA_ERROR, error);
                            bundle.putLong(FetchService.EXTRA_DOWNLOADED_BYTES, downloadedBytes);
                            bundle.putLong(FetchService.EXTRA_FILE_SIZE, fileSize);
                            bundle.putInt(FetchService.EXTRA_PROGRESS, progress);
                            bundle.putInt(FetchService.EXTRA_PRIORITY, priority);
                            bundle.putParcelableArrayList(FetchService.EXTRA_HEADERS, headersList);
                            requests.add(bundle);
                            cursor.moveToNext();
                        }
                        if (cursor != null && closeCursor) {
                            cursor.close();
                        }
                    } else if (cursor != null && closeCursor) {
                        cursor.close();
                    }
                } catch (Exception e) {
                    if (loggingEnabled) {
                        e.printStackTrace();
                    }
                    if (cursor != null && closeCursor) {
                        cursor.close();
                    }
                }
            } else if (cursor != null) {
                cursor.close();
            }
            return requests;
        } catch (Throwable th) {
            if (cursor != null && closeCursor) {
                cursor.close();
            }
            throw th;
        }
    }

    static long generateRequestId() {
        return System.nanoTime();
    }

    static void sendEventUpdate(LocalBroadcastManager broadcastManager, long id, int status, int progress, long downloadedBytes, long fileSize, int error) {
        if (broadcastManager != null) {
            Intent intent = new Intent(FetchService.EVENT_ACTION_UPDATE);
            safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, FetchService.EXTRA_ID, id);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, FetchService.EXTRA_STATUS, status);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, FetchService.EXTRA_PROGRESS, progress);
            safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, FetchService.EXTRA_DOWNLOADED_BYTES, downloadedBytes);
            safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, FetchService.EXTRA_FILE_SIZE, fileSize);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, FetchService.EXTRA_ERROR, error);
            safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(broadcastManager, intent);
        }
    }

    static ArrayList<Bundle> headersToBundleList(String headers, boolean loggingEnabled) {
        ArrayList<Bundle> headerList = new ArrayList<>();
        if (headers != null) {
            try {
                JSONObject jsonObject = new JSONObject(headers);
                Iterator<String> keys = jsonObject.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    Bundle bundle = new Bundle();
                    bundle.putString(FetchService.EXTRA_HEADER_NAME, key);
                    bundle.putString(FetchService.EXTRA_HEADER_VALUE, jsonObject.getString(key));
                    headerList.add(bundle);
                }
            } catch (JSONException e) {
                if (loggingEnabled) {
                    e.printStackTrace();
                }
            }
        }
        return headerList;
    }

    static String bundleListToHeaderString(List<Bundle> headers, boolean loggingEnabled) {
        if (headers == null) {
            return "{}";
        }
        JSONObject headerObject = new JSONObject();
        try {
            for (Bundle headerBundle : headers) {
                String headerName = headerBundle.getString(FetchService.EXTRA_HEADER_NAME);
                String headerValue = headerBundle.getString(FetchService.EXTRA_HEADER_VALUE);
                if (headerValue == null) {
                    headerValue = "";
                }
                if (headerName != null) {
                    headerObject.put(headerName, headerValue);
                }
            }
            String headerString = headerObject.toString();
            return headerString;
        } catch (JSONException e) {
            if (loggingEnabled) {
                e.printStackTrace();
            }
            return "{}";
        }
    }

    static boolean containsRequest(Cursor cursor, boolean closeCursor) {
        if (cursor == null || cursor.getCount() <= 0) {
            return false;
        }
        if (closeCursor) {
            cursor.close();
        }
        return true;
    }

    static void throwIfInvalidUrl(String url) {
        String scheme = Uri.parse(url).getScheme();
        if (scheme == null || (!scheme.equals(Constants.HTTP) && !scheme.equals("https"))) {
            throw new IllegalArgumentException("Can only download HTTP/HTTPS URIs: " + url);
        }
    }
}
