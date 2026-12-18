package com.outfit7.talkingfriends.ad;

import android.os.Handler;
import android.os.HandlerThread;
import android.support.annotation.NonNull;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.GZIPInputStream;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;
import org.springframework.util.FileCopyUtils;

/* JADX INFO: loaded from: classes2.dex */
public class S2STemplate {
    private static final String TAG = Logger.createTag(S2STemplate.class);
    private static Map<String, S2STemplate> templates = new HashMap();
    private String adProvider;
    private Handler handler;
    private HandlerThread handlerThread = new HandlerThread("s2s-template-download-q-" + hashCode());
    private int nDownloads;
    private File templateFile;
    private String type;
    private String version;

    static /* synthetic */ int access$406(S2STemplate x0) {
        int i = x0.nDownloads - 1;
        x0.nDownloads = i;
        return i;
    }

    public static S2STemplate makeS2STemplate(String type, String adProvider, String version) throws IOException {
        S2STemplate t;
        synchronized (templates) {
            t = templates.get(makeFileName(type, adProvider, version));
            if (t == null) {
                t = new S2STemplate(type, adProvider, version);
                templates.put(makeFileName(type, adProvider, version), t);
            }
        }
        return t;
    }

    S2STemplate(String type, String adProvider, String version) throws IOException {
        this.handlerThread.start();
        this.handler = new Handler(this.handlerThread.getLooper());
        this.type = type;
        this.adProvider = adProvider;
        this.version = version;
        File dir = getTemplatesDir();
        dir.mkdirs();
        if (!dir.isDirectory()) {
            throw new IOException("Couldn't create folder " + dir);
        }
        this.templateFile = new File(dir, makeFileName());
        Logger.debug("==800==", "templateFile = %s", (Object) this.templateFile);
    }

    @NonNull
    public static File getTemplatesDir() {
        return new File(AdManager.getAdManagerCallback().getActivity().getFilesDir(), "com.outfit7.s2s");
    }

