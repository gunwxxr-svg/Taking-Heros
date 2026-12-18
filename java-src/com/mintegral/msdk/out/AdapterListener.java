package com.mintegral.msdk.out;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface AdapterListener {
    void onAdClicked(Campaign campaign);

    void onAdLoaded(List<Campaign> list);

    void onError(String str);

    void onFrameAdLoaded(List<Frame> list);
}
