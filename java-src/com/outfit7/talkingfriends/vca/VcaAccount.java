package com.outfit7.talkingfriends.vca;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.NonObfuscatable;

/* JADX INFO: loaded from: classes3.dex */
public class VcaAccount implements NonObfuscatable {
    private int balance;
    private boolean facebookLikeRewarded;
    private boolean newsletterRewarded;
    private boolean pushRewarded;
    private int totalPurchased;
    private boolean twitterFollowRewarded;
    private boolean youtubeSubscribeRewarded;

    public VcaAccount() {
    }

    public VcaAccount(VcaAccount account) {
        this(account.getBalance(), account.getTotalPurchased(), account.isFacebookLikeRewarded(), account.isNewsletterRewarded(), account.isPushRewarded(), account.isTwitterFollowRewarded(), account.isYouTubeSubscribeRewarded());
    }

    public VcaAccount(int balance, int totalPurchased, boolean facebookLikeRewarded, boolean newsletterRewarded, boolean pushRewarded, boolean twitterFollowRewarded, boolean youtubeSubscribeRewarded) {
        this.balance = balance;
        this.totalPurchased = totalPurchased;
        this.facebookLikeRewarded = facebookLikeRewarded;
        this.newsletterRewarded = newsletterRewarded;
        this.pushRewarded = pushRewarded;
        this.twitterFollowRewarded = twitterFollowRewarded;
        this.youtubeSubscribeRewarded = youtubeSubscribeRewarded;
    }

    void credit(int amount) {
        this.balance += amount;
    }

    void purchased(int amount) {
        this.totalPurchased += amount;
    }

    void debit(int amount) {
        this.balance -= amount;
    }

    void refunded(int amount) {
        this.totalPurchased -= amount;
    }

    public boolean canDebit(int amount) {
        Preconditions.checkArgument(amount >= 0, "amount must be >= 0");
        return amount <= this.balance;
    }

    public int getBalance() {
        return this.balance;
    }

    public int getTotalPurchased() {
        return this.totalPurchased;
    }

    public boolean isFacebookLikeRewarded() {
        return this.facebookLikeRewarded;
    }

    void setFacebookLikeRewarded(boolean facebookLikeRewarded) {
        this.facebookLikeRewarded = facebookLikeRewarded;
    }

    public boolean isNewsletterRewarded() {
        return this.newsletterRewarded;
    }

    void setNewsletterRewarded(boolean newsletterRewarded) {
        this.newsletterRewarded = newsletterRewarded;
    }

    public boolean isPushRewarded() {
        return this.pushRewarded;
    }

    void setPushRewarded(boolean pushRewarded) {
        this.pushRewarded = pushRewarded;
    }

    public boolean isTwitterFollowRewarded() {
        return this.twitterFollowRewarded;
    }

    void setTwitterFollowRewarded(boolean twitterFollowRewarded) {
        this.twitterFollowRewarded = twitterFollowRewarded;
    }

    public boolean isYouTubeSubscribeRewarded() {
        return this.youtubeSubscribeRewarded;
    }

    void setYouTubeSubscribeRewarded(boolean youtubeSubscribeRewarded) {
        this.youtubeSubscribeRewarded = youtubeSubscribeRewarded;
    }

    public String toString() {
        return "VcaAccount [balance=" + this.balance + ", totalPurchased=" + this.totalPurchased + ", facebookLikeRewarded=" + this.facebookLikeRewarded + ", newsletterRewarded=" + this.newsletterRewarded + ", pushRewarded=" + this.pushRewarded + ", twitterFollowRewarded=" + this.twitterFollowRewarded + ", youtubeSubscribeRewarded=" + this.youtubeSubscribeRewarded + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
