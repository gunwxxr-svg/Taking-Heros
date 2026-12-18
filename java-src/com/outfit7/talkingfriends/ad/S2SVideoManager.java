package com.outfit7.talkingfriends.ad;

import android.content.Context;
import android.content.SharedPreferences;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import o7.org.nexage.sourcekit.vast.VASTPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class S2SVideoManager {
    private Callback callback;
    private static final String TAG = Logger.createTag(S2SVideoManager.class);
    private static final List<String> PROVIDERS = new ArrayList(Arrays.asList(BaseAdManager.AD_PROVIDER_ADX, "facebook"));
    private static String[] fingerPrints = new String[0];
    private final Map<String, S2SVideo> adProviders = new HashMap();
    private ExecutorService tpool = Executors.newFixedThreadPool(1);
    private int maxWaitTimePerProviderSeconds = 5;

    public interface Callback {
        int getAdHeight();

        int getAdWidth();

        Context getContext();

        int getMaxDuration();

        SharedPreferences getPreferences();

        boolean isInDebugMode();
    }

    public static class JSONResponse implements NonObfuscatable {
        public List<String> vastAdProviders = new ArrayList();
    }

    public static String[] getAvailableProviders() {
        List<String> providers = new LinkedList<>();
        for (String s : PROVIDERS) {
            BaseAdManager.DynamicAdParams nameParts = BaseAdManager.dynamicSdkSetup(s);
            if (nameParts.isS2S) {
                providers.add("s2s:" + nameParts.name);
            } else {
                providers.add(s);
            }
        }
        Collections.sort(providers, new Comparator<String>() { // from class: com.outfit7.talkingfriends.ad.S2SVideoManager.1
            @Override // java.util.Comparator
            public int compare(String l, String r) {
                return l.compareToIgnoreCase(r);
            }
        });
        providers.add(0, BaseAdManager.ALL_AVAILABLE);
        providers.add(0, "Grid defined");
        return (String[]) providers.toArray(new String[0]);
    }

    public S2SVideoManager(Callback callback) {
        this.callback = callback;
    }

    public List<String> getAdProvidersList() {
        SharedPreferences settings = this.callback.getPreferences();
        String selectedProvider = settings.getString("vastProvidersManualList", "Grid defined");
        try {
            JSONResponse jsonResponse = (JSONResponse) Util.JSONToObj(this.callback.getContext(), GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
            if (this.callback.isInDebugMode()) {
                AdManager.addOrReplaceProviders(PROVIDERS, jsonResponse.vastAdProviders);
            }
            Logger.debug("==992==", "+ vastAdProviders = %s", (Object) jsonResponse.vastAdProviders);
            if (!"Grid defined".equalsIgnoreCase(selectedProvider)) {
                if (BaseAdManager.ALL_AVAILABLE.equalsIgnoreCase(selectedProvider)) {
                    jsonResponse.vastAdProviders = new ArrayList(PROVIDERS);
                } else {
                    jsonResponse.vastAdProviders = new ArrayList();
                    jsonResponse.vastAdProviders.add(selectedProvider);
                }
            }
            Logger.debug("==992==", "- vastAdProviders = %s", (Object) jsonResponse.vastAdProviders);
            return jsonResponse.vastAdProviders;
        } catch (IOException e) {
            return null;
        }
    }

    private List<String> setup() {
        SharedPreferences settings = this.callback.getPreferences();
        String selectedProvider = settings.getString("vastProvidersManualList", "Grid defined");
        try {
            JSONResponse jsonResponse = (JSONResponse) Util.JSONToObj(this.callback.getContext(), GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
            if (this.callback.isInDebugMode()) {
                AdManager.addOrReplaceProviders(PROVIDERS, jsonResponse.vastAdProviders);
            }
            Logger.debug("==992==", "+ vastAdProviders = %s", (Object) jsonResponse.vastAdProviders);
            for (String provider : jsonResponse.vastAdProviders) {
                Logger.debug("==992==", "Setting up %s", (Object) provider);
                BaseAdManager.DynamicAdParams nameParts = BaseAdManager.dynamicSdkSetup(provider);
                if (!nameParts.isS2S) {
                    Logger.debug("==992==", "Bad provider id!");
                } else {
                    String id = "s2s:" + nameParts.name;
                    this.adProviders.put(id, new S2SVideo(this, nameParts.name, nameParts.s2sVersion, nameParts.params));
                }
            }
            if (!"Grid defined".equalsIgnoreCase(selectedProvider)) {
                if (BaseAdManager.ALL_AVAILABLE.equalsIgnoreCase(selectedProvider)) {
                    jsonResponse.vastAdProviders = new ArrayList(this.adProviders.keySet());
                } else {
                    jsonResponse.vastAdProviders = new ArrayList();
                    jsonResponse.vastAdProviders.add(selectedProvider);
                }
            }
            Logger.debug("==992==", "- vastAdProviders = %s", (Object) jsonResponse.vastAdProviders);
            return jsonResponse.vastAdProviders;
        } catch (IOException e) {
            return null;
        }
    }

    Context getContext() {
        return this.callback.getContext();
    }

    int getAdWidth() {
        return this.callback.getAdWidth();
    }

    int getAdHeight() {
        return this.callback.getAdHeight();
    }

    int getMaxDuration() {
        return this.callback.getMaxDuration();
    }

    public void setMaxWaitTimePerProviderSeconds(int maxWaitTimePerProviderSeconds) {
        this.maxWaitTimePerProviderSeconds = maxWaitTimePerProviderSeconds;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class C {
        Future<VASTPlayer> f;

        private C() {
        }
    }

    public Future<VASTPlayer> fetchAd() {
        final C c = new C();
        c.f = this.tpool.submit(new Callable<VASTPlayer>() { // from class: com.outfit7.talkingfriends.ad.S2SVideoManager.2
            @Override // java.util.concurrent.Callable
            public VASTPlayer call() {
                try {
                    return S2SVideoManager.this.fetchAd010(c);
                } catch (Throwable e) {
                    Logger.debug("==992==", "", e);
                    throw new RuntimeException(e);
                }
            }
        });
        return c.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VASTPlayer fetchAd010(C c) {
        List<String> providers = setup();
        if (providers.size() == 0) {
            return null;
        }
        for (String s : providers) {
            if (c.f != null && c.f.isCancelled()) {
                Logger.debug("==992==", "Cancelled, no ad!");
                return null;
            }
            BaseAdManager.DynamicAdParams params = AdManager.dynamicSdkSetup(s);
            S2SVideo video = this.adProviders.get(params.name);
            if (video == null) {
                Logger.debug("==992==", "bad provider = %s", (Object) s);
            } else {
                S2SVideo video2 = video.newInstance();
                Logger.debug("==992==", "trying = %s", (Object) s);
                boolean haveAd = video2.fetchAd(this.maxWaitTimePerProviderSeconds);
                Logger.debug("==992==", "haveAd = %s", (Object) Boolean.valueOf(haveAd));
                if (haveAd) {
                    return video2.getVastPlayer();
                }
            }
        }
        return null;
    }

    int getFingerPrint(String name) {
        return AdManager.getFingerPrint(name, fingerPrints);
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.S2SVideoManager$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class C1C {
        String setup;

        C1C() {
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.outfit7.talkingfriends.ad.S2SVideoManager$4] */
    public static String getTemplateContent(long waitTimeMillis, final S2STemplate template) {
        final C1C c = new C1C();
        final Lock tmplLock = new ReentrantLock();
        final Condition tmplCond = tmplLock.newCondition();
        final S2STemplate.Content content = new S2STemplate.Content() { // from class: com.outfit7.talkingfriends.ad.S2SVideoManager.3
            @Override // com.outfit7.talkingfriends.ad.S2STemplate.Content
            protected void loaded(String content2) {
                Logger.debug("==1300==", Constants.ParametersKeys.LOADED);
                c.setup = content2;
                tmplLock.lock();
                try {
                    tmplCond.signal();
                } finally {
                    tmplLock.unlock();
                }
            }

            @Override // com.outfit7.talkingfriends.ad.S2STemplate.Content
            protected void failed() {
                Logger.debug("==1300==", Constants.ParametersKeys.FAILED);
                tmplLock.lock();
                try {
                    tmplCond.signal();
                } finally {
                    tmplLock.unlock();
                }
            }
        };
        tmplLock.lock();
        try {
            new Thread() { // from class: com.outfit7.talkingfriends.ad.S2SVideoManager.4
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    template.loadContent(content);
                }
            }.start();
            if (!tmplCond.await(waitTimeMillis, TimeUnit.MILLISECONDS)) {
                tmplLock.unlock();
                return null;
            }
            tmplLock.unlock();
            return c.setup;
        } catch (InterruptedException e) {
            tmplLock.unlock();
        } catch (Throwable th) {
            tmplLock.unlock();
            throw th;
        }
    }
}
