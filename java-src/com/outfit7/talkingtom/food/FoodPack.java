package com.outfit7.talkingtom.food;

/* JADX INFO: loaded from: classes3.dex */
public enum FoodPack {
    PUSH("push", true),
    FIRST_INSTALL("firstInstallPack", true),
    DAILY_REWARD("dailyReward", true),
    CLIP("_clip", true),
    PLUS100("com.outfit7.talkingtom.food.plus100", false),
    PLUS400("com.outfit7.talkingtom.food.plus400", false),
    UNLIMITED("com.outfit7.talkingtom.food.unlimited", false);

    private final boolean free;
    private final String id;

    FoodPack(String id, boolean free) {
        this.id = id;
        this.free = free;
    }

    public String getId() {
        return this.id;
    }

    public boolean isFree() {
        return this.free;
    }

    public static FoodPack valueFromId(String iapId) {
        for (FoodPack p : values()) {
            if (p.getId().equals(iapId)) {
                return p;
            }
        }
        return null;
    }
}
