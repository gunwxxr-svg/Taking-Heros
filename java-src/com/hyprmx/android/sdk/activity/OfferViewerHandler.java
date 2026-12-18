package com.hyprmx.android.sdk.activity;

import android.os.Handler;
import android.os.Message;
import com.appnext.core.AppnextError;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.Utils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class OfferViewerHandler extends Handler {
    private WeakReference<OfferViewerHandlerListener> a;

    /* JADX INFO: loaded from: classes4.dex */
    public interface OfferViewerHandlerListener {
        void onHandleMessageTimeOut();
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Utils.assertRunningOnMainThread();
        if (msg.what == 1) {
            HyprMXLog.d(AppnextError.TIMEOUT);
            OfferViewerHandlerListener offerViewerHandlerListener = this.a.get();
            if (offerViewerHandlerListener != null) {
                offerViewerHandlerListener.onHandleMessageTimeOut();
            }
        }
    }

    public void startPageReadyTimer(int timeoutPeriod) {
        HyprMXLog.d("startPageReadyTimer: " + timeoutPeriod);
        Utils.assertRunningOnMainThread();
        finishPageReadyTimeout();
        sendEmptyMessageDelayed(1, timeoutPeriod);
    }

    public void finishPageReadyTimeout() {
        Utils.assertRunningOnMainThread();
        removeMessages(1);
    }

    public void setOfferViewerHandlerListener(OfferViewerHandlerListener offerViewerHandlerListener) {
        this.a = new WeakReference<>(offerViewerHandlerListener);
    }
}
