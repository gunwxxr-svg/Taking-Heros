package com.outfit7.talkingfriends.offers;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.widget.Toast;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.repackaged.com.google.gson.Gson;
import com.outfit7.repackaged.com.google.gson.reflect.TypeToken;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.tapjoy.TapjoyConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class OfferProvider {
    public static final String BACKEND_SIGNATURE_KEY = "A7INQETRTPFDRG8QWQWA";
    private static final int ICON_CACHE_SIZE = 100;
    private static final String KEY_LAST_OFFER_CHECK = "lastOfferCheck";
    private static final String KEY_LAST_OFFER_CLICK = "lastOfferClick";
    private static final String LAST_INTERVAL_PASSED = "lastIntervalPassed";
    private static final long MINIMAL_REWARD_CHECK_INTERVAL = 5000;
    private static final long OFFER_REQ_TIMEOUT_SECS = 30;
    public static final String kEventOfferClicked = "offers_offerClicked";
    public static final String kEventOffersNReceived = "offers_numOffersReceived";
    public static final String kEventOffersProvider = "offers_offersProvider";
    public static final String kEventOffersReceived = "offers_offersReceived";
    public static final String kEventOffersReceivedNone = "offers_offersReceivedNone";
    public static final String kEventOffersReceivedNoneTimeout = "offers_offersReceivedNoneTimeout";
    public static final String kEventOffersRequested = "offers_offersRequested";
    public static final String kEventRewardReceived = "offers_rewardReceived";
    protected boolean canPreload;
    protected boolean hasOwnUI;
    private long lastRewardCheck;
    protected int minPoints;
    protected String providerID;
    private Toast toast;
    private static final String TAG = Logger.createTag(OfferProvider.class);
    private static final int[] REWARD_CHECK_INTERVALS = {0, 1, 3, 5, 24, 48};
    protected long CACHING_TIME = 120000;
    private Lock timeoutLock = new ReentrantLock();
    private Condition timeoutCond = this.timeoutLock.newCondition();
    protected int exchangeRateDenominator = 0;
    protected Activity main = AdManager.getAdManagerCallback().getActivity();

    /* JADX INFO: loaded from: classes4.dex */
    public static class JSONResponse {
        public String clientCountryCode = "";
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface OfferListener {
        void offersLoaded(List<Offer> list);

        void startOffersLoading();
    }

    protected abstract void getOffers(String str, List<Offer> list);

    public void setMinPoints(int points) {
        this.minPoints = points;
    }

    public int getMinPoints() {
        return this.minPoints;
    }

    public boolean canPreload() {
        return this.canPreload;
    }

    private void showMsg(final String msg) {
        if (AdManager.getAdManagerCallback().isInDebugMode()) {
            String str = "Offers: " + msg;
            AdManager.getAdManagerCallback().getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.offers.OfferProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    if (OfferProvider.this.toast == null) {
                        OfferProvider.this.toast = Toast.makeText(OfferProvider.this.main.getApplicationContext(), "", 0);
                        OfferProvider.this.toast.setGravity(17, 0, 0);
                    }
                    OfferProvider.this.toast.setText(msg);
                    OfferProvider.this.toast.show();
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class O7JSONResponse implements NonObfuscatable {
        int points;

        private O7JSONResponse() {
        }
    }

    protected int getPoints() {
        return getO7Points(getProviderID(), getUserID());
    }

    public static int getO7Points(String providerID, String userID) {
        return getO7Points(providerID, userID, null);
    }

    public static int getO7Points(String providerID, String userID, String packageName) {
        Activity main = AdManager.getAdManagerCallback().getActivity();
        O7AdInfo adInfo = AdManager.getAdInfo(main);
        if (!adInfo.canUse) {
            return 0;
        }
        HttpClient httpClient = new DefaultHttpClient();
        try {
            FunNetworks.getProperAuthorityURI(main);
            Uri.Builder uriBuilder = new Uri.Builder();
            uriBuilder.scheme("https");
            uriBuilder.authority(FunNetworks.getProperAuthorityURI(main));
            uriBuilder.path("rest/talkingFriends/v1/offers/" + providerID + "/get-points");
            List<String[]> params = new ArrayList<>();
            String[] strArr = new String[2];
            strArr[0] = "app";
            if (packageName == null) {
                packageName = main.getPackageName();
            }
            strArr[1] = packageName;
            params.add(strArr);
            params.add(new String[]{"provider", providerID});
            params.add(adInfo.ID != null ? new String[]{"aaid", adInfo.ID} : new String[]{TapjoyConstants.TJC_DEVICE_ID_NAME, userID});
            StringBuilder sb = new StringBuilder();
            for (String[] entry : params) {
                sb.append(entry[0]).append(Constants.RequestParameters.EQUAL).append(entry[1]).append(Constants.RequestParameters.AMPERSAND);
                if (!entry[0].equals("provider")) {
                    uriBuilder.appendQueryParameter(entry[0], entry[1]);
                }
            }
            sb.append(BACKEND_SIGNATURE_KEY);
            Logger.debug("==500==", "sb = %s", (Object) sb);
            try {
                MessageDigest md = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
                md.update(sb.toString().getBytes());
                uriBuilder.appendQueryParameter("s", Util.convToHex(md.digest()));
            } catch (NoSuchAlgorithmException e) {
                Logger.error(TAG, "", (Throwable) e);
            }
            int points = 0;
            String url = uriBuilder.build().toString();
            HttpUriRequest request = new HttpGet(url);
            Logger.debug("==500==", "request = %s", (Object) request.getURI());
            try {
                HttpResponse response = httpClient.execute(request);
                StatusLine statusLine = response.getStatusLine();
                Logger.debug("==500==", "statusLine = %s", (Object) statusLine);
                if (statusLine.getStatusCode() != 200) {
                    httpClient.getConnectionManager().shutdown();
                    return 0;
                }
                HttpEntity entity = response.getEntity();
                if (entity == null) {
                    httpClient.getConnectionManager().shutdown();
                    return 0;
                }
                try {
                    try {
                        String s = EntityUtils.toString(entity, "UTF-8");
                        Logger.debug("==500==", "s = %s", (Object) s);
                        O7JSONResponse json = (O7JSONResponse) new Gson().fromJson(s, O7JSONResponse.class);
                        points = json.points;
                        entity.consumeContent();
                    } catch (Exception e2) {
                        Logger.error(TAG, "", (Throwable) e2);
                        entity.consumeContent();
                    }
                    httpClient.getConnectionManager().shutdown();
                    return points;
                } catch (Throwable th) {
                    entity.consumeContent();
                    throw th;
                }
            } catch (Exception e3) {
                Logger.error(TAG, "", (Throwable) e3);
            }
        } catch (Throwable th2) {
            httpClient.getConnectionManager().shutdown();
            throw th2;
        }
    }

    public void spendPoints(int points) {
        clearCache();
        spendO7Points(points, getProviderID(), getUserID());
    }

    public static boolean spendO7Points(int points, String providerID, String userID) {
        return spendO7Points(points, providerID, userID, null);
    }

    public static boolean spendO7Points(int points, String providerID, String userID, String packageName) {
        Activity main = AdManager.getAdManagerCallback().getActivity();
        O7AdInfo adInfo = AdManager.getAdInfo(main);
        if (!adInfo.canUse) {
            return false;
        }
        HttpClient httpClient = new DefaultHttpClient();
        boolean clearPoints = points == Integer.MAX_VALUE;
        try {
            FunNetworks.getProperAuthorityURI(main);
            Uri.Builder uriBuilder = new Uri.Builder();
            uriBuilder.scheme("https");
            uriBuilder.authority(FunNetworks.getProperAuthorityURI(main));
            String restPointsCall = clearPoints ? "/clear-points" : "/spend-points";
            uriBuilder.path("rest/talkingFriends/v1/offers/" + providerID + restPointsCall);
            List<String[]> params = new ArrayList<>();
            String[] strArr = new String[2];
            strArr[0] = "app";
            if (packageName == null) {
                packageName = main.getPackageName();
            }
            strArr[1] = packageName;
            params.add(strArr);
            if (!clearPoints) {
                params.add(new String[]{"points", "" + points});
            }
            params.add(new String[]{"provider", providerID});
            params.add(adInfo.ID != null ? new String[]{"aaid", adInfo.ID} : new String[]{TapjoyConstants.TJC_DEVICE_ID_NAME, userID});
            StringBuilder sb = new StringBuilder();
            for (String[] entry : params) {
                sb.append(entry[0]).append(Constants.RequestParameters.EQUAL).append(entry[1]).append(Constants.RequestParameters.AMPERSAND);
                if (!entry[0].equals("provider")) {
                    uriBuilder.appendQueryParameter(entry[0], entry[1]);
                }
            }
            sb.append(BACKEND_SIGNATURE_KEY);
            Logger.debug("==500==", "sb = %s", (Object) sb);
            try {
                MessageDigest md = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
                md.update(sb.toString().getBytes());
                uriBuilder.appendQueryParameter("s", Util.convToHex(md.digest()));
            } catch (NoSuchAlgorithmException e) {
                Logger.error(TAG, "", (Throwable) e);
            }
            HttpUriRequest request = new HttpGet(uriBuilder.build().toString());
            Logger.debug("==500==", "request = %s", (Object) request.getURI());
            try {
                HttpResponse response = httpClient.execute(request);
                StatusLine statusLine = response.getStatusLine();
                Logger.debug("==500==", "statusLine = %s", (Object) statusLine);
                if (statusLine.getStatusCode() != 200) {
                    Logger.error(TAG, "Status code is not 200, returning");
                    httpClient.getConnectionManager().shutdown();
                    return false;
                }
                HttpEntity entity = response.getEntity();
                if (entity == null) {
                    httpClient.getConnectionManager().shutdown();
                    return true;
                }
                try {
                    EntityUtils.toString(entity, "UTF-8");
                    entity.consumeContent();
                    httpClient.getConnectionManager().shutdown();
                    return true;
                } catch (Throwable th) {
                    entity.consumeContent();
                    throw th;
                }
            } catch (IOException e2) {
                Logger.error(TAG, "", (Throwable) e2);
                httpClient.getConnectionManager().shutdown();
                return false;
            }
        } catch (Throwable th2) {
            httpClient.getConnectionManager().shutdown();
            throw th2;
        }
    }

    void checkRewards() {
        int points = getPoints();
        AdManager.getAdManagerCallback().gotPoints(this, points);
        if (points > 0) {
            Logger.debug(TAG, "got reward, no longer checking BE for reward");
            getSharedPreferences().edit().remove(KEY_LAST_OFFER_CLICK).apply();
        }
    }

    public void startOffer(Offer offer) {
        AdManager.getAdManagerCallback().logEvent("offers_offerClicked", "offers_offersProvider", this.providerID);
        SharedPreferences prefs = getSharedPreferences();
        if (prefs.contains(KEY_LAST_OFFER_CLICK)) {
            prefs.edit().remove(KEY_LAST_OFFER_CLICK).apply();
        }
        if (prefs.contains(LAST_INTERVAL_PASSED)) {
            prefs.edit().remove(LAST_INTERVAL_PASSED).apply();
        }
        if (prefs.contains(KEY_LAST_OFFER_CHECK)) {
            prefs.edit().remove(KEY_LAST_OFFER_CHECK).apply();
        }
        prefs.edit().putLong(KEY_LAST_OFFER_CLICK, System.currentTimeMillis()).apply();
        this.lastRewardCheck = 0L;
    }

    public String getProviderID() {
        return this.providerID;
    }

    protected String getCountryCode() {
        JSONResponse jsonResponse = null;
        try {
            jsonResponse = (JSONResponse) Util.JSONToObj(AdManager.getAdManagerCallback().getActivity(), GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
        } catch (IOException e) {
        }
        if (jsonResponse == null) {
            jsonResponse = new JSONResponse();
        }
        return jsonResponse.clientCountryCode;
    }

    private List<Offer> checkOffers(String offerID) {
        return checkOffers(offerID, null);
    }

    public List<Offer> loadOffers(String offerID, OfferListener listener) {
        showMsg("Load offers for " + this.providerID);
        List<Offer> offers = checkOffers(offerID, listener);
        showMsg("Got " + offers.size() + " offers for " + this.providerID);
        return offers;
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.offers.OfferProvider$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class C1C {
        List<Offer> offers = new LinkedList();

        C1C() {
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.outfit7.talkingfriends.offers.OfferProvider$2] */
    private List<Offer> checkOffers(final String offerID, OfferListener listener) {
        final C1C c = new C1C();
        this.timeoutLock.lock();
        if (listener != null) {
            try {
                listener.startOffersLoading();
            } finally {
                if (listener != null) {
                    listener.offersLoaded(c.offers);
                }
                this.timeoutLock.unlock();
            }
        }
        new Thread() { // from class: com.outfit7.talkingfriends.offers.OfferProvider.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    OfferProvider.this.checkOffers010(offerID, c.offers);
                    OfferProvider.this.timeoutLock.lock();
                    try {
                        OfferProvider.this.timeoutCond.signal();
                    } finally {
                        OfferProvider.this.timeoutLock.unlock();
                    }
                } catch (Throwable th) {
                    OfferProvider.this.timeoutLock.lock();
                    try {
                        OfferProvider.this.timeoutCond.signal();
                        throw th;
                    } finally {
                        OfferProvider.this.timeoutLock.unlock();
                    }
                }
            }
        }.start();
        try {
            if (!this.timeoutCond.await(OFFER_REQ_TIMEOUT_SECS, TimeUnit.SECONDS)) {
                String cc = getCountryCode();
                AdManager.getAdManagerCallback().logEvent("offers_offersReceivedNoneTimeout", "offers_offersProvider", this.providerID + "-" + cc);
            }
        } catch (InterruptedException e) {
        }
        return c.offers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkOffers010(String offerID, List<Offer> offers) {
        if (!this.providerID.equals("nooffers")) {
            long now = System.currentTimeMillis();
            SharedPreferences settings = getSharedPreferences();
            long lastOfferUpdate = settings.getLong("lastOfferUpdate", 0L);
            String lastProvider = settings.getString("lastProvider", "");
            if (now - lastOfferUpdate > this.CACHING_TIME || !lastProvider.equals(this.providerID) || AdManager.getAdManagerCallback().isInDebugMode()) {
                AdManager.getAdManagerCallback().logEvent("offers_offersRequested", "offers_offersProvider", this.providerID);
                String cc = getCountryCode();
                getOffers(offerID, offers);
                if (offers.size() > 0) {
                    AdManager.getAdManagerCallback().logEvent("offers_offersReceived", "offers_offersProvider", this.providerID, "offers_numOffersReceived", "" + offers.size());
                    try {
                        cleanUpCache();
                        SharedPreferences.Editor editor = settings.edit();
                        editor.putLong("lastOfferUpdate", now);
                        editor.putString("lastProvider", this.providerID);
                        editor.putString("lastOffers", serialise(offers));
                        editor.apply();
                        return;
                    } catch (Exception e) {
                        Logger.error(TAG, "", (Throwable) e);
                        return;
                    }
                }
                AdManager.getAdManagerCallback().logEvent("offers_offersReceivedNone", "offers_offersProvider", this.providerID + "-" + cc);
                return;
            }
            List<Offer> serOffers = deserialise(settings.getString("lastOffers", ""));
            if (serOffers == null) {
                SharedPreferences.Editor editor2 = settings.edit();
                editor2.putLong("lastOfferUpdate", 0L);
                editor2.putString("lastProvider", this.providerID);
                editor2.apply();
                checkOffers010(offerID, offers);
                return;
            }
            offers.addAll(serOffers);
        }
    }

    private SharedPreferences getSharedPreferences() {
        return this.main.getSharedPreferences("offers", 0);
    }

    private void cleanUpCache() {
        File cacheDir = new File(this.main.getCacheDir(), ".offersImgCache");
        if (cacheDir.exists() && cacheDir.isDirectory()) {
            File[] files = cacheDir.listFiles();
            if (files.length != 0) {
                Arrays.sort(files, new Comparator<File>() { // from class: com.outfit7.talkingfriends.offers.OfferProvider.3
                    @Override // java.util.Comparator
                    public int compare(File lhs, File rhs) {
                        return (int) (lhs.lastModified() - rhs.lastModified());
                    }

                    @Override // java.util.Comparator
                    public boolean equals(Object o) {
                        return o == this;
                    }
                });
                for (int i = 0; i < files.length - 100; i++) {
                    files[i].delete();
                }
            }
        }
    }

    public void clearCache() {
        SharedPreferences settings = getSharedPreferences();
        SharedPreferences.Editor editor = settings.edit();
        editor.putLong("lastOfferUpdate", 0L);
        editor.apply();
    }

    protected String serialise(List<Offer> offers) {
        return new Gson().toJson(offers, new TypeToken<List<Offer>>() { // from class: com.outfit7.talkingfriends.offers.OfferProvider.4
        }.getType());
    }

    protected List<Offer> deserialise(String json) {
        return (List) new Gson().fromJson(json, new TypeToken<List<Offer>>() { // from class: com.outfit7.talkingfriends.offers.OfferProvider.5
        }.getType());
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class Offer implements NonObfuscatable {
        private transient Object downloadMonitor = new Object();
        public String link;
        public int points;
        public String requiredAction;
        public String thumbFile;
        public String thumbLink;
        public String title;

        public Offer setTitle(String title) {
            this.title = title;
            return this;
        }

        public Offer setRequiredAction(String requiredAction) {
            this.requiredAction = requiredAction;
            return this;
        }

        public Offer setLink(String link) {
            this.link = link;
            return this;
        }

        public Offer setThumb(String thumb) {
            this.thumbLink = thumb;
            return this;
        }

        private String md5(String s) {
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

        private synchronized byte[] getCachedImg() {
            byte[] ba = null;
            synchronized (this) {
                Activity main = AdManager.getAdManagerCallback().getActivity();
                File cacheDir = new File(main.getCacheDir(), ".offersImgCache");
                if (cacheDir.exists() && cacheDir.isDirectory()) {
                    File thumbFile = new File(cacheDir, md5(this.thumbLink));
                    if (thumbFile.exists()) {
                        ba = null;
                        try {
                            InputStream is = new BufferedInputStream(new FileInputStream(thumbFile));
                            try {
                                ba = new byte[(int) thumbFile.length()];
                                int offset = 0;
                                int count = ba.length;
                                while (count != 0) {
                                    int read = is.read(ba, offset, count);
                                    if (read == -1) {
                                        break;
                                    }
                                    offset += read;
                                    count -= read;
                                }
                            } catch (Exception e) {
                                Logger.error(OfferProvider.TAG, "", (Throwable) e);
                            } finally {
                                is.close();
                            }
                        } catch (Exception e2) {
                            Logger.error(OfferProvider.TAG, "", (Throwable) e2);
                        }
                    }
                }
            }
            return ba;
        }

        private synchronized void cacheImg(byte[] ba) {
            Activity main = AdManager.getAdManagerCallback().getActivity();
            File cacheDir = new File(main.getCacheDir(), ".offersImgCache");
            if (!cacheDir.exists()) {
                cacheDir.mkdirs();
            }
            if (cacheDir.isDirectory()) {
                File thumbFile = new File(cacheDir, md5(this.thumbLink));
                try {
                    OutputStream os = new BufferedOutputStream(new FileOutputStream(thumbFile));
                    try {
                        try {
                            os.write(ba);
                            os.close();
                        } catch (Exception e) {
                            Logger.error(OfferProvider.TAG, "", (Throwable) e);
                            os.close();
                        }
                    } catch (Throwable th) {
                        os.close();
                        throw th;
                    }
                } catch (Exception e2) {
                    Logger.error(OfferProvider.TAG, "", (Throwable) e2);
                }
            }
        }

        public Bitmap getThumb() {
            return getThumb(false);
        }

        public Bitmap getThumb(boolean cachedOnly) {
            if (this.thumbLink == null) {
                return null;
            }
            byte[] ba = getCachedImg();
            if (ba != null) {
                return BitmapFactory.decodeByteArray(ba, 0, ba.length);
            }
            if (cachedOnly) {
                return null;
            }
            synchronized (this.downloadMonitor) {
                byte[] ba2 = getCachedImg();
                if (ba2 == null) {
                    ba2 = downloadBitmap();
                    if (ba2 == null) {
                        return null;
                    }
                    cacheImg(ba2);
                }
                return BitmapFactory.decodeByteArray(ba2, 0, ba2.length);
            }
        }

        public Offer setPoints(int points) {
            this.points = points;
            return this;
        }

        private byte[] downloadBitmap() {
            HttpUriRequest request;
            byte[] byteArray = null;
            HttpClient httpClient = new DefaultHttpClient();
            try {
                try {
                    request = new HttpGet(this.thumbLink);
                } catch (Exception e) {
                    request = new HttpGet(this.thumbLink.substring(0, this.thumbLink.lastIndexOf("/") + 1) + Uri.encode(this.thumbLink.substring(this.thumbLink.lastIndexOf("/") + 1)));
                }
                try {
                    HttpResponse response = httpClient.execute(request);
                    StatusLine statusLine = response.getStatusLine();
                    if (statusLine.getStatusCode() == 200) {
                        HttpEntity entity = response.getEntity();
                        if (entity != null) {
                            ByteArrayOutputStream baos = new ByteArrayOutputStream();
                            entity.writeTo(baos);
                            entity.consumeContent();
                            byteArray = baos.toByteArray();
                        }
                    }
                } catch (Exception e2) {
                    Logger.debug(OfferProvider.TAG, "", (Throwable) e2);
                }
                return byteArray;
            } finally {
                httpClient.getConnectionManager().shutdown();
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("title: ").append(this.title).append(", ").append("requiredAction: ").append(this.requiredAction).append(", ").append("link: ").append(this.link).append(", ").append("thumbLink: ").append(this.thumbLink).append(", ").append("thumbFile: ").append(this.thumbFile).append(", ").append("points: ").append(this.points);
            return sb.toString();
        }
    }

    public void release() {
    }

    public boolean shouldCloseOffers() {
        return true;
    }

    public String toString() {
        return this.providerID;
    }

    public void startSession() {
    }

    public void onResume() {
    }

    public void finish() {
    }

    protected boolean isPackageInstalled(String pack) {
        Context context = AdManager.getAdManagerCallback().getActivity();
        PackageManager pm = context.getPackageManager();
        List<PackageInfo> packages = pm.getInstalledPackages(0);
        for (PackageInfo packageInfo : packages) {
            if (packageInfo.packageName.equals(pack)) {
                return true;
            }
        }
        return false;
    }

    boolean canCheckReward() {
        long rewardCheckTime;
        Logger.debug(TAG, "canCheckReward()");
        long now = System.currentTimeMillis();
        if (now - this.lastRewardCheck < 5000) {
            return false;
        }
        SharedPreferences prefs = getSharedPreferences();
        long lastOfferClickTime = prefs.getLong(KEY_LAST_OFFER_CLICK, -1L);
        int rewardCheckIntervalIndex = prefs.getInt(LAST_INTERVAL_PASSED, 0);
        Logger.debug(TAG, "lastOfferClickTime: " + (lastOfferClickTime == -1 ? " never" : new Date(lastOfferClickTime)));
        if (lastOfferClickTime == -1) {
            return false;
        }
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "rewardCheckIntervalIndex: %s", (Object) Integer.valueOf(rewardCheckIntervalIndex));
            Logger.debug(TAG, "       CurrentTime: %s", (Object) new Date());
        }
        if (rewardCheckIntervalIndex >= REWARD_CHECK_INTERVALS.length) {
            Logger.debug(TAG, "The reward was not received after %s hours", (Object) Integer.valueOf(REWARD_CHECK_INTERVALS[REWARD_CHECK_INTERVALS.length - 1]));
            prefs.edit().remove(KEY_LAST_OFFER_CLICK).apply();
            return false;
        }
        Logger.debug(TAG, "seconds: %s", (Object) Integer.valueOf(REWARD_CHECK_INTERVALS[rewardCheckIntervalIndex]));
        if (now - lastOfferClickTime < 3600000 * REWARD_CHECK_INTERVALS[rewardCheckIntervalIndex]) {
            Logger.debug(TAG, "less than " + REWARD_CHECK_INTERVALS[rewardCheckIntervalIndex] + "hours have passed since the offer click, checking will take place again at " + new Date(((long) (3600000 * REWARD_CHECK_INTERVALS[rewardCheckIntervalIndex])) + lastOfferClickTime));
            return false;
        }
        long lastCheckTime = prefs.getLong(KEY_LAST_OFFER_CHECK, now);
        if (rewardCheckIntervalIndex == 0) {
            rewardCheckTime = 3600000;
        } else {
            rewardCheckTime = TapjoyConstants.PAID_APP_TIME;
        }
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "     lastCheckTime: %s   rewardCheckTime: %s", new Date(lastCheckTime), Long.valueOf(rewardCheckTime / 60000));
        }
        if (now - lastCheckTime > rewardCheckTime) {
            Logger.debug(TAG, "more than " + (rewardCheckTime / 60000) + " minutes have passed, go to next waiting interval");
            prefs.edit().putInt(LAST_INTERVAL_PASSED, rewardCheckIntervalIndex + 1).apply();
            prefs.edit().remove(KEY_LAST_OFFER_CHECK).apply();
            return false;
        }
        Logger.debug(TAG, "CHECK = TRUE");
        if (!prefs.contains(KEY_LAST_OFFER_CHECK)) {
            prefs.edit().putLong(KEY_LAST_OFFER_CHECK, now).apply();
        }
        this.lastRewardCheck = now;
        return true;
    }

    public boolean hasOwnUI() {
        return this.hasOwnUI;
    }

    public boolean startUI() {
        return false;
    }

    public boolean usePointsDivisor() {
        return true;
    }

    void setExchangeRateDenominator(int exchangeRateDenominator) {
        this.exchangeRateDenominator = exchangeRateDenominator;
    }

    protected String getUserID() {
        return Util.getUniqueUserID(this.main);
    }

    public static boolean isInTestMode() {
        boolean testMode = AdManager.getAdManagerCallback().getAdManager().runAdsInTestMode();
        return testMode;
    }
}
