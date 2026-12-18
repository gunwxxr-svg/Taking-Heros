package com.outfit7.promo.news;

import android.content.Context;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandlerPool;
import com.outfit7.talkingfriends.event.EventBus;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.Date;
import org.json.JSONObject;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NewsManager implements OnDataLoad {
    protected final String TAG = getClass().getSimpleName();
    protected final String cacheDirName = "promocreatives";
    private String cacheDirPath;
    private Context context;
    private NewsContext currentNewsContext;
    private PromoCreativeImageHandlerPool imageHandlerPool;
    private boolean isNewsReady;
    private NewsDataParser newsDataParser;
    private NewsEventReporter newsEventReporter;
    private NewsGridDataProxy newsGridDataProxy;

    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    protected abstract void initNewsData(JSONObject jSONObject, Date date, boolean z);

    public void init() {
        this.cacheDirPath = createCacheDirPath();
        this.newsDataParser.addNewsDataParserCallback(this.newsEventReporter);
        this.newsDataParser.getCreativeDataParser().addCreativeDataParserCallback(this.newsEventReporter);
        if (this.newsGridDataProxy.isAppUpdate()) {
            clear(true);
        }
        if (this.newsGridDataProxy.getData() != null) {
            initNewsData(this.newsGridDataProxy.getData(), this.newsGridDataProxy.getDataTime(), this.newsGridDataProxy.isFreshData());
        }
        this.newsGridDataProxy.addOnDataLoadCallback(this);
    }

    public void clear(boolean force) {
        if (force) {
            deleteCacheDir();
        }
        this.currentNewsContext = null;
        setNewsReady(this.currentNewsContext, false, true);
    }

    public void clearPrefs() {
        deleteCacheDir();
    }

    protected String createCacheDirPath() {
        return new File(this.context.getFilesDir().getPath(), "promocreatives").getPath();
    }

    protected void deleteCacheDir() {
        try {
            Util.deleteRecursive(createCacheDirPath());
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "Cannot delete cache: '%s'", createCacheDirPath(), e);
        }
    }

    protected NewsData parseNewsData(JSONObject newsJ) {
        if (newsJ != null) {
            return this.newsDataParser.parseData(newsJ);
        }
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "No news data");
        this.newsEventReporter.onMissingNewsData();
        return null;
    }

    protected boolean validateNewsData(NewsData news) {
        int installedC = 0;
        for (int i = 0; i < news.getCreatives().size(); i++) {
            NewsCreativeData c = (NewsCreativeData) news.getCreatives().get(i);
            if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(c.getAdvertisedAppId()) && Util.isAppInstalled(this.context, c.getAdvertisedAppId())) {
                com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Advertised app '%s' is already installed ", (Object) c.getAdvertisedAppId());
                c.setIsAdvertisedAppInstalled(true);
                installedC++;
            }
        }
        if (news.getCreatives().size() != installedC) {
            return true;
        }
        com.outfit7.funnetworks.util.Logger.warning(this.TAG, "All advertised apps are already installed");
        this.newsEventReporter.onNoValidCreatives(news);
        return false;
    }

    protected void prepareNewsCreatives(NewsContext context) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Preparing news creatives...");
        this.newsEventReporter.onPrepareCreativesStart(context.getData());
        Thread thread = new Thread(new AnonymousClass1(context));
        thread.start();
    }

    /* JADX INFO: renamed from: com.outfit7.promo.news.NewsManager$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ NewsContext val$context;

        AnonymousClass1(NewsContext newsContext) {
            this.val$context = newsContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$context.getPreparer().startPreparingHandlers(new OnNewsPrepared() { // from class: com.outfit7.promo.news.NewsManager.1.1
                @Override // com.outfit7.promo.news.OnNewsPrepared
                public void onPreparerDone() {
                    Util.postOnMainThread(new Runnable() { // from class: com.outfit7.promo.news.NewsManager.1.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            NewsManager.this.onNewsDone(AnonymousClass1.this.val$context);
                        }
                    });
                }
            });
        }
    }

    protected void onNewsDone(NewsContext context) {
        boolean validContext = validateNewsContext(context);
        if (validContext) {
            if (context.getPreparer().getCreativeHandlers().size() == 0) {
                com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News not ready to show: no valid creatives: '%s'", (Object) context);
                this.newsEventReporter.onNoValidCreatives(context.getData());
            } else {
                com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News ready to show: '%s'", (Object) context);
                onNewsReady(context, null);
            }
        }
    }

    protected void onNewsReady(NewsContext context, String appStateDescription) {
        this.newsEventReporter.onNewsReady(context.getData(), appStateDescription);
        setNewsReady(context, true, true);
    }

    public boolean setNewsReady(NewsContext context, boolean ready, boolean fireEvent) {
        if (context != this.currentNewsContext || ready == this.isNewsReady) {
            return false;
        }
        this.isNewsReady = ready;
        com.outfit7.funnetworks.util.Logger.verbose(this.TAG, "News set to ready: '%s'", (Object) Boolean.valueOf(ready));
        if (fireEvent) {
            EventBus.getInstance().fireEvent(-23, Boolean.valueOf(ready));
        }
        return true;
    }

    public boolean validateNewsContext(NewsContext context) {
        if (this.currentNewsContext == null) {
            com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Old news context. No current news");
            return false;
        }
        if (context != this.currentNewsContext) {
            com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Old news context. Another news is on way");
            return false;
        }
        return true;
    }

    @Override // com.outfit7.promo.news.OnDataLoad
    public void onDataLoad(JSONObject jsonObject, Date date, boolean freshData) {
        initNewsData(jsonObject, date, freshData);
    }

    public NewsGridDataProxy getNewsGridDataProxy() {
        return this.newsGridDataProxy;
    }

    public void setNewsGridDataProxy(NewsGridDataProxy newsGridDataProxy) {
        this.newsGridDataProxy = newsGridDataProxy;
    }

    public void setNewsDataParser(NewsDataParser newsDataParser) {
        this.newsDataParser = newsDataParser;
    }

    public NewsEventReporter getNewsEventReporter() {
        return this.newsEventReporter;
    }

    public void setNewsEventReporter(NewsEventReporter newsEventReporter) {
        this.newsEventReporter = newsEventReporter;
    }

    public PromoCreativeImageHandlerPool getImageHandlerPool() {
        return this.imageHandlerPool;
    }

    public void setImageHandlerPool(PromoCreativeImageHandlerPool imageHandlerPool) {
        this.imageHandlerPool = imageHandlerPool;
    }

    public boolean isNewsReady() {
        return this.isNewsReady;
    }

    public NewsContext getCurrentNewsContext() {
        return this.currentNewsContext;
    }

    public void setCurrentNewsContext(NewsContext currentNewsContext) {
        this.currentNewsContext = currentNewsContext;
    }

    public String getCacheDirPath() {
        return this.cacheDirPath;
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }
}
