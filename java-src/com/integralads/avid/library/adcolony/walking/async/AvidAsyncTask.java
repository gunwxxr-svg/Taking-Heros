package com.integralads.avid.library.adcolony.walking.async;

import android.os.AsyncTask;
import android.os.Build;
import android.support.annotation.VisibleForTesting;
import com.safedk.android.internal.partials.IntegralAdScienceThreadBridge;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AvidAsyncTask extends AsyncTask<Object, Void, String> {
    private AvidAsyncTaskListener a;
    protected final StateProvider stateProvider;

    /* JADX INFO: loaded from: classes4.dex */
    public interface AvidAsyncTaskListener {
        void onTaskCompleted(AvidAsyncTask avidAsyncTask);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface StateProvider {
        JSONObject getPreviousState();

        void setPreviousState(JSONObject jSONObject);
    }

    public AvidAsyncTask(StateProvider stateProvider) {
        this.stateProvider = stateProvider;
    }

    public void setListener(AvidAsyncTaskListener listener) {
        this.a = listener;
    }

    public AvidAsyncTaskListener getListener() {
        return this.a;
    }

    public StateProvider getStateProvider() {
        return this.stateProvider;
    }

    public void start(ThreadPoolExecutor executor) {
        if (Build.VERSION.SDK_INT > 11) {
            IntegralAdScienceThreadBridge.asyncTaskExecuteOnExecutor(this, executor, new Object[0]);
        } else {
            IntegralAdScienceThreadBridge.asyncTaskExecute(this, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(String result) {
        if (this.a != null) {
            this.a.onTaskCompleted(this);
        }
    }

    @VisibleForTesting
    String a() {
        return doInBackground(new Object[0]);
    }

    @VisibleForTesting
    void a(String str) {
        onPostExecute(str);
    }
}
