package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.plus.PlusShare;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.out.Campaign;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PInfoDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class p extends a<Campaign> {
    private static final String b = null;
    private static p c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/p;-><clinit>()V");
            safedk_p_clinit_38ca6eb26912e7cdb8ddaf428d71b9c5();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/p;-><clinit>()V");
        }
    }

    static void safedk_p_clinit_38ca6eb26912e7cdb8ddaf428d71b9c5() {
        b = p.class.getName();
    }

    private p(h hVar) {
        super(hVar);
    }

    public static p a(h hVar) {
        if (c == null) {
            c = new p(hVar);
        }
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #2 {all -> 0x0077, blocks: (B:11:0x0066, B:18:0x0073, B:26:0x007e, B:27:0x0081), top: B:36:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    public final synchronized com.mintegral.msdk.base.entity.k a(String str) {
        Cursor cursorRawQuery;
        com.mintegral.msdk.base.entity.k kVar;
        Cursor cursor = null;
        synchronized (this) {
            try {
                try {
                    try {
                        cursorRawQuery = a().rawQuery("SELECT * FROM pinfo WHERE package_name='" + str + "'", null);
                        if (cursorRawQuery != null) {
                            try {
                                if (cursorRawQuery.getCount() > 0) {
                                    cursorRawQuery.moveToFirst();
                                    kVar = new com.mintegral.msdk.base.entity.k();
                                    try {
                                        kVar.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME)));
                                        kVar.a(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(PlusShare.KEY_CALL_TO_ACTION_LABEL)));
                                        kVar.a(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("modify_time")));
                                        kVar.b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("pkg_source")));
                                    } catch (Exception e) {
                                        e = e;
                                        e.printStackTrace();
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                    }
                                } else {
                                    kVar = null;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                kVar = null;
                            }
                        } else {
                            kVar = null;
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (0 != 0) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    cursorRawQuery = null;
                    kVar = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return kVar;
    }

    /* JADX INFO: Removed unreachable split cross block B:24:0x0007 */
    public final synchronized long a(com.mintegral.msdk.base.entity.k kVar) {
        long jInsert = -1;
        synchronized (this) {
            if (kVar == null) {
                jInsert = 0;
            } else {
                try {
                    if (b() != null) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, kVar.a());
                        contentValues.put(PlusShare.KEY_CALL_TO_ACTION_LABEL, Integer.valueOf(kVar.b()));
                        contentValues.put("modify_time", Long.valueOf(kVar.c()));
                        contentValues.put("pkg_source", kVar.d());
                        if (b(kVar.a())) {
                            jInsert = b().update("pinfo", contentValues, "package_name = '" + kVar.a() + "'", null);
                        } else {
                            jInsert = b().insert("pinfo", null, contentValues);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return jInsert;
    }

    public final synchronized void a(final List<com.mintegral.msdk.base.entity.k> list) {
        if (list != null) {
            if (list.size() != 0) {
                MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.b.p.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            p.this.a((com.mintegral.msdk.base.entity.k) it.next());
                        }
                    }
                }));
            }
        }
    }

    private synchronized boolean b(String str) {
        boolean z = false;
        synchronized (this) {
            try {
                Cursor cursorRawQuery = a().rawQuery("SELECT package_name FROM pinfo WHERE package_name='" + str + "'", null);
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    cursorRawQuery.close();
                    z = true;
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076 A[Catch: all -> 0x006f, TRY_ENTER, TryCatch #5 {all -> 0x006f, blocks: (B:21:0x006b, B:16:0x0063, B:29:0x0076, B:30:0x0079), top: B:42:0x0002 }] */
    public final synchronized List<com.mintegral.msdk.base.entity.k> c() {
        Cursor cursorRawQuery;
        ArrayList arrayList;
        try {
            try {
                cursorRawQuery = a().rawQuery("SELECT * FROM pinfo", null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList();
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        com.mintegral.msdk.base.entity.k kVar = new com.mintegral.msdk.base.entity.k();
                                        kVar.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME)));
                                        kVar.a(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(PlusShare.KEY_CALL_TO_ACTION_LABEL)));
                                        kVar.a(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("modify_time")));
                                        kVar.b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("pkg_source")));
                                        arrayList.add(kVar);
                                    } catch (Exception e) {
                                        e = e;
                                        e.printStackTrace();
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            arrayList = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                } else {
                    arrayList = null;
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083 A[Catch: all -> 0x007c, TRY_ENTER, TryCatch #4 {all -> 0x007c, blocks: (B:21:0x0078, B:16:0x0070, B:29:0x0083, B:30:0x0086), top: B:42:0x0002 }] */
    public final synchronized List<com.mintegral.msdk.base.entity.k> a(int i) {
        Cursor cursorRawQuery;
        ArrayList arrayList;
        try {
            try {
                cursorRawQuery = a().rawQuery("SELECT * FROM pinfo WHERE label <> 0  ORDER BY label DESC LIMIT " + i, null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList();
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        com.mintegral.msdk.base.entity.k kVar = new com.mintegral.msdk.base.entity.k();
                                        kVar.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME)));
                                        kVar.a(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(PlusShare.KEY_CALL_TO_ACTION_LABEL)));
                                        kVar.a(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("modify_time")));
                                        kVar.b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("pkg_source")));
                                        arrayList.add(kVar);
                                    } catch (Exception e) {
                                        e = e;
                                        e.printStackTrace();
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            arrayList = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                } else {
                    arrayList = null;
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return arrayList;
    }
}
