package com.google.android.gms.maps;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class R {

    /* JADX INFO: loaded from: classes3.dex */
    public static final class attr {
        public static final int ambientEnabled = 0x7f010168;
        public static final int cameraBearing = 0x7f010159;
        public static final int cameraMaxZoomPreference = 0x7f01016a;
        public static final int cameraMinZoomPreference = 0x7f010169;
        public static final int cameraTargetLat = 0x7f01015a;
        public static final int cameraTargetLng = 0x7f01015b;
        public static final int cameraTilt = 0x7f01015c;
        public static final int cameraZoom = 0x7f01015d;
        public static final int latLngBoundsNorthEastLatitude = 0x7f01016d;
        public static final int latLngBoundsNorthEastLongitude = 0x7f01016e;
        public static final int latLngBoundsSouthWestLatitude = 0x7f01016b;
        public static final int latLngBoundsSouthWestLongitude = 0x7f01016c;
        public static final int liteMode = 0x7f01015e;
        public static final int mapType = 0x7f010158;
        public static final int uiCompass = 0x7f01015f;
        public static final int uiMapToolbar = 0x7f010167;
        public static final int uiRotateGestures = 0x7f010160;
        public static final int uiScrollGestures = 0x7f010161;
        public static final int uiTiltGestures = 0x7f010162;
        public static final int uiZoomControls = 0x7f010163;
        public static final int uiZoomGestures = 0x7f010164;
        public static final int useViewLifecycle = 0x7f010165;
        public static final int zOrderOnTop = 0x7f010166;
    }

    public static final class id {
        public static final int hybrid = 0x7f0f0077;
        public static final int none = 0x7f0f004c;
        public static final int normal = 0x7f0f0058;
        public static final int satellite = 0x7f0f0078;
        public static final int terrain = 0x7f0f0079;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class styleable {
        public static final int[] MapAttrs = null;
        public static final int MapAttrs_ambientEnabled = 0x00000010;
        public static final int MapAttrs_cameraBearing = 0x00000001;
        public static final int MapAttrs_cameraMaxZoomPreference = 0x00000012;
        public static final int MapAttrs_cameraMinZoomPreference = 0x00000011;
        public static final int MapAttrs_cameraTargetLat = 0x00000002;
        public static final int MapAttrs_cameraTargetLng = 0x00000003;
        public static final int MapAttrs_cameraTilt = 0x00000004;
        public static final int MapAttrs_cameraZoom = 0x00000005;
        public static final int MapAttrs_latLngBoundsNorthEastLatitude = 0x00000015;
        public static final int MapAttrs_latLngBoundsNorthEastLongitude = 0x00000016;
        public static final int MapAttrs_latLngBoundsSouthWestLatitude = 0x00000013;
        public static final int MapAttrs_latLngBoundsSouthWestLongitude = 0x00000014;
        public static final int MapAttrs_liteMode = 0x00000006;
        public static final int MapAttrs_mapType = 0x00000000;
        public static final int MapAttrs_uiCompass = 0x00000007;
        public static final int MapAttrs_uiMapToolbar = 0x0000000f;
        public static final int MapAttrs_uiRotateGestures = 0x00000008;
        public static final int MapAttrs_uiScrollGestures = 0x00000009;
        public static final int MapAttrs_uiTiltGestures = 0x0000000a;
        public static final int MapAttrs_uiZoomControls = 0x0000000b;
        public static final int MapAttrs_uiZoomGestures = 0x0000000c;
        public static final int MapAttrs_useViewLifecycle = 0x0000000d;
        public static final int MapAttrs_zOrderOnTop = 0x0000000e;

        static {
            Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/R$styleable;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/R$styleable;-><clinit>()V");
            safedk_R$styleable_clinit_465df15c11c5febc1f1ab869eac33b59();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/R$styleable;-><clinit>()V");
        }

        static void safedk_R$styleable_clinit_465df15c11c5febc1f1ab869eac33b59() {
            MapAttrs = new int[]{com.outfit7.talkingtom.R.attr.mapType, com.outfit7.talkingtom.R.attr.cameraBearing, com.outfit7.talkingtom.R.attr.cameraTargetLat, com.outfit7.talkingtom.R.attr.cameraTargetLng, com.outfit7.talkingtom.R.attr.cameraTilt, com.outfit7.talkingtom.R.attr.cameraZoom, com.outfit7.talkingtom.R.attr.liteMode, com.outfit7.talkingtom.R.attr.uiCompass, com.outfit7.talkingtom.R.attr.uiRotateGestures, com.outfit7.talkingtom.R.attr.uiScrollGestures, com.outfit7.talkingtom.R.attr.uiTiltGestures, com.outfit7.talkingtom.R.attr.uiZoomControls, com.outfit7.talkingtom.R.attr.uiZoomGestures, com.outfit7.talkingtom.R.attr.useViewLifecycle, com.outfit7.talkingtom.R.attr.zOrderOnTop, com.outfit7.talkingtom.R.attr.uiMapToolbar, com.outfit7.talkingtom.R.attr.ambientEnabled, com.outfit7.talkingtom.R.attr.cameraMinZoomPreference, com.outfit7.talkingtom.R.attr.cameraMaxZoomPreference, com.outfit7.talkingtom.R.attr.latLngBoundsSouthWestLatitude, com.outfit7.talkingtom.R.attr.latLngBoundsSouthWestLongitude, com.outfit7.talkingtom.R.attr.latLngBoundsNorthEastLatitude, com.outfit7.talkingtom.R.attr.latLngBoundsNorthEastLongitude};
        }
    }
}
