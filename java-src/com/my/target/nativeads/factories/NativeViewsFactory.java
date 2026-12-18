package com.my.target.nativeads.factories;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.views.ChatListAdView;
import com.my.target.nativeads.views.ContentStreamAdView;
import com.my.target.nativeads.views.ContentStreamCardView;
import com.my.target.nativeads.views.ContentWallAdView;
import com.my.target.nativeads.views.MediaAdView;
import com.my.target.nativeads.views.NewsFeedAdView;
import com.my.target.nativeads.views.PromoCardRecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class NativeViewsFactory {
    @NonNull
    public static ChatListAdView getChatListView(@NonNull NativeAd ad, @NonNull Context context) {
        return getChatListView(ad.getBanner(), context);
    }

    @NonNull
    public static ChatListAdView getChatListView(@NonNull Context context) {
        return new ChatListAdView(context);
    }

    @NonNull
    public static ContentStreamCardView getContentStreamCardView(@NonNull Context context) {
        return new ContentStreamCardView(context);
    }

    @NonNull
    public static ContentStreamAdView getContentStreamView(@NonNull NativeAd ad, @NonNull Context context) {
        return getContentStreamView(ad.getBanner(), context);
    }

    @NonNull
    public static ContentStreamAdView getContentStreamView(@Nullable NativePromoBanner banner, @NonNull Context context) {
        ContentStreamAdView contentStreamView = getContentStreamView(context);
        if (banner != null) {
            contentStreamView.setupView(banner);
        }
        return contentStreamView;
    }

    @NonNull
    public static ContentStreamAdView getContentStreamView(@NonNull Context context) {
        return new ContentStreamAdView(context);
    }

    @NonNull
    public static ContentWallAdView getContentWallView(@NonNull NativeAd ad, @NonNull Context context) {
        return getContentWallView(ad.getBanner(), context);
    }

    @NonNull
    public static ContentWallAdView getContentWallView(@NonNull Context context) {
        return new ContentWallAdView(context);
    }

    @NonNull
    public static MediaAdView getMediaAdView(@NonNull Context context) {
        return new MediaAdView(context);
    }

    @NonNull
    public static NewsFeedAdView getNewsFeedView(@NonNull NativeAd ad, @NonNull Context context) {
        return getNewsFeedView(ad.getBanner(), context);
    }

    @NonNull
    public static NewsFeedAdView getNewsFeedView(@NonNull Context context) {
        return new NewsFeedAdView(context);
    }

    @NonNull
    public static PromoCardRecyclerView getPromoCardRecyclerView(@NonNull Context context) {
        return new PromoCardRecyclerView(context);
    }

    @NonNull
    private static ChatListAdView getChatListView(@Nullable NativePromoBanner banner, @NonNull Context context) {
        ChatListAdView chatListView = getChatListView(context);
        chatListView.setupView(banner);
        return chatListView;
    }

    @NonNull
    private static ContentWallAdView getContentWallView(@Nullable NativePromoBanner banner, @NonNull Context context) {
        ContentWallAdView contentWallView = getContentWallView(context);
        contentWallView.setupView(banner);
        return contentWallView;
    }

    @NonNull
    private static NewsFeedAdView getNewsFeedView(@Nullable NativePromoBanner banner, @NonNull Context context) {
        NewsFeedAdView newsFeedView = getNewsFeedView(context);
        newsFeedView.setupView(banner);
        return newsFeedView;
    }
}
