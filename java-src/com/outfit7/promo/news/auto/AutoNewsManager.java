package com.outfit7.promo.news.auto;

import android.content.SharedPreferences;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsData;
import com.outfit7.promo.news.NewsHelper;
import com.outfit7.promo.news.NewsManager;
import com.outfit7.promo.news.NewsPreparer;
import com.outfit7.talkingfriends.event.EventBus;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AutoNewsManager extends NewsManager {
    private boolean clearNewsShown;
    private boolean isNewsPending;
    private int lastNewsShownSessionId;
    private Date lastNewsShownTime;
    private SharedPreferences prefs;
    private NewsContext sessionNewsReadyContext;
    private final String NEWS_SHOWN_PREF_KEY = "AutoNewsManager.News.Shown";
    private final String NEWS_LAST_SHOWN_SESSION_ID_PREF_KEY = "AutoNewsManager.News.LastShownSessionId";
    private final String NEWS_LAST_SHOWN_TIME_PREF_KEY = "AutoNewsManager.News.LastShownTime";

    @Override // com.outfit7.promo.news.NewsManager
    public void init() {
        Logger.debug(this.TAG, "Initing...");
        this.prefs = getContext().getSharedPreferences("prefs", 0);
        resetNewsShown();
        this.lastNewsShownSessionId = this.prefs.getInt("AutoNewsManager.News.LastShownSessionId", 0);
        this.lastNewsShownTime = new Date(this.prefs.getLong("AutoNewsManager.News.LastShownTime", new Date(0L).getTime()));
        setNewsPending(getCurrentNewsContext(), true, true);
        super.init();
        Logger.debug(this.TAG, String.format("Done, cache=%s, lastShownSessionId=%d, lastShownTime=%s", getCacheDirPath(), Integer.valueOf(this.lastNewsShownSessionId), this.lastNewsShownTime));
    }

    @Override // com.outfit7.promo.news.NewsManager
    protected void initNewsData(JSONObject dataJ, Date dataTimestamp, boolean freshData) {
        Logger.debug(this.TAG, String.format("Initing news data (timestamp=%s, fresh=%b)...", dataTimestamp, Boolean.valueOf(freshData)));
        if (!freshData && getCurrentNewsContext() != null) {
            Logger.debug(this.TAG, "News data already inited (no fresh data)");
            return;
        }
        boolean shown = checkAndHandleNewsAlreadyShown(freshData);
        if (shown) {
            clear(false);
            return;
        }
        NewsData news = null;
        JSONObject jsonObject = dataJ.optJSONObject("pc");
        if (jsonObject != null) {
            news = parseNewsData(jsonObject.optJSONObject("nC"));
        }
        if (news == null) {
            clear(false);
            return;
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
        setCurrentNewsContext(new NewsContext(news, preparer));
        setNewsReady(getCurrentNewsContext(), false, true);
        setNewsPending(getCurrentNewsContext(), true, true);
        Logger.debug(this.TAG, "News data valid: " + news);
        prepareNewsCreatives(getCurrentNewsContext());
    }

    @Override // com.outfit7.promo.news.NewsManager
    public void clear(boolean force) {
        if (force) {
            this.lastNewsShownSessionId = 0;
            this.lastNewsShownTime = new Date(0L);
            SharedPreferences.Editor editor = this.prefs.edit();
            editor.remove("AutoNewsManager.News.Shown");
            editor.remove("AutoNewsManager.News.LastShownSessionId");
            editor.remove("AutoNewsManager.News.LastShownTime");
            editor.apply();
        }
        super.clear(force);
        this.sessionNewsReadyContext = null;
        setNewsPending(getCurrentNewsContext(), false, true);
    }

    @Override // com.outfit7.promo.news.NewsManager
    public void clearPrefs() {
        super.clearPrefs();
        SharedPreferences.Editor editor = this.prefs.edit();
        editor.remove("AutoNewsManager.News.Shown");
        editor.remove("AutoNewsManager.News.LastShownSessionId");
        editor.remove("AutoNewsManager.News.LastShownTime");
        editor.apply();
    }

    public void onNewSession() {
        if (this.sessionNewsReadyContext != null) {
            onNewsReady(this.sessionNewsReadyContext, null);
        }
    }

    private boolean checkAndHandleNewsAlreadyShown(boolean freshData) {
        if (!this.prefs.getBoolean("AutoNewsManager.News.Shown", false)) {
            return false;
        }
        if (freshData || 0 != 0) {
            SharedPreferences.Editor editor = this.prefs.edit();
            editor.remove("AutoNewsManager.News.Shown");
            editor.apply();
            return false;
        }
        Logger.debug(this.TAG, "This news has already been shown");
        ((AutoNewsEventReporter) getNewsEventReporter()).onNewsAlreadyShown();
        return true;
    }

    private boolean setNewsLastShownSessionId(int sessionId) {
        if (sessionId == this.lastNewsShownSessionId) {
            return false;
        }
        this.lastNewsShownSessionId = sessionId;
        this.prefs.edit().putInt("AutoNewsManager.News.LastShownSessionId", this.lastNewsShownSessionId).apply();
        Logger.verbose(this.TAG, "Last news shown session ID set to: " + sessionId);
        return true;
    }

    @Override // com.outfit7.promo.news.NewsManager
    protected void onNewsDone(NewsContext context) {
        setNewsPending(context, false, true);
        super.onNewsDone(context);
    }

    @Override // com.outfit7.promo.news.NewsManager
    protected void onNewsReady(NewsContext context, String appStateDescription) {
        getNewsEventReporter().onNewsReady(context.getData(), appStateDescription);
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(NewsHelper.NEWS_SESSION_PREF_KEY, 0);
        int sessionId = sharedPreferences.getInt(NewsHelper.NEWS_SESSION_ID_KEY, 0);
        if (sessionId == this.lastNewsShownSessionId) {
            this.sessionNewsReadyContext = context;
            boolean firstSession = this.lastNewsShownSessionId == 0;
            String str = this.TAG;
            Object[] objArr = new Object[2];
            objArr[0] = firstSession ? "first" : "same";
            objArr[1] = Integer.valueOf(this.lastNewsShownSessionId);
            Logger.info(str, String.format("Cannot set news to ready on %s session (ID=%d)", objArr));
            getNewsEventReporter().onShowSkip(context, firstSession ? "first-session" : "same-session", false);
            return;
        }
        this.sessionNewsReadyContext = null;
        setNewsReady(context, true, true);
    }

    private boolean setNewsPending(NewsContext context, boolean pending, boolean fireEvent) {
        if (context != getCurrentNewsContext() || pending == this.isNewsPending) {
            return false;
        }
        this.isNewsPending = pending;
        Logger.verbose(this.TAG, "News set to pending: " + pending);
        if (fireEvent) {
            EventBus.getInstance().fireEvent(-24, Boolean.valueOf(pending));
        }
        return true;
    }

    public boolean setNewsShown(NewsContext context, boolean shown) {
        if (shown) {
            SharedPreferences sharedPreferences = getContext().getSharedPreferences(NewsHelper.NEWS_SESSION_PREF_KEY, 0);
            int sessionId = sharedPreferences.getInt(NewsHelper.NEWS_SESSION_ID_KEY, 0);
            setNewsLastShownSessionId(sessionId);
        }
        if (context != getCurrentNewsContext()) {
            return false;
        }
        this.prefs.edit().putBoolean("AutoNewsManager.News.Shown", shown).apply();
        Logger.verbose(this.TAG, "News set as shown: " + shown);
        return true;
    }

    public boolean setLastNewsShownTime(Date time) {
        getNewsGridDataProxy().updateNewsTimestamp(time);
        if (time.before(this.lastNewsShownTime) || time.equals(this.lastNewsShownTime)) {
            return false;
        }
        this.lastNewsShownTime = time;
        this.prefs.edit().putLong("AutoNewsManager.News.LastShownTime", this.lastNewsShownTime.getTime()).apply();
        Logger.verbose(this.TAG, "Last news shown time set to: " + time);
        return true;
    }

    public boolean isNewsPending() {
        return this.isNewsPending;
    }

    public int getLastNewsShownSessionId() {
        return this.lastNewsShownSessionId;
    }

    public Date getLastNewsShownTime() {
        return this.lastNewsShownTime;
    }

    public void setClearNewsShown(boolean clearNewsShown) {
        this.clearNewsShown = clearNewsShown;
    }

    protected void resetNewsShown() {
        if (this.clearNewsShown) {
            SharedPreferences.Editor editor = this.prefs.edit();
            editor.remove("AutoNewsManager.News.Shown");
            editor.remove("AutoNewsManager.News.LastShownSessionId");
            editor.remove("AutoNewsManager.News.LastShownTime");
            editor.apply();
        }
    }
}
