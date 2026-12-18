package com.integralads.avid.library.inmobi;

import android.os.AsyncTask;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import com.integralads.avid.library.inmobi.utils.AvidLogs;
import com.safedk.android.internal.partials.IntegralAdScienceNetworkBridge;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadAvidTask extends AsyncTask<String, Void, String> {
    private static final int BSIZE = 1024;
    private DownloadAvidTaskListener listener;

    /* JADX INFO: loaded from: classes.dex */
    public interface DownloadAvidTaskListener {
        void failedToLoadAvid();

        void onLoadAvid(String str);
    }

    public DownloadAvidTaskListener getListener() {
        return this.listener;
    }

    public void setListener(DownloadAvidTaskListener downloadAvidTaskListener) {
        this.listener = downloadAvidTaskListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00b0: MOVE (r4 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:41:0x00af */
    @Override // android.os.AsyncTask
    public String doInBackground(String... strArr) throws Throwable {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        BufferedInputStream bufferedInputStream3;
        BufferedInputStream bufferedInputStream4;
        String str = strArr[0];
        try {
            if (TextUtils.isEmpty(str)) {
                AvidLogs.e("AvidLoader: URL is empty");
                return null;
            }
            try {
                URLConnection uRLConnectionUrlOpenConnection = IntegralAdScienceNetworkBridge.urlOpenConnection(new URL(str));
                IntegralAdScienceNetworkBridge.urlConnectionConnect(uRLConnectionUrlOpenConnection);
                bufferedInputStream3 = new BufferedInputStream(IntegralAdScienceNetworkBridge.urlConnectionGetInputStream(uRLConnectionUrlOpenConnection));
                try {
                    StringWriter stringWriter = new StringWriter();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = bufferedInputStream3.read(bArr);
                        if (i == -1) {
                            String string = stringWriter.toString();
                            try {
                                bufferedInputStream3.close();
                                return string;
                            } catch (IOException e) {
                                AvidLogs.e("AvidLoader: can not close Stream", e);
                                return null;
                            }
                        }
                        stringWriter.write(new String(bArr, 0, i));
                    }
                } catch (MalformedURLException e2) {
                    bufferedInputStream4 = bufferedInputStream3;
                    try {
                        AvidLogs.e("AvidLoader: something is wrong with the URL '" + str + "'");
                        if (bufferedInputStream4 == null) {
                            return null;
                        }
                        try {
                            bufferedInputStream4.close();
                            return null;
                        } catch (IOException e3) {
                            AvidLogs.e("AvidLoader: can not close Stream", e3);
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream2 = bufferedInputStream4;
                        if (bufferedInputStream2 != null) {
                            throw th;
                        }
                        try {
                            bufferedInputStream2.close();
                            throw th;
                        } catch (IOException e4) {
                            AvidLogs.e("AvidLoader: can not close Stream", e4);
                            return null;
                        }
                    }
                } catch (IOException e5) {
                    e = e5;
                    AvidLogs.e("AvidLoader: IO error " + e.getLocalizedMessage());
                    if (bufferedInputStream3 == null) {
                        return null;
                    }
                    try {
                        bufferedInputStream3.close();
                        return null;
                    } catch (IOException e6) {
                        AvidLogs.e("AvidLoader: can not close Stream", e6);
                        return null;
                    }
                }
            } catch (MalformedURLException e7) {
                bufferedInputStream4 = null;
            } catch (IOException e8) {
                e = e8;
                bufferedInputStream3 = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream2 = null;
                if (bufferedInputStream2 != null) {
                    throw th;
                }
                bufferedInputStream2.close();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream2 = bufferedInputStream;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        if (this.listener != null) {
            if (!TextUtils.isEmpty(str)) {
                this.listener.onLoadAvid(str);
            } else {
                this.listener.failedToLoadAvid();
            }
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        if (this.listener != null) {
            this.listener.failedToLoadAvid();
        }
    }

    @VisibleForTesting
    void invokeOnPostExecute(String str) {
        onPostExecute(str);
    }

    @VisibleForTesting
    void invokeOnCancelled() {
        onCancelled();
    }
}
