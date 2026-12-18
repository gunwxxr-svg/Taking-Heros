package com.outfit7.ads.workarounds;

import android.text.TextUtils;
import com.outfit7.ads.adapters.AdmobNativeAdapter;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.events.O7EventParams;
import com.outfit7.ads.events.enums.O7EventParamType;
import com.outfit7.ads.utils.Workaround;

/* JADX INFO: loaded from: classes.dex */
@Workaround
public class NativeAdapterShowFailDataWorkaround {
    public static boolean imageListEmpty = false;
    public static boolean contentAndInstallAppNull = false;

    public static O7EventParams checkIfSpecificProviderAndReturnParamsWithData(BaseAdapter adapter, O7EventParams params) {
        if (adapter instanceof AdmobNativeAdapter) {
            String missingAdInfo = "";
            if (imageListEmpty) {
                missingAdInfo = "imageListEmpty";
            } else if (contentAndInstallAppNull) {
                missingAdInfo = "contentAndInstallNull";
            }
            if (!TextUtils.isEmpty(missingAdInfo)) {
                params.addParam(O7EventParamType.DATA, "{\"error-info\":\"" + missingAdInfo + "\"}");
            }
            imageListEmpty = false;
            contentAndInstallAppNull = false;
        }
        return params;
    }
}
