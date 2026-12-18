package com.google.android.gms.tagmanager;

import android.content.Context;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.util.VisibleForTesting;
import com.ironsource.sdk.constants.Constants;
import com.my.target.be;
import com.outfit7.talkingfriends.billing.PurchaseDatabase;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class zzgk extends zzgh {
    private static final String ID = com.google.android.gms.internal.measurement.zza.UNIVERSAL_ANALYTICS.toString();
    private static final String zzbgx = com.google.android.gms.internal.measurement.zzb.ACCOUNT.toString();
    private static final String zzbgy = com.google.android.gms.internal.measurement.zzb.ANALYTICS_PASS_THROUGH.toString();
    private static final String zzbgz = com.google.android.gms.internal.measurement.zzb.ENABLE_ECOMMERCE.toString();
    private static final String zzbha = com.google.android.gms.internal.measurement.zzb.ECOMMERCE_USE_DATA_LAYER.toString();
    private static final String zzbhb = com.google.android.gms.internal.measurement.zzb.ECOMMERCE_MACRO_DATA.toString();
    private static final String zzbhc = com.google.android.gms.internal.measurement.zzb.ANALYTICS_FIELDS.toString();
    private static final String zzbhd = com.google.android.gms.internal.measurement.zzb.TRACK_TRANSACTION.toString();
    private static final String zzbhe = com.google.android.gms.internal.measurement.zzb.TRANSACTION_DATALAYER_MAP.toString();
    private static final String zzbhf = com.google.android.gms.internal.measurement.zzb.TRANSACTION_ITEM_DATALAYER_MAP.toString();
    private static final List<String> zzbhg = Arrays.asList(ProductAction.ACTION_DETAIL, "checkout", ProductAction.ACTION_CHECKOUT_OPTION, "click", ProductAction.ACTION_ADD, ProductAction.ACTION_REMOVE, "purchase", ProductAction.ACTION_REFUND);
    private static final Pattern zzbhh = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzbhi = Pattern.compile("metric(\\d+)");
    private static Map<String, String> zzbhj;
    private static Map<String, String> zzbhk;
    private final DataLayer zzazg;
    private final Set<String> zzbhl;
    private final zzgf zzbhm;

    public zzgk(Context context, DataLayer dataLayer) {
        this(context, dataLayer, new zzgf(context));
    }

    public static HitBuilders.HitBuilder safedk_HitBuilders$HitBuilder_addImpression_c3c1113730872af5bb1a8d6af91cbfcc(HitBuilders.HitBuilder p0, Product p1, String p2) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addImpression(Lcom/google/android/gms/analytics/ecommerce/Product;Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addImpression(Lcom/google/android/gms/analytics/ecommerce/Product;Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        HitBuilders.HitBuilder hitBuilderAddImpression = p0.addImpression(p1, p2);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addImpression(Lcom/google/android/gms/analytics/ecommerce/Product;Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        return hitBuilderAddImpression;
    }

    public static HitBuilders.HitBuilder safedk_HitBuilders$HitBuilder_addProduct_c5d87962f3987b70e2bed72b0c07a006(HitBuilders.HitBuilder p0, Product p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addProduct(Lcom/google/android/gms/analytics/ecommerce/Product;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addProduct(Lcom/google/android/gms/analytics/ecommerce/Product;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        HitBuilders.HitBuilder hitBuilderAddProduct = p0.addProduct(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addProduct(Lcom/google/android/gms/analytics/ecommerce/Product;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        return hitBuilderAddProduct;
    }

    public static HitBuilders.HitBuilder safedk_HitBuilders$HitBuilder_addPromotion_f34bdee2f4163f7f61f5202cdfb40405(HitBuilders.HitBuilder p0, Promotion p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addPromotion(Lcom/google/android/gms/analytics/ecommerce/Promotion;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addPromotion(Lcom/google/android/gms/analytics/ecommerce/Promotion;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        HitBuilders.HitBuilder hitBuilderAddPromotion = p0.addPromotion(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->addPromotion(Lcom/google/android/gms/analytics/ecommerce/Promotion;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        return hitBuilderAddPromotion;
    }

    public static Map safedk_HitBuilders$HitBuilder_build_f914a1f809432bae2f80509fe06eb763(HitBuilders.HitBuilder p0) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->build()Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->build()Ljava/util/Map;");
        Map<String, String> mapBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->build()Ljava/util/Map;");
        return mapBuild;
    }

    public static HitBuilders.HitBuilder safedk_HitBuilders$HitBuilder_setAll_3625991cfec34230e8bed6299adda83e(HitBuilders.HitBuilder p0, Map p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->setAll(Ljava/util/Map;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->setAll(Ljava/util/Map;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        HitBuilders.HitBuilder all = p0.setAll(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->setAll(Ljava/util/Map;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        return all;
    }

    public static HitBuilders.HitBuilder safedk_HitBuilders$HitBuilder_setProductAction_8e113de82badc2fdc59e25fa4a14a96f(HitBuilders.HitBuilder p0, ProductAction p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->setProductAction(Lcom/google/android/gms/analytics/ecommerce/ProductAction;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->setProductAction(Lcom/google/android/gms/analytics/ecommerce/ProductAction;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        HitBuilders.HitBuilder productAction = p0.setProductAction(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->setProductAction(Lcom/google/android/gms/analytics/ecommerce/ProductAction;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        return productAction;
    }

    public static HitBuilders.HitBuilder safedk_HitBuilders$HitBuilder_set_0fbfe2c4321412b5313aad5d799a02e6(HitBuilders.HitBuilder p0, String p1, String p2) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->set(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->set(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        HitBuilders.HitBuilder hitBuilder = p0.set(p1, p2);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;->set(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/gms/analytics/HitBuilders$HitBuilder;");
        return hitBuilder;
    }

    public static HitBuilders.ScreenViewBuilder safedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b() {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/HitBuilders$ScreenViewBuilder;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/HitBuilders$ScreenViewBuilder;-><init>()V");
        HitBuilders.ScreenViewBuilder screenViewBuilder = new HitBuilders.ScreenViewBuilder();
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/HitBuilders$ScreenViewBuilder;-><init>()V");
        return screenViewBuilder;
    }

    public static ProductAction safedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c24(String p0) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;-><init>(Ljava/lang/String;)V");
        ProductAction productAction = new ProductAction(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;-><init>(Ljava/lang/String;)V");
        return productAction;
    }

    public static ProductAction safedk_ProductAction_setCheckoutOptions_6168bddaa744e9e3b79ab5ca53d4c96c(ProductAction p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setCheckoutOptions(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setCheckoutOptions(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction checkoutOptions = p0.setCheckoutOptions(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setCheckoutOptions(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return checkoutOptions;
    }

    public static ProductAction safedk_ProductAction_setCheckoutStep_755fd4858535fce5086c1c62ed29df34(ProductAction p0, int p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setCheckoutStep(I)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setCheckoutStep(I)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction checkoutStep = p0.setCheckoutStep(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setCheckoutStep(I)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return checkoutStep;
    }

    public static ProductAction safedk_ProductAction_setProductActionList_563c439d0f8deb4549a49680729ef949(ProductAction p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setProductActionList(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setProductActionList(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction productActionList = p0.setProductActionList(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setProductActionList(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return productActionList;
    }

    public static ProductAction safedk_ProductAction_setTransactionAffiliation_74b6f5187a87700b51d9264c59929314(ProductAction p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionAffiliation(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionAffiliation(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction transactionAffiliation = p0.setTransactionAffiliation(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionAffiliation(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return transactionAffiliation;
    }

    public static ProductAction safedk_ProductAction_setTransactionCouponCode_b45aa7a4094e40e430d3bc92a65094b3(ProductAction p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionCouponCode(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionCouponCode(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction transactionCouponCode = p0.setTransactionCouponCode(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionCouponCode(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return transactionCouponCode;
    }

    public static ProductAction safedk_ProductAction_setTransactionId_a6b3bf027148c7f104b7395aa2ac6aae(ProductAction p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction transactionId = p0.setTransactionId(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return transactionId;
    }

    public static ProductAction safedk_ProductAction_setTransactionRevenue_9e082acb32b3f268326ac6a806932742(ProductAction p0, double p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionRevenue(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionRevenue(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction transactionRevenue = p0.setTransactionRevenue(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionRevenue(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return transactionRevenue;
    }

    public static ProductAction safedk_ProductAction_setTransactionShipping_ed36a21178fbddff8dd22bb3a917bb73(ProductAction p0, double p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionShipping(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionShipping(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction transactionShipping = p0.setTransactionShipping(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionShipping(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return transactionShipping;
    }

    public static ProductAction safedk_ProductAction_setTransactionTax_71a05f632b8aff58bc4f2d3f15ff5fcb(ProductAction p0, double p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionTax(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionTax(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        ProductAction transactionTax = p0.setTransactionTax(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/ProductAction;->setTransactionTax(D)Lcom/google/android/gms/analytics/ecommerce/ProductAction;");
        return transactionTax;
    }

    public static Product safedk_Product_init_83302bddceaf6ba6d991be3c90338ba0() {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;-><init>()V");
        Product product = new Product();
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;-><init>()V");
        return product;
    }

    public static Product safedk_Product_setBrand_4ef38857c851d49a3bcc26376a675d62(Product p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setBrand(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setBrand(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product brand = p0.setBrand(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setBrand(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return brand;
    }

    public static Product safedk_Product_setCategory_6edfc90e3095d521ae74fe8befa5352f(Product p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setCategory(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setCategory(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product category = p0.setCategory(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setCategory(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return category;
    }

    public static Product safedk_Product_setCouponCode_502ea2484b23f00a0e63933a4551df9f(Product p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setCouponCode(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setCouponCode(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product couponCode = p0.setCouponCode(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setCouponCode(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return couponCode;
    }

    public static Product safedk_Product_setCustomDimension_12a9ef627c4a48f632e096aa317cd2dd(Product p0, int p1, String p2) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setCustomDimension(ILjava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setCustomDimension(ILjava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product customDimension = p0.setCustomDimension(p1, p2);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setCustomDimension(ILjava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return customDimension;
    }

    public static Product safedk_Product_setCustomMetric_2f1f580312f857c788d8d6bbb800f051(Product p0, int p1, int p2) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setCustomMetric(II)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setCustomMetric(II)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product customMetric = p0.setCustomMetric(p1, p2);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setCustomMetric(II)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return customMetric;
    }

    public static Product safedk_Product_setId_8a41eedbd0ea295f9c1051417c93666d(Product p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product id = p0.setId(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return id;
    }

    public static Product safedk_Product_setName_22935f5e83622887a3daa8d6f80eab67(Product p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setName(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setName(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product name = p0.setName(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setName(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return name;
    }

    public static Product safedk_Product_setPosition_6af73d57bd358bd08f43144f5b591583(Product p0, int p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setPosition(I)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setPosition(I)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product position = p0.setPosition(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setPosition(I)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return position;
    }

    public static Product safedk_Product_setPrice_9b6af6823be89a8bbe6bd3ed28ee47c1(Product p0, double p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setPrice(D)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setPrice(D)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product price = p0.setPrice(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setPrice(D)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return price;
    }

    public static Product safedk_Product_setQuantity_e9cd593ac143825036ebd17e9d21e634(Product p0, int p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setQuantity(I)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setQuantity(I)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product quantity = p0.setQuantity(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setQuantity(I)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return quantity;
    }

    public static Product safedk_Product_setVariant_eef5279602f858602ed843beda20e52b(Product p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Product;->setVariant(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Product;->setVariant(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        Product variant = p0.setVariant(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Product;->setVariant(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Product;");
        return variant;
    }

    public static Promotion safedk_Promotion_init_c51dd0ed7ff440cf76a5a0944fcec12e() {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Promotion;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Promotion;-><init>()V");
        Promotion promotion = new Promotion();
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Promotion;-><init>()V");
        return promotion;
    }

    public static Promotion safedk_Promotion_setCreative_1720ae325f8ee691c4fab2bafd2b7f01(Promotion p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Promotion;->setCreative(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Promotion;->setCreative(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        Promotion creative = p0.setCreative(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Promotion;->setCreative(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        return creative;
    }

    public static Promotion safedk_Promotion_setId_2b3036a6abab8220adaa03032e834922(Promotion p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Promotion;->setId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Promotion;->setId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        Promotion id = p0.setId(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Promotion;->setId(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        return id;
    }

    public static Promotion safedk_Promotion_setName_2182833068c2205939c2f19ef33fa247(Promotion p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Promotion;->setName(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Promotion;->setName(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        Promotion name = p0.setName(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Promotion;->setName(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        return name;
    }

    public static Promotion safedk_Promotion_setPosition_57645d94a6a5189886ccaec8083566c2(Promotion p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/ecommerce/Promotion;->setPosition(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/ecommerce/Promotion;->setPosition(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        Promotion position = p0.setPosition(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/ecommerce/Promotion;->setPosition(Ljava/lang/String;)Lcom/google/android/gms/analytics/ecommerce/Promotion;");
        return position;
    }

    public static void safedk_Tracker_enableAdvertisingIdCollection_de31de022afdb7b94f0b3fa1d9a7c129(Tracker p0, boolean p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/Tracker;->enableAdvertisingIdCollection(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/Tracker;->enableAdvertisingIdCollection(Z)V");
            p0.enableAdvertisingIdCollection(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/Tracker;->enableAdvertisingIdCollection(Z)V");
        }
    }

    public static void safedk_Tracker_send_81e2bae2fbb80e1496791934174dd1ee(Tracker p0, Map p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/Tracker;->send(Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/Tracker;->send(Ljava/util/Map;)V");
            p0.send(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/Tracker;->send(Ljava/util/Map;)V");
        }
    }

    @VisibleForTesting
    private zzgk(Context context, DataLayer dataLayer, zzgf zzgfVar) {
        super(ID, new String[0]);
        this.zzazg = dataLayer;
        this.zzbhm = zzgfVar;
        this.zzbhl = new HashSet();
        this.zzbhl.add("");
        this.zzbhl.add("0");
        this.zzbhl.add("false");
    }

    private static boolean zzc(Map<String, com.google.android.gms.internal.measurement.zzp> map, String str) {
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(str);
        if (zzpVar == null) {
            return false;
        }
        return zzgj.zzg(zzpVar).booleanValue();
    }

    @Override // com.google.android.gms.tagmanager.zzgh
    public final void zzg(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        Map<String, String> mapZzi;
        Map<String, String> mapZzi2;
        Map map2;
        List<Map> list;
        ProductAction productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c24;
        boolean z = false;
        List<Map> list2 = null;
        Tracker trackerZzdy = this.zzbhm.zzdy("_GTM_DEFAULT_TRACKER_");
        safedk_Tracker_enableAdvertisingIdCollection_de31de022afdb7b94f0b3fa1d9a7c129(trackerZzdy, zzc(map, "collect_adid"));
        if (zzc(map, zzbgz)) {
            HitBuilders.ScreenViewBuilder screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b = safedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b();
            Map<String, String> mapZzj = zzj(map.get(zzbhc));
            safedk_HitBuilders$HitBuilder_setAll_3625991cfec34230e8bed6299adda83e(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b, mapZzj);
            if (zzc(map, zzbha)) {
                Object obj = this.zzazg.get("ecommerce");
                map2 = obj instanceof Map ? (Map) obj : null;
            } else {
                Object objZzh = zzgj.zzh(map.get(zzbhb));
                map2 = objZzh instanceof Map ? (Map) objZzh : null;
            }
            if (map2 != null) {
                String str = mapZzj.get("&cu");
                if (str == null) {
                    str = (String) map2.get("currencyCode");
                }
                if (str != null) {
                    safedk_HitBuilders$HitBuilder_set_0fbfe2c4321412b5313aad5d799a02e6(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b, "&cu", str);
                }
                Object obj2 = map2.get("impressions");
                if (obj2 instanceof List) {
                    for (Map map3 : (List) obj2) {
                        try {
                            safedk_HitBuilders$HitBuilder_addImpression_c3c1113730872af5bb1a8d6af91cbfcc(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b, zzi((Map<String, Object>) map3), (String) map3.get(SchemaSymbols.ATTVAL_LIST));
                        } catch (RuntimeException e) {
                            String strValueOf = String.valueOf(e.getMessage());
                            zzdi.e(strValueOf.length() != 0 ? "Failed to extract a product from DataLayer. ".concat(strValueOf) : new String("Failed to extract a product from DataLayer. "));
                        }
                    }
                }
                if (map2.containsKey("promoClick")) {
                    list = (List) ((Map) map2.get("promoClick")).get("promotions");
                } else {
                    list = map2.containsKey("promoView") ? (List) ((Map) map2.get("promoView")).get("promotions") : null;
                }
                if (list == null) {
                    z = true;
                } else {
                    for (Map map4 : list) {
                        try {
                            Promotion promotionSafedk_Promotion_init_c51dd0ed7ff440cf76a5a0944fcec12e = safedk_Promotion_init_c51dd0ed7ff440cf76a5a0944fcec12e();
                            String str2 = (String) map4.get("id");
                            if (str2 != null) {
                                safedk_Promotion_setId_2b3036a6abab8220adaa03032e834922(promotionSafedk_Promotion_init_c51dd0ed7ff440cf76a5a0944fcec12e, String.valueOf(str2));
                            }
                            String str3 = (String) map4.get("name");
                            if (str3 != null) {
                                safedk_Promotion_setName_2182833068c2205939c2f19ef33fa247(promotionSafedk_Promotion_init_c51dd0ed7ff440cf76a5a0944fcec12e, String.valueOf(str3));
                            }
                            String str4 = (String) map4.get("creative");
                            if (str4 != null) {
                                safedk_Promotion_setCreative_1720ae325f8ee691c4fab2bafd2b7f01(promotionSafedk_Promotion_init_c51dd0ed7ff440cf76a5a0944fcec12e, String.valueOf(str4));
                            }
                            String str5 = (String) map4.get(Constants.ParametersKeys.POSITION);
                            if (str5 != null) {
                                safedk_Promotion_setPosition_57645d94a6a5189886ccaec8083566c2(promotionSafedk_Promotion_init_c51dd0ed7ff440cf76a5a0944fcec12e, String.valueOf(str5));
                            }
                            safedk_HitBuilders$HitBuilder_addPromotion_f34bdee2f4163f7f61f5202cdfb40405(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b, promotionSafedk_Promotion_init_c51dd0ed7ff440cf76a5a0944fcec12e);
                        } catch (RuntimeException e2) {
                            String strValueOf2 = String.valueOf(e2.getMessage());
                            zzdi.e(strValueOf2.length() != 0 ? "Failed to extract a promotion from DataLayer. ".concat(strValueOf2) : new String("Failed to extract a promotion from DataLayer. "));
                        }
                    }
                    if (map2.containsKey("promoClick")) {
                        safedk_HitBuilders$HitBuilder_set_0fbfe2c4321412b5313aad5d799a02e6(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b, "&promoa", "click");
                    } else {
                        safedk_HitBuilders$HitBuilder_set_0fbfe2c4321412b5313aad5d799a02e6(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b, "&promoa", "view");
                        z = true;
                    }
                }
                if (z) {
                    for (String str6 : zzbhg) {
                        if (map2.containsKey(str6)) {
                            Map map5 = (Map) map2.get(str6);
                            List list3 = (List) map5.get("products");
                            if (list3 != null) {
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    try {
                                        safedk_HitBuilders$HitBuilder_addProduct_c5d87962f3987b70e2bed72b0c07a006(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b, zzi((Map<String, Object>) it.next()));
                                    } catch (RuntimeException e3) {
                                        String strValueOf3 = String.valueOf(e3.getMessage());
                                        zzdi.e(strValueOf3.length() != 0 ? "Failed to extract a product from DataLayer. ".concat(strValueOf3) : new String("Failed to extract a product from DataLayer. "));
                                    }
                                }
                            }
                            try {
                                if (map5.containsKey("actionField")) {
                                    Map map6 = (Map) map5.get("actionField");
                                    ProductAction productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25 = safedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c24(str6);
                                    Object obj3 = map6.get("id");
                                    if (obj3 != null) {
                                        safedk_ProductAction_setTransactionId_a6b3bf027148c7f104b7395aa2ac6aae(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, String.valueOf(obj3));
                                    }
                                    Object obj4 = map6.get("affiliation");
                                    if (obj4 != null) {
                                        safedk_ProductAction_setTransactionAffiliation_74b6f5187a87700b51d9264c59929314(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, String.valueOf(obj4));
                                    }
                                    Object obj5 = map6.get("coupon");
                                    if (obj5 != null) {
                                        safedk_ProductAction_setTransactionCouponCode_b45aa7a4094e40e430d3bc92a65094b3(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, String.valueOf(obj5));
                                    }
                                    Object obj6 = map6.get(SchemaSymbols.ATTVAL_LIST);
                                    if (obj6 != null) {
                                        safedk_ProductAction_setProductActionList_563c439d0f8deb4549a49680729ef949(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, String.valueOf(obj6));
                                    }
                                    Object obj7 = map6.get("option");
                                    if (obj7 != null) {
                                        safedk_ProductAction_setCheckoutOptions_6168bddaa744e9e3b79ab5ca53d4c96c(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, String.valueOf(obj7));
                                    }
                                    Object obj8 = map6.get("revenue");
                                    if (obj8 != null) {
                                        safedk_ProductAction_setTransactionRevenue_9e082acb32b3f268326ac6a806932742(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, zzn(obj8).doubleValue());
                                    }
                                    Object obj9 = map6.get("tax");
                                    if (obj9 != null) {
                                        safedk_ProductAction_setTransactionTax_71a05f632b8aff58bc4f2d3f15ff5fcb(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, zzn(obj9).doubleValue());
                                    }
                                    Object obj10 = map6.get("shipping");
                                    if (obj10 != null) {
                                        safedk_ProductAction_setTransactionShipping_ed36a21178fbddff8dd22bb3a917bb73(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, zzn(obj10).doubleValue());
                                    }
                                    Object obj11 = map6.get("step");
                                    if (obj11 != null) {
                                        safedk_ProductAction_setCheckoutStep_755fd4858535fce5086c1c62ed29df34(productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25, zzo(obj11).intValue());
                                    }
                                    productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c24 = productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c25;
                                } else {
                                    productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c24 = safedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c24(str6);
                                }
                                safedk_HitBuilders$HitBuilder_setProductAction_8e113de82badc2fdc59e25fa4a14a96f(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b, productActionSafedk_ProductAction_init_30d922a1343327ba1484ebdcc9b49c24);
                                break;
                            } catch (RuntimeException e4) {
                                String strValueOf4 = String.valueOf(e4.getMessage());
                                zzdi.e(strValueOf4.length() != 0 ? "Failed to extract a product action from DataLayer. ".concat(strValueOf4) : new String("Failed to extract a product action from DataLayer. "));
                                break;
                            }
                        }
                    }
                }
            }
            safedk_Tracker_send_81e2bae2fbb80e1496791934174dd1ee(trackerZzdy, safedk_HitBuilders$HitBuilder_build_f914a1f809432bae2f80509fe06eb763(screenViewBuilderSafedk_HitBuilders$ScreenViewBuilder_init_91bc7b4db84ddd2b77499013f31d8f3b));
            return;
        }
        if (zzc(map, zzbgy)) {
            safedk_Tracker_send_81e2bae2fbb80e1496791934174dd1ee(trackerZzdy, zzj(map.get(zzbhc)));
            return;
        }
        if (zzc(map, zzbhd)) {
            String strZzed = zzed("transactionId");
            if (strZzed == null) {
                zzdi.e("Cannot find transactionId in data layer.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            try {
                Map<String, String> mapZzj2 = zzj(map.get(zzbhc));
                mapZzj2.put("&t", "transaction");
                com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzbhe);
                if (zzpVar != null) {
                    mapZzi = zzi(zzpVar);
                } else {
                    if (zzbhj == null) {
                        HashMap map7 = new HashMap();
                        map7.put("transactionId", "&ti");
                        map7.put("transactionAffiliation", "&ta");
                        map7.put("transactionTax", "&tt");
                        map7.put("transactionShipping", "&ts");
                        map7.put("transactionTotal", "&tr");
                        map7.put("transactionCurrency", "&cu");
                        zzbhj = map7;
                    }
                    mapZzi = zzbhj;
                }
                for (Map.Entry<String, String> entry : mapZzi.entrySet()) {
                    zzd(mapZzj2, entry.getValue(), zzed(entry.getKey()));
                }
                arrayList.add(mapZzj2);
                Object obj12 = this.zzazg.get("transactionProducts");
                if (obj12 != null) {
                    if (!(obj12 instanceof List)) {
                        throw new IllegalArgumentException("transactionProducts should be of type List.");
                    }
                    Iterator it2 = ((List) obj12).iterator();
                    while (it2.hasNext()) {
                        if (!(it2.next() instanceof Map)) {
                            throw new IllegalArgumentException("Each element of transactionProducts should be of type Map.");
                        }
                    }
                    list2 = (List) obj12;
                }
                if (list2 != null) {
                    for (Map map8 : list2) {
                        if (map8.get("name") == null) {
                            zzdi.e("Unable to send transaction item hit due to missing 'name' field.");
                            return;
                        }
                        Map<String, String> mapZzj3 = zzj(map.get(zzbhc));
                        mapZzj3.put("&t", "item");
                        mapZzj3.put("&ti", strZzed);
                        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzbhf);
                        if (zzpVar2 != null) {
                            mapZzi2 = zzi(zzpVar2);
                        } else {
                            if (zzbhk == null) {
                                HashMap map9 = new HashMap();
                                map9.put("name", "&in");
                                map9.put(AppLovinEventParameters.PRODUCT_IDENTIFIER, "&ic");
                                map9.put(be.a.CATEGORY, "&iv");
                                map9.put("price", "&ip");
                                map9.put(PurchaseDatabase.PURCHASED_QUANTITY_COL, "&iq");
                                map9.put("currency", "&cu");
                                zzbhk = map9;
                            }
                            mapZzi2 = zzbhk;
                        }
                        for (Map.Entry<String, String> entry2 : mapZzi2.entrySet()) {
                            zzd(mapZzj3, entry2.getValue(), (String) map8.get(entry2.getKey()));
                        }
                        arrayList.add(mapZzj3);
                    }
                }
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj13 = arrayList2.get(i);
                    i++;
                    safedk_Tracker_send_81e2bae2fbb80e1496791934174dd1ee(trackerZzdy, (Map) obj13);
                }
                return;
            } catch (IllegalArgumentException e5) {
                zzdi.zza("Unable to send transaction", e5);
                return;
            }
        }
        zzdi.zzab("Ignoring unknown tag.");
    }

    private final String zzed(String str) {
        Object obj = this.zzazg.get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private static void zzd(Map<String, String> map, String str, String str2) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    private static Product zzi(Map<String, Object> map) {
        Product productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0 = safedk_Product_init_83302bddceaf6ba6d991be3c90338ba0();
        Object obj = map.get("id");
        if (obj != null) {
            safedk_Product_setId_8a41eedbd0ea295f9c1051417c93666d(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, String.valueOf(obj));
        }
        Object obj2 = map.get("name");
        if (obj2 != null) {
            safedk_Product_setName_22935f5e83622887a3daa8d6f80eab67(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, String.valueOf(obj2));
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            safedk_Product_setBrand_4ef38857c851d49a3bcc26376a675d62(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, String.valueOf(obj3));
        }
        Object obj4 = map.get(be.a.CATEGORY);
        if (obj4 != null) {
            safedk_Product_setCategory_6edfc90e3095d521ae74fe8befa5352f(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            safedk_Product_setVariant_eef5279602f858602ed843beda20e52b(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, String.valueOf(obj5));
        }
        Object obj6 = map.get("coupon");
        if (obj6 != null) {
            safedk_Product_setCouponCode_502ea2484b23f00a0e63933a4551df9f(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, String.valueOf(obj6));
        }
        Object obj7 = map.get(Constants.ParametersKeys.POSITION);
        if (obj7 != null) {
            safedk_Product_setPosition_6af73d57bd358bd08f43144f5b591583(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, zzo(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            safedk_Product_setPrice_9b6af6823be89a8bbe6bd3ed28ee47c1(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, zzn(obj8).doubleValue());
        }
        Object obj9 = map.get(PurchaseDatabase.PURCHASED_QUANTITY_COL);
        if (obj9 != null) {
            safedk_Product_setQuantity_e9cd593ac143825036ebd17e9d21e634(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, zzo(obj9).intValue());
        }
        for (String str : map.keySet()) {
            Matcher matcher = zzbhh.matcher(str);
            if (matcher.matches()) {
                try {
                    safedk_Product_setCustomDimension_12a9ef627c4a48f632e096aa317cd2dd(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str)));
                } catch (NumberFormatException e) {
                    String strValueOf = String.valueOf(str);
                    zzdi.zzab(strValueOf.length() != 0 ? "illegal number in custom dimension value: ".concat(strValueOf) : new String("illegal number in custom dimension value: "));
                }
            } else {
                Matcher matcher2 = zzbhi.matcher(str);
                if (matcher2.matches()) {
                    try {
                        safedk_Product_setCustomMetric_2f1f580312f857c788d8d6bbb800f051(productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0, Integer.parseInt(matcher2.group(1)), zzo(map.get(str)).intValue());
                    } catch (NumberFormatException e2) {
                        String strValueOf2 = String.valueOf(str);
                        zzdi.zzab(strValueOf2.length() != 0 ? "illegal number in custom metric value: ".concat(strValueOf2) : new String("illegal number in custom metric value: "));
                    }
                }
            }
        }
        return productSafedk_Product_init_83302bddceaf6ba6d991be3c90338ba0;
    }

    private static Map<String, String> zzi(com.google.android.gms.internal.measurement.zzp zzpVar) {
        Object objZzh = zzgj.zzh(zzpVar);
        if (!(objZzh instanceof Map)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) objZzh).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private final Map<String, String> zzj(com.google.android.gms.internal.measurement.zzp zzpVar) {
        if (zzpVar == null) {
            return new HashMap();
        }
        Map<String, String> mapZzi = zzi(zzpVar);
        if (mapZzi == null) {
            return new HashMap();
        }
        String str = mapZzi.get("&aip");
        if (str != null && this.zzbhl.contains(str.toLowerCase())) {
            mapZzi.remove("&aip");
        }
        return mapZzi;
    }

    private static Double zzn(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf) : new String("Cannot convert the object to Double: "));
            }
        }
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf2) : new String("Cannot convert the object to Double: "));
    }

    private static Integer zzo(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf) : new String("Cannot convert the object to Integer: "));
            }
        }
        if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf2) : new String("Cannot convert the object to Integer: "));
    }

    @Override // com.google.android.gms.tagmanager.zzgh, com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.zzp zze(Map map) {
        return super.zze(map);
    }

    @Override // com.google.android.gms.tagmanager.zzgh, com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ boolean zznb() {
        return super.zznb();
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ Set zzol() {
        return super.zzol();
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ String zzok() {
        return super.zzok();
    }
}
