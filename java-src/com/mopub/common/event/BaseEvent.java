package com.mopub.common.event;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.mopub.common.ClientMetadata;
import com.mopub.common.Preconditions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseEvent {

    @Nullable
    private final String mAdCreativeId;

    @Nullable
    private final Double mAdHeightPx;

    @Nullable
    private final String mAdNetworkType;

    @Nullable
    private final String mAdType;

    @Nullable
    private final String mAdUnitId;

    @Nullable
    private final Double mAdWidthPx;

    @NonNull
    private final Category mCategory;

    @Nullable
    private ClientMetadata mClientMetaData;

    @Nullable
    private final Integer mDeviceScreenHeightDip;

    @Nullable
    private final Integer mDeviceScreenWidthDip;

    @Nullable
    private final String mDspCreativeId;

    @Nullable
    private final Double mGeoAccuracy;

    @Nullable
    private final Double mGeoLat;

    @Nullable
    private final Double mGeoLon;

    @Nullable
    private final String mIsoCountryCode;

    @NonNull
    private final Name mName;

    @Nullable
    private final String mNetworkOperator;

    @Nullable
    private final String mNetworkOperatorName;

    @Nullable
    private final ClientMetadata.MoPubNetworkType mNetworkType;

    @Nullable
    private final Double mPerformanceDurationMs;

    @Nullable
    private final String mRequestId;

    @Nullable
    private final Integer mRequestRetries;

    @Nullable
    private final Integer mRequestStatusCode;

    @Nullable
    private final String mRequestUri;
    private final double mSamplingRate;

    @NonNull
    private final ScribeCategory mScribeCategory;

    @Nullable
    private final SdkProduct mSdkProduct;

    @Nullable
    private final String mSimIsoCountryCode;

    @Nullable
    private final String mSimOperator;

    @Nullable
    private final String mSimOperatorName;
    private final long mTimestampUtcMs;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class ScribeCategory {
        private static final /* synthetic */ ScribeCategory[] $VALUES = null;
        public static final ScribeCategory EXCHANGE_CLIENT_ERROR = null;
        public static final ScribeCategory EXCHANGE_CLIENT_EVENT = null;

        @NonNull
        private final String mScribeCategory;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/event/BaseEvent$ScribeCategory;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/event/BaseEvent$ScribeCategory;-><clinit>()V");
            safedk_BaseEvent$ScribeCategory_clinit_00998619ed789965f620229b14e3ddd9();
            startTimeStats.stopMeasure("Lcom/mopub/common/event/BaseEvent$ScribeCategory;-><clinit>()V");
        }

        public static ScribeCategory valueOf(String name) {
            return (ScribeCategory) Enum.valueOf(ScribeCategory.class, name);
        }

        public static ScribeCategory[] values() {
            return (ScribeCategory[]) $VALUES.clone();
        }

        static void safedk_BaseEvent$ScribeCategory_clinit_00998619ed789965f620229b14e3ddd9() {
            EXCHANGE_CLIENT_EVENT = new ScribeCategory("EXCHANGE_CLIENT_EVENT", 0, "exchange_client_event");
            EXCHANGE_CLIENT_ERROR = new ScribeCategory("EXCHANGE_CLIENT_ERROR", 1, "exchange_client_error");
            $VALUES = new ScribeCategory[]{EXCHANGE_CLIENT_EVENT, EXCHANGE_CLIENT_ERROR};
        }

        private ScribeCategory(@NonNull String str, int i, String scribeCategory) {
            super(str, i);
            this.mScribeCategory = scribeCategory;
        }

        @NonNull
        public String getCategory() {
            return this.mScribeCategory;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    public static final class SdkProduct {
        private static final /* synthetic */ SdkProduct[] $VALUES = null;
        public static final SdkProduct NATIVE = null;
        public static final SdkProduct NONE = null;
        public static final SdkProduct WEB_VIEW = null;
        private final int mType;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/event/BaseEvent$SdkProduct;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/event/BaseEvent$SdkProduct;-><clinit>()V");
            safedk_BaseEvent$SdkProduct_clinit_84f083e35d4fa34681b5f9421f1a4320();
            startTimeStats.stopMeasure("Lcom/mopub/common/event/BaseEvent$SdkProduct;-><clinit>()V");
        }

        public static SdkProduct valueOf(String name) {
            return (SdkProduct) Enum.valueOf(SdkProduct.class, name);
        }

        public static SdkProduct[] values() {
            return (SdkProduct[]) $VALUES.clone();
        }

        static void safedk_BaseEvent$SdkProduct_clinit_84f083e35d4fa34681b5f9421f1a4320() {
            NONE = new SdkProduct(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0, 0);
            WEB_VIEW = new SdkProduct("WEB_VIEW", 1, 1);
            NATIVE = new SdkProduct("NATIVE", 2, 2);
            $VALUES = new SdkProduct[]{NONE, WEB_VIEW, NATIVE};
        }

        private SdkProduct(String str, int i, int type) {
            super(str, i);
            this.mType = type;
        }

        public int getType() {
            return this.mType;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class AppPlatform {
        private static final /* synthetic */ AppPlatform[] $VALUES = null;
        public static final AppPlatform ANDROID = null;
        public static final AppPlatform IOS = null;
        public static final AppPlatform MOBILE_WEB = null;
        public static final AppPlatform NONE = null;
        private final int mType;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/event/BaseEvent$AppPlatform;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/event/BaseEvent$AppPlatform;-><clinit>()V");
            safedk_BaseEvent$AppPlatform_clinit_5073de8ec46912585ecd22b09187c18a();
            startTimeStats.stopMeasure("Lcom/mopub/common/event/BaseEvent$AppPlatform;-><clinit>()V");
        }

        public static AppPlatform valueOf(String name) {
            return (AppPlatform) Enum.valueOf(AppPlatform.class, name);
        }

        public static AppPlatform[] values() {
            return (AppPlatform[]) $VALUES.clone();
        }

        static void safedk_BaseEvent$AppPlatform_clinit_5073de8ec46912585ecd22b09187c18a() {
            NONE = new AppPlatform(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0, 0);
            IOS = new AppPlatform("IOS", 1, 1);
            ANDROID = new AppPlatform("ANDROID", 2, 2);
            MOBILE_WEB = new AppPlatform("MOBILE_WEB", 3, 3);
            $VALUES = new AppPlatform[]{NONE, IOS, ANDROID, MOBILE_WEB};
        }

        private AppPlatform(String str, int i, int type) {
            super(str, i);
            this.mType = type;
        }

        public int getType() {
            return this.mType;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class Name {
        private static final /* synthetic */ Name[] $VALUES = null;
        public static final Name AD_DWELL_TIME = null;
        public static final Name AD_REQUEST = null;
        public static final Name CLICK_REQUEST = null;
        public static final Name DOWNLOAD_BUFFERING = null;
        public static final Name DOWNLOAD_FINISHED = null;
        public static final Name DOWNLOAD_START = null;
        public static final Name DOWNLOAD_VIDEO_READY = null;
        public static final Name ERROR_DURING_PLAYBACK = null;
        public static final Name ERROR_FAILED_TO_PLAY = null;
        public static final Name IMPRESSION_REQUEST = null;

        @NonNull
        private final String mName;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/event/BaseEvent$Name;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/event/BaseEvent$Name;-><clinit>()V");
            safedk_BaseEvent$Name_clinit_57bf7993d24201459d5ba63a51f4672a();
            startTimeStats.stopMeasure("Lcom/mopub/common/event/BaseEvent$Name;-><clinit>()V");
        }

        public static Name valueOf(String name) {
            return (Name) Enum.valueOf(Name.class, name);
        }

        public static Name[] values() {
            return (Name[]) $VALUES.clone();
        }

        static void safedk_BaseEvent$Name_clinit_57bf7993d24201459d5ba63a51f4672a() {
            AD_REQUEST = new Name("AD_REQUEST", 0, "ad_request");
            IMPRESSION_REQUEST = new Name("IMPRESSION_REQUEST", 1, "impression_request");
            CLICK_REQUEST = new Name("CLICK_REQUEST", 2, "click_request");
            DOWNLOAD_START = new Name("DOWNLOAD_START", 3, "download_start");
            DOWNLOAD_VIDEO_READY = new Name("DOWNLOAD_VIDEO_READY", 4, "download_video_ready");
            DOWNLOAD_BUFFERING = new Name("DOWNLOAD_BUFFERING", 5, "download_video_buffering");
            DOWNLOAD_FINISHED = new Name("DOWNLOAD_FINISHED", 6, "download_finished");
            ERROR_DURING_PLAYBACK = new Name("ERROR_DURING_PLAYBACK", 7, "error_during_playback");
            ERROR_FAILED_TO_PLAY = new Name("ERROR_FAILED_TO_PLAY", 8, "error_failed_to_play");
            AD_DWELL_TIME = new Name("AD_DWELL_TIME", 9, "clickthrough_dwell_time");
            $VALUES = new Name[]{AD_REQUEST, IMPRESSION_REQUEST, CLICK_REQUEST, DOWNLOAD_START, DOWNLOAD_VIDEO_READY, DOWNLOAD_BUFFERING, DOWNLOAD_FINISHED, ERROR_DURING_PLAYBACK, ERROR_FAILED_TO_PLAY, AD_DWELL_TIME};
        }

        private Name(@NonNull String str, int i, String name) {
            super(str, i);
            this.mName = name;
        }

        @NonNull
        public String getName() {
            return this.mName;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Category {
        private static final /* synthetic */ Category[] $VALUES = null;
        public static final Category AD_INTERACTIONS = null;
        public static final Category NATIVE_VIDEO = null;
        public static final Category REQUESTS = null;

        @NonNull
        private final String mCategory;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/event/BaseEvent$Category;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/event/BaseEvent$Category;-><clinit>()V");
            safedk_BaseEvent$Category_clinit_989baca4cf9fd8d146a5bd5f5f4257d5();
            startTimeStats.stopMeasure("Lcom/mopub/common/event/BaseEvent$Category;-><clinit>()V");
        }

        public static Category valueOf(String name) {
            return (Category) Enum.valueOf(Category.class, name);
        }

        public static Category[] values() {
            return (Category[]) $VALUES.clone();
        }

        static void safedk_BaseEvent$Category_clinit_989baca4cf9fd8d146a5bd5f5f4257d5() {
            REQUESTS = new Category("REQUESTS", 0, "requests");
            NATIVE_VIDEO = new Category("NATIVE_VIDEO", 1, "native_video");
            AD_INTERACTIONS = new Category("AD_INTERACTIONS", 2, "ad_interactions");
            $VALUES = new Category[]{REQUESTS, NATIVE_VIDEO, AD_INTERACTIONS};
        }

        private Category(@NonNull String str, int i, String category) {
            super(str, i);
            this.mCategory = category;
        }

        @NonNull
        public String getCategory() {
            return this.mCategory;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class SamplingRate {
        private static final /* synthetic */ SamplingRate[] $VALUES = null;
        public static final SamplingRate AD_INTERACTIONS = null;
        public static final SamplingRate AD_REQUEST = null;
        public static final SamplingRate NATIVE_VIDEO = null;
        private final double mSamplingRate;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/event/BaseEvent$SamplingRate;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/event/BaseEvent$SamplingRate;-><clinit>()V");
            safedk_BaseEvent$SamplingRate_clinit_765261582afdafcace6431cf7488e35d();
            startTimeStats.stopMeasure("Lcom/mopub/common/event/BaseEvent$SamplingRate;-><clinit>()V");
        }

        public static SamplingRate valueOf(String name) {
            return (SamplingRate) Enum.valueOf(SamplingRate.class, name);
        }

        public static SamplingRate[] values() {
            return (SamplingRate[]) $VALUES.clone();
        }

        static void safedk_BaseEvent$SamplingRate_clinit_765261582afdafcace6431cf7488e35d() {
            AD_REQUEST = new SamplingRate("AD_REQUEST", 0, 0.1d);
            NATIVE_VIDEO = new SamplingRate("NATIVE_VIDEO", 1, 0.1d);
            AD_INTERACTIONS = new SamplingRate("AD_INTERACTIONS", 2, 0.1d);
            $VALUES = new SamplingRate[]{AD_REQUEST, NATIVE_VIDEO, AD_INTERACTIONS};
        }

        private SamplingRate(String str, int i, double samplingRate) {
            super(str, i);
            this.mSamplingRate = samplingRate;
        }

        public double getSamplingRate() {
            return this.mSamplingRate;
        }
    }

    public BaseEvent(@NonNull Builder builder) {
        Preconditions.checkNotNull(builder);
        this.mScribeCategory = builder.mScribeCategory;
        this.mName = builder.mName;
        this.mCategory = builder.mCategory;
        this.mSdkProduct = builder.mSdkProduct;
        this.mAdUnitId = builder.mAdUnitId;
        this.mAdCreativeId = builder.mAdCreativeId;
        this.mAdType = builder.mAdType;
        this.mAdNetworkType = builder.mAdNetworkType;
        this.mAdWidthPx = builder.mAdWidthPx;
        this.mAdHeightPx = builder.mAdHeightPx;
        this.mDspCreativeId = builder.mDspCreativeId;
        this.mGeoLat = builder.mGeoLat;
        this.mGeoLon = builder.mGeoLon;
        this.mGeoAccuracy = builder.mGeoAccuracy;
        this.mPerformanceDurationMs = builder.mPerformanceDurationMs;
        this.mRequestId = builder.mRequestId;
        this.mRequestStatusCode = builder.mRequestStatusCode;
        this.mRequestUri = builder.mRequestUri;
        this.mRequestRetries = builder.mRequestRetries;
        this.mSamplingRate = builder.mSamplingRate;
        this.mTimestampUtcMs = System.currentTimeMillis();
        this.mClientMetaData = ClientMetadata.getInstance();
        if (this.mClientMetaData != null) {
            this.mDeviceScreenWidthDip = Integer.valueOf(this.mClientMetaData.getDeviceScreenWidthDip());
            this.mDeviceScreenHeightDip = Integer.valueOf(this.mClientMetaData.getDeviceScreenHeightDip());
            this.mNetworkType = this.mClientMetaData.getActiveNetworkType();
            this.mNetworkOperator = this.mClientMetaData.getNetworkOperator();
            this.mNetworkOperatorName = this.mClientMetaData.getNetworkOperatorName();
            this.mIsoCountryCode = this.mClientMetaData.getIsoCountryCode();
            this.mSimOperator = this.mClientMetaData.getSimOperator();
            this.mSimOperatorName = this.mClientMetaData.getSimOperatorName();
            this.mSimIsoCountryCode = this.mClientMetaData.getSimIsoCountryCode();
            return;
        }
        this.mDeviceScreenWidthDip = null;
        this.mDeviceScreenHeightDip = null;
        this.mNetworkType = null;
        this.mNetworkOperator = null;
        this.mNetworkOperatorName = null;
        this.mIsoCountryCode = null;
        this.mSimOperator = null;
        this.mSimOperatorName = null;
        this.mSimIsoCountryCode = null;
    }

    @NonNull
    public ScribeCategory getScribeCategory() {
        return this.mScribeCategory;
    }

    @NonNull
    public Name getName() {
        return this.mName;
    }

    @NonNull
    public Category getCategory() {
        return this.mCategory;
    }

    @Nullable
    public SdkProduct getSdkProduct() {
        return this.mSdkProduct;
    }

    @Nullable
    public String getSdkVersion() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getSdkVersion();
    }

    @Nullable
    public String getAdUnitId() {
        return this.mAdUnitId;
    }

    @Nullable
    public String getAdCreativeId() {
        return this.mAdCreativeId;
    }

    @Nullable
    public String getDspCreativeId() {
        return this.mDspCreativeId;
    }

    @Nullable
    public String getAdType() {
        return this.mAdType;
    }

    @Nullable
    public String getAdNetworkType() {
        return this.mAdNetworkType;
    }

    @Nullable
    public Double getAdWidthPx() {
        return this.mAdWidthPx;
    }

    @Nullable
    public Double getAdHeightPx() {
        return this.mAdHeightPx;
    }

    @Nullable
    public AppPlatform getAppPlatform() {
        return AppPlatform.ANDROID;
    }

    @Nullable
    public String getAppName() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getAppName();
    }

    @Nullable
    public String getAppPackageName() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getAppPackageName();
    }

    @Nullable
    public String getAppVersion() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getAppVersion();
    }

    @Nullable
    public String getClientAdvertisingId() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getDeviceId();
    }

    @NonNull
    public String getObfuscatedClientAdvertisingId() {
        return "ifa:XXXX";
    }

    @NonNull
    public Boolean getClientDoNotTrack() {
        return Boolean.valueOf(this.mClientMetaData == null || this.mClientMetaData.isDoNotTrackSet());
    }

    @Nullable
    public String getDeviceManufacturer() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getDeviceManufacturer();
    }

    @Nullable
    public String getDeviceModel() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getDeviceModel();
    }

    @Nullable
    public String getDeviceProduct() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getDeviceProduct();
    }

    @Nullable
    public String getDeviceOsVersion() {
        if (this.mClientMetaData == null) {
            return null;
        }
        return this.mClientMetaData.getDeviceOsVersion();
    }

    @Nullable
    public Integer getDeviceScreenWidthDip() {
        return this.mDeviceScreenWidthDip;
    }

    @Nullable
    public Integer getDeviceScreenHeightDip() {
        return this.mDeviceScreenHeightDip;
    }

    @Nullable
    public Double getGeoLat() {
        return this.mGeoLat;
    }

    @Nullable
    public Double getGeoLon() {
        return this.mGeoLon;
    }

    @Nullable
    public Double getGeoAccuracy() {
        return this.mGeoAccuracy;
    }

    @Nullable
    public Double getPerformanceDurationMs() {
        return this.mPerformanceDurationMs;
    }

    @Nullable
    public ClientMetadata.MoPubNetworkType getNetworkType() {
        return this.mNetworkType;
    }

    @Nullable
    public String getNetworkOperatorCode() {
        return this.mNetworkOperator;
    }

    @Nullable
    public String getNetworkOperatorName() {
        return this.mNetworkOperatorName;
    }

    @Nullable
    public String getNetworkIsoCountryCode() {
        return this.mIsoCountryCode;
    }

    @Nullable
    public String getNetworkSimCode() {
        return this.mSimOperator;
    }

    @Nullable
    public String getNetworkSimOperatorName() {
        return this.mSimOperatorName;
    }

    @Nullable
    public String getNetworkSimIsoCountryCode() {
        return this.mSimIsoCountryCode;
    }

    @Nullable
    public String getRequestId() {
        return this.mRequestId;
    }

    @Nullable
    public Integer getRequestStatusCode() {
        return this.mRequestStatusCode;
    }

    @Nullable
    public String getRequestUri() {
        return this.mRequestUri;
    }

    @Nullable
    public Integer getRequestRetries() {
        return this.mRequestRetries;
    }

    public double getSamplingRate() {
        return this.mSamplingRate;
    }

    @NonNull
    public Long getTimestampUtcMs() {
        return Long.valueOf(this.mTimestampUtcMs);
    }

    public String toString() {
        return "BaseEvent\nScribeCategory: " + getScribeCategory() + "\nName: " + getName() + "\nCategory: " + getCategory() + "\nSdkProduct: " + getSdkProduct() + "\nSdkVersion: " + getSdkVersion() + "\nAdUnitId: " + getAdUnitId() + "\nAdCreativeId: " + getAdCreativeId() + "\nAdType: " + getAdType() + "\nAdNetworkType: " + getAdNetworkType() + "\nAdWidthPx: " + getAdWidthPx() + "\nAdHeightPx: " + getAdHeightPx() + "\nDspCreativeId: " + getDspCreativeId() + "\nAppPlatform: " + getAppPlatform() + "\nAppName: " + getAppName() + "\nAppPackageName: " + getAppPackageName() + "\nAppVersion: " + getAppVersion() + "\nDeviceManufacturer: " + getDeviceManufacturer() + "\nDeviceModel: " + getDeviceModel() + "\nDeviceProduct: " + getDeviceProduct() + "\nDeviceOsVersion: " + getDeviceOsVersion() + "\nDeviceScreenWidth: " + getDeviceScreenWidthDip() + "\nDeviceScreenHeight: " + getDeviceScreenHeightDip() + "\nGeoLat: " + getGeoLat() + "\nGeoLon: " + getGeoLon() + "\nGeoAccuracy: " + getGeoAccuracy() + "\nPerformanceDurationMs: " + getPerformanceDurationMs() + "\nNetworkType: " + getNetworkType() + "\nNetworkOperatorCode: " + getNetworkOperatorCode() + "\nNetworkOperatorName: " + getNetworkOperatorName() + "\nNetworkIsoCountryCode: " + getNetworkIsoCountryCode() + "\nNetworkSimCode: " + getNetworkSimCode() + "\nNetworkSimOperatorName: " + getNetworkSimOperatorName() + "\nNetworkSimIsoCountryCode: " + getNetworkSimIsoCountryCode() + "\nRequestId: " + getRequestId() + "\nRequestStatusCode: " + getRequestStatusCode() + "\nRequestUri: " + getRequestUri() + "\nRequestRetries: " + getRequestRetries() + "\nSamplingRate: " + getSamplingRate() + "\nTimestampUtcMs: " + new SimpleDateFormat().format(new Date(getTimestampUtcMs().longValue())) + "\n";
    }

    public static abstract class Builder {

        @Nullable
        private String mAdCreativeId;

        @Nullable
        private Double mAdHeightPx;

        @Nullable
        private String mAdNetworkType;

        @Nullable
        private String mAdType;

        @Nullable
        private String mAdUnitId;

        @Nullable
        private Double mAdWidthPx;

        @NonNull
        private Category mCategory;

        @Nullable
        private String mDspCreativeId;

        @Nullable
        private Double mGeoAccuracy;

        @Nullable
        private Double mGeoLat;

        @Nullable
        private Double mGeoLon;

        @NonNull
        private Name mName;

        @Nullable
        private Double mPerformanceDurationMs;

        @Nullable
        private String mRequestId;

        @Nullable
        private Integer mRequestRetries;

        @Nullable
        private Integer mRequestStatusCode;

        @Nullable
        private String mRequestUri;
        private double mSamplingRate;

        @NonNull
        private ScribeCategory mScribeCategory;

        @Nullable
        private SdkProduct mSdkProduct;

        public abstract BaseEvent build();

        public Builder(@NonNull ScribeCategory scribeCategory, @NonNull Name name, @NonNull Category category, double samplingRate) {
            Preconditions.checkNotNull(scribeCategory);
            Preconditions.checkNotNull(name);
            Preconditions.checkNotNull(category);
            Preconditions.checkArgument(samplingRate >= 0.0d && samplingRate <= 1.0d);
            this.mScribeCategory = scribeCategory;
            this.mName = name;
            this.mCategory = category;
            this.mSamplingRate = samplingRate;
        }

        @NonNull
        public Builder withSdkProduct(@Nullable SdkProduct sdkProduct) {
            this.mSdkProduct = sdkProduct;
            return this;
        }

        @NonNull
        public Builder withAdUnitId(@Nullable String adUnitId) {
            this.mAdUnitId = adUnitId;
            return this;
        }

        @NonNull
        public Builder withAdCreativeId(@Nullable String adCreativeId) {
            this.mAdCreativeId = adCreativeId;
            return this;
        }

        @NonNull
        public Builder withAdType(@Nullable String adType) {
            this.mAdType = adType;
            return this;
        }

        @NonNull
        public Builder withAdNetworkType(@Nullable String adNetworkType) {
            this.mAdNetworkType = adNetworkType;
            return this;
        }

        @NonNull
        public Builder withAdWidthPx(@Nullable Double adWidthPx) {
            this.mAdWidthPx = adWidthPx;
            return this;
        }

        @NonNull
        public Builder withAdHeightPx(@Nullable Double adHeightPx) {
            this.mAdHeightPx = adHeightPx;
            return this;
        }

        @NonNull
        public Builder withDspCreativeId(@Nullable String dspCreativeId) {
            this.mDspCreativeId = dspCreativeId;
            return this;
        }

        @NonNull
        public Builder withGeoLat(@Nullable Double geoLat) {
            this.mGeoLat = geoLat;
            return this;
        }

        @NonNull
        public Builder withGeoLon(@Nullable Double geoLon) {
            this.mGeoLon = geoLon;
            return this;
        }

        @NonNull
        public Builder withGeoAccuracy(@Nullable Double geoAccuracy) {
            this.mGeoAccuracy = geoAccuracy;
            return this;
        }

        @NonNull
        public Builder withPerformanceDurationMs(@Nullable Double performanceDurationMs) {
            this.mPerformanceDurationMs = performanceDurationMs;
            return this;
        }

        @NonNull
        public Builder withRequestId(@Nullable String requestId) {
            this.mRequestId = requestId;
            return this;
        }

        @NonNull
        public Builder withRequestStatusCode(@Nullable Integer requestStatusCode) {
            this.mRequestStatusCode = requestStatusCode;
            return this;
        }

        @NonNull
        public Builder withRequestUri(@Nullable String requestUri) {
            this.mRequestUri = requestUri;
            return this;
        }

        @NonNull
        public Builder withRequestRetries(@Nullable Integer requestRetries) {
            this.mRequestRetries = requestRetries;
            return this;
        }
    }
}
