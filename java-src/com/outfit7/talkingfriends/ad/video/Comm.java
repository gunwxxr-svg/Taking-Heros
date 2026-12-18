package com.outfit7.talkingfriends.ad.video;

import android.content.Context;
import com.outfit7.funnetworks.util.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import o7.org.nexage.sourcekit.vast.VASTPlayer;
import o7.org.nexage.sourcekit.vast.model.VASTModel;

/* JADX INFO: loaded from: classes3.dex */
public class Comm {
    private static Map<String, CommIF> link = new HashMap();
    private static ExecutorService tpool = Executors.newFixedThreadPool(1);

    /* JADX INFO: loaded from: classes2.dex */
    public interface CommIF {
        boolean closeUponCompletion();

        void execJS(String str);

        String getClickUrl();

        int getFingerprint();

        int getPayload();

        long getTimestamp();

        boolean getUseExtendedBarcode();

        VASTPlayer getVastPlayer();

        boolean isRewarded();

        void registerTarget(O7VideoAdActivityInterface o7VideoAdActivityInterface);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface CommRunnable {
        void run(CommIF commIF);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface O7VideoAdActivityInterface {
        void close();

        void disableMuteButton();

        void disableReplayButton();

        void enableClick();

        void enableCloseButton();

        void enableMuteButton();

        void enableReplayButton();

        Context getContext();

        void makeBlank();
    }

    public static void addInstanceMapping(final CommIF instance) {
        tpool.execute(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.Comm.1
            @Override // java.lang.Runnable
            public void run() {
                String hash = "" + instance.hashCode();
                Comm.link.put(hash, instance);
                Logger.debug("==1600==", "addInstanceMapping for %s", (Object) hash);
                Logger.debug("==1250==", "+ link = %s", (Object) Comm.link);
            }
        });
    }

    public static void removeInstanceMapping(final String hash) {
        tpool.execute(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.Comm.2
            @Override // java.lang.Runnable
            public void run() {
                Comm.link.remove(hash);
                Logger.debug("==1600==", "removeInstanceMapping for %s", (Object) hash);
                Logger.debug("==1250==", "- link = %s", (Object) Comm.link);
            }
        });
    }

    public static String getMediaUrl(final String hash) {
        Future<String> f = tpool.submit(new Callable<String>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.3
            @Override // java.util.concurrent.Callable
            public String call() {
                return ((CommIF) Comm.link.get(hash)).getVastPlayer().getVastModel().getPickedMediaFileURL();
            }
        });
        try {
            return f.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static List<VASTModel.CompanionAd> getCompanionAds(final String hash) {
        Future<List<VASTModel.CompanionAd>> f = tpool.submit(new Callable<List<VASTModel.CompanionAd>>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.4
            @Override // java.util.concurrent.Callable
            public List<VASTModel.CompanionAd> call() {
                return ((CommIF) Comm.link.get(hash)).getVastPlayer().getVastModel().getCompanionAds();
            }
        });
        try {
            return f.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static VASTModel getVastModel(final String hash) {
        Future<VASTModel> f = tpool.submit(new Callable<VASTModel>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.5
            @Override // java.util.concurrent.Callable
            public VASTModel call() {
                return ((CommIF) Comm.link.get(hash)).getVastPlayer().getVastModel();
            }
        });
        try {
            return f.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void execJS(final String hash, final String js) {
        tpool.submit(new Callable<Void>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.6
            @Override // java.util.concurrent.Callable
            public Void call() {
                ((CommIF) Comm.link.get(hash)).execJS(js);
                return null;
            }
        });
    }

    public static void registerTarget(final String hash, final O7VideoAdActivityInterface target) {
        tpool.submit(new Callable<Void>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.7
            @Override // java.util.concurrent.Callable
            public Void call() {
                ((CommIF) Comm.link.get(hash)).registerTarget(target);
                return null;
            }
        });
    }

    public static boolean closeUponCompletion(final String hash) {
        Future<Boolean> f = tpool.submit(new Callable<Boolean>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() {
                return Boolean.valueOf(((CommIF) Comm.link.get(hash)).closeUponCompletion());
            }
        });
        try {
            return f.get().booleanValue();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getClickUrl(final String hash) {
        Future<String> f = tpool.submit(new Callable<String>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.9
            @Override // java.util.concurrent.Callable
            public String call() {
                return ((CommIF) Comm.link.get(hash)).getClickUrl();
            }
        });
        try {
            return f.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static int getFingerprint(final String hash) {
        Future<Integer> f = tpool.submit(new Callable<Integer>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() {
                return Integer.valueOf(((CommIF) Comm.link.get(hash)).getFingerprint());
            }
        });
        try {
            return f.get().intValue();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean getUseExtendedBarcode(final String hash) {
        Future<Boolean> f = tpool.submit(new Callable<Boolean>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.11
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                return Boolean.valueOf(((CommIF) Comm.link.get(hash)).getUseExtendedBarcode());
            }
        });
        try {
            return f.get().booleanValue();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isRewarded(final String hash) {
        Future<Boolean> f = tpool.submit(new Callable<Boolean>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.12
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() {
                return Boolean.valueOf(((CommIF) Comm.link.get(hash)).isRewarded());
            }
        });
        try {
            return f.get().booleanValue();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static long getTimestamp(final String hash) {
        Future<Long> f = tpool.submit(new Callable<Long>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.13
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                return Long.valueOf(((CommIF) Comm.link.get(hash)).getTimestamp());
            }
        });
        try {
            return f.get().longValue();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static int getPayload(final String hash) {
        Future<Integer> f = tpool.submit(new Callable<Integer>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.14
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                return Integer.valueOf(((CommIF) Comm.link.get(hash)).getPayload());
            }
        });
        try {
            return f.get().intValue();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void submitCall(final String hash, final CommRunnable r) {
        Future<Void> f = tpool.submit(new Callable<Void>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.15
            @Override // java.util.concurrent.Callable
            public Void call() {
                r.run((CommIF) Comm.link.get(hash));
                return null;
            }
        });
        try {
            f.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void submitCallAsync(final String hash, final CommRunnable r) {
        tpool.submit(new Callable<Void>() { // from class: com.outfit7.talkingfriends.ad.video.Comm.16
            @Override // java.util.concurrent.Callable
            public Void call() {
                r.run((CommIF) Comm.link.get(hash));
                return null;
            }
        });
    }
}
