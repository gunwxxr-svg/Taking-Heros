package com.outfit7.funnetworks.exceptions;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v4.app.JobIntentService;
import com.applovin.sdk.AppLovinErrorCodes;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.AppConfig;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.signature.Signature;
import com.outfit7.funnetworks.signature.SignatureType;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class ExceptionSenderService extends JobIntentService {
    private static final String ERROR_REPORTING_URL_BASE = "https://apps.outfit7.com/rest/data/report/client/v1/";
    public static final String FILE_PATH = "filePath";
    public static final String FLAVOR = "flavor";
    private static final int JOB_ID = 648966;
    public static final String REPORT_TYPE = "reportType";
    private static final String TAG = ExceptionSenderService.class.getSimpleName();
    public static final String TIME_STAMP = "timeStamp";

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static void enqueueWork(String filePath, String reportType, String buildVendor, long timeStamp, Context context) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Starting sender service");
        Intent intent = new Intent();
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, FILE_PATH, filePath);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, REPORT_TYPE, reportType);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, FLAVOR, buildVendor);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, TIME_STAMP, timeStamp);
        JobIntentService.enqueueWork(context, ExceptionSenderService.class, JOB_ID, intent);
    }

    @Override // android.support.v4.app.JobIntentService
    protected void onHandleWork(@NonNull Intent intent) throws Throwable {
        if (!Util.isOnline(getApplicationContext())) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "No internet connection. Skipping sending exception");
            return;
        }
        for (String extra : Arrays.asList(FILE_PATH, REPORT_TYPE, TIME_STAMP, FLAVOR)) {
            if (!safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, extra)) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Missing '%s' extra in intent", (Object) extra);
                return;
            }
        }
        String filePath = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, FILE_PATH);
        String reportType = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, REPORT_TYPE);
        String flavor = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, FLAVOR);
        long timeStamp = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(intent, TIME_STAMP, -1L);
        String localUid = Util.loadLocalUID(getApplicationContext());
        try {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Start sending error report...");
            String signature = Signature.getSignature(SignatureType.EXCEPTION, localUid, timeStamp, getApplicationContext());
            String signature2 = Util.sha1(signature);
            String deviceType = Constants.JAVASCRIPT_INTERFACE_NAME;
            if (flavor.contains("baidu")) {
                deviceType = Constants.JAVASCRIPT_INTERFACE_NAME + "-baidu";
            } else if (flavor.contains("360")) {
                deviceType = Constants.JAVASCRIPT_INTERFACE_NAME + "-360";
            } else if (!flavor.equals("google") && !flavor.equals("gplay") && !flavor.equals("obb")) {
                deviceType = Constants.JAVASCRIPT_INTERFACE_NAME + "-" + flavor;
            }
            String URL = FunNetworks.replaceApps2Maybe(ERROR_REPORTING_URL_BASE, FunNetworks.getBaseUrl(getApplicationContext()), getApplicationContext()) + reportType + "/" + deviceType + "/?s=" + signature2 + "&ts=" + timeStamp + "&uid=" + localUid;
            com.outfit7.funnetworks.util.Logger.debug(TAG, "#sendStackTrace reportType: " + reportType + " to: " + URL);
            String payload = getStringFromFile(filePath);
            if (payload == null || payload.length() < 1) {
                TopExceptionHandler.deleteExceptionFile(filePath);
                return;
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "#sendStackTrace body/payload: " + payload);
            Map<String, String> headers = new TreeMap<>();
            headers.put("Content-Type", "application/json");
            MyHttpResponse response = RESTClient.getResponse(URL, payload, RESTClient.RequestType.POST, FunNetworks.getUserAgent(), new StringBuilder(), null, headers);
            int statusCode = response.getResponseCode();
            response.closeConnection();
            com.outfit7.funnetworks.util.Logger.debug(TAG, "#sendStackTrace HTTP statusCode: " + statusCode);
            switch (statusCode) {
                case AppLovinErrorCodes.NO_FILL /* 204 */:
                    com.outfit7.funnetworks.util.Logger.debug(TAG, "#sendStackTrace: " + reportType + " success");
                    if (AppConfig.RC) {
                        TopExceptionHandler.deleteExceptionFile(filePath);
                    }
                    break;
                default:
                    if (statusCode >= 400 && statusCode < 500) {
                        com.outfit7.funnetworks.util.Logger.error(TAG, "Wrong status code. Possible solution - check signature magic (file 'assets/signature.json')");
                        if (AppConfig.RC) {
                            TopExceptionHandler.deleteExceptionFile(filePath);
                        }
                    }
                    break;
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Finished sending reports from SenderService");
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Problem sending exception to BE", (Throwable) e);
        }
    }

    public static String getStringFromFile(String filePath) throws Throwable {
        File file = new File(filePath);
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = null;
        FileLock lock = null;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                try {
                    lock = randomAccessFile2.getChannel().lock(0L, Long.MAX_VALUE, true);
                    BufferedReader reader2 = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = reader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line).append("\n");
                        } catch (IOException e) {
                            e = e;
                            randomAccessFile = randomAccessFile2;
                            reader = reader2;
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to read file: '%s'", filePath, e);
                            if (lock != null) {
                                try {
                                    lock.release();
                                } catch (IOException e2) {
                                    com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock", (Throwable) e2);
                                }
                            }
                            if (reader != null) {
                                try {
                                    reader.close();
                                } catch (IOException e3) {
                                    com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close reader", (Throwable) e3);
                                }
                            }
                            if (randomAccessFile == null) {
                                return null;
                            }
                            try {
                                randomAccessFile.close();
                                return null;
                            } catch (IOException e4) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close file", (Throwable) e4);
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile = randomAccessFile2;
                            reader = reader2;
                            if (lock != null) {
                                try {
                                    lock.release();
                                } catch (IOException e5) {
                                    com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock", (Throwable) e5);
                                }
                            }
                            if (reader != null) {
                                try {
                                    reader.close();
                                } catch (IOException e6) {
                                    com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close reader", (Throwable) e6);
                                }
                            }
                            if (randomAccessFile == null) {
                                throw th;
                            }
                            try {
                                randomAccessFile.close();
                                throw th;
                            } catch (IOException e7) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close file", (Throwable) e7);
                                throw th;
                            }
                        }
                    }
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (IOException e8) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock", (Throwable) e8);
                        }
                    }
                    if (reader2 != null) {
                        try {
                            reader2.close();
                        } catch (IOException e9) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close reader", (Throwable) e9);
                        }
                    }
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e10) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close file", (Throwable) e10);
                        }
                    }
                    return sb.toString();
                } catch (IOException e11) {
                    e = e11;
                    randomAccessFile = randomAccessFile2;
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                }
            } catch (IOException e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
