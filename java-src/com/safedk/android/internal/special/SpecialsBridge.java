package com.safedk.android.internal.special;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.UnsupportedEncodingException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SpecialsBridge {
    public static GoogleApiClient.Builder googleApiClientBuilder_addApi(GoogleApiClient.Builder targetInstance, Api api, Api.ApiOptions.HasOptions options) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->googleApiClientBuilder_addApi(Lcom/google/android/gms/common/api/GoogleApiClient$Builder;Lcom/google/android/gms/common/api/Api;Lcom/google/android/gms/common/api/Api$ApiOptions$HasOptions;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;");
        return options == null ? targetInstance.addApi(api) : targetInstance.addApi(api, options);
    }

    public static GoogleApiClient.Builder googleApiClientBuilder_addScope(GoogleApiClient.Builder targetInstance, Scope scope) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->googleApiClientBuilder_addScope(Lcom/google/android/gms/common/api/GoogleApiClient$Builder;Lcom/google/android/gms/common/api/Scope;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;");
        return scope == null ? targetInstance : targetInstance.addScope(scope);
    }

    public static <K, V> Object hashtablePut(Hashtable targetInstance, K key, V value) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->hashtablePut(Ljava/util/Hashtable;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        if (key == null || value == null) {
            return null;
        }
        return targetInstance.put(key, value);
    }

    public static <K> Object hashtableGet(Hashtable targetInstance, K key) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->hashtableGet(Ljava/util/Hashtable;Ljava/lang/Object;)Ljava/lang/Object;");
        if (key == null) {
            return null;
        }
        return targetInstance.get(key);
    }

    public static <K> Object hashtableRemove(Hashtable targetInstance, K key) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->hashtableRemove(Ljava/util/Hashtable;Ljava/lang/Object;)Ljava/lang/Object;");
        if (key == null) {
            return null;
        }
        return targetInstance.remove(key);
    }

    public static String stringInit(byte[] bytes, String charSet) throws UnsupportedEncodingException {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->stringInit([BLjava/lang/String;)Ljava/lang/String;");
        String str = new String(bytes, charSet);
        try {
            CreativeInfoManager.a(b.g, "v4_url_decrypt", str, (Map<String, List<String>>) null);
        } catch (Throwable th) {
        }
        return str;
    }
}