    private static String makeFileName(String type, String adProvider, String version) {
        return "setup." + type + "-" + adProvider + "." + version + ".html";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String makeFileName() {
        return makeFileName(this.type, this.adProvider, this.version);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private abstract class Downloader {
        abstract void download();

        private Downloader() {
        }
    }

    private class AssetDownloader extends Downloader {
        public static void safedk_FileCopyUtils_copy_e87aec785851954f3de7e879ea5a36c9(String p0, Writer p1) throws IOException {
            com.safedk.android.utils.Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
            if (DexBridge.isSDKEnabled("org.springframework")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
                FileCopyUtils.copy(p0, p1);
                startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
            }
        }

        private AssetDownloader() {
            super();
        }

        @Override // com.outfit7.talkingfriends.ad.S2STemplate.Downloader
        void download() {
            try {
                Logger.debug("==800==", "downloading using AssetDownloader");
                String content = Util.loadAssetToString("s2s/" + S2STemplate.this.makeFileName(), AdManager.getAdManagerCallback().getActivity());
                safedk_FileCopyUtils_copy_e87aec785851954f3de7e879ea5a36c9(content, new FileWriter(S2STemplate.this.templateFile));
                Logger.debug("==800==", "Copied %s", (Object) S2STemplate.this.templateFile);
            } catch (IOException e) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class HttpDownloader extends Downloader {
        public static void safedk_FileCopyUtils_copy_e87aec785851954f3de7e879ea5a36c9(String p0, Writer p1) throws IOException {
            com.safedk.android.utils.Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
            if (DexBridge.isSDKEnabled("org.springframework")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
                FileCopyUtils.copy(p0, p1);
                startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
            }
        }

        private HttpDownloader() {
            super();
        }

        @Override // com.outfit7.talkingfriends.ad.S2STemplate.Downloader
        void download() {
            Logger.debug("==800==", "downloading using HttpDownloader");
            List<String> urls = AdManager.getAdManagerCallback().getAdManager().getS2STemplateURLs();
            if (urls != null) {
                for (String url : urls) {
                    if (download010(url)) {
                        return;
                    }
                }
            }
        }

        boolean download010(String rootURL) {
            StringBuilder url = new StringBuilder(rootURL);
            url.append(S2STemplate.this.makeFileName() + ".gz");
            HttpClient httpClient = new DefaultHttpClient();
            try {
                try {
                    HttpParams params = httpClient.getParams();
                    HttpConnectionParams.setConnectionTimeout(params, AdManager.getAdManagerCallback().getAdManager().getConnectionEstablishedTimeout());
                    HttpConnectionParams.setSoTimeout(params, AdManager.getAdManagerCallback().getAdManager().getSocketTimeout());
                    Logger.debug("==800==", "url = %s", (Object) url);
                    HttpUriRequest request = new HttpGet(url.toString());
                    HttpResponse response = httpClient.execute(request);
                    StatusLine statusLine = response.getStatusLine();
                    Logger.debug("==800==", "statusLine = %s", (Object) statusLine);
                    if (statusLine.getStatusCode() != 200) {
                        httpClient.getConnectionManager().shutdown();
                        return false;
                    }
                    HttpEntity entity = response.getEntity();
                    if (entity == null) {
                        httpClient.getConnectionManager().shutdown();
                        return false;
                    }
                    try {
                        byte[] ba = EntityUtils.toByteArray(entity);
                        if (ba == null) {
                            entity.consumeContent();
                            httpClient.getConnectionManager().shutdown();
                            return false;
                        }
                        GZIPInputStream zis = new GZIPInputStream(new ByteArrayInputStream(ba));
                        try {
                            ByteArrayOutputStream baos = new ByteArrayOutputStream();
                            try {
                                byte[] buf = new byte[16384];
                                while (true) {
                                    int nRead = zis.read(buf, 0, buf.length);
                                    if (nRead == -1) {
                                        String content = baos.toString("UTF-8");
                                        Logger.debug("==800==", "content = %s", (Object) content);
                                        safedk_FileCopyUtils_copy_e87aec785851954f3de7e879ea5a36c9(content, new FileWriter(S2STemplate.this.templateFile));
                                        Logger.debug("==800==", "Copied %s", (Object) S2STemplate.this.templateFile);
                                        baos.close();
                                        zis.close();
                                        entity.consumeContent();
                                        httpClient.getConnectionManager().shutdown();
                                        return true;
                                    }
                                    baos.write(buf, 0, nRead);
                                }
                            } catch (Throwable th) {
                                baos.close();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            zis.close();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        entity.consumeContent();
                        throw th3;
                    }
                } catch (Exception e) {
                    Logger.debug("==800==", "", (Throwable) e);
                    httpClient.getConnectionManager().shutdown();
                    return false;
                }
            } catch (Throwable th4) {
                httpClient.getConnectionManager().shutdown();
                throw th4;
            }
        }
    }

    private void download() {
        synchronized (this) {
            Logger.debug("==800==", "nDownloads = %s", (Object) Integer.valueOf(this.nDownloads));
            if (this.nDownloads > 0) {
                Logger.debug("==800==", "Not downloading");
            } else {
                this.nDownloads++;
                this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2STemplate.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.debug("==800==", "++ Downloading");
                        try {
                            S2STemplate.this.downloadUsingSelectedMethod();
                            Logger.debug("==800==", "-- Downloading");
                            synchronized (S2STemplate.this) {
                                S2STemplate.access$406(S2STemplate.this);
                            }
                        } catch (Throwable th) {
                            Logger.debug("==800==", "-- Downloading");
                            synchronized (S2STemplate.this) {
                                S2STemplate.access$406(S2STemplate.this);
                                throw th;
                            }
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadUsingSelectedMethod() {
        new HttpDownloader().download();
    }

    private void download010(final Content content) {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2STemplate.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug("==800==", "++ Downloading 010");
                try {
                    if (S2STemplate.this.templateFile.exists() && S2STemplate.this.templateFile.isFile() && !AdManager.getAdManagerCallback().isInDebugMode()) {
                        Logger.debug("==800==", "-- Downloading 010");
                        content.lock.lock();
                        try {
                            content.cond.signal();
                            return;
                        } finally {
                            content.lock.unlock();
                        }
                    }
                    Logger.debug("==800==", "++ Downloading 020");
                    S2STemplate.this.downloadUsingSelectedMethod();
                    Logger.debug("==800==", "-- Downloading 020");
                    Logger.debug("==800==", "-- Downloading 010");
                    content.lock.lock();
                    try {
                        content.cond.signal();
                    } finally {
                        content.lock.unlock();
                    }
                } catch (Throwable th) {
                    Logger.debug("==800==", "-- Downloading 010");
                    content.lock.lock();
                    try {
                        content.cond.signal();
                        throw th;
                    } finally {
                        content.lock.unlock();
                    }
                }
            }
        });
    }

    public static abstract class Content {
        private Lock lock = new ReentrantLock();
        private Condition cond = this.lock.newCondition();

        protected abstract void loaded(String str);

        protected void failed() {
        }
    }

    public void loadContent(Content content) {
        content.lock.lock();
        try {
            download010(content);
            content.cond.await();
        } catch (InterruptedException e) {
        } finally {
            content.lock.unlock();
        }
        Logger.debug("==800==", "Got the template = %s", (Object) this.templateFile);
        try {
            content.loaded(Util.textStreamAsString(new FileInputStream(this.templateFile)));
        } catch (IOException e2) {
            synchronized (this) {
                this.templateFile.delete();
                content.failed();
            }
        }
    }
}
