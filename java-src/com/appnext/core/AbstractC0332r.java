package com.appnext.core;

import android.os.AsyncTask;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import java.io.IOException;
import java.net.HttpRetryException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.appnext.core.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0332r {
    protected static final String mp = "https://cdn.appnext.com/tools/sdk/config/2.3.0";
    private ArrayList<a> mr;
    protected HashMap<String, Object> mq = null;
    private int state = 0;

    /* JADX INFO: renamed from: com.appnext.core.r$a */
    public interface a {
        void a(HashMap<String, Object> map);

        void error(String str);
    }

    protected abstract HashMap<String, String> D();

    protected abstract HashMap<String, String> E();

    protected abstract String getUrl();

    public synchronized void a(a aVar) {
        if (this.mr == null) {
            this.mr = new ArrayList<>();
        }
        if (this.state == 2) {
            if (aVar != null) {
                aVar.a(this.mq);
            }
        } else {
            if (this.state == 0) {
                this.state = 1;
                g.X("start loading config from " + getUrl());
                AppNextThreadBridge.asyncTaskExecuteOnExecutor(new b(), AsyncTask.THREAD_POOL_EXECUTOR, getUrl(), D());
            }
            if (aVar != null) {
                this.mr.add(aVar);
            }
        }
    }

    public HashMap<String, Object> dj() {
        return this.mq;
    }

    public void b(String str, String str2) {
        if (this.mq == null) {
            this.mq = new HashMap<>();
        }
        this.mq.put(str, str2);
    }

    public boolean isLoaded() {
        return this.state == 2;
    }

    public String getValue(String str) {
        if (dj() != null && dj().containsKey(str)) {
            return (String) dj().get(str);
        }
        return null;
    }

    public String get(String str) {
        if (dj() != null) {
            if (E().containsKey(str)) {
                return get(str, E().get(str));
            }
            return getValue(str);
        }
        if (E().containsKey(str)) {
            return E().get(str);
        }
        return null;
    }

    public String get(String str, String str2) {
        return getValue(str) == null ? str2 : getValue(str);
    }

    /* JADX INFO: renamed from: com.appnext.core.r$b */
    private class b extends AsyncTask<Object, Void, String> {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Object... objArr) {
            try {
                return g.a((String) objArr[0], (HashMap<String, String>) objArr[1]);
            } catch (HttpRetryException e) {
                return "error: " + e.getReason();
            } catch (IOException e2) {
                g.c(e2);
                return "error: network problem";
            } catch (Throwable th) {
                return "error: Internal error";
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aU, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            super.onPostExecute(str);
            if (str == null) {
                AbstractC0332r.this.state = 0;
                AbstractC0332r.this.aT("unknown error");
                return;
            }
            if (str.startsWith("error:")) {
                AbstractC0332r.this.state = 0;
                AbstractC0332r.this.aT(str.substring("error: ".length()));
                return;
            }
            try {
                HashMap<String, Object> mapO = AbstractC0332r.this.o(str);
                if (AbstractC0332r.this.mq == null) {
                    AbstractC0332r.this.mq = mapO;
                } else {
                    AbstractC0332r.this.mq.putAll(mapO);
                }
                AbstractC0332r.this.state = 2;
                AbstractC0332r.this.d(AbstractC0332r.this.mq);
            } catch (Throwable th) {
                g.X(str);
                g.X("error " + th.getMessage());
                AbstractC0332r.this.state = 0;
                AbstractC0332r.this.aT("parsing error");
            }
            g.X("finished loading config");
        }
    }

    protected HashMap<String, Object> o(String str) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String string = jSONObject.getString(next);
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    map.put(next + "_" + next2, jSONObject2.getString(next2));
                }
            } catch (Throwable th) {
                map.put(next, string);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aT(String str) {
        synchronized ("https://cdn.appnext.com/tools/sdk/config/2.3.0") {
            ArrayList<a> arrayList = new ArrayList();
            arrayList.addAll(this.mr);
            for (a aVar : arrayList) {
                if (aVar != null) {
                    aVar.error(str);
                }
            }
            this.mr.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(HashMap<String, Object> map) {
        synchronized ("https://cdn.appnext.com/tools/sdk/config/2.3.0") {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.mr);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(map);
            }
            this.mr.clear();
        }
    }
}
