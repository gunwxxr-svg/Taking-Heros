package com.outfit7.ads.adapters;

import android.content.Context;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.funnetworks.util.NonObfuscatable;

/* JADX INFO: loaded from: classes2.dex */
public class MoPubFloaterAdapter extends FloaterAdapter<GridParams> {
    public MoPubFloaterAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.FloaterAdapter, com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return isTestMode() ? "agltb3B1Yi1pbmNyDQsSBFNpdGUYqZjNFgw" : ((GridParams) getGridParams()).placement;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.FloaterAdapter, com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String placement;

        public GridParams() {
        }

        public GridParams(String placement) {
            this.placement = placement;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }
}
