package com.facebook.ads.internal.j;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import com.facebook.ads.internal.w.b.p;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static final String a = null;
    private static final ReentrantReadWriteLock b = null;
    private static final Lock c = null;
    private static final Lock d = null;
    private final Context e;
    private final h f = new h(this);
    private final c g = new c(this);
    private SQLiteOpenHelper h;

    /* JADX INFO: loaded from: classes3.dex */
    private static class a<T> extends AsyncTask<Void, Void, T> {
        private final f<T> a;
        private final com.facebook.ads.internal.j.a<T> b;
        private final Context c;
        private f.a d;

        a(Context context, f<T> fVar, com.facebook.ads.internal.j.a<T> aVar) {
            this.a = fVar;
            this.b = aVar;
            this.c = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T doInBackground(Void... voidArr) {
            T tB = null;
            try {
                tB = this.a.b();
                this.d = this.a.c();
                return tB;
            } catch (Exception e) {
                com.facebook.ads.internal.w.h.a.b(this.c, "database", com.facebook.ads.internal.w.h.b.x, e);
                this.d = f.a.a;
                return tB;
            }
        }

        @Override // android.os.AsyncTask
        protected void onPostExecute(T t) {
            if (this.d == null) {
                this.b.a(t);
            } else {
                this.b.a(this.d.a(), this.d.b());
            }
            this.b.a();
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/j/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/j/d;-><clinit>()V");
            safedk_d_clinit_51800619d87120d5a3ceaae6b6ff63f3();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/j/d;-><clinit>()V");
        }
    }

    public d(Context context) {
        this.e = context;
    }

    private synchronized SQLiteDatabase j() {
        if (this.h == null) {
            this.h = new e(this.e, this);
        }
        return this.h.getWritableDatabase();
    }

    static void safedk_d_clinit_51800619d87120d5a3ceaae6b6ff63f3() {
        a = "SELECT tokens." + h.a.b + ", tokens." + h.b.b + ", events." + c.a.b + ", events." + c.c.b + ", events." + c.d.b + ", events." + c.e.b + ", events." + c.f.b + ", events." + c.g.b + ", events." + c.h.b + ", events." + c.i.b + " FROM events JOIN tokens ON events." + c.b.b + " = tokens." + h.a.b + " ORDER BY events." + c.e.b + " ASC";
        b = new ReentrantReadWriteLock();
        c = b.readLock();
        d = b.writeLock();
    }

    @WorkerThread
    public Cursor a(int i) {
        c.lock();
        try {
            return a().rawQuery(a + " LIMIT " + String.valueOf(i), null);
        } finally {
            c.unlock();
        }
    }

    public SQLiteDatabase a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot call getDatabase from the UI thread!");
        }
        return j();
    }

    public <T> AsyncTask a(f<T> fVar, com.facebook.ads.internal.j.a<T> aVar) {
        Executor executor = p.b;
        a aVar2 = new a(this.e.getApplicationContext(), fVar, aVar);
        Void[] voidArr = new Void[0];
        if (Build.VERSION.SDK_INT >= 11) {
            FacebookAudienceNetworkThreadBridge.asyncTaskExecuteOnExecutor(aVar2, executor, voidArr);
        } else {
            FacebookAudienceNetworkThreadBridge.asyncTaskExecute(aVar2, voidArr);
        }
        return aVar2;
    }

    public AsyncTask a(final String str, final int i, final String str2, final double d2, final double d3, final String str3, final Map<String, String> map, com.facebook.ads.internal.j.a<String> aVar) {
        return a(new i<String>() { // from class: com.facebook.ads.internal.j.d.1
            /* JADX WARN: Code duplicated, block: B:37:0x00b6 A[Catch: Exception -> 0x00c1, TRY_LEAVE, TryCatch #7 {Exception -> 0x00c1, blocks: (B:35:0x00b0, B:37:0x00b6), top: B:54:0x00b0 }] */
            @Override // com.facebook.ads.internal.j.f
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                SQLiteDatabase sQLiteDatabaseA;
                SQLiteDatabase sQLiteDatabase;
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                d.d.lock();
                try {
                    sQLiteDatabaseA = d.this.a();
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        String strA = d.this.g.a(d.this.f.a(str), i, str2, d2, d3, str3, map);
                        sQLiteDatabaseA.setTransactionSuccessful();
                        if (sQLiteDatabaseA != null && sQLiteDatabaseA.isOpen()) {
                            try {
                                if (sQLiteDatabaseA.inTransaction()) {
                                    sQLiteDatabaseA.endTransaction();
                                }
                            } catch (Exception e) {
                                com.facebook.ads.internal.w.h.a.b(d.this.e, "database", com.facebook.ads.internal.w.h.b.w, e);
                            }
                        }
                        d.d.unlock();
                        return strA;
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteDatabase = sQLiteDatabaseA;
                        try {
                            a(f.a.c);
                            com.facebook.ads.internal.w.h.a.b(d.this.e, "database", com.facebook.ads.internal.w.h.b.u, e);
                            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Exception e3) {
                                    com.facebook.ads.internal.w.h.a.b(d.this.e, "database", com.facebook.ads.internal.w.h.b.w, e3);
                                }
                            }
                            d.d.unlock();
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            sQLiteDatabaseA = sQLiteDatabase;
                            if (sQLiteDatabaseA != null && sQLiteDatabaseA.isOpen()) {
                                try {
                                    if (sQLiteDatabaseA.inTransaction()) {
                                        sQLiteDatabaseA.endTransaction();
                                    }
                                } catch (Exception e4) {
                                    com.facebook.ads.internal.w.h.a.b(d.this.e, "database", com.facebook.ads.internal.w.h.b.w, e4);
                                }
                            }
                            d.d.unlock();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (sQLiteDatabaseA != null) {
                            if (sQLiteDatabaseA.inTransaction()) {
                                sQLiteDatabaseA.endTransaction();
                            }
                        }
                        d.d.unlock();
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLiteDatabase = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabaseA = null;
                }
            }
        }, aVar);
    }

    @WorkerThread
    public boolean a(String str) {
        boolean z = true;
        d.lock();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE ").append("events").append(" SET ").append(c.i.b).append(Constants.RequestParameters.EQUAL).append(c.i.b).append("+1").append(" WHERE ").append(c.a.b).append("=?");
            a().execSQL(sb.toString(), new String[]{str});
        } catch (SQLiteException e) {
            z = false;
        }
        d.unlock();
        return z;
    }

    public synchronized void b() {
        for (g gVar : c()) {
            gVar.e();
        }
        if (this.h != null) {
            this.h.close();
            this.h = null;
        }
    }

    @WorkerThread
    public boolean b(String str) {
        d.lock();
        try {
            return this.g.a(str);
        } finally {
            d.unlock();
        }
    }

    public g[] c() {
        return new g[]{this.f, this.g};
    }

    public Cursor d() {
        c.lock();
        try {
            return this.g.c();
        } finally {
            c.unlock();
        }
    }

    @WorkerThread
    public Cursor e() {
        c.lock();
        try {
            return this.g.d();
        } finally {
            c.unlock();
        }
    }

    @WorkerThread
    public Cursor f() {
        c.lock();
        try {
            return this.f.c();
        } finally {
            c.unlock();
        }
    }

    @WorkerThread
    public void g() {
        d.lock();
        try {
            this.f.d();
        } finally {
            d.unlock();
        }
    }

    @WorkerThread
    public void h() {
        d.lock();
        try {
            this.g.g();
            this.f.g();
        } finally {
            d.unlock();
        }
    }
}
