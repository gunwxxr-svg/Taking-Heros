package com.mopub.mobileads;

import android.support.annotation.NonNull;
import com.mopub.volley.NetworkResponse;
import com.mopub.volley.Request;
import com.mopub.volley.Response;
import com.mopub.volley.RetryPolicy;
import com.mopub.volley.toolbox.HttpHeaderParser;

/* JADX INFO: loaded from: classes2.dex */
public class RewardedVideoCompletionRequest extends Request<Integer> {

    @NonNull
    final RewardedVideoCompletionRequestListener mListener;

    /* JADX INFO: loaded from: classes4.dex */
    public interface RewardedVideoCompletionRequestListener extends Response.ErrorListener {
        void onResponse(Integer num);
    }

    public RewardedVideoCompletionRequest(@NonNull String url, @NonNull RetryPolicy retryPolicy, @NonNull RewardedVideoCompletionRequestListener listener) {
        super(0, url, listener);
        setShouldCache(false);
        setRetryPolicy(retryPolicy);
        this.mListener = listener;
    }

    @Override // com.mopub.volley.Request
    protected Response<Integer> parseNetworkResponse(NetworkResponse networkResponse) {
        return Response.success(Integer.valueOf(networkResponse.statusCode), HttpHeaderParser.parseCacheHeaders(networkResponse));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mopub.volley.Request
    public void deliverResponse(Integer response) {
        this.mListener.onResponse(response);
    }
}
