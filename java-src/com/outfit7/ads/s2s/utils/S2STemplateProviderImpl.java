package com.outfit7.ads.s2s.utils;

import android.content.Context;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.Util;
import com.outfit7.ads.utils.preferences.AdsPreferenceUtil;
import com.outfit7.ads.utils.s2s.S2STemplateUrlsRetrieverWorkaround;
import com.outfit7.ads.utils.s2s.S2SUtil;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.GZIPInputStream;
import org.springframework.util.FileCopyUtils;

/* JADX INFO: loaded from: classes4.dex */
public class S2STemplateProviderImpl {
    private static final String TAG = Logger.createTag(S2STemplateProviderImpl.class);
    private O7AdType adType;
    private BaseAdapter adapter;
    private BaseConfig config;
    private Map<String, File> templates = new HashMap();
    private Lock templateLock = new ReentrantLock();

    public static void safedk_FileCopyUtils_copy_e87aec785851954f3de7e879ea5a36c9(String p0, Writer p1) throws IOException {
        com.safedk.android.utils.Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
            FileCopyUtils.copy(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
        }
    }

    public S2STemplateProviderImpl(BaseAdapter adapter, BaseConfig config, O7AdType adType) {
        this.config = config;
        this.adType = adType;
        this.adapter = adapter;
    }

    public void getTemplateContent(String templateName, Context context, S2STemplateProviderCallback callback, boolean isDebugMode) {
        if (templateName.endsWith(".gz")) {
            templateName = templateName.substring(0, templateName.length() - 3);
        }
        this.templateLock.lock();
        try {
            File templateFile = this.templates.get(templateName);
            if (templateFile == null) {
                try {
                    templateFile = S2SUtil.setTemplateFile(context, templateName);
                } catch (IOException e) {
                    callback.provideTemplateContent(null);
                    this.templateLock.unlock();
                    this.templateLock.unlock();
                    return;
                }
            }
            File templateFile2 = provideTemplateFile(templateName, templateFile, isDebugMode, context);
            if (templateFile2 != null) {
                this.templates.put(templateName, templateFile2);
            }
            callback.provideTemplateContent(getContentFromFile(templateFile2));
            this.templateLock.unlock();
        } catch (Exception e2) {
            this.templateLock.unlock();
        } catch (Throwable th) {
            this.templateLock.unlock();
            throw th;
        }
    }

    protected File provideTemplateFile(String templateName, File templateFile, boolean isDebugMode, Context context) {
        File diskTemplateFile = checkDiskForTemplate(templateFile);
        Logger.debug(TAG, "isDebugMode = %s", (Object) Boolean.valueOf(isDebugMode));
        if (diskTemplateFile != null && !isDebugMode) {
            return diskTemplateFile;
        }
        return downloadTemplate(templateName, templateFile, isDebugMode, context);
    }

    private File downloadTemplate(String templateName, File templateFile, boolean isDebugMode, Context context) {
        Logger.debug(TAG, "downloading template");
        List<String> urls = getS2STemplateURLs(isDebugMode, context);
        if (urls == null) {
            return null;
        }
        for (String url : urls) {
            if (this.adapter.isTimeoutCalled()) {
                return null;
            }
            File tempTemplateFile = download(url, templateName, templateFile);
            if (tempTemplateFile != null) {
                return tempTemplateFile;
            }
        }
        return null;
    }

    private String getContentFromFile(File templateFile) {
        try {
            return Util.textStreamAsString(new FileInputStream(templateFile));
        } catch (Exception e) {
            templateFile.delete();
            return null;
        }
    }

    private File checkDiskForTemplate(File templateFile) {
        if (templateFile == null || !templateFile.exists() || !templateFile.isFile()) {
            return null;
        }
        Logger.debug(TAG, "found on disk");
        return templateFile;
    }

    private File download(String rootURL, String templateName, File templateFile) {
        StringBuilder url = new StringBuilder(rootURL);
        url.append(templateName + ".gz");
        Logger.debug(TAG, "downloading template = %s", (Object) url);
        MyHttpResponse response = null;
        try {
            try {
                MyHttpResponse response2 = RESTClient.getResponse(url.toString(), null, RESTClient.RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), Integer.valueOf((int) this.config.ad.connectionEstablishedTimeoutMilliseconds), null);
                Logger.debug(TAG, "statusLine = %s", (Object) Integer.valueOf(response2.getResponseCode()));
                if (response2.getResponseCode() != 200) {
                    if (response2 == null) {
                        return null;
                    }
                    response2.closeConnection();
                    return null;
                }
                if (response2.getResponse() == null) {
                    if (response2 == null) {
                        return null;
                    }
                    response2.closeConnection();
                    return null;
                }
                GZIPInputStream zis = new GZIPInputStream(response2.getResponse());
                try {
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    try {
                        byte[] buf = new byte[16384];
                        while (true) {
                            int nRead = zis.read(buf, 0, buf.length);
                            if (nRead == -1) {
                                break;
                            }
                            baos.write(buf, 0, nRead);
                        }
                        String content = baos.toString("UTF-8");
                        Logger.debug(TAG, "content = %s", (Object) content);
                        safedk_FileCopyUtils_copy_e87aec785851954f3de7e879ea5a36c9(content, new FileWriter(templateFile));
                        Logger.debug(TAG, "Copied %s", (Object) templateFile);
                        baos.close();
                        zis.close();
                        if (response2 == null) {
                            return templateFile;
                        }
                        response2.closeConnection();
                        return templateFile;
                    } catch (Throwable th) {
                        baos.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    zis.close();
                    throw th2;
                }
            } catch (Exception e) {
                Logger.debug(TAG, "", (Throwable) e);
                if (0 != 0) {
                    response.closeConnection();
                }
                return null;
            }
        } catch (Throwable th3) {
            if (0 != 0) {
                response.closeConnection();
            }
            throw th3;
        }
    }

    private List<String> getS2STemplateURLs(boolean isDebugMode, Context context) {
        List<String> templateURLs = null;
        if (this.config != null) {
            templateURLs = S2STemplateUrlsRetrieverWorkaround.getTemplateNames(this.config, this.adType);
            if (isDebugMode) {
                if (templateURLs == null) {
                    templateURLs = new ArrayList<>();
                }
                templateURLs.add(0, "http://s2s.to-fu.co/templates/gz/android/");
                boolean useCDNS2STemplates = AdsPreferenceUtil.isAdsPreferenceChecked(context, AdsPreferenceUtil.KEY_CDN_TEMPLATE_PREFERENCES);
                if (useCDNS2STemplates) {
                    Logger.debug(TAG, "CDN template priority, useCDNS2STemplatesCheck = true");
                    templateURLs.add(0, "http://cdn.outfit7.com/s2s/templates/");
                }
            }
        }
        if (templateURLs != null) {
            return templateURLs;
        }
        List<String> templateURLs2 = new ArrayList<>();
        return templateURLs2;
    }
}
