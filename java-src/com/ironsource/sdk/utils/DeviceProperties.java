package com.ironsource.sdk.utils;

import android.content.Context;
import com.ironsource.environment.DeviceStatus;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceProperties {
    private static DeviceProperties mInstance;
    private String mDeviceCarrier;
    private String mDeviceOem = DeviceStatus.getDeviceOEM();
    private String mDeviceModel = DeviceStatus.getDeviceModel();
    private String mDeviceOsType = DeviceStatus.getDeviceOs();
    private String mDeviceOsVersion = DeviceStatus.getAndroidOsVersion();
    private int mDeviceApiLevel = DeviceStatus.getAndroidAPIVersion();

    static {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/utils/DeviceProperties;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/utils/DeviceProperties;-><clinit>()V");
            safedk_DeviceProperties_clinit_a720b15b1cc0a44e8ec6d998bfc3d65a();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/utils/DeviceProperties;-><clinit>()V");
        }
    }

    static void safedk_DeviceProperties_clinit_a720b15b1cc0a44e8ec6d998bfc3d65a() {
        mInstance = null;
    }

    private DeviceProperties(Context context) {
        this.mDeviceCarrier = DeviceStatus.getMobileCarrier(context);
    }

    public static DeviceProperties getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new DeviceProperties(context);
        }
        return mInstance;
    }

    public String getDeviceOem() {
        return this.mDeviceOem;
    }

    public String getDeviceModel() {
        return this.mDeviceModel;
    }

    public String getDeviceOsType() {
        return this.mDeviceOsType;
    }

    public String getDeviceOsVersion() {
        return this.mDeviceOsVersion;
    }

    public int getDeviceApiLevel() {
        return this.mDeviceApiLevel;
    }

    public String getDeviceCarrier() {
        return this.mDeviceCarrier;
    }

    public static String getSupersonicSdkVersion() {
        return Constants.SDK_VERSION;
    }

    public static void release() {
        mInstance = null;
    }

    public float getDeviceVolume(Context context) {
        return DeviceStatus.getSystemVolumePercent(context);
    }
}
