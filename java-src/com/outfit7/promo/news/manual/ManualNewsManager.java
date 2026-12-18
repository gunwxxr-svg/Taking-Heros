package com.outfit7.promo.news.manual;

import android.content.SharedPreferences;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsData;
import com.outfit7.promo.news.NewsManager;
import com.outfit7.promo.news.NewsPreparer;
import com.outfit7.talkingfriends.event.EventBus;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes4.dex */
public class ManualNewsManager extends NewsManager {
    private Set<String> buttonImpressions;
    private SharedPreferences prefs;
    private final String CONTEXT_OPEN_COUNT_PREF_KEY = "ManualNewsManager.Context.OpenCount";
    private final String CONTEXT_LAST_NEXT_SHOWN_CREATIVE_POSITION_PREF_KEY = "ManualNewsManager.Context.LastNextShownCreative.Position";
    private final String BUTTON_IMPRESSIONS_KEY = "ManualNewsManager.ButtonImpressions";

    public static void safedk_Assert_isTrue_92bd3c0d48f469afc2d2e31131c79a88(boolean p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
            Assert.isTrue(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
        }
    }

    @Override // com.outfit7.promo.news.NewsManager
    protected void initNewsData(JSONObject dataJ, Date dataTimestamp, boolean freshData) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, String.format("Initing news data (timestamp=%s, fresh=%b)...", dataTimestamp.toString(), Boolean.valueOf(freshData)));
        if (!freshData && getCurrentNewsContext() != null) {
            com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News data already inited (no fresh data)");
            return;
        }
        NewsData news = null;
        JSONObject jsonObject = dataJ.optJSONObject("pc");
        if (jsonObject != null) {
            news = parseNewsData(jsonObject.optJSONObject("gC"));
        }
        if (news == null) {
            clear(false);
            return;
        }
        this.prefs = getContext().getSharedPreferences("prefs", 0);
        if (freshData) {
            SharedPreferences.Editor editor = this.prefs.edit();
            editor.remove("ManualNewsManager.Context.OpenCount");
            editor.remove("ManualNewsManager.Context.LastNextShownCreative.Position");
            editor.apply();
        }
        boolean valid = validateNewsData(news);
        if (!valid) {
            clear(false);
            return;
        }
        NewsPreparer preparer = new NewsPreparer();
        preparer.setNewsData(news);
        preparer.setEventReporter(getNewsEventReporter());
        preparer.setImageHandlerPool(getImageHandlerPool());
        preparer.setCacheDirPath(getCacheDirPath());
        preparer.init();
        ManualNewsButtonsPreparer buttonsPreparer = new ManualNewsButtonsPreparer();
        buttonsPreparer.setNewsData(news);
        buttonsPreparer.setEventReporter((ManualNewsEventReporter) getNewsEventReporter());
        buttonsPreparer.setImageHandlerPool(getImageHandlerPool());
        buttonsPreparer.setCacheDirPath(getCacheDirPath());
        buttonsPreparer.init();
        ManualNewsContext context = new ManualNewsContext(news, preparer, buttonsPreparer);
        if (!freshData) {
            context.setOpenCount(this.prefs.getInt("ManualNewsManager.Context.OpenCount", 0));
            context.setLastNextShownCreativePosition(this.prefs.getInt("ManualNewsManager.Context.LastNextShownCreative.Position", 0));
            this.buttonImpressions = new HashSet(this.prefs.getStringSet("ManualNewsManager.ButtonImpressions", new HashSet(5)));
        } else if (this.buttonImpressions != null) {
            this.buttonImpressions.clear();
        }
        setCurrentNewsContext(context);
        setNewsReady(getCurrentNewsContext(), false, true);
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News data valid: " + news);
        prepareNewsCreatives(getCurrentNewsContext());
    }

    @Override // com.outfit7.promo.news.NewsManager
    public void init() {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Initing...");
        super.init();
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Done, cache: " + getCacheDirPath());
    }

    @Override // com.outfit7.promo.news.NewsManager
    public void clear(boolean force) {
        if (force) {
            SharedPreferences.Editor editor = this.prefs.edit();
            editor.remove("ManualNewsManager.Context.OpenCount");
            editor.remove("ManualNewsManager.Context.LastNextShownCreative.Position");
            editor.apply();
        }
        super.clear(force);
        EventBus.getInstance().fireEvent(-26);
    }

    @Override // com.outfit7.promo.news.NewsManager
    public void clearPrefs() {
        super.clearPrefs();
        SharedPreferences.Editor editor = this.prefs.edit();
        editor.remove("ManualNewsManager.Context.OpenCount");
        editor.remove("ManualNewsManager.Context.LastNextShownCreative.Position");
        editor.apply();
    }

    @Override // com.outfit7.promo.news.NewsManager
    protected void prepareNewsCreatives(NewsContext context) {
        super.prepareNewsCreatives(context);
        Thread thread = new Thread(new AnonymousClass1(context));
        thread.start();
    }

    /* JADX INFO: renamed from: com.outfit7.promo.news.manual.ManualNewsManager$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ NewsContext val$context;

        AnonymousClass1(NewsContext newsContext) {
            this.val$context = newsContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            ManualNewsContext mcontext = (ManualNewsContext) this.val$context;
            mcontext.getButtonsPreparer().startPreparingHandlers(new OnButtonPreparer() { // from class: com.outfit7.promo.news.manual.ManualNewsManager.1.1
                @Override // com.outfit7.promo.news.manual.OnButtonPreparer
                public void onButtonPreparerDone(final ManualNewsButtonHandler handler) {
                    Util.postOnMainThread(new Runnable() { // from class: com.outfit7.promo.news.manual.ManualNewsManager.1.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ManualNewsManager.this.onButtonDone(AnonymousClass1.this.val$context, handler);
                        }
                    });
                }
            });
        }
    }

    protected void onButtonDone(NewsContext context, ManualNewsButtonHandler handler) {
        if (handler.isDone()) {
            boolean validContext = validateNewsContext(context);
            if (validContext) {
                com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Manual-news button ready to show: " + handler);
                if (isNewsReady()) {
                    EventBus.getInstance().fireEvent(-26, handler);
                } else {
                    EventBus.getInstance().fireEvent(-26, null);
                }
            }
        }
    }

    @Override // com.outfit7.promo.news.NewsManager
    protected void onNewsReady(NewsContext context, String appStateDescription) {
        super.onNewsReady(context, appStateDescription);
        if (isNewsReady()) {
            EventBus.getInstance().fireEvent(-26, "");
        }
    }

    public boolean setContextOpenCount(ManualNewsContext context, int openCount) {
        safedk_Assert_isTrue_92bd3c0d48f469afc2d2e31131c79a88(openCount >= 0, "openCount must be >= 0");
        if (context.getOpenCount() == openCount) {
            return false;
        }
        context.setOpenCount(openCount);
        this.prefs.edit().putInt("ManualNewsManager.Context.OpenCount", openCount).apply();
        return true;
    }

    public boolean setContextLastNextShownCreativePosition(ManualNewsContext context, int lastNextShownCreativePosition) {
        safedk_Assert_isTrue_92bd3c0d48f469afc2d2e31131c79a88(lastNextShownCreativePosition >= 0, "lastNextShownCreativePosition must be >= 0");
        if (context.getLastNextShownCreativePosition() == lastNextShownCreativePosition) {
            return false;
        }
        context.setLastNextShownCreativePosition(lastNextShownCreativePosition);
        this.prefs.edit().putInt("ManualNewsManager.Context.LastNextShownCreative.Position", lastNextShownCreativePosition).apply();
        return true;
    }

    public String getPlacementsReadyStateString() {
        ManualNewsData data;
        JSONObject stateJ = new JSONObject();
        try {
            stateJ.put(Constants.ParametersKeys.READY, isNewsReady());
            ManualNewsContext context = (ManualNewsContext) getCurrentNewsContext();
            if (context != null && context.getData() != null && (data = (ManualNewsData) context.getData()) != null && data.getPlacementPolicy() != null) {
                stateJ.put("placements", data.getPlacementPolicyJSON());
            }
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Failed to prepare placements string", (Throwable) e);
        }
        return stateJ.toString();
    }

    public boolean setButtonImpression(ManualNewsButtonHandler handler) {
        if (this.buttonImpressions != null && this.buttonImpressions.contains(handler.getCreativeData().getId())) {
            return false;
        }
        if (this.buttonImpressions == null) {
            this.buttonImpressions = new HashSet(5);
        }
        this.buttonImpressions.add(handler.getCreativeData().getId());
        this.prefs.edit().putStringSet("ManualNewsManager.ButtonImpressions", this.buttonImpressions).apply();
        return true;
    }
}
