package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.click.CommonJumpLoader;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: compiled from: CampaignClickDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends a<CommonJumpLoader.JumpLoaderResult> {
    public static final String b = null;
    private static d c;
    private com.mintegral.msdk.b.a d;
    private int e;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/d;-><clinit>()V");
            safedk_d_clinit_81cf65b214d5c41d01940ec67a86cf89();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_81cf65b214d5c41d01940ec67a86cf89() {
        b = d.class.getSimpleName();
    }

    private d(h hVar) {
        super(hVar);
        this.e = 100;
    }

    public static d a(h hVar) {
        if (c == null) {
            c = new d(hVar);
        }
        return c;
    }

    public final synchronized void c() {
        try {
            b().delete("campaignclick", "(pts not " + ((Object) null) + " AND (  ( ttc_type = 2 AND (  ( cps = 1 AND (" + System.currentTimeMillis() + " - pts) > cpti )  OR  (cps = 0 AND (" + System.currentTimeMillis() + " - pts) > cpei )  )  ) OR ( ttc_type = 1 AND  ( " + System.currentTimeMillis() + " - pts )  > ttc_ct2 ) ) ) OR ( pts is " + ((Object) null) + " AND  ( " + System.currentTimeMillis() + " - ts) > cti)", null);
        } catch (Exception e) {
            com.mintegral.msdk.base.utils.h.d(b, e.getMessage());
        }
    }

    public final synchronized long a(CampaignEx campaignEx, String str) {
        long jInsert = -1;
        synchronized (this) {
            if (campaignEx == null) {
                jInsert = 0;
            } else {
                try {
                    String strA = com.mintegral.msdk.base.utils.r.a(campaignEx.getJumpResult());
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", campaignEx.getId());
                    contentValues.put("unitid", str);
                    contentValues.put("result", strA);
                    contentValues.put("cpti", Integer.valueOf(campaignEx.getPreClickInterval() * 1000));
                    contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval() * 1000));
                    contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, campaignEx.getPackageName());
                    com.mintegral.msdk.b.b.a();
                    com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                    contentValues.put(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(System.currentTimeMillis()));
                    if (aVarB != null && aVarB.aO() > 0) {
                        contentValues.put("cpei", Integer.valueOf(aVarB.aO() * 1000));
                    }
                    if (aVarB != null && aVarB.aP() > 0) {
                        contentValues.put("cpoci", Integer.valueOf(aVarB.aP() * 1000));
                    }
                    if (c(campaignEx.getId(), str)) {
                        String str2 = "id = " + campaignEx.getId() + " AND unitid = " + str;
                        if (b() != null) {
                            jInsert = b().update("campaignclick", contentValues, str2, null);
                        }
                    } else {
                        jInsert = b().insert("campaignclick", null, contentValues);
                    }
                } catch (Exception e) {
                }
            }
        }
        return jInsert;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0126 A[Catch: all -> 0x011f, TRY_ENTER, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x0008, B:7:0x0019, B:9:0x001d, B:11:0x0025, B:12:0x002d, B:38:0x011b, B:32:0x010f, B:46:0x0126, B:47:0x0129), top: B:57:0x0002 }] */
    public final synchronized String a(String str) {
        Cursor cursorRawQuery;
        String string;
        Cursor cursor = null;
        synchronized (this) {
            if (this.d == null) {
                com.mintegral.msdk.b.b.a();
                this.d = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
            }
            if (this.d != null && this.d.Y() > 0) {
                this.e = this.d.Y();
            }
            HashSet hashSet = new HashSet();
            try {
                cursorRawQuery = a().rawQuery("SELECT id FROM campaignclick WHERE (ttc_type = 2 AND ( (cps = 1 AND unitid = '" + str + "' AND (cpti + pts) > " + System.currentTimeMillis() + ") OR  (cps = 0 AND (pts + cpei) > " + System.currentTimeMillis() + ") OR (unitid <> '" + str + "' AND (pts + cpoci) > " + System.currentTimeMillis() + " AND cps = 1 ))  ) OR (ttc_type = 1 AND ( (unitid = '" + str + "' AND (" + System.currentTimeMillis() + " - pts ) <= ttc_ct2 ) OR (unitid <> '" + str + "' AND (" + System.currentTimeMillis() + " - pts) <= n4 ) ) ) ORDER BY pts DESC  LIMIT " + this.e, null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            cursorRawQuery.moveToFirst();
                            for (int i = 0; !cursorRawQuery.isAfterLast() && i < 200; i++) {
                                hashSet.add(String.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"))));
                                cursorRawQuery.moveToNext();
                            }
                        }
                    } catch (Exception e) {
                        cursor = cursorRawQuery;
                        try {
                            com.mintegral.msdk.base.utils.h.d(b, "AvoidRepetition report fail");
                            if (cursor != null) {
                                cursor.close();
                                string = "";
                            } else {
                                string = "";
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursorRawQuery = cursor;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                }
                Iterator it = hashSet.iterator();
                JSONArray jSONArray = new JSONArray();
                while (it.hasNext()) {
                    jSONArray.put(Integer.valueOf((String) it.next()));
                }
                string = jSONArray.toString();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e2) {
            } catch (Throwable th3) {
                th = th3;
                cursorRawQuery = null;
            }
        }
        return string;
    }

    public final synchronized boolean a(String str, String str2) {
        boolean z = false;
        synchronized (this) {
            try {
                Cursor cursorRawQuery = a().rawQuery("SELECT id FROM campaignclick WHERE id='" + str + "' AND unitid='" + str2 + "' AND cti + ts > " + System.currentTimeMillis(), null);
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    cursorRawQuery.close();
                    z = true;
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e) {
                com.mintegral.msdk.base.utils.h.d(b, e.getMessage());
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0060 A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #2 {all -> 0x0059, blocks: (B:14:0x0042, B:18:0x0049, B:32:0x0060, B:33:0x0063, B:24:0x0055), top: B:39:0x0002 }] */
    public final synchronized CommonJumpLoader.JumpLoaderResult b(String str, String str2) {
        Cursor cursorQuery;
        CommonJumpLoader.JumpLoaderResult jumpLoaderResult;
        Cursor cursor = null;
        synchronized (this) {
            try {
                try {
                    try {
                        cursorQuery = a().query("campaignclick", null, "id=? AND unitid=?", new String[]{str, str2}, null, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("result"));
                                    if (!TextUtils.isEmpty(string)) {
                                        jumpLoaderResult = (CommonJumpLoader.JumpLoaderResult) com.mintegral.msdk.base.utils.r.a(string);
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (0 != 0) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th;
                }
                jumpLoaderResult = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return jumpLoaderResult;
    }

    private synchronized boolean c(String str, String str2) {
        boolean z;
        Cursor cursorRawQuery = a().rawQuery("SELECT id FROM campaignclick WHERE id='" + str + "' AND unitid= '" + str2 + "'", null);
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            cursorRawQuery.close();
            z = true;
        } else {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            z = false;
        }
        return z;
    }
}
