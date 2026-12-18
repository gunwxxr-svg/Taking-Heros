package com.outfit7.promo.news.creative.image;

import android.net.Uri;
import android.os.Looper;
import com.outfit7.talkingfriends.task.HandlerTaskFeedbackWrapper;
import com.outfit7.talkingfriends.task.TaskFeedback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import org.springframework.util.Assert;
import org.springframework.util.FileCopyUtils;

/* JADX INFO: loaded from: classes3.dex */
public class PromoCreativeImageDownloader {
    protected final String TAG = getClass().getSimpleName();
    protected final String url;

    public static void safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(String p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
            Assert.hasText(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static void safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(Object p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
            Assert.notNull(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public static byte[] safedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb(InputStream p0) throws IOException {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
        byte[] bArrCopyToByteArray = FileCopyUtils.copyToByteArray(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
        return bArrCopyToByteArray;
    }

    public PromoCreativeImageDownloader(String url) {
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(url, "url must not be empty");
        this.url = url;
    }

    public void downloadDataAsync(TaskFeedback<byte[]> feedback) {
        final TaskFeedback<byte[]> feedbackWrapper;
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(feedback, "feedback must not be null");
        if (Looper.myLooper() != null) {
            feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        } else {
            feedbackWrapper = feedback;
        }
        Thread thread = new Thread(new Runnable() { // from class: com.outfit7.promo.news.creative.image.PromoCreativeImageDownloader.1
            @Override // java.lang.Runnable
            public void run() {
                PromoCreativeImageDownloader.this.downloadImage(feedbackWrapper);
            }
        });
        thread.start();
    }

    protected void downloadImage(TaskFeedback<byte[]> feedback) {
        feedback.onStart();
        Uri uri = Uri.parse(this.url).buildUpon().build();
        try {
            URL urlObject = new URL(uri.toString());
            try {
                URLConnection conn = urlObject.openConnection();
                conn.connect();
                InputStream is = conn.getInputStream();
                try {
                    byte[] data = safedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb(is);
                    is.close();
                    if (data == null) {
                        feedback.onError(new Exception("Downloaded data is null"));
                    } else {
                        feedback.onFinish(data);
                    }
                } catch (Throwable th) {
                    is.close();
                    throw th;
                }
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.debug(this.TAG, e.getMessage());
                feedback.onError(e);
            }
        } catch (MalformedURLException e2) {
            com.outfit7.funnetworks.util.Logger.debug(this.TAG, "MalformedURLException: " + this.url + "\nexception: " + e2.getMessage());
            feedback.onError(e2);
        }
    }
}
