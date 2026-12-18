package com.outfit7.talkingfriends.ad;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.my.target.ah;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.BaseAdManager.GridParams;
import com.tonyodev.fetch.FetchService;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AdProviderBase<T extends BaseAdManager.GridParams> implements AdProvider, AdProviderUCB {
    protected static final String NO_FILL = "fail-nofill";
    protected static final String OTHER = "fail-other";
    public static final int STATUS_ERROR = 3;
    public static final int STATUS_NOFILL = 1;
    public static final int STATUS_OK = 0;
    public static final int STATUS_TIMEOUT = 2;
    protected static final String TIMEOUT = "fail-timeout";
    private static String carrier = null;
    private static Object carrierMonitor = new Object();
    private static final long durationMillis = 250;
    private static final int nSteps = 10;
    private static final long sleepMillis = 25;
    protected BaseAdManager adManager;
    protected boolean alwaysHide;
    private AdProviderStats apStats;
    protected String failReason;
    private FingerprintPayload fpPayload;
    private T gridParams;
    protected int index;
    boolean is13plus;
    protected long lastLoadTime;
    private long loadStartMillis;
    protected String name;
    private String remoteGridName;
    private float showQuota;
    private AdProviderConfig ucbData;
    private float weight;
    private float weightDelta;
    protected int width;

    protected abstract View getAdView();

    protected abstract T newGridParams();

    public AdProviderBase(BaseAdManager adManager) {
        this(adManager, FetchService.ACTION_LOGGING);
    }

    public AdProviderBase(BaseAdManager adManager, int width) {
        this.adManager = adManager;
        this.width = width;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void setWeightDelta(float weightDelta) {
        this.weightDelta = weightDelta;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void setWeight(float weight) {
        this.weight = weight;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public float getWeight() {
        return this.weight;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void spendShowQuota() {
        this.showQuota += this.weightDelta;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean isShowQuotaSpent() {
        return this.showQuota >= this.weight;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void resetShowQuota() {
        this.showQuota = 0.0f;
    }

    public String toString() {
        return "adProvider = " + getName();
    }

    @Override // java.lang.Comparable
    public int compareTo(AdProvider rhs) {
        AdProviderBase ap = (AdProviderBase) rhs;
        if (this.weight == 0.0f && ap.weight == 0.0f) {
            return 0;
        }
        if (this.weight == 0.0f) {
            return 1;
        }
        if (ap.weight == 0.0f) {
            return -1;
        }
        if (this.showQuota >= this.weight && ap.showQuota >= ap.weight) {
            if (ap.weight <= this.weight) {
                return ap.weight < this.weight ? -1 : 0;
            }
            return 1;
        }
        if (this.showQuota >= this.weight) {
            return 1;
        }
        if (ap.showQuota < ap.weight && this.weight <= ap.weight) {
            return this.weight >= ap.weight ? 0 : 1;
        }
        return -1;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public int compareScoreTo(AdProviderUCB comp) {
        if (getUcbScore() > comp.getUcbScore()) {
            return -1;
        }
        if (getUcbScore() == comp.getUcbScore()) {
            return 0;
        }
        return 1;
    }

    protected int getDesiredWidth(AdManager adManager) {
        return adManager.getAdWidthPX();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void onResume() {
    }

    protected void switchedToIdle() {
    }

    protected void switchToActive() {
    }

    protected void scrollToIdle() {
        final View v = getAdView();
        if (v != null) {
            RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) v.getLayoutParams();
            int h = this.adManager.getAdContainer().getHeight();
            if (h == 0 || Math.abs(lp.bottomMargin) != h) {
                int dy = (h / 10) * (this.adManager.adsAtBottom ? -1 : 1);
                while (h != 0) {
                    lp.bottomMargin += dy;
                    lp.topMargin -= dy;
                    if (Math.abs(lp.bottomMargin) > h) {
                        dy = (h - Math.abs(lp.bottomMargin)) * (this.adManager.adsAtBottom ? -1 : 1);
                        lp.bottomMargin += dy;
                        lp.topMargin -= dy;
                    }
                    this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.1
                        @Override // java.lang.Runnable
                        public void run() {
                            v.requestLayout();
                        }
                    });
                    if (Math.abs(lp.bottomMargin) == h) {
                        break;
                    } else {
                        try {
                            Thread.sleep(sleepMillis);
                        } catch (InterruptedException e) {
                        }
                    }
                }
                switchedToIdle();
                this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AdProviderBase.this.hideAd(v);
                    }
                });
            }
        }
    }

    protected void hideAd(View v) {
        v.setVisibility(8);
    }

    protected void showAd() {
        try {
            getAdView().setVisibility(0);
        } catch (NullPointerException e) {
        }
    }

    protected void scrollToPosition() {
        switchToActive();
        this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.3
            @Override // java.lang.Runnable
            public void run() {
                AdProviderBase.this.showAd();
            }
        });
        RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) getAdView().getLayoutParams();
        if (lp.bottomMargin != 0) {
            int dy = lp.bottomMargin / 10;
            while (true) {
                lp.bottomMargin -= dy;
                lp.topMargin += dy;
                if ((this.adManager.adsAtBottom ? -1 : 1) * lp.bottomMargin < 0) {
                    dy = lp.bottomMargin;
                    lp.bottomMargin -= dy;
                    lp.topMargin += dy;
                }
                this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AdProviderBase.this.getAdView() != null) {
                            AdProviderBase.this.getAdView().requestLayout();
                        }
                    }
                });
                if (lp.bottomMargin != 0) {
                    try {
                        Thread.sleep(sleepMillis);
                    } catch (InterruptedException e) {
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
        this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.5
            @Override // java.lang.Runnable
            public void run() {
                AdProviderBase.this.showAd();
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void adFailed() {
    }

    protected void setupLayout(View adView) {
        int h = this.adManager.getAdContainer().getHeight();
        RelativeLayout adContainer = this.adManager.getAdContainer();
        if (adView != null) {
            adContainer.addView(adView);
        }
        RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) adView.getLayoutParams();
        if (this.adManager.adsAtBottom) {
            lp.addRule(12);
            lp.topMargin = h;
            lp.bottomMargin = -h;
        } else {
            lp.addRule(10);
            lp.topMargin = -h;
            lp.bottomMargin = h;
        }
        lp.addRule(14);
    }

    protected void removeView(final View adView) {
        this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.6
            @Override // java.lang.Runnable
            public void run() {
                AdProviderBase.this.adManager.getAdContainer().removeView(adView);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void onShow() {
        BaseAdManager baseAdManager = this.adManager;
        BaseAdManager.bannerHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.7
            @Override // java.lang.Runnable
            public void run() {
                AdProviderBase.this.scrollToPosition();
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void onHide(AdProvider nextAdProvider) {
        if (nextAdProvider != this || this.alwaysHide) {
            BaseAdManager baseAdManager = this.adManager;
            BaseAdManager.bannerHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.8
                @Override // java.lang.Runnable
                public void run() {
                    AdProviderBase.this.scrollToIdle();
                }
            });
        }
    }

    protected void adjustLayout(RelativeLayout.LayoutParams lp) {
        Display display = this.adManager.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        if (this.adManager.getAdWidthLP() >= 728) {
            lp.width = Math.round(728.0f * metrics.density);
            lp.height = Math.round(90.0f * metrics.density);
        } else if (this.adManager.getAdWidthLP() >= 468) {
            lp.width = Math.round(468.0f * metrics.density);
            lp.height = Math.round(60.0f * metrics.density);
        } else {
            lp.width = Math.round(320.0f * metrics.density);
            lp.height = Math.round(50.0f * metrics.density);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public int getWidth() {
        return this.width;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public int getHeight() {
        return this.width == 320 ? 50 : 90;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean useAdLabelMargin() {
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public String getName() {
        return getClass().getSimpleName();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public String getName(int index) {
        return getName();
    }

    public static String getCarrier() {
        synchronized (carrierMonitor) {
            if (carrier == null) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) AdManager.getAdManagerCallback().getActivity().getSystemService("phone");
                    carrier = telephonyManager.getNetworkOperatorName();
                } catch (Throwable th) {
                }
                if (carrier == null) {
                    carrier = "";
                }
            }
        }
        return carrier;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void markStartLoading() {
        this.loadStartMillis = System.currentTimeMillis();
        this.failReason = null;
        if (this.apStats != null) {
            this.apStats.countRequest();
        }
    }

    protected String getStatsName() {
        return "banner:" + getName();
    }

    protected void setLastLoadTime() {
        this.lastLoadTime = System.currentTimeMillis();
    }

    protected void resetLastLoadTime() {
        this.lastLoadTime = 0L;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void markLoadedOK() {
        if (this.apStats != null) {
            this.apStats.countImpression();
        }
        long tm = System.currentTimeMillis();
        setLastLoadTime();
        long dt = tm - this.loadStartMillis;
        BaseAdManager baseAdManager = this.adManager;
        String str = getStatsName() + ":" + getWidth() + ":" + (this.index - 1);
        if (dt >= AdManager.AD_REFRESH_TIMEOUT) {
            dt = AdManager.AD_REFRESH_TIMEOUT;
        }
        baseAdManager.updateStats(str, 0, dt);
        List<String> events = new ArrayList<>();
        events.add("res");
        events.add("" + (tm - this.loadStartMillis));
        events.add("p1");
        events.add("ok");
        events.add("p2");
        events.add(getRemoteGridName());
        events.add("p3");
        events.add("" + (this.index - 1));
        String carrier2 = getCarrier();
        if (carrier2.length() > 0) {
            events.add("p5");
            events.add(carrier2);
        }
        if (this.apStats != null && this.adManager.jsonResponse.ad.UCB_personalizedWaterfallActive) {
            events.add("data");
            try {
                String apStatsUcb = Util.ObjToJSONString(this.apStats);
                String amStatsUcb = Util.ObjToJSONString(this.adManager.jsonResponse.ad.u);
                String apUcbGrid = Util.ObjToJSONString(this.ucbData.ucb);
                String combined = apStatsUcb.substring(0, apStatsUcb.length() - 1) + "," + amStatsUcb.substring(1, amStatsUcb.length() - 1) + "," + apUcbGrid.substring(1);
                events.add(combined);
                if (Logger.isDebugEnabled()) {
                    Logger.debug("==UCB_EVENT==", "%s %s", getName(), combined);
                }
            } catch (Exception e) {
                events.add("{}");
                e.printStackTrace();
            }
        }
        this.adManager.logEvent(ah.a.cH, CampaignUnit.JSON_KEY_ADS, (String[]) events.toArray(new String[0]));
        this.adManager.logEvent(ah.a.cH, "ads-show", true, (String[]) events.toArray(new String[0]));
        if (Logger.isDebugEnabled()) {
            Logger.debug("==380==", "Provider = %s, dt = %s, carrier = %s", getName(), Long.valueOf(tm - this.loadStartMillis), carrier2);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void markLoadFailed() {
        int i;
        if (this.failReason != null) {
            long tm = System.currentTimeMillis();
            long dt = tm - this.loadStartMillis;
            BaseAdManager baseAdManager = this.adManager;
            String str = getStatsName() + ":" + getWidth() + ":" + (this.index - 1);
            if (this.failReason.equals(NO_FILL)) {
                i = 1;
            } else {
                i = this.failReason.equals(TIMEOUT) ? 2 : 3;
            }
            if (dt >= AdManager.AD_REFRESH_TIMEOUT) {
                dt = AdManager.AD_REFRESH_TIMEOUT;
            }
            baseAdManager.updateStats(str, i, dt);
            List<String> events = new ArrayList<>();
            events.add("res");
            events.add("" + (tm - this.loadStartMillis));
            events.add("p1");
            events.add(this.failReason);
            events.add("p2");
            events.add(getRemoteGridName());
            events.add("p3");
            events.add("" + (this.index - 1));
            String carrier2 = getCarrier();
            if (carrier2.length() > 0) {
                events.add("p5");
                events.add(carrier2);
            }
            if (this.apStats != null && this.adManager.jsonResponse.ad.UCB_personalizedWaterfallActive) {
                events.add("data");
                try {
                    String apStatsUcb = Util.ObjToJSONString(this.apStats);
                    String amStatsUcb = Util.ObjToJSONString(this.adManager.jsonResponse.ad.u);
                    String apUcbGrid = Util.ObjToJSONString(this.ucbData.ucb);
                    String combined = apStatsUcb.substring(0, apStatsUcb.length() - 1) + "," + amStatsUcb.substring(1, amStatsUcb.length() - 1) + "," + apUcbGrid.substring(1);
                    events.add(combined);
                    if (Logger.isDebugEnabled()) {
                        Logger.debug("==UCB_EVENT==", "%s %s", getName(), combined);
                    }
                } catch (Exception e) {
                    events.add("{}");
                    e.printStackTrace();
                }
            }
            this.adManager.logEvent(ah.a.cH, CampaignUnit.JSON_KEY_ADS, (String[]) events.toArray(new String[0]));
            if (Logger.isDebugEnabled()) {
                Logger.debug("==380==", "Error = %s, provider = %s, dt = %s, carrier = %s", this.failReason, getName(), Long.valueOf(tm - this.loadStartMillis), carrier2);
            }
        }
    }

    protected void logSimpleEvent(String event, String jsonData) {
        String adProvider = getRemoteGridName();
        List<String> events = new ArrayList<>();
        events.add("p1");
        events.add(event);
        events.add("p2");
        events.add(adProvider);
        events.add("p3");
        events.add("" + (this.index - 1));
        if (jsonData != null) {
            events.add("data");
            events.add(jsonData);
        }
        this.adManager.logEvent("banner-custom-event", CampaignUnit.JSON_KEY_ADS, (String[]) events.toArray(new String[0]));
        if (Logger.isDebugEnabled()) {
            Logger.debug("==880==", "event = %s", (Object) event);
            Logger.debug("==880==", "provider = %s", (Object) adProvider);
            Logger.debug("==880==", "index = %s", (Object) Integer.valueOf(this.index));
            Logger.debug("==880==", "jsonData = %s", (Object) jsonData);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public String getGridName() {
        return this.name;
    }

    protected void adClickedMaybe() {
        Logger.debug("==800==", "adClickedMaybe");
    }

    protected RelativeLayout createTopLevel(View adView) {
        RelativeLayout.LayoutParams layoutParams;
        Display display = this.adManager.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        if (this.width == 728) {
            layoutParams = new RelativeLayout.LayoutParams((int) (728.0f * metrics.density), (int) (90.0f * metrics.density));
        } else {
            layoutParams = new RelativeLayout.LayoutParams((int) (320.0f * metrics.density), (int) (50.0f * metrics.density));
        }
        RelativeLayout topLevel = new RelativeLayout(this.adManager.getActivity()) { // from class: com.outfit7.talkingfriends.ad.AdProviderBase.9
            private final long CLICK_DURATION_MS = 1000;
            private int dex;
            private int dey;
            private int pid;

            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent event) {
                int pidx;
                int actionCode = event.getAction() & 255;
                switch (actionCode) {
                    case 0:
                        this.dex = (int) event.getX(0);
                        this.dey = (int) event.getY(0);
                        this.pid = event.getPointerId(0);
                        break;
                    case 1:
                        if (this.pid >= 0 && event.getPointerId(0) == this.pid && event.getEventTime() - event.getDownTime() <= 1000) {
                            AdProviderBase.this.adClickedMaybe();
                        }
                        break;
                    case 2:
                        if (this.pid >= 0 && (pidx = event.findPointerIndex(this.pid)) >= 0) {
                            int x = (int) event.getX(pidx);
                            int y = (int) event.getY(pidx);
                            if (x < 0 || y < 0 || x >= getWidth() || y >= getHeight()) {
                                this.pid = -1;
                            } else {
                                int d = getHeight() / 5;
                                if (x > this.dex + d || x < this.dex - d || y > this.dey + d || y < this.dey - d) {
                                    this.pid = -1;
                                }
                            }
                        }
                        break;
                    case 3:
                        this.pid = -1;
                        break;
                }
                return super.dispatchTouchEvent(event);
            }
        };
        topLevel.setLayoutParams(layoutParams);
        adView.setLayoutParams(new RelativeLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams));
        return topLevel;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean isEnabled() {
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void setIndex(int index) {
        this.index = index;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public long getLastLoadTime() {
        return this.lastLoadTime;
    }

    boolean isTestMode() {
        if (this.adManager == null) {
            return false;
        }
        boolean isAdsInTestMode = this.adManager.runAdsInTestMode();
        return isAdsInTestMode;
    }

    protected static String md5(String s) {
        try {
            MessageDigest algorithm = MessageDigest.getInstance(CommonMD5.TAG);
            algorithm.reset();
            algorithm.update(s.getBytes("UTF-8"));
            byte[] messageDigest = algorithm.digest();
            StringBuffer sigHex = new StringBuffer();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(b & 255);
                if (hex.length() == 1) {
                    sigHex.append('0');
                }
                sigHex.append(hex);
            }
            return sigHex.toString();
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    protected void adClicked() {
        Logger.debug("==800==", "adClicked");
        resetLastLoadTime();
        this.adManager.adClicked();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean isOffLine() {
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean invalidateOnPause() {
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public int getFingerPrint() {
        BaseAdManager baseAdManager = this.adManager;
        return BaseAdManager.getFingerPrint(getGridName());
    }

    public static String getConnTypeForGA(Context ctx) {
        int i;
        StringBuilder sbAppend = new StringBuilder().append("");
        if (Util.isOnline(ctx)) {
            i = !Util.isWifi(ctx) ? 1 : 2;
        } else {
            i = 0;
        }
        return sbAppend.append(i).toString();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public int getPayload() {
        return this.fpPayload.payload;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public long getTimestamp() {
        return this.fpPayload.timestamp;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void setTimestampAndPayload() {
        this.fpPayload = new FingerprintPayload();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class FingerprintPayload {
        public int payload;
        public long timestamp;

        public FingerprintPayload() {
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            Calendar cal = Calendar.getInstance(timeZone);
            cal.set(cal.get(1), 0, 1);
            cal.set(11, 0);
            cal.set(12, 0);
            cal.set(13, 0);
            cal.set(14, 0);
            Calendar cld = Calendar.getInstance(timeZone);
            long currentTime = cld.getTimeInMillis();
            Logger.debug("==800==", "CurrentTime = %s", (Object) Long.valueOf(currentTime));
            this.timestamp = currentTime - cal.getTimeInMillis();
            Logger.debug("==800==", "TimeSince January 1. currentYear  = %s", (Object) Long.valueOf(this.timestamp));
            this.payload = (int) Math.floor(Math.random() * 65536.0d);
            Logger.debug("==800==", "Payload = %s", (Object) Integer.valueOf(this.payload));
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void setRemoteGridName(String name) {
        this.remoteGridName = name;
        Logger.debug("==233==", "gridName = %s", (Object) this.remoteGridName);
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public String getRemoteGridName() {
        return this.remoteGridName;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void finish() {
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public void setGridParams(String str) {
        Logger.debug("==234==", "json = %s", (Object) str);
        this.gridParams = (T) newGridParams();
        Logger.debug("==234==", "new gridParams  = %s", (Object) this.gridParams);
        String name = this.gridParams.getClass().getName();
        if (name != null && name.contains("S2SAdProvider")) {
            Logger.debug("==234==", "Skipping S2S class from setting grid params with name: %s", (Object) name);
            return;
        }
        try {
            this.gridParams = (T) Util.JSONStringToObj(str, this.gridParams.getClass());
            Logger.debug("==234==", "grid gridParams = %s", (Object) this.gridParams);
        } catch (Exception e) {
            Logger.debug("==234==", e.getMessage(), (Throwable) e);
        }
    }

    protected T getGridParams() {
        return this.gridParams == null ? (T) newGridParams() : this.gridParams;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public AdProviderUCB getAdProviderUCB() {
        return this;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public int getNumberOfImpressions() {
        if (this.apStats != null) {
            return this.apStats.impressions;
        }
        return 0;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public int getNumberOfRequests() {
        if (this.apStats != null) {
            return this.apStats.requests;
        }
        return 0;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public double getPrior() {
        return this.ucbData.ucb.prior;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public double getPriorPower() {
        return this.ucbData.ucb.priorPower;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public void resetStats(double ucb, double lcb) {
        this.apStats.resetStats(ucb, lcb);
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public void setUcbScore(double s) {
        this.adManager.updateUcbStats(getName(), this.apStats);
        this.apStats.UCB_score = s;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public double getUcbScore() {
        return this.apStats.UCB_score;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public double getUcbEcpm() {
        return this.ucbData.ucb.ecpm;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class AdProviderStats implements NonObfuscatable {

        @JsonProperty("score")
        private double UCB_score;

        @JsonProperty("requests")
        private int requests = 0;

        @JsonProperty("impressions")
        private int impressions = 0;

        @JsonProperty("upperCumulativeAvg")
        private double UCB_upperCumulativeAvg = 0.0d;

        @JsonProperty("lowerCumulativeAvg")
        private double UCB_lowerCumulativeAvg = 0.0d;

        public void countRequest() {
            this.requests++;
        }

        public void countImpression() {
            this.impressions++;
        }

        public void resetStats(double ucb, double lcb) {
            this.requests = 0;
            this.impressions = 0;
            this.UCB_upperCumulativeAvg = ucb;
            this.UCB_lowerCumulativeAvg = lcb;
            Logger.debug("==UCB==", "Stats reset!");
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class AdProviderConfig {

        @JsonProperty("_u")
        public AdProviderUCBData ucb = new AdProviderUCBData();

        public static class AdProviderUCBData {

            @JsonProperty("_s")
            private double ecpm = 0.0d;

            @JsonProperty("_p")
            private double prior = 0.20000000298023224d;

            @JsonProperty("_pP")
            private double priorPower = 0.5d;

            @JsonProperty("_rT")
            private long timestamp;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public void setUcbGridPayload(String ucbgridPayload) {
        try {
            this.ucbData = (AdProviderConfig) Util.JSONStringToObj(ucbgridPayload, AdProviderConfig.class);
        } catch (IOException e) {
            this.ucbData = new AdProviderConfig();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public void setAdProviderStats(AdProviderStats aps) {
        this.apStats = aps;
        if (this.apStats == null) {
            this.apStats = new AdProviderStats();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public double getUpperCumulativeAverage() {
        return this.apStats.UCB_upperCumulativeAvg;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public double getLowerCumulativeAverage() {
        return this.apStats.UCB_lowerCumulativeAvg;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public void setUpperCumulativeAverage(double uCa) {
        this.apStats.UCB_upperCumulativeAvg = uCa;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public void setLowerCumulativeAverage(double lCa) {
        this.apStats.UCB_lowerCumulativeAvg = lCa;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderUCB
    public AdProviderStats getAdProviderStats() {
        return this.apStats;
    }
}
