package com.smaato.soma.internal.dispatcher;

import android.os.Handler;
import android.os.Looper;
import com.smaato.soma.AdDownloaderInterface;
import com.smaato.soma.AdListenerInterface;
import com.smaato.soma.ReceivedBannerInterface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AdDispatcher {
    private final List<AdListenerInterface> listenerList = new ArrayList();
    private final Handler onMainThread = new Handler(Looper.getMainLooper());

    public void addListener(AdListenerInterface listener) {
        this.listenerList.add(listener);
    }

    public boolean removeListener(AdListenerInterface listener) {
        return this.listenerList.remove(listener);
    }

    public void clearListeners() {
        this.listenerList.clear();
    }

    public void dispatchOnReceiveAd(final AdDownloaderInterface sender, final ReceivedBannerInterface banner) {
        this.onMainThread.post(new Runnable() { // from class: com.smaato.soma.internal.dispatcher.AdDispatcher.1
            @Override // java.lang.Runnable
            public void run() {
                for (AdListenerInterface listener : AdDispatcher.this.listenerList) {
                    listener.onReceiveAd(sender, banner);
                }
            }
        });
    }
}
