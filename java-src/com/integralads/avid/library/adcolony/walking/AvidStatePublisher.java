package com.integralads.avid.library.adcolony.walking;

import android.support.annotation.VisibleForTesting;
import com.integralads.avid.library.adcolony.registration.AvidAdSessionRegistry;
import com.integralads.avid.library.adcolony.walking.async.AvidAsyncTask;
import com.integralads.avid.library.adcolony.walking.async.AvidAsyncTaskQueue;
import com.integralads.avid.library.adcolony.walking.async.AvidCleanupAsyncTask;
import com.integralads.avid.library.adcolony.walking.async.AvidEmptyPublishAsyncTask;
import com.integralads.avid.library.adcolony.walking.async.AvidPublishAsyncTask;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AvidStatePublisher implements AvidAsyncTask.StateProvider {
    private final AvidAdSessionRegistry a;
    private JSONObject b;
    private final AvidAsyncTaskQueue c;

    public AvidStatePublisher(AvidAdSessionRegistry adSessionRegistry, AvidAsyncTaskQueue taskQueue) {
        this.a = adSessionRegistry;
        this.c = taskQueue;
    }

    public void publishState(JSONObject state, HashSet<String> sessionIds, double timestamp) {
        this.c.submitTask(new AvidPublishAsyncTask(this, this.a, sessionIds, state, timestamp));
    }

    public void publishEmptyState(JSONObject emptyState, HashSet<String> sessionIds, double timestamp) {
        this.c.submitTask(new AvidEmptyPublishAsyncTask(this, this.a, sessionIds, emptyState, timestamp));
    }

    public void cleanupCache() {
        this.c.submitTask(new AvidCleanupAsyncTask(this));
    }

    @Override // com.integralads.avid.library.adcolony.walking.async.AvidAsyncTask.StateProvider
    @VisibleForTesting
    public JSONObject getPreviousState() {
        return this.b;
    }

    @Override // com.integralads.avid.library.adcolony.walking.async.AvidAsyncTask.StateProvider
    @VisibleForTesting
    public void setPreviousState(JSONObject previousState) {
        this.b = previousState;
    }
}
