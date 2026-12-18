package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class MockRewardedAdapter extends BaseAdapter<GridParams> {
    private static final String TAG = Logger.createTag(MockRewardedAdapter.class);
    private Handler handler;
    private Random mRandom;

    /* JADX INFO: loaded from: classes3.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
    }

    public MockRewardedAdapter(Context context, String name, O7AdType adType, Handler handler) {
        super(context, name, adType);
        this.mRandom = new Random();
        this.handler = handler;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        this.handler.postDelayed(new Runnable() { // from class: com.outfit7.ads.adapters.MockRewardedAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                int num = MockRewardedAdapter.this.mRandom.nextInt(5);
                switch (num) {
                    case 0:
                        Logger.debug(MockRewardedAdapter.TAG, "%s Callback fail will be sent", (Object) MockRewardedAdapter.this.getName());
                        MockRewardedAdapter.this.onMockAdFailed();
                        break;
                    case 1:
                        Logger.debug(MockRewardedAdapter.TAG, "%s Callback success will be sent", (Object) MockRewardedAdapter.this.getName());
                        MockRewardedAdapter.this.onMockAdLoaded();
                        break;
                    case 2:
                        Logger.debug(MockRewardedAdapter.TAG, "%s No callback will be sent", (Object) MockRewardedAdapter.this.getName());
                        break;
                    case 3:
                        Logger.debug(MockRewardedAdapter.TAG, "%s Callback fail will be sent in %s seconds", MockRewardedAdapter.this.getName(), 2);
                        MockRewardedAdapter.this.handler.postDelayed(new Runnable() { // from class: com.outfit7.ads.adapters.MockRewardedAdapter.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                MockRewardedAdapter.this.onMockAdFailed();
                            }
                        }, 2000);
                        break;
                    case 4:
                        Logger.debug(MockRewardedAdapter.TAG, "%s Callback success will be sent in %s seconds", MockRewardedAdapter.this.getName(), 2);
                        MockRewardedAdapter.this.handler.postDelayed(new Runnable() { // from class: com.outfit7.ads.adapters.MockRewardedAdapter.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                MockRewardedAdapter.this.onMockAdLoaded();
                            }
                        }, 2000);
                        break;
                }
            }
        }, 0L);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        boolean shown = this.mRandom.nextBoolean();
        if (shown) {
            super.onAdShowSuccess();
            Logger.debug(TAG, "%s Callback shown will be sent", (Object) getName());
        } else {
            super.onAdShowFail();
            Logger.debug(TAG, "%s Callback not shown will be sent", (Object) getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMockAdLoaded() {
        super.onAdLoadSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMockAdFailed() {
        super.onAdLoadFailed(O7LoadStatus.OTHER);
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }
}
