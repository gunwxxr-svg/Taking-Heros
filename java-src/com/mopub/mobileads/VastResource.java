package com.mopub.mobileads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.mopub.common.Preconditions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class VastResource implements Serializable {
    private static final List<String> VALID_APPLICATION_TYPES = null;
    private static final List<String> VALID_IMAGE_TYPES = null;
    private static final long serialVersionUID = 0;

    @NonNull
    private CreativeType mCreativeType;
    private int mHeight;

    @NonNull
    private String mResource;

    @NonNull
    private Type mType;
    private int mWidth;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastResource;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastResource;-><clinit>()V");
            safedk_VastResource_clinit_62b535f3a1e22744d1b2989f5c14e19c();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastResource;-><clinit>()V");
        }
    }

    static void safedk_VastResource_clinit_62b535f3a1e22744d1b2989f5c14e19c() {
        VALID_IMAGE_TYPES = Arrays.asList("image/jpeg", "image/png", "image/bmp", "image/gif");
        VALID_APPLICATION_TYPES = Arrays.asList("application/x-javascript");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    static final class Type {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type HTML_RESOURCE = null;
        public static final Type IFRAME_RESOURCE = null;
        public static final Type STATIC_RESOURCE = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastResource$Type;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastResource$Type;-><clinit>()V");
            safedk_VastResource$Type_clinit_5d4d46300d08e5ac6cb6aef96ee59b5d();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastResource$Type;-><clinit>()V");
        }

        private Type(String str, int i) {
            super(str, i);
        }

        public static Type valueOf(String name) {
            return (Type) Enum.valueOf(Type.class, name);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static void safedk_VastResource$Type_clinit_5d4d46300d08e5ac6cb6aef96ee59b5d() {
            STATIC_RESOURCE = new Type("STATIC_RESOURCE", 0);
            HTML_RESOURCE = new Type("HTML_RESOURCE", 1);
            IFRAME_RESOURCE = new Type("IFRAME_RESOURCE", 2);
            $VALUES = new Type[]{STATIC_RESOURCE, HTML_RESOURCE, IFRAME_RESOURCE};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class CreativeType {
        private static final /* synthetic */ CreativeType[] $VALUES = null;
        public static final CreativeType IMAGE = null;
        public static final CreativeType JAVASCRIPT = null;
        public static final CreativeType NONE = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastResource$CreativeType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastResource$CreativeType;-><clinit>()V");
            safedk_VastResource$CreativeType_clinit_f03bc5c05f6d7b5edca44305ee5aef68();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastResource$CreativeType;-><clinit>()V");
        }

        private CreativeType(String str, int i) {
            super(str, i);
        }

        public static CreativeType valueOf(String name) {
            return (CreativeType) Enum.valueOf(CreativeType.class, name);
        }

        public static CreativeType[] values() {
            return (CreativeType[]) $VALUES.clone();
        }

        static void safedk_VastResource$CreativeType_clinit_f03bc5c05f6d7b5edca44305ee5aef68() {
            NONE = new CreativeType(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
            IMAGE = new CreativeType("IMAGE", 1);
            JAVASCRIPT = new CreativeType("JAVASCRIPT", 2);
            $VALUES = new CreativeType[]{NONE, IMAGE, JAVASCRIPT};
        }
    }

    @Nullable
    static VastResource fromVastResourceXmlManager(@NonNull VastResourceXmlManager resourceXmlManager, int width, int height) {
        for (Type type : Type.values()) {
            VastResource vastResource = fromVastResourceXmlManager(resourceXmlManager, type, width, height);
            if (vastResource != null) {
                return vastResource;
            }
        }
        return null;
    }

    @Nullable
    static VastResource fromVastResourceXmlManager(@NonNull VastResourceXmlManager resourceXmlManager, @NonNull Type type, int width, int height) {
        String resource;
        CreativeType creativeType;
        Preconditions.checkNotNull(resourceXmlManager);
        Preconditions.checkNotNull(type);
        String iFrameResource = resourceXmlManager.getIFrameResource();
        String htmlResource = resourceXmlManager.getHTMLResource();
        String staticResource = resourceXmlManager.getStaticResource();
        String staticResourceType = resourceXmlManager.getStaticResourceType();
        if (type == Type.STATIC_RESOURCE && staticResource != null && staticResourceType != null && (VALID_IMAGE_TYPES.contains(staticResourceType) || VALID_APPLICATION_TYPES.contains(staticResourceType))) {
            resource = staticResource;
            if (VALID_IMAGE_TYPES.contains(staticResourceType)) {
                creativeType = CreativeType.IMAGE;
            } else {
                creativeType = CreativeType.JAVASCRIPT;
            }
        } else if (type == Type.HTML_RESOURCE && htmlResource != null) {
            resource = htmlResource;
            creativeType = CreativeType.NONE;
        } else if (type == Type.IFRAME_RESOURCE && iFrameResource != null) {
            resource = iFrameResource;
            creativeType = CreativeType.NONE;
        } else {
            return null;
        }
        return new VastResource(resource, type, creativeType, width, height);
    }

    VastResource(@NonNull String resource, @NonNull Type type, @NonNull CreativeType creativeType, int width, int height) {
        Preconditions.checkNotNull(resource);
        Preconditions.checkNotNull(type);
        Preconditions.checkNotNull(creativeType);
        this.mResource = resource;
        this.mType = type;
        this.mCreativeType = creativeType;
        this.mWidth = width;
        this.mHeight = height;
    }

    @NonNull
    public String getResource() {
        return this.mResource;
    }

    @NonNull
    public Type getType() {
        return this.mType;
    }

    @NonNull
    public CreativeType getCreativeType() {
        return this.mCreativeType;
    }

    public void initializeWebView(@NonNull VastWebView webView) {
        Preconditions.checkNotNull(webView);
        if (this.mType == Type.IFRAME_RESOURCE) {
            webView.loadData("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.mWidth + "\" height=\"" + this.mHeight + "\" src=\"" + this.mResource + "\"></iframe>");
            return;
        }
        if (this.mType == Type.HTML_RESOURCE) {
            webView.loadData(this.mResource);
            return;
        }
        if (this.mType == Type.STATIC_RESOURCE) {
            if (this.mCreativeType == CreativeType.IMAGE) {
                String data = "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.mResource + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
                webView.loadData(data);
            } else if (this.mCreativeType == CreativeType.JAVASCRIPT) {
                String data2 = "<script src=\"" + this.mResource + "\"></script>";
                webView.loadData(data2);
            }
        }
    }

    /* JADX INFO: renamed from: com.mopub.mobileads.VastResource$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$mobileads$VastResource$Type = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastResource$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastResource$1;-><clinit>()V");
                safedk_VastResource$1_clinit_5d81a066927852d07849374f4d6396d5();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastResource$1;-><clinit>()V");
            }
        }

        static void safedk_VastResource$1_clinit_5d81a066927852d07849374f4d6396d5() {
            $SwitchMap$com$mopub$mobileads$VastResource$Type = new int[Type.values().length];
            try {
                $SwitchMap$com$mopub$mobileads$VastResource$Type[Type.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$VastResource$Type[Type.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$VastResource$Type[Type.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    @Nullable
    public String getCorrectClickThroughUrl(@Nullable String vastClickThroughUrl, @Nullable String webViewClickThroughUrl) {
        switch (AnonymousClass1.$SwitchMap$com$mopub$mobileads$VastResource$Type[this.mType.ordinal()]) {
            case 1:
                if (CreativeType.IMAGE == this.mCreativeType) {
                    return vastClickThroughUrl;
                }
                if (CreativeType.JAVASCRIPT != this.mCreativeType) {
                    return null;
                }
                return webViewClickThroughUrl;
            case 2:
            case 3:
                return webViewClickThroughUrl;
            default:
                return null;
        }
    }
}
