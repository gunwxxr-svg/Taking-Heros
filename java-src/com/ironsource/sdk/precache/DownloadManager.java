package com.ironsource.sdk.precache;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.sdk.data.SSAFile;
import com.ironsource.sdk.utils.IronSourceSharedPrefHelper;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.ironSourceNetworkBridge;
import com.safedk.android.internal.partials.ironSourceThreadBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadManager {
    public static final String CAMPAIGNS = "campaigns";
    public static final String FILE_ALREADY_EXIST = "file_already_exist";
    protected static final String FILE_NOT_FOUND_EXCEPTION = "file not found exception";
    public static final String GLOBAL_ASSETS = "globalAssets";
    protected static final String HTTP_EMPTY_RESPONSE = "http empty response";
    protected static final String HTTP_ERROR_CODE = "http error code";
    protected static final String HTTP_NOT_FOUND = "http not found";
    protected static final String HTTP_OK = "http ok";
    protected static final String IO_EXCEPTION = "io exception";
    protected static final String MALFORMED_URL_EXCEPTION = "malformed url exception";
    static final int MESSAGE_EMPTY_URL = 1007;
    static final int MESSAGE_FILE_DOWNLOAD_FAIL = 1017;
    static final int MESSAGE_FILE_DOWNLOAD_SUCCESS = 1016;
    static final int MESSAGE_FILE_NOT_FOUND_EXCEPTION = 1018;
    static final int MESSAGE_GENERAL_HTTP_ERROR_CODE = 1011;
    static final int MESSAGE_HTTP_EMPTY_RESPONSE = 1006;
    static final int MESSAGE_HTTP_NOT_FOUND = 1005;
    static final int MESSAGE_INIT_BC_FAIL = 1014;
    static final int MESSAGE_IO_EXCEPTION = 1009;
    static final int MESSAGE_MALFORMED_URL_EXCEPTION = 1004;
    static final int MESSAGE_NUM_OF_BANNERS_TO_CACHE = 1013;
    static final int MESSAGE_NUM_OF_BANNERS_TO_INIT_SUCCESS = 1012;
    static final int MESSAGE_OUT_OF_MEMORY_EXCEPTION = 1019;
    static final int MESSAGE_SOCKET_TIMEOUT_EXCEPTION = 1008;
    static final int MESSAGE_TMP_FILE_RENAME_FAILED = 1020;
    static final int MESSAGE_URI_SYNTAX_EXCEPTION = 1010;
    static final int MESSAGE_ZERO_CAMPAIGNS_TO_INIT_SUCCESS = 1015;
    public static final String NO_DISK_SPACE = "no_disk_space";
    public static final String NO_NETWORK_CONNECTION = "no_network_connection";
    public static final int OPERATION_TIMEOUT = 5000;
    protected static final String OUT_OF_MEMORY_EXCEPTION = "out of memory exception";
    public static final String SETTINGS = "settings";
    protected static final String SOCKET_TIMEOUT_EXCEPTION = "socket timeout exception";
    public static final String STORAGE_UNAVAILABLE = "sotrage_unavailable";
    private static final String TAG = "DownloadManager";
    private static final String TEMP_DIR_FOR_FILES = "temp";
    private static final String TEMP_PREFIX_FOR_FILES = "tmp_";
    private static final String UNABLE_TO_CREATE_FOLDER = "unable_to_create_folder";
    protected static final String URI_SYNTAX_EXCEPTION = "uri syntax exception";
    public static final String UTF8_CHARSET = "UTF-8";
    private static DownloadManager mDownloadManager;
    private String mCacheRootDirectory;
    private DownloadHandler mDownloadHandler = getDownloadHandler();
    private Thread mMobileControllerThread;

    public interface OnPreCacheCompletion {
        void onFileDownloadFail(SSAFile sSAFile);

        void onFileDownloadSuccess(SSAFile sSAFile);
    }

    private DownloadManager(String cacheRootDirectory) {
        this.mCacheRootDirectory = cacheRootDirectory;
        IronSourceStorageUtils.deleteFolder(this.mCacheRootDirectory, TEMP_DIR_FOR_FILES);
        IronSourceStorageUtils.makeDir(this.mCacheRootDirectory, TEMP_DIR_FOR_FILES);
    }

    public static synchronized DownloadManager getInstance(String cacheRootDirectory) {
        if (mDownloadManager == null) {
            mDownloadManager = new DownloadManager(cacheRootDirectory);
        }
        return mDownloadManager;
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class DownloadHandler extends Handler {
        OnPreCacheCompletion mListener;

        DownloadHandler() {
        }

        void setOnPreCacheCompletion(OnPreCacheCompletion listener) {
            if (listener == null) {
                throw new IllegalArgumentException();
            }
            this.mListener = listener;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1016:
                    this.mListener.onFileDownloadSuccess((SSAFile) msg.obj);
                    break;
                case 1017:
                    this.mListener.onFileDownloadFail((SSAFile) msg.obj);
                    break;
            }
        }

        public void release() {
            this.mListener = null;
        }
    }

    DownloadHandler getDownloadHandler() {
        return new DownloadHandler();
    }

    public void setOnPreCacheCompletion(OnPreCacheCompletion listener) {
        this.mDownloadHandler.setOnPreCacheCompletion(listener);
    }

    public void release() {
        mDownloadManager = null;
        this.mDownloadHandler.release();
        this.mDownloadHandler = null;
    }

    public void downloadFile(SSAFile file) {
        Runnable worker = new SingleFileWorkerThread(file, this.mDownloadHandler, this.mCacheRootDirectory, getTempFilesDirectory());
        ironSourceThreadBridge.threadStart(new Thread(worker));
    }

    public void downloadMobileControllerFile(SSAFile file) {
        Runnable mobileControllerWorker = new SingleFileWorkerThread(file, this.mDownloadHandler, this.mCacheRootDirectory, getTempFilesDirectory());
        this.mMobileControllerThread = new Thread(mobileControllerWorker);
        ironSourceThreadBridge.threadStart(this.mMobileControllerThread);
    }

    public boolean isMobileControllerThreadLive() {
        return this.mMobileControllerThread != null && this.mMobileControllerThread.isAlive();
    }

    static class SingleFileWorkerThread implements Runnable {
        private String mCacheRootDirectory;
        private long mConnectionRetries = getConnectionRetries();
        Handler mDownloadHandler;
        private String mFile;
        private String mFileName;
        private String mPath;
        private final String mTempFilesDirectory;

        SingleFileWorkerThread(SSAFile file, Handler downloadHandler, String cacheRootDir, String tempFilesDirectory) {
            this.mFile = file.getFile();
            this.mPath = file.getPath();
            this.mFileName = guessFileName(this.mFile);
            this.mCacheRootDirectory = cacheRootDir;
            this.mDownloadHandler = downloadHandler;
            this.mTempFilesDirectory = tempFilesDirectory;
        }

        String guessFileName(String file) {
            return SDKUtils.getFileName(this.mFile);
        }

        FileWorkerThread getFileWorkerThread(String url, String directory, String fileName, long connectionRetries, String tmpFilesDirectory) {
            return new FileWorkerThread(url, directory, fileName, connectionRetries, tmpFilesDirectory);
        }

        Message getMessage() {
            return new Message();
        }

        String makeDir(String cacheRootDirectory, String directory) {
            return IronSourceStorageUtils.makeDir(cacheRootDirectory, directory);
        }

        @Override // java.lang.Runnable
        public void run() {
            SSAFile ssaFile = new SSAFile(this.mFileName, this.mPath);
            Message msg = getMessage();
            msg.obj = ssaFile;
            String folderName = makeDir(this.mCacheRootDirectory, this.mPath);
            if (folderName == null) {
                msg.what = 1017;
                ssaFile.setErrMsg(DownloadManager.UNABLE_TO_CREATE_FOLDER);
                this.mDownloadHandler.sendMessage(msg);
            }
            FileWorkerThread fileWorkerThread = getFileWorkerThread(this.mFile, folderName, ssaFile.getFile(), this.mConnectionRetries, this.mTempFilesDirectory);
            Result results = fileWorkerThread.call();
            int code = results.responseCode;
            switch (code) {
                case 200:
                    msg.what = 1016;
                    this.mDownloadHandler.sendMessage(msg);
                    break;
                case 404:
                case 1004:
                case DownloadManager.MESSAGE_HTTP_NOT_FOUND /* 1005 */:
                case 1006:
                case 1008:
                case 1009:
                case 1010:
                case 1011:
                case 1018:
                case 1019:
                    String errMsg = convertErrorCodeToMessage(code);
                    msg.what = 1017;
                    ssaFile.setErrMsg(errMsg);
                    this.mDownloadHandler.sendMessage(msg);
                    break;
            }
        }

        String convertErrorCodeToMessage(int errorCode) {
            String errMsg = "not defined message for " + errorCode;
            switch (errorCode) {
                case 404:
                case DownloadManager.MESSAGE_HTTP_NOT_FOUND /* 1005 */:
                    return DownloadManager.HTTP_NOT_FOUND;
                case 1004:
                    return DownloadManager.MALFORMED_URL_EXCEPTION;
                case 1006:
                    return DownloadManager.HTTP_EMPTY_RESPONSE;
                case 1008:
                    return DownloadManager.SOCKET_TIMEOUT_EXCEPTION;
                case 1009:
                    return DownloadManager.IO_EXCEPTION;
                case 1010:
                    return DownloadManager.URI_SYNTAX_EXCEPTION;
                case 1011:
                    return DownloadManager.HTTP_ERROR_CODE;
                case 1018:
                    return DownloadManager.FILE_NOT_FOUND_EXCEPTION;
                case 1019:
                    return DownloadManager.OUT_OF_MEMORY_EXCEPTION;
                default:
                    return errMsg;
            }
        }

        public long getConnectionRetries() {
            return Long.parseLong(IronSourceSharedPrefHelper.getSupersonicPrefHelper().getConnectionRetries());
        }
    }

    static class FileWorkerThread implements Callable<Result> {
        private long mConnectionRetries;
        private String mDirectory;
        private String mFileName;
        private String mFileUrl;
        private String mTmpFilesDirectory;

        public FileWorkerThread(String url, String directory, String fileName, long connectionRetries, String tmpFilesDirectory) {
            this.mFileUrl = url;
            this.mDirectory = directory;
            this.mFileName = fileName;
            this.mConnectionRetries = connectionRetries;
            this.mTmpFilesDirectory = tmpFilesDirectory;
        }

        int saveFile(byte[] data, String destFileName) throws Exception {
            return IronSourceStorageUtils.saveFile(data, destFileName);
        }

        boolean renameFile(String fromName, String toName) throws Exception {
            return IronSourceStorageUtils.renameFile(fromName, toName);
        }

        byte[] getBytes(InputStream in) throws IOException {
            return DownloadManager.getBytes(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Result call() {
            int responseCode;
            Result results = null;
            if (this.mConnectionRetries == 0) {
                this.mConnectionRetries = 1L;
            }
            for (int tryIndex = 0; tryIndex < this.mConnectionRetries && ((responseCode = (results = downloadContent(this.mFileUrl, tryIndex)).responseCode) == 1008 || responseCode == 1009); tryIndex++) {
                try {
                } catch (FileNotFoundException e) {
                    results.responseCode = 1018;
                } catch (Error err) {
                    if (!TextUtils.isEmpty(err.getMessage())) {
                        Logger.i(DownloadManager.TAG, err.getMessage());
                    }
                    results.responseCode = 1019;
                } catch (Exception e2) {
                    if (!TextUtils.isEmpty(e2.getMessage())) {
                        Logger.i(DownloadManager.TAG, e2.getMessage());
                    }
                    results.responseCode = 1009;
                }
            }
            if (results != null && results.body != null) {
                String origFileName = this.mDirectory + File.separator + this.mFileName;
                String tmpFileName = this.mTmpFilesDirectory + File.separator + DownloadManager.TEMP_PREFIX_FOR_FILES + this.mFileName;
                int totalBytesRead = saveFile(results.body, tmpFileName);
                if (totalBytesRead == 0) {
                    results.responseCode = 1006;
                } else if (!renameFile(tmpFileName, origFileName)) {
                    results.responseCode = 1020;
                }
            }
            return results;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x0135 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:50:0x00da A[ExcHandler: FileNotFoundException -> 0x00da, PHI: r1 r4
          0x00da: PHI (r1v4 'connection' java.net.HttpURLConnection) = (r1v0 'connection' java.net.HttpURLConnection), (r1v8 'connection' java.net.HttpURLConnection) binds: [B:98:0x0017, B:109:?] A[DONT_GENERATE, DONT_INLINE]
          0x00da: PHI (r4v4 'is' java.io.InputStream) = (r4v0 'is' java.io.InputStream), (r4v8 'is' java.io.InputStream) binds: [B:98:0x0017, B:109:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:55:0x00e4 A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:59:0x00f2 A[ExcHandler: Exception -> 0x00f2, PHI: r1 r4
          0x00f2: PHI (r1v1 'connection' java.net.HttpURLConnection) = (r1v0 'connection' java.net.HttpURLConnection), (r1v8 'connection' java.net.HttpURLConnection) binds: [B:98:0x0017, B:109:?] A[DONT_GENERATE, DONT_INLINE]
          0x00f2: PHI (r4v1 'is' java.io.InputStream) = (r4v0 'is' java.io.InputStream), (r4v8 'is' java.io.InputStream) binds: [B:98:0x0017, B:109:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:62:0x00fd A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #4 {all -> 0x0148, Exception -> 0x00f2, Error -> 0x011d, Exception -> 0x00f2, FileNotFoundException -> 0x00da, Error -> 0x011d, MalformedURLException -> 0x008d, FileNotFoundException -> 0x00da, SocketTimeoutException -> 0x00c2, URISyntaxException -> 0x00aa, Exception -> 0x00f2, blocks: (B:7:0x0017, B:19:0x0082, B:13:0x0047, B:60:0x00f3, B:62:0x00fd, B:73:0x0120, B:75:0x012a), top: B:98:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x010f A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:71:0x011d A[ExcHandler: Error -> 0x011d, PHI: r1 r4
          0x011d: PHI (r1v6 'connection' java.net.HttpURLConnection) = (r1v0 'connection' java.net.HttpURLConnection), (r1v8 'connection' java.net.HttpURLConnection) binds: [B:98:0x0017, B:109:?] A[DONT_GENERATE, DONT_INLINE]
          0x011d: PHI (r4v6 'is' java.io.InputStream) = (r4v0 'is' java.io.InputStream), (r4v8 'is' java.io.InputStream) binds: [B:98:0x0017, B:109:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:75:0x012a A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #4 {all -> 0x0148, Exception -> 0x00f2, Error -> 0x011d, Exception -> 0x00f2, FileNotFoundException -> 0x00da, Error -> 0x011d, MalformedURLException -> 0x008d, FileNotFoundException -> 0x00da, SocketTimeoutException -> 0x00c2, URISyntaxException -> 0x00aa, Exception -> 0x00f2, blocks: (B:7:0x0017, B:19:0x0082, B:13:0x0047, B:60:0x00f3, B:62:0x00fd, B:73:0x0120, B:75:0x012a), top: B:98:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x013a A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:94:0x010a A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:99:0x00df A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        Result downloadContent(String url, int tryNumber) {
            Result results = new Result();
            HttpURLConnection connection = null;
            int responseCode = 0;
            if (TextUtils.isEmpty(url)) {
                results.url = url;
                results.responseCode = 1007;
            } else {
                InputStream is = null;
                try {
                    URL mUrl = new URL(url);
                    mUrl.toURI();
                    connection = (HttpURLConnection) ironSourceNetworkBridge.urlOpenConnection(mUrl);
                    connection.setRequestMethod(Values.GET);
                    connection.setConnectTimeout(5000);
                    connection.setReadTimeout(5000);
                    ironSourceNetworkBridge.urlConnectionConnect(connection);
                    responseCode = ironSourceNetworkBridge.httpUrlConnectionGetResponseCode(connection);
                    if (responseCode < 200 || responseCode >= 400) {
                        responseCode = 1011;
                    } else {
                        is = ironSourceNetworkBridge.urlConnectionGetInputStream(connection);
                        results.body = getBytes(is);
                    }
                    if (responseCode != 200) {
                        Logger.i(DownloadManager.TAG, " RESPONSE CODE: " + responseCode + " URL: " + url + " ATTEMPT: " + tryNumber);
                    }
                } catch (Exception e) {
                    if (!TextUtils.isEmpty(e.getMessage())) {
                        Logger.i(DownloadManager.TAG, e.getMessage());
                    }
                    responseCode = 1009;
                } catch (Error err) {
                    responseCode = 1019;
                    if (!TextUtils.isEmpty(err.getMessage())) {
                        Logger.i(DownloadManager.TAG, err.getMessage());
                    }
                } catch (FileNotFoundException e2) {
                    responseCode = 1018;
                } catch (MalformedURLException e3) {
                    responseCode = 1004;
                } catch (SocketTimeoutException e4) {
                    responseCode = 1008;
                } catch (URISyntaxException e5) {
                    responseCode = 1010;
                } finally {
                    if (is != null) {
                        try {
                            is.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (connection != null) {
                        ironSourceNetworkBridge.httpUrlConnectionDisconnect(connection);
                    }
                    results.url = url;
                    results.responseCode = responseCode;
                }
            }
            return results;
        }
    }

    String getTempFilesDirectory() {
        return this.mCacheRootDirectory + File.separator + TEMP_DIR_FOR_FILES;
    }

    static byte[] getBytes(InputStream in) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] data = new byte[8192];
        while (true) {
            int bytesRead = in.read(data, 0, data.length);
            if (bytesRead != -1) {
                buffer.write(data, 0, bytesRead);
            } else {
                buffer.flush();
                return buffer.toByteArray();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Result {
        byte[] body;
        int responseCode;
        public String url;

        Result() {
        }
    }
}
