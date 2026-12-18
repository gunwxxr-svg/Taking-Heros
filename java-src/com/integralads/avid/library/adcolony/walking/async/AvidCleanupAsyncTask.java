package com.integralads.avid.library.adcolony.walking.async;

/* JADX INFO: loaded from: classes4.dex */
public class AvidCleanupAsyncTask extends AvidAsyncTask {
    public AvidCleanupAsyncTask(AvidAsyncTask.StateProvider stateProvider) {
        super(stateProvider);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public String doInBackground(Object... params) {
        this.stateProvider.setPreviousState(null);
        return null;
    }
}
