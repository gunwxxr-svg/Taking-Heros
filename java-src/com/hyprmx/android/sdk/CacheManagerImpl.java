package com.hyprmx.android.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Process;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.hyprmx.android.sdk.api.data.AssetCacheEntity;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.api.data.OfferToPreload;
import com.hyprmx.android.sdk.api.data.VastVideoTracking;
import com.hyprmx.android.sdk.utility.BaseThreadPoolExecutor;
import com.hyprmx.android.sdk.utility.CacheSerializer;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.PausableExecutor;
import com.hyprmx.android.sdk.utility.Utils;
import com.hyprmx.android.sdk.vast.VastVideoDownloadTask;
import com.hyprmx.android.sdk.vast.VastXMLContent;
import com.hyprmx.android.sdk.vast.VastXMLDownloadTask;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class CacheManagerImpl implements CacheManager {
    private static final PausableExecutor j = null;
    private static final ExecutorService k = null;
    Future<Boolean> c;
    Future<Boolean> d;
    Future<Boolean> e;
    Future<Boolean> f;
    Future<Boolean> g;
    Future<Boolean> h;
    boolean i;
    private final CacheSerializer<OfferCacheEntity> l;
    private final CacheSerializer<AssetCacheEntity> m;
    private final Handler n;
    private boolean p;
    Map<String, OfferCacheEntity> a = new LinkedHashMap(0);
    Map<String, AssetCacheEntity> b = new LinkedHashMap(0);
    private Queue<VastVideoDownloadTask> o = new LinkedList();

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/CacheManagerImpl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/CacheManagerImpl;-><clinit>()V");
            safedk_CacheManagerImpl_clinit_1ff3b86301d751b9a47d0df804462e05();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/CacheManagerImpl;-><clinit>()V");
        }
    }

    static /* synthetic */ boolean e(CacheManagerImpl cacheManagerImpl) {
        cacheManagerImpl.p = false;
        return false;
    }

    static void safedk_CacheManagerImpl_clinit_1ff3b86301d751b9a47d0df804462e05() {
        j = new PausableExecutor(CacheManager.DISK_IO_THREAD_NAME, 1);
        k = BaseThreadPoolExecutor.newFixedThreadPool(CacheManager.VAST_DOWNLOAD_THREAD_NAME, 1);
    }

    protected CacheManagerImpl(Handler handler, CacheSerializer<OfferCacheEntity> offerCacheSerializer, CacheSerializer<AssetCacheEntity> assetCacheSerializer) {
        Utils.assertRunningOnMainThread();
        this.n = handler;
        this.l = offerCacheSerializer;
        this.m = assetCacheSerializer;
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public void loadCacheJournalFromDisk(final Context context, final CacheManager.CacheLoadListener cacheLoadListener) {
        Utils.assertRunningOnMainThread();
        this.i = true;
        this.d = j.submit(new Callable<Boolean>() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Throwable {
                JSONObject jSONObjectLoadCacheJournalFromDisk;
                JSONObject jSONObject;
                JSONObject jSONObject2;
                LinkedHashMap<String, OfferCacheEntity> linkedHashMapPopulateOfferCacheJournal;
                final LinkedHashMap<String, AssetCacheEntity> linkedHashMap;
                final LinkedHashMap<String, OfferCacheEntity> linkedHashMap2;
                DiskLruCacheHelper.initDiskCache(context);
                try {
                    jSONObjectLoadCacheJournalFromDisk = CacheManagerImpl.this.l.loadCacheJournalFromDisk(context);
                } catch (IOException e) {
                    HyprMXLog.e("IOException error in loading LinkedHashMap<String, OfferCacheEntity>.", e);
                    jSONObjectLoadCacheJournalFromDisk = null;
                } catch (JSONException e2) {
                    HyprMXLog.e("JSONException error in loading LinkedHashMap<String, OfferCacheEntity>.", e2);
                    jSONObjectLoadCacheJournalFromDisk = null;
                }
                try {
                    jSONObject = CacheManagerImpl.this.m.loadCacheJournalFromDisk(context);
                } catch (IOException e3) {
                    HyprMXLog.e("IOException error in loading LinkedHashMap<String, AssetCacheEntity>.", e3);
                    jSONObject = null;
                } catch (JSONException e4) {
                    HyprMXLog.e("JSONException error in loading LinkedHashMap<String, AssetCacheEntity>.", e4);
                    jSONObject = null;
                }
                if (jSONObjectLoadCacheJournalFromDisk == null) {
                    HyprMXLog.e("Error loading offer cache state from disk.");
                    DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeFailureToLoad, "Error loading offer cache state from disk.", 2);
                    jSONObject2 = new JSONObject();
                } else {
                    jSONObject2 = jSONObjectLoadCacheJournalFromDisk;
                }
                if (jSONObject == null) {
                    HyprMXLog.e("Error loading asset cache state from disk.");
                    DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeFailureToLoad, "Error loading asset cache state from disk.", 2);
                    jSONObject = new JSONObject();
                }
                LinkedHashMap<String, OfferCacheEntity> linkedHashMap3 = new LinkedHashMap<>(0);
                LinkedHashMap<String, AssetCacheEntity> linkedHashMap4 = new LinkedHashMap<>(0);
                try {
                    linkedHashMapPopulateOfferCacheJournal = CacheManagerImpl.this.l.populateOfferCacheJournal(jSONObject2);
                } catch (JSONException e5) {
                    e5.printStackTrace();
                    linkedHashMapPopulateOfferCacheJournal = linkedHashMap3;
                }
                try {
                    linkedHashMap = CacheManagerImpl.this.m.populateAssetCacheJournal(jSONObject);
                } catch (JSONException e6) {
                    e6.printStackTrace();
                    linkedHashMap = linkedHashMap4;
                }
                if ((linkedHashMapPopulateOfferCacheJournal.size() == 0 || linkedHashMap.size() == 0) && DiskLruCacheHelper.getSize() > 0) {
                    HyprMXLog.e("Error loading cache state from disk. Clearing cache.");
                    DiskLruCacheHelper.clearAllCache();
                    DiskLruCacheHelper.initDiskCache(context);
                    linkedHashMap2 = new LinkedHashMap<>(0);
                    linkedHashMap = new LinkedHashMap<>(0);
                } else {
                    linkedHashMap2 = linkedHashMapPopulateOfferCacheJournal;
                }
                CacheManagerImpl.this.n.post(new Runnable() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        CacheManagerImpl cacheManagerImpl = CacheManagerImpl.this;
                        LinkedHashMap linkedHashMap5 = linkedHashMap2;
                        LinkedHashMap linkedHashMap6 = linkedHashMap;
                        Utils.assertRunningOnMainThread();
                        cacheManagerImpl.a = linkedHashMap5;
                        cacheManagerImpl.b = linkedHashMap6;
                        cacheManagerImpl.i = false;
                        if (cacheLoadListener != null) {
                            cacheLoadListener.onCacheJournalLoaded();
                        }
                    }
                });
                return true;
            }
        });
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public void handleOffersToPreloadDirective(List<OfferToPreload> offerToPreloadList) {
        Utils.assertRunningOnMainThread();
        if (this.i) {
            HyprMXLog.i("Loading Cache State: " + this.i);
            return;
        }
        if (!DiskLruCacheHelper.a()) {
            this.g = j.submit(new Callable<Boolean>() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.2
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Boolean call() throws Exception {
                    return Boolean.valueOf(DiskLruCacheHelper.initDiskCache(HyprMXHelper.getContext()));
                }
            });
            String str = "DiskLruCache Init State: " + DiskLruCacheHelper.a();
            HyprMXLog.e(str);
            DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeVastCachingAssetError, str, 3);
            return;
        }
        for (OfferToPreload offerToPreload : offerToPreloadList) {
            String str2 = offerToPreload.directive;
            if (str2 != null) {
                if ("cache".equalsIgnoreCase(str2)) {
                    a(offerToPreload);
                } else if (!"retain".equalsIgnoreCase(str2)) {
                    if (!"refresh".equalsIgnoreCase(str2)) {
                        if (ProductAction.ACTION_REMOVE.equalsIgnoreCase(str2)) {
                            b(offerToPreload.id);
                        }
                    } else {
                        Utils.assertRunningOnMainThread();
                        HyprMXLog.d("REFRESH DIRECTIVE");
                        OfferCacheEntity offerCacheEntity = this.a.get(offerToPreload.id);
                        if (offerCacheEntity != null) {
                            a(offerToPreload, offerCacheEntity);
                        }
                        a(offerToPreload.id);
                    }
                } else {
                    Utils.assertRunningOnMainThread();
                    HyprMXLog.d("RETAIN DIRECTIVE");
                    OfferCacheEntity offerCacheEntity2 = this.a.get(offerToPreload.id);
                    if (offerCacheEntity2 != null) {
                        a(offerToPreload, offerCacheEntity2);
                        if (!offerCacheEntity2.parsed) {
                            a(offerToPreload.id);
                        } else {
                            AssetCacheEntity assetCacheEntity = this.b.get(offerCacheEntity2.assetKey);
                            if (assetCacheEntity == null) {
                                a(offerToPreload.id);
                            } else if (!assetCacheEntity.cacheComplete) {
                                a(offerCacheEntity2.assetKey, assetCacheEntity.assetUrl, offerToPreload.id);
                            }
                        }
                    } else {
                        b(offerToPreload.id);
                        a(offerToPreload);
                    }
                }
            } else {
                HyprMXLog.e("Directive is null for offer: " + offerToPreload.id);
            }
        }
    }

    private void a(OfferToPreload offerToPreload) {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d("CACHE DIRECTIVE");
        Utils.assertRunningOnMainThread();
        OfferCacheEntity offerCacheEntity = new OfferCacheEntity();
        offerCacheEntity.url = offerToPreload.vastTagUrl;
        a(offerToPreload, offerCacheEntity);
        getOfferCacheMap().put(offerToPreload.id, offerCacheEntity);
        a(offerToPreload.id);
    }

    private void b(String str) {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d("REMOVE DIRECTIVE");
        if (this.a.get(str) != null) {
            this.a.remove(str);
            a(str, (String) null);
            a(true, true);
        }
    }

    private static void a(OfferToPreload offerToPreload, OfferCacheEntity offerCacheEntity) {
        offerCacheEntity.reportCachedAssets = offerToPreload.reportCachedAssets;
        offerCacheEntity.relayForOffersAvailable = offerToPreload.relayForOffersAvailable;
        offerCacheEntity.relayForCatalogFrame = offerToPreload.relayForCatalogFrame;
    }

    protected final void a(String str, String str2) {
        Utils.assertRunningOnMainThread();
        Iterator<AssetCacheEntity> it = this.b.values().iterator();
        if (this.b.size() > 0) {
            while (it.hasNext()) {
                AssetCacheEntity next = it.next();
                if (next != null) {
                    Iterator<String> it2 = next.offersToPreloadIdSet.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().equals(str)) {
                            it2.remove();
                            break;
                        }
                    }
                    if (next.offersToPreloadIdSet.size() == 0) {
                        it.remove();
                        removeAssetFromDisk(Utils.convertToMD5(next.assetUrl));
                    }
                }
            }
            return;
        }
        if (str2 != null) {
            removeAssetFromDisk(str2);
        }
    }

    public AssetCacheEntity getAssetCacheEntityFromOfferId(String offerId) {
        Utils.assertRunningOnMainThread();
        for (AssetCacheEntity assetCacheEntity : this.b.values()) {
            Iterator<String> it = assetCacheEntity.offersToPreloadIdSet.iterator();
            while (it.hasNext()) {
                if (it.next().equals(offerId)) {
                    return assetCacheEntity;
                }
            }
        }
        return null;
    }

    protected final void a(final String str) {
        Utils.assertRunningOnMainThread();
        final OfferCacheEntity offerCacheEntity = this.a.get(str);
        if (offerCacheEntity != null && offerCacheEntity.url != null) {
            HyprMXThreadBridge.asyncTaskExecuteOnExecutor(new VastXMLDownloadTask(new VastXMLDownloadTask.VastXmlDownloadListener() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.3
                @Override // com.hyprmx.android.sdk.vast.VastXMLDownloadTask.VastXmlDownloadListener
                public final void onVastXmlDownloadComplete(VastXMLContent vastXMLContent) {
                    Utils.assertRunningOnMainThread();
                    HyprMXLog.d("Vast xml download complete for url: " + offerCacheEntity.url);
                    String strConvertToMD5 = Utils.convertToMD5(vastXMLContent.getVideoURL());
                    CacheManagerImpl cacheManagerImpl = CacheManagerImpl.this;
                    OfferCacheEntity offerCacheEntity2 = offerCacheEntity;
                    Utils.assertRunningOnMainThread();
                    VastVideoTracking vastVideoTracking = VastVideoTracking.getVastVideoTracking(vastXMLContent.getTrackingPixels());
                    String currentDateAsString = Utils.getCurrentDateAsString();
                    String strConvertToMD6 = Utils.convertToMD5(vastXMLContent.getVideoURL());
                    if (offerCacheEntity2 != null) {
                        offerCacheEntity2.lastParseDate = currentDateAsString;
                        offerCacheEntity2.vastVideoTracking = vastVideoTracking;
                        offerCacheEntity2.assetKey = strConvertToMD6;
                        offerCacheEntity2.assetKeys.add(strConvertToMD6);
                        offerCacheEntity2.tagDownloadFailures = 0;
                        offerCacheEntity2.tagParseFailures = 0;
                        offerCacheEntity2.parsed = true;
                        offerCacheEntity2.skipOffset = vastXMLContent.getSkipOffset();
                        offerCacheEntity2.videoDuration = vastXMLContent.getVideoDuration();
                        offerCacheEntity2.clickThroughUrl = vastXMLContent.getClickThrough();
                        offerCacheEntity2.vastXmlTag = vastXMLContent.xmlString;
                        AssetCacheEntity assetCacheEntity = cacheManagerImpl.b.get(strConvertToMD6);
                        if (assetCacheEntity == null) {
                            assetCacheEntity = new AssetCacheEntity();
                            assetCacheEntity.assetUrl = vastXMLContent.getVideoURL();
                            cacheManagerImpl.b.put(strConvertToMD6, assetCacheEntity);
                        }
                        assetCacheEntity.offersToPreloadIdSet.add(vastXMLContent.key);
                    } else {
                        String str2 = "Cannot find vastCacheEntity inside the hashmap, something is wrong! PreloadOffer id: " + vastXMLContent.key;
                        HyprMXLog.e(str2);
                        DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeUnspecified, str2, 4);
                    }
                    CacheManagerImpl.this.a(true, true);
                    CacheManagerImpl.this.a(strConvertToMD5, vastXMLContent.getVideoURL(), str);
                }

                @Override // com.hyprmx.android.sdk.vast.VastXMLDownloadTask.VastXmlDownloadListener
                public final void onVastXmlDownloadFailure(String key) {
                    Utils.assertRunningOnMainThread();
                    HyprMXLog.d("Vast xml download failure for url: " + offerCacheEntity.url);
                    offerCacheEntity.tagDownloadFailures++;
                    if (offerCacheEntity.tagDownloadFailures <= 2) {
                        CacheManagerImpl.this.a(str);
                    } else {
                        CacheManagerImpl.this.a(true, false);
                    }
                }

                @Override // com.hyprmx.android.sdk.vast.VastXMLDownloadTask.VastXmlDownloadListener
                public final void onVastXmlParseFailure(String key, String errorMessage, int xmlStringLength) {
                    Utils.assertRunningOnMainThread();
                    offerCacheEntity.tagParseFailures++;
                    if (xmlStringLength == 0) {
                        DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeParsingStatusFailedWithNoData, errorMessage, 2);
                    } else {
                        DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeVastParsingVastTagError, errorMessage, 4);
                    }
                    CacheManagerImpl.this.a(true, false);
                }

                @Override // com.hyprmx.android.sdk.vast.VastXMLDownloadTask.VastXmlDownloadListener
                public final void onVastXmlWrapper(VastXMLContent vastXMLContent) {
                    Utils.assertRunningOnMainThread();
                    HyprMXLog.d("Vast wrapper for url: " + offerCacheEntity.url);
                    if (offerCacheEntity.vastTagURIs.contains(vastXMLContent.getVastTagURI())) {
                        HyprMXLog.e("Detecting infinite Vast wrapper loop.");
                        DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeVastParsingVastTagError, "Detecting infinite Vast wrapper loop.", 4);
                        return;
                    }
                    offerCacheEntity.vastVideoTracking = VastVideoTracking.getVastVideoTracking(offerCacheEntity.vastVideoTracking, vastXMLContent.getTrackingPixels());
                    offerCacheEntity.url = vastXMLContent.getVastTagURI();
                    offerCacheEntity.vastTagURIs.add(vastXMLContent.getVastTagURI());
                    CacheManagerImpl.this.a(str);
                }
            }, str), k, offerCacheEntity.url);
        } else {
            b(str);
            HyprMXLog.e("OfferCacheEntity or offer url is null for key: " + str);
        }
    }

    protected final void a(String str, final String str2, final String str3) {
        Utils.assertRunningOnMainThread();
        AssetCacheEntity assetCacheEntity = this.b.get(str);
        if (assetCacheEntity != null) {
            if (!assetCacheEntity.cacheComplete) {
                VastVideoDownloadTask vastVideoDownloadTask = new VastVideoDownloadTask(HyprMXHelper.getContext(), new VastVideoDownloadTask.VastVideoDownloadTaskListener() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.4
                    private AssetCacheEntity a(String str4) {
                        Utils.assertRunningOnMainThread();
                        if (!CacheManagerImpl.this.a.containsKey(str3)) {
                            CacheManagerImpl.this.a(str3, str4);
                            return null;
                        }
                        AssetCacheEntity assetCacheEntity2 = CacheManagerImpl.this.b.get(str4);
                        if (assetCacheEntity2 == null) {
                            CacheManagerImpl.this.a(str3, str4);
                            return null;
                        }
                        return assetCacheEntity2;
                    }

                    @Override // com.hyprmx.android.sdk.vast.VastVideoDownloadTask.VastVideoDownloadTaskListener
                    public final void onVastVideoDownloadSuccess(String assetKey, long length, boolean videoPlayable) {
                        Utils.assertRunningOnMainThread();
                        AssetCacheEntity assetCacheEntityA = a(assetKey);
                        if (assetCacheEntityA != null) {
                            if (videoPlayable) {
                                HyprMXLog.d("Video successfully cached for url: " + assetCacheEntityA.assetUrl);
                                assetCacheEntityA.offersToPreloadIdSet.add(str3);
                                assetCacheEntityA.length = length;
                                assetCacheEntityA.lastCacheDate = Utils.getCurrentDateAsString();
                                assetCacheEntityA.assetCachingFailures = 0;
                                assetCacheEntityA.cacheComplete = true;
                                CacheManagerImpl.c();
                            } else {
                                HyprMXLog.d("Video is not playable for url: " + assetCacheEntityA.assetUrl);
                                CacheManagerImpl.this.removeAssetFromDisk(assetKey);
                                assetCacheEntityA.assetCachingFailures++;
                            }
                            CacheManagerImpl.this.a(false, true);
                        }
                    }

                    @Override // com.hyprmx.android.sdk.vast.VastVideoDownloadTask.VastVideoDownloadTaskListener
                    public final void onVastVideoDownloadFailure(String assetKey, boolean removeFromDisk, boolean noRetry) {
                        Utils.assertRunningOnMainThread();
                        AssetCacheEntity assetCacheEntityA = a(assetKey);
                        if (assetCacheEntityA != null) {
                            HyprMXLog.w("Error caching video for url: " + assetCacheEntityA.assetUrl);
                            assetCacheEntityA.assetCachingFailures++;
                            if (removeFromDisk) {
                                CacheManagerImpl.this.removeAssetFromDisk(assetKey);
                                CacheManagerImpl.this.a(false, true);
                            } else if (!noRetry && assetCacheEntityA.assetCachingFailures <= 2) {
                                CacheManagerImpl.this.a(assetKey, str2, str3);
                            } else {
                                CacheManagerImpl.this.a(false, true);
                            }
                        }
                    }

                    @Override // com.hyprmx.android.sdk.vast.VastVideoDownloadTask.VastVideoDownloadTaskListener
                    public final void onVastVideoDownloadAlreadyCached(String assetKey, long length) {
                        Utils.assertRunningOnMainThread();
                        AssetCacheEntity assetCacheEntityA = a(assetKey);
                        if (assetCacheEntityA != null) {
                            HyprMXLog.d("Video already cached for url: " + assetCacheEntityA.assetUrl);
                            if (!assetCacheEntityA.cacheComplete) {
                                assetCacheEntityA.length = length;
                                assetCacheEntityA.lastCacheDate = Utils.getCurrentDateAsString();
                                assetCacheEntityA.assetCachingFailures = 0;
                                assetCacheEntityA.cacheComplete = true;
                            }
                            assetCacheEntityA.offersToPreloadIdSet.add(str3);
                            CacheManagerImpl.c();
                            CacheManagerImpl.this.a(false, true);
                        }
                    }

                    @Override // com.hyprmx.android.sdk.vast.VastVideoDownloadTask.VastVideoDownloadTaskListener
                    public final void onVastVideoDownloadPostExecute() {
                        boolean z;
                        Utils.assertRunningOnMainThread();
                        HyprMXLog.d("onVastVideoDownloadPostExecute");
                        boolean z2 = true;
                        while (z2) {
                            if (CacheManagerImpl.this.o.size() > 0) {
                                VastVideoDownloadTask vastVideoDownloadTask2 = (VastVideoDownloadTask) CacheManagerImpl.this.o.remove();
                                AssetCacheEntity assetCacheEntityA = a(vastVideoDownloadTask2.key);
                                if (assetCacheEntityA == null || assetCacheEntityA.cacheComplete) {
                                    z = z2;
                                } else {
                                    HyprMXThreadBridge.asyncTaskExecuteOnExecutor(vastVideoDownloadTask2, CacheManagerImpl.k, new Void[0]);
                                    z = false;
                                }
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                        }
                        if (CacheManagerImpl.this.o.size() == 0) {
                            CacheManagerImpl.e(CacheManagerImpl.this);
                        }
                    }
                }, str, str2);
                if (this.o.size() == 0 && !this.p) {
                    this.p = true;
                    HyprMXThreadBridge.asyncTaskExecuteOnExecutor(vastVideoDownloadTask, k, new Void[0]);
                    return;
                } else {
                    this.o.add(vastVideoDownloadTask);
                    return;
                }
            }
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        Utils.assertRunningOnMainThread();
        if (VastXMLDownloadTask.vastXMLDownloadTaskList.size() == 0 && VastVideoDownloadTask.vastVideoDownloadTaskList.size() == 0) {
            if (!DependencyHolder.a().a.isOfferAvailable() || !DependencyHolder.a().a.cacheInventoryTimeValid()) {
                if (!DependencyHolder.a().a.isCanShowAdInitiated()) {
                    HyprMXLog.v("Clearing inventory cache on assets precached, skipping postCacheRefresh.");
                    DependencyHolder.a().a.resetCacheTimeout();
                } else {
                    DependencyHolder.a().a.requestOffers(ApiHelperImpl.POST_CACHE_REFRESH);
                }
            }
        }
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public void setAssetIncomplete(String assetKey) {
        AssetCacheEntity assetCacheEntity;
        Utils.assertRunningOnMainThread();
        if (this.b != null && (assetCacheEntity = this.b.get(assetKey)) != null) {
            assetCacheEntity.cacheComplete = false;
            a(false, true);
        }
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public void clearCache(final Context context) {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d("clearCache");
        Utils.assertRunningOnMainThread();
        VastXMLDownloadTask.cancelAllTasks();
        VastVideoDownloadTask.cancelAllTasks();
        this.o.clear();
        this.p = false;
        this.a.clear();
        this.b.clear();
        a(true, true);
        this.h = j.submit(new Callable<Boolean>() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.5
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Boolean call() throws Exception {
                DiskLruCacheHelper.clearAllCache();
                boolean zInitDiskCache = DiskLruCacheHelper.initDiskCache(context);
                if (!CacheManagerImpl.this.l.deleteCacheFile()) {
                    HyprMXLog.e("Error deleting file in internal storage");
                }
                if (!CacheManagerImpl.this.m.deleteCacheFile()) {
                    HyprMXLog.e("Error deleting file in internal storage");
                }
                return Boolean.valueOf(zInitDiskCache);
            }
        });
    }

    protected final void a(final boolean z, final boolean z2) {
        final String string;
        final String string2 = null;
        Utils.assertRunningOnMainThread();
        if (VastXMLDownloadTask.vastXMLDownloadTaskList.size() <= 0) {
            if (z) {
                Map<String, OfferCacheEntity> offerCacheMap = getOfferCacheMap();
                JSONObject jSONObject = new JSONObject();
                for (String str : offerCacheMap.keySet()) {
                    try {
                        jSONObject.put(str, OfferCacheEntity.toJson(offerCacheMap.get(str)));
                    } catch (JSONException e) {
                        HyprMXLog.e("Exception attempting to serialize OfferCacheEntity to String", e);
                    }
                }
                string = jSONObject.toString();
            } else {
                string = null;
            }
            if (z2) {
                Map<String, AssetCacheEntity> assetCacheMap = getAssetCacheMap();
                JSONObject jSONObject2 = new JSONObject();
                for (String str2 : assetCacheMap.keySet()) {
                    try {
                        jSONObject2.put(str2, AssetCacheEntity.toJson(assetCacheMap.get(str2)));
                    } catch (JSONException e2) {
                        HyprMXLog.e("Exception attempting to serialize AssetCacheEntity to String", e2);
                    }
                }
                string2 = jSONObject2.toString();
            }
            this.c = j.submit(new Callable<Boolean>() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.6
                /* JADX INFO: Access modifiers changed from: private */
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Boolean call() throws Exception {
                    Process.setThreadPriority(10);
                    try {
                        if (z) {
                            CacheManagerImpl.this.l.writeCacheJournalToInternalStorage(string);
                        }
                        if (z2) {
                            CacheManagerImpl.this.m.writeCacheJournalToInternalStorage(string2);
                        }
                        HyprMXLog.d("Cache Journal saved to file");
                        return true;
                    } catch (Exception e3) {
                        HyprMXLog.e("There was an error saving the cache journal", e3);
                        DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeVastCachingVastTagError, "There was an error saving the cache journal", 4);
                        return false;
                    }
                }
            });
        }
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public void pauseAndRetrieveAssetFilePath(final String assetKey, final CacheManager.RetrieveAssetFileListener callback, final Context context) {
        Utils.assertRunningOnMainThread();
        this.e = j.submit(new Callable<Boolean>() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.7
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() {
                final String filePathDiskCache = null;
                try {
                    CacheManagerImpl.this.pauseDiskIOExecutor();
                    filePathDiskCache = DiskLruCacheHelper.containsKeyDiskCache(assetKey) ? DiskLruCacheHelper.getFilePathDiskCache(assetKey, context) : null;
                    return true;
                } finally {
                    CacheManagerImpl.this.n.post(new Runnable() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.7.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            callback.onResult(filePathDiskCache);
                        }
                    });
                }
            }
        });
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public void removeAssetFromDisk(final String assetKey) {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d("Removing asset from disk with key: " + assetKey);
        this.f = j.submit(new Callable<Boolean>() { // from class: com.hyprmx.android.sdk.CacheManagerImpl.8
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                try {
                    DiskLruCacheHelper.removeFromDiskCache(assetKey);
                    return true;
                } catch (IOException e) {
                    String str = "There was an error removing the asset with assetKey: " + assetKey;
                    HyprMXLog.e(str, e);
                    DependencyHolder.a().b.sendClientError(HyprMXErrorType.HYPRErrorTypeVastCachingVastTagError, str, 4);
                    return false;
                }
            }
        });
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public Map<String, OfferCacheEntity> getOfferCacheMap() {
        return this.a;
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public Map<String, AssetCacheEntity> getAssetCacheMap() {
        return this.b;
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public void pauseDiskIOExecutor() {
        j.pause();
    }

    @Override // com.hyprmx.android.sdk.CacheManager
    public void resumeDiskIOExecutor() {
        j.resume();
    }
}
