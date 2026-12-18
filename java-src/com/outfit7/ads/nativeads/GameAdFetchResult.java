package com.outfit7.ads.nativeads;

/* JADX INFO: loaded from: classes2.dex */
public enum GameAdFetchResult {
    LOADED(0),
    NO_FILL(1),
    ERROR(2),
    TIME_OUT(3),
    MULTI(4),
    OTHER(5);

    private final int type;

    GameAdFetchResult(int type) {
        this.type = type;
    }

    public int getType() {
        return this.type;
    }
}
