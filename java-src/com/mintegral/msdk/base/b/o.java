package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.out.Campaign;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PBInfoDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class o extends a<Campaign> {
    private static final String b = null;
    private static o c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/o;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/o;-><clinit>()V");
            safedk_o_clinit_1bdc995f6ce4bb8ae6467e432c550312();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/o;-><clinit>()V");
        }
    }

    static void safedk_o_clinit_1bdc995f6ce4bb8ae6467e432c550312() {
        b = o.class.getName();
    }

    private o(h hVar) {
        super(hVar);
    }

    public static o a(h hVar) {
        if (c == null) {
            c = new o(hVar);
        }
        return c;
    }

    public final synchronized void c() {
        try {
            if (b() != null) {
                b().delete("pbinfo", null, null);
                com.mintegral.msdk.base.utils.h.b(b, "deleteAll");
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c(b, th.getMessage(), th);
        }
    }

    public final synchronized void a(String str) {
        try {
            String str2 = "package_name = '" + str + "'";
            if (b() != null) {
                b().delete("pbinfo", str2, null);
                com.mintegral.msdk.base.utils.h.b(b, "deleteByPKG：" + str);
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c(b, th.getMessage(), th);
        }
    }

    public final synchronized long a(com.mintegral.msdk.base.entity.j jVar, String str) {
        long jInsert = -1;
        synchronized (this) {
            if (jVar == null) {
                jInsert = 0;
            } else {
                try {
                    if (b() != null) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, jVar.a);
                        contentValues.put(StatsReporter.k, jVar.c);
                        contentValues.put("uuid", str);
                        if (b(jVar.a)) {
                            com.mintegral.msdk.base.utils.h.b(b, "insertOrUpdate update:" + jVar.a);
                            jInsert = b().update("pbinfo", contentValues, "package_name = '" + jVar.a + "'", null);
                        } else {
                            com.mintegral.msdk.base.utils.h.b(b, "insertOrUpdate insert:" + jVar.a);
                            jInsert = b().insert("pbinfo", null, contentValues);
                        }
                    }
                } catch (Throwable th) {
                    com.mintegral.msdk.base.utils.h.c(b, th.getMessage(), th);
                }
            }
        }
        return jInsert;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x0012, B:6:0x0009), top: B:14:0x0003 }] */
    public final synchronized void a(final List<com.mintegral.msdk.base.entity.j> list, final String str) {
        if (list == null) {
            com.mintegral.msdk.base.utils.h.b(b, "insertOrUpdate size为空 return");
        } else if (list.size() == 0) {
            com.mintegral.msdk.base.utils.h.b(b, "insertOrUpdate size为空 return");
        } else {
            MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.b.o.1
                @Override // java.lang.Runnable
                public final void run() {
                    for (com.mintegral.msdk.base.entity.j jVar : list) {
                        com.mintegral.msdk.base.utils.h.b(o.b, "insertOrUpdate strat list size:" + list.size() + " uuid:" + str);
                        o.this.a(jVar, str);
                    }
                }
            }));
        }
        throw th;
    }

    private synchronized boolean b(String str) {
        boolean z = false;
        synchronized (this) {
            try {
                Cursor cursorRawQuery = a().rawQuery("SELECT package_name FROM pbinfo WHERE package_name='" + str + "'", null);
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    cursorRawQuery.close();
                    z = true;
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c(b, th.getMessage(), th);
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized List<com.mintegral.msdk.base.entity.j> d() {
        Cursor cursorRawQuery;
        ArrayList arrayList;
        try {
            cursorRawQuery = a().rawQuery("SELECT * FROM pbinfo", null);
            if (cursorRawQuery != null) {
                try {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            arrayList = new ArrayList();
                            while (cursorRawQuery.moveToNext()) {
                                try {
                                    com.mintegral.msdk.base.entity.j jVar = new com.mintegral.msdk.base.entity.j();
                                    jVar.a = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME));
                                    jVar.c = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(StatsReporter.k));
                                    jVar.b = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid"));
                                    com.mintegral.msdk.base.utils.h.b(b, "getAllPBInfo pb：" + jVar.a + " uuid:" + jVar.b);
                                    arrayList.add(jVar);
                                } catch (Throwable th) {
                                    th = th;
                                    com.mintegral.msdk.base.utils.h.c(b, th.getMessage(), th);
                                    if (cursorRawQuery != null) {
                                        try {
                                            cursorRawQuery.close();
                                        } catch (Throwable th2) {
                                            com.mintegral.msdk.base.utils.h.c(b, th2.getMessage(), th2);
                                        }
                                    }
                                }
                            }
                            com.mintegral.msdk.base.utils.h.b(b, "getAllPBInfo lis.size:" + arrayList.size());
                        } else {
                            arrayList = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        arrayList = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable th5) {
                            com.mintegral.msdk.base.utils.h.c(b, th5.getMessage(), th5);
                        }
                    }
                    throw th;
                }
            } else {
                arrayList = null;
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th6) {
                    com.mintegral.msdk.base.utils.h.c(b, th6.getMessage(), th6);
                }
            }
        } catch (Throwable th7) {
            th = th7;
            cursorRawQuery = null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return arrayList;
    }
}
