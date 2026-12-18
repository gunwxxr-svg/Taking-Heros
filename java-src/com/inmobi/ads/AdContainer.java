package com.inmobi.ads;

import android.app.Activity;
import android.support.annotation.Nullable;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface AdContainer {

    public interface a {
        void a();

        void a(Object obj);

        void b(Object obj);
    }

    void a();

    void a(int i, Map<String, String> map);

    void b();

    boolean c();

    void destroy();

    m getApkDownloader();

    Object getDataModel();

    a getFullScreenEventsListener();

    String getMarkupType();

    RenderingProperties getRenderingProperties();

    @Nullable
    View getVideoContainerView();

    bw getViewableAd();

    void setFullScreenActivityContext(Activity activity);

    void setRequestedScreenOrientation();

    /* JADX INFO: loaded from: classes4.dex */
    public static class RenderingProperties {
        public PlacementType a;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: loaded from: classes.dex */
        public static final class PlacementType {
            private static final /* synthetic */ PlacementType[] $VALUES = null;
            public static final PlacementType PLACEMENT_TYPE_FULLSCREEN = null;
            public static final PlacementType PLACEMENT_TYPE_INLINE = null;

            static {
                Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/AdContainer$RenderingProperties$PlacementType;-><clinit>()V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/AdContainer$RenderingProperties$PlacementType;-><clinit>()V");
                safedk_AdContainer$RenderingProperties$PlacementType_clinit_219d9993bd11d3db9d6c7224ac650be1();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/AdContainer$RenderingProperties$PlacementType;-><clinit>()V");
            }

            private PlacementType(String str, int i) {
                super(str, i);
            }

            public static PlacementType valueOf(String str) {
                return (PlacementType) Enum.valueOf(PlacementType.class, str);
            }

            public static PlacementType[] values() {
                return (PlacementType[]) $VALUES.clone();
            }

            static void safedk_AdContainer$RenderingProperties$PlacementType_clinit_219d9993bd11d3db9d6c7224ac650be1() {
                PLACEMENT_TYPE_INLINE = new PlacementType("PLACEMENT_TYPE_INLINE", 0);
                PLACEMENT_TYPE_FULLSCREEN = new PlacementType("PLACEMENT_TYPE_FULLSCREEN", 1);
                $VALUES = new PlacementType[]{PLACEMENT_TYPE_INLINE, PLACEMENT_TYPE_FULLSCREEN};
            }
        }

        public RenderingProperties(PlacementType placementType) {
            this.a = placementType;
        }
    }
}
