package com.outfit7.talkingfriends.vca;

import android.content.Context;
import com.outfit7.talkingfriends.TalkingFriendsApplication;

/* JADX INFO: loaded from: classes4.dex */
public enum GoldCoinsPack {
    FIRST_INSTALL("firstInstallPack", true),
    DAILY("daily", true),
    PUSH("push", true),
    DAILY_REMINDER("dailyReminder", true),
    FACEBOOK_LIKE("fbLike", true),
    TWITTER_FOLLOW("twitterFollow", true),
    YOUTUBE_SUBSCRIBE("youtubeSubscribe", true),
    SUBSCRIBE_TO_NEWSLETTER(TalkingFriendsApplication.PREF_NEWSLETTER, true),
    SUBSCRIBE_TO_PUSH("pushRegister", true),
    OFFER("_offer", true),
    CLIP("_clip", true),
    OFFERWALL("freegoldcoins", true),
    WHEEL_OF_FORTUNE("wheelOfFortune", true),
    STACK(".goldcoins.stack", false),
    POUCH(".goldcoins.pouch", false),
    BAG(".goldcoins.bag", false),
    CHEST(".goldcoins.chest", false),
    VAULT(".goldcoins.vault", false);

    private final boolean free;
    private final String id;

    GoldCoinsPack(String id, boolean free) {
        this.id = id;
        this.free = free;
    }

    public String getFullId(Context context) {
        switch (this) {
            case STACK:
            case POUCH:
            case BAG:
            case CHEST:
            case VAULT:
                return context.getPackageName() + this.id;
            default:
                return this.id;
        }
    }

    public String getId() {
        return this.id;
    }

    public boolean isFree() {
        return this.free;
    }

    public static GoldCoinsPack valueFromId(Context context, String iapId) {
        for (GoldCoinsPack p : values()) {
            if (p.getFullId(context).equals(iapId)) {
                return p;
            }
        }
        return null;
    }
}
