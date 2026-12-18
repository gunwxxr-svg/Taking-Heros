package com.mintegral.msdk.out;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NativeListener {

    /* JADX INFO: loaded from: classes2.dex */
    public interface FilpListener {
        void filpEvent(int i);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface NativeAdListener {
        void onAdClick(Campaign campaign);

        void onAdFramesLoaded(List<Frame> list);

        void onAdLoadError(String str);

        void onAdLoaded(List<Campaign> list, int i);

        void onLoggingImpression(int i);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface NativeTrackingListener {
        void onDismissLoading(Campaign campaign);

        void onDownloadFinish(Campaign campaign);

        void onDownloadProgress(int i);

        void onDownloadStart(Campaign campaign);

        void onFinishRedirection(Campaign campaign, String str);

        boolean onInterceptDefaultLoadingDialog();

        void onRedirectionFailed(Campaign campaign, String str);

        void onShowLoading(Campaign campaign);

        void onStartRedirection(Campaign campaign, String str);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Template {
        private int a;
        private int b;

        public Template(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int getId() {
            return this.a;
        }

        public void setId(int i) {
            this.a = i;
        }

        public int getAdNum() {
            return this.b;
        }

        public void setAdNum(int i) {
            this.b = i;
        }
    }
}
