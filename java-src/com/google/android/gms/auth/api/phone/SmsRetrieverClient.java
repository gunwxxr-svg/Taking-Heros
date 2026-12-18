package com.google.android.gms.auth.api.phone;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.internal.p001authapiphone.zzi;
import com.google.android.gms.tasks.Task;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SmsRetrieverClient extends GoogleApi<Api.ApiOptions.NoOptions> implements SmsRetrieverApi {
    private static final Api<Api.ApiOptions.NoOptions> API = null;
    private static final Api.AbstractClientBuilder<zzi, Api.ApiOptions.NoOptions> CLIENT_BUILDER = null;
    private static final Api.ClientKey<zzi> CLIENT_KEY = null;

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/phone/SmsRetrieverClient;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/phone/SmsRetrieverClient;-><clinit>()V");
        safedk_SmsRetrieverClient_clinit_b7f7ae633175f23009a6730af31e2cab();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/phone/SmsRetrieverClient;-><clinit>()V");
    }

    public SmsRetrieverClient(@NonNull Activity activity) {
        super(activity, (Api<Api.ApiOptions>) API, (Api.ApiOptions) null, (StatusExceptionMapper) new ApiExceptionMapper());
    }

    public SmsRetrieverClient(@NonNull Context context) {
        super(context, API, (Api.ApiOptions) null, new ApiExceptionMapper());
    }

    static void safedk_SmsRetrieverClient_clinit_b7f7ae633175f23009a6730af31e2cab() {
        CLIENT_KEY = new Api.ClientKey<>();
        CLIENT_BUILDER = new zza();
        API = new Api<>("SmsRetriever.API", CLIENT_BUILDER, CLIENT_KEY);
    }

    @Override // com.google.android.gms.auth.api.phone.SmsRetrieverApi
    public abstract Task<Void> startSmsRetriever();
}
