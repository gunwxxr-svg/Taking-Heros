package com.outfit7.promo.news;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes2.dex */
public class NewsContext {
    private NewsData data;
    private NewsPreparer preparer;

    public static void safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(Object p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
            Assert.notNull(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public NewsContext(NewsData data, NewsPreparer preparer) {
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(data, "data must not be null");
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(preparer, "preparer must not be null");
        this.data = data;
        this.preparer = preparer;
    }

    public String toString() {
        return "[NewsContext: Data= " + this.data + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    public NewsData getData() {
        return this.data;
    }

    public void setData(NewsData data) {
        this.data = data;
    }

    public NewsPreparer getPreparer() {
        return this.preparer;
    }
}
