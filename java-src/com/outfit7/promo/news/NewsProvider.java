package com.outfit7.promo.news;

import android.app.Activity;
import android.content.Context;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;

/* JADX INFO: loaded from: classes4.dex */
public class NewsProvider {
    private static OnNewsProvider controller;
    private static NewsProvider instance;
    private static NewsPlugin newsPlugin;
    private BigQueryTracker bigQueryTracker;
    private Context context;

    private NewsProvider(Context context, OnNewsProvider controller2) {
        this.context = context;
        controller = controller2;
    }

    public static void init(Context context, OnNewsProvider controller2, BigQueryTracker bigQueryTracker) {
        instance = new NewsProvider(context, controller2);
        instance.bigQueryTracker = bigQueryTracker;
    }

    public static void fetch() {
        if (instance != null) {
            if (newsPlugin == null) {
                newsPlugin = new NewsPlugin((Activity) instance.context);
                newsPlugin.initNews(instance.bigQueryTracker);
            }
            newsPlugin.fetchInterstitialNews();
        }
    }

    public static void show() {
        if (instance != null) {
            newsPlugin.openInterstitialNews();
        }
    }

    public static void readyToShow() {
        if (instance != null && controller != null) {
            controller.onReadyToShow(true);
        }
    }

    public static void showFailed() {
        if (controller != null) {
            controller.onShowFailed();
        }
    }

    public static void loadFailed() {
        if (controller != null) {
            controller.onLoadFailed();
        }
    }

    public static void willClose() {
        if (controller != null) {
            controller.onWillClose();
        }
    }

    public static void adShowSuccess() {
        if (controller != null) {
            controller.onAdShowSuccess();
        }
    }

    public static void onNewsClick() {
        if (controller != null) {
            controller.onNewsClick();
        }
    }

    static void setNewsPlugin(NewsPlugin newsPlugin2) {
        newsPlugin = newsPlugin2;
    }
}
