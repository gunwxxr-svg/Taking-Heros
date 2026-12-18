package retrofit2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.RetrofitNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes3.dex */
final class OkHttpCall<T> implements Call<T> {
    private final Object[] args;
    private volatile boolean canceled;
    private Throwable creationFailure;
    private boolean executed;
    private okhttp3.Call rawCall;
    private final ServiceMethod<T, ?> serviceMethod;

    public static okhttp3.Call safedk_Call$Factory_newCall_4425fe6c15e5e1bb9952a78bd118a31b(okhttp3.Call.Factory p0, Request p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Call$Factory;->newCall(Lokhttp3/Request;)Lokhttp3/Call;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Call$Factory;->newCall(Lokhttp3/Request;)Lokhttp3/Call;");
        okhttp3.Call callNewCall = p0.newCall(p1);
        startTimeStats.stopMeasure("Lokhttp3/Call$Factory;->newCall(Lokhttp3/Request;)Lokhttp3/Call;");
        return callNewCall;
    }

    public static void safedk_Call_cancel_6378dffd9708061c3715ced9c14fa15f(okhttp3.Call p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Call;->cancel()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/Call;->cancel()V");
            p0.cancel();
            startTimeStats.stopMeasure("Lokhttp3/Call;->cancel()V");
        }
    }

    public static void safedk_Call_enqueue_f9626542085f4d219bde6ea3376edb3c(okhttp3.Call p0, okhttp3.Callback p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V");
            p0.enqueue(p1);
            startTimeStats.stopMeasure("Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V");
        }
    }

    public static okhttp3.Response safedk_Call_execute_e2ef92c6600c217c754aa6e61ddd0f27(okhttp3.Call p0) throws IOException {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Call;->execute()Lokhttp3/Response;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Call;->execute()Lokhttp3/Response;");
        okhttp3.Response responseOkhttp3CallExecute = RetrofitNetworkBridge.okhttp3CallExecute(p0);
        startTimeStats.stopMeasure("Lokhttp3/Call;->execute()Lokhttp3/Response;");
        return responseOkhttp3CallExecute;
    }

    public static boolean safedk_Call_isCanceled_c8caa2a446f61f8b5226b361f1ff48a4(okhttp3.Call p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Call;->isCanceled()Z");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Call;->isCanceled()Z");
        boolean zIsCanceled = p0.isCanceled();
        startTimeStats.stopMeasure("Lokhttp3/Call;->isCanceled()Z");
        return zIsCanceled;
    }

    public static Request safedk_Call_request_8d526e0ea773d4dad1533b6663f15759(okhttp3.Call p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Call;->request()Lokhttp3/Request;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Call;->request()Lokhttp3/Request;");
        Request request = p0.request();
        startTimeStats.stopMeasure("Lokhttp3/Call;->request()Lokhttp3/Request;");
        return request;
    }

    public static okhttp3.Response.Builder safedk_Response$Builder_body_8d512eae496b0c9eb4714a57225fbc1f(okhttp3.Response.Builder p0, ResponseBody p1) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;");
        okhttp3.Response.Builder builderBody = p0.body(p1);
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;");
        return builderBody;
    }

    public static okhttp3.Response safedk_Response$Builder_build_7e8099ddb3ee1ddcdde46073cc285ce1(okhttp3.Response.Builder p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response$Builder;->build()Lokhttp3/Response;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response$Builder;->build()Lokhttp3/Response;");
        okhttp3.Response responseBuild = p0.build();
        startTimeStats.stopMeasure("Lokhttp3/Response$Builder;->build()Lokhttp3/Response;");
        return responseBuild;
    }

    public static void safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(ResponseBody p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->close()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->close()V");
            p0.close();
            startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->close()V");
        }
    }

    public static long safedk_ResponseBody_contentLength_56a0e402e74c97180b1018f8867f3dd8(ResponseBody p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->contentLength()J");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->contentLength()J");
        long jContentLength = p0.contentLength();
        startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->contentLength()J");
        return jContentLength;
    }

    public static MediaType safedk_ResponseBody_contentType_65e2a1370d9817bb1ea034bd49140f56(ResponseBody p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;");
        MediaType mediaTypeContentType = p0.contentType();
        startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;");
        return mediaTypeContentType;
    }

    public static ResponseBody safedk_Response_body_d68b47b1d07ef012ce2b9463b8892ef4(okhttp3.Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response;->body()Lokhttp3/ResponseBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response;->body()Lokhttp3/ResponseBody;");
        ResponseBody responseBodyBody = p0.body();
        startTimeStats.stopMeasure("Lokhttp3/Response;->body()Lokhttp3/ResponseBody;");
        return responseBodyBody;
    }

    public static int safedk_Response_code_050bd6255e30b00116c358c8fc89f6ca(okhttp3.Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response;->code()I");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response;->code()I");
        int iCode = p0.code();
        startTimeStats.stopMeasure("Lokhttp3/Response;->code()I");
        return iCode;
    }

    public static okhttp3.Response.Builder safedk_Response_newBuilder_e23c5291a4bd03e83a653aa74db0cec6(okhttp3.Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/Response;->newBuilder()Lokhttp3/Response$Builder;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/Response;->newBuilder()Lokhttp3/Response$Builder;");
        okhttp3.Response.Builder builderNewBuilder = p0.newBuilder();
        startTimeStats.stopMeasure("Lokhttp3/Response;->newBuilder()Lokhttp3/Response$Builder;");
        return builderNewBuilder;
    }

    OkHttpCall(ServiceMethod<T, ?> serviceMethod, Object[] args) {
        this.serviceMethod = serviceMethod;
        this.args = args;
    }

    @Override // retrofit2.Call
    public OkHttpCall<T> clone() {
        return RetrofitRetrofitExtension.retrofitOkHttpCall_clone(this, this.serviceMethod, this.args);
    }

    @Override // retrofit2.Call
    public synchronized Request request() {
        Request requestSafedk_Call_request_8d526e0ea773d4dad1533b6663f15759;
        okhttp3.Call call = this.rawCall;
        if (call != null) {
            requestSafedk_Call_request_8d526e0ea773d4dad1533b6663f15759 = safedk_Call_request_8d526e0ea773d4dad1533b6663f15759(call);
        } else {
            if (this.creationFailure != null) {
                if (this.creationFailure instanceof IOException) {
                    throw new RuntimeException("Unable to create request.", this.creationFailure);
                }
                throw ((RuntimeException) this.creationFailure);
            }
            try {
                okhttp3.Call callRetrofitOKHTTPCall_createRawCall = RetrofitNetworkBridge.retrofitOKHTTPCall_createRawCall(this);
                this.rawCall = callRetrofitOKHTTPCall_createRawCall;
                requestSafedk_Call_request_8d526e0ea773d4dad1533b6663f15759 = safedk_Call_request_8d526e0ea773d4dad1533b6663f15759(callRetrofitOKHTTPCall_createRawCall);
            } catch (IOException e) {
                this.creationFailure = e;
                throw new RuntimeException("Unable to create request.", e);
            } catch (RuntimeException e2) {
                this.creationFailure = e2;
                throw e2;
            }
        }
        return requestSafedk_Call_request_8d526e0ea773d4dad1533b6663f15759;
    }

    @Override // retrofit2.Call
    public void enqueue(final Callback<T> callback) {
        okhttp3.Call call;
        Throwable failure;
        if (callback == null) {
            throw new NullPointerException("callback == null");
        }
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already executed.");
            }
            this.executed = true;
            call = this.rawCall;
            failure = this.creationFailure;
            if (call == null && failure == null) {
                try {
                    okhttp3.Call call2 = RetrofitNetworkBridge.retrofitOKHTTPCall_createRawCall(this);
                    this.rawCall = call2;
                    call = call2;
                } catch (Throwable t) {
                    this.creationFailure = t;
                    failure = t;
                }
            }
        }
        if (failure != null) {
            callback.onFailure(this, failure);
            return;
        }
        if (this.canceled) {
            safedk_Call_cancel_6378dffd9708061c3715ced9c14fa15f(call);
        }
        safedk_Call_enqueue_f9626542085f4d219bde6ea3376edb3c(call, new okhttp3.Callback() { // from class: retrofit2.OkHttpCall.1
            @Override // okhttp3.Callback
            public void onResponse(okhttp3.Call call3, okhttp3.Response rawResponse) throws IOException {
                try {
                    Response<T> response = RetrofitRetrofitExtension.retrofitOkHttpCall_parseResponse(OkHttpCall.this, rawResponse);
                    callSuccess(response);
                } catch (Throwable e) {
                    callFailure(e);
                }
            }

            @Override // okhttp3.Callback
            public void onFailure(okhttp3.Call call3, IOException e) {
                try {
                    callback.onFailure(OkHttpCall.this, e);
                } catch (Throwable t2) {
                    t2.printStackTrace();
                }
            }

            private void callFailure(Throwable e) {
                try {
                    callback.onFailure(OkHttpCall.this, e);
                } catch (Throwable t2) {
                    t2.printStackTrace();
                }
            }

            private void callSuccess(Response<T> response) {
                try {
                    callback.onResponse(OkHttpCall.this, response);
                } catch (Throwable t2) {
                    t2.printStackTrace();
                }
            }
        });
    }

    @Override // retrofit2.Call
    public synchronized boolean isExecuted() {
        return this.executed;
    }

    @Override // retrofit2.Call
    public Response<T> execute() throws IOException {
        okhttp3.Call call;
        Exception e;
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already executed.");
            }
            this.executed = true;
            if (this.creationFailure != null) {
                if (this.creationFailure instanceof IOException) {
                    throw ((IOException) this.creationFailure);
                }
                throw ((RuntimeException) this.creationFailure);
            }
            call = this.rawCall;
            if (call == null) {
                try {
                    call = RetrofitNetworkBridge.retrofitOKHTTPCall_createRawCall(this);
                    this.rawCall = call;
                } catch (IOException e2) {
                    e = e2;
                    this.creationFailure = e;
                    throw e;
                } catch (RuntimeException e3) {
                    e = e3;
                    this.creationFailure = e;
                    throw e;
                }
            }
        }
        if (this.canceled) {
            safedk_Call_cancel_6378dffd9708061c3715ced9c14fa15f(call);
        }
        return RetrofitRetrofitExtension.retrofitOkHttpCall_parseResponse(this, safedk_Call_execute_e2ef92c6600c217c754aa6e61ddd0f27(call));
    }

    private okhttp3.Call createRawCall() throws IOException {
        Request request = this.serviceMethod.toRequest(this.args);
        okhttp3.Call call = safedk_Call$Factory_newCall_4425fe6c15e5e1bb9952a78bd118a31b(this.serviceMethod.callFactory, request);
        if (call == null) {
            throw new NullPointerException("Call.Factory returned null.");
        }
        return call;
    }

    Response<T> parseResponse(okhttp3.Response rawResponse) throws IOException {
        ResponseBody rawBody = safedk_Response_body_d68b47b1d07ef012ce2b9463b8892ef4(rawResponse);
        okhttp3.Response rawResponse2 = safedk_Response$Builder_build_7e8099ddb3ee1ddcdde46073cc285ce1(safedk_Response$Builder_body_8d512eae496b0c9eb4714a57225fbc1f(safedk_Response_newBuilder_e23c5291a4bd03e83a653aa74db0cec6(rawResponse), new NoContentResponseBody(safedk_ResponseBody_contentType_65e2a1370d9817bb1ea034bd49140f56(rawBody), safedk_ResponseBody_contentLength_56a0e402e74c97180b1018f8867f3dd8(rawBody))));
        int code = safedk_Response_code_050bd6255e30b00116c358c8fc89f6ca(rawResponse2);
        if (code < 200 || code >= 300) {
            try {
                ResponseBody bufferedBody = Utils.buffer(rawBody);
                return Response.error(bufferedBody, rawResponse2);
            } finally {
                safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(rawBody);
            }
        }
        if (code == 204 || code == 205) {
            safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(rawBody);
            return Response.success((Object) null, rawResponse2);
        }
        ExceptionCatchingRequestBody catchingBody = new ExceptionCatchingRequestBody(rawBody);
        try {
            T body = this.serviceMethod.toResponse(catchingBody);
            return Response.success(body, rawResponse2);
        } catch (RuntimeException e) {
            catchingBody.throwIfCaught();
            throw e;
        }
    }

    @Override // retrofit2.Call
    public void cancel() {
        okhttp3.Call call;
        this.canceled = true;
        synchronized (this) {
            call = this.rawCall;
        }
        if (call != null) {
            safedk_Call_cancel_6378dffd9708061c3715ced9c14fa15f(call);
        }
    }

    @Override // retrofit2.Call
    public boolean isCanceled() {
        boolean z = true;
        if (!this.canceled) {
            synchronized (this) {
                z = this.rawCall != null && safedk_Call_isCanceled_c8caa2a446f61f8b5226b361f1ff48a4(this.rawCall);
            }
        }
        return z;
    }

    static final class NoContentResponseBody extends ResponseBody {
        private final long contentLength;
        private final MediaType contentType;

        NoContentResponseBody(MediaType contentType, long contentLength) {
            this.contentType = contentType;
            this.contentLength = contentLength;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.contentType;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.contentLength;
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class ExceptionCatchingRequestBody extends ResponseBody {
        private final ResponseBody delegate;
        IOException thrownException;

        public static BufferedSource safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(Source p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            return bufferedSourceBuffer;
        }

        public static void safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(ResponseBody p0) {
            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->close()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->close()V");
                p0.close();
                startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->close()V");
            }
        }

        public static long safedk_ResponseBody_contentLength_56a0e402e74c97180b1018f8867f3dd8(ResponseBody p0) {
            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->contentLength()J");
            if (!DexBridge.isSDKEnabled("okhttp3")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->contentLength()J");
            long jContentLength = p0.contentLength();
            startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->contentLength()J");
            return jContentLength;
        }

        public static MediaType safedk_ResponseBody_contentType_65e2a1370d9817bb1ea034bd49140f56(ResponseBody p0) {
            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;");
            if (!DexBridge.isSDKEnabled("okhttp3")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;");
            MediaType mediaTypeContentType = p0.contentType();
            startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;");
            return mediaTypeContentType;
        }

        public static BufferedSource safedk_ResponseBody_source_6dc5512178b0a97efb14b6a34f60eab3(ResponseBody p0) {
            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;");
            if (!DexBridge.isSDKEnabled("okhttp3")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;");
            BufferedSource bufferedSourceRetrofitExceptionCatchingRequestBody_source = RetrofitNetworkBridge.retrofitExceptionCatchingRequestBody_source(p0);
            startTimeStats.stopMeasure("Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;");
            return bufferedSourceRetrofitExceptionCatchingRequestBody_source;
        }

        ExceptionCatchingRequestBody(ResponseBody delegate) {
            this.delegate = delegate;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return safedk_ResponseBody_contentType_65e2a1370d9817bb1ea034bd49140f56(this.delegate);
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return safedk_ResponseBody_contentLength_56a0e402e74c97180b1018f8867f3dd8(this.delegate);
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            return safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(new ForwardingSource(safedk_ResponseBody_source_6dc5512178b0a97efb14b6a34f60eab3(this.delegate)) { // from class: retrofit2.OkHttpCall.ExceptionCatchingRequestBody.1
                public static long safedk_ForwardingSource_read_5d9683aee3df61f195033b78c30ae65b(ForwardingSource p0, Buffer p1, long p2) throws IOException {
                    Logger.d("Okio|SafeDK: Call> Lokio/ForwardingSource;->read(Lokio/Buffer;J)J");
                    if (!DexBridge.isSDKEnabled("okio")) {
                        return 0L;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("okio", "Lokio/ForwardingSource;->read(Lokio/Buffer;J)J");
                    long j = super.read(p1, p2);
                    startTimeStats.stopMeasure("Lokio/ForwardingSource;->read(Lokio/Buffer;J)J");
                    return j;
                }

                @Override // okio.ForwardingSource, okio.Source
                public long read(Buffer sink, long byteCount) throws IOException {
                    try {
                        return safedk_ForwardingSource_read_5d9683aee3df61f195033b78c30ae65b(this, sink, byteCount);
                    } catch (IOException e) {
                        ExceptionCatchingRequestBody.this.thrownException = e;
                        throw e;
                    }
                }
            });
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            safedk_ResponseBody_close_15d767a19590c892b8a189e27819bc4a(this.delegate);
        }

        void throwIfCaught() throws IOException {
            if (this.thrownException != null) {
                throw this.thrownException;
            }
        }
    }
}
