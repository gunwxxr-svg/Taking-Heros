package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.out.Campaign;

/* JADX INFO: compiled from: VideoDao.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends a<Campaign> {
    private static t b;

    private t(h hVar) {
        super(hVar);
    }

    public static t a(h hVar) {
        if (b == null) {
            b = new t(hVar);
        }
        return b;
    }

    public final synchronized com.mintegral.msdk.base.entity.m a(String str) {
        com.mintegral.msdk.base.entity.m mVar;
        Cursor cursorRawQuery = null;
        synchronized (this) {
            mVar = new com.mintegral.msdk.base.entity.m();
            try {
                cursorRawQuery = a().rawQuery("SELECT * FROM video" + (" WHERE video_url = '" + str + "'"), null);
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    while (cursorRawQuery.moveToNext()) {
                        mVar.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("video_url")));
                        mVar.b(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("video_state")));
                        mVar.b(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("pregeress_size")));
                        mVar.a(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("total_size")));
                        mVar.a(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("video_download_start")) * 1000);
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        return mVar;
    }

    public final synchronized void b(String str) {
        try {
            String str2 = "video_url = '" + str + "'";
            if (b() != null) {
                b().delete("video", str2, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized long a(CampaignEx campaignEx, long j) {
        long jInsert = 0;
        synchronized (this) {
            if (campaignEx != null) {
                try {
                    if (b() == null) {
                        jInsert = -1;
                    } else {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("id", campaignEx.getId());
                        contentValues.put(CampaignEx.JSON_KEY_PACKAGE_NAME, campaignEx.getPackageName());
                        contentValues.put("app_name", campaignEx.getAppName());
                        contentValues.put("app_desc", campaignEx.getAppDesc());
                        contentValues.put(CampaignEx.JSON_KEY_APP_SIZE, campaignEx.getSize());
                        contentValues.put(CampaignEx.JSON_KEY_IMAGE_SIZE, campaignEx.getImageSize());
                        contentValues.put(CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
                        contentValues.put("image_url", campaignEx.getImageUrl());
                        contentValues.put(CampaignEx.JSON_KEY_IMPRESSION_URL, campaignEx.getImpressionURL());
                        contentValues.put(CampaignEx.JSON_KEY_NOTICE_URL, campaignEx.getNoticeUrl());
                        contentValues.put("download_url", campaignEx.getClickURL());
                        contentValues.put("only_impression", campaignEx.getOnlyImpressionURL());
                        contentValues.put(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(campaignEx.getTimestamp()));
                        contentValues.put("template", Integer.valueOf(campaignEx.getTemplate()));
                        contentValues.put(CampaignEx.JSON_KEY_CLICK_MODE, campaignEx.getClick_mode());
                        contentValues.put(CampaignEx.JSON_KEY_LANDING_TYPE, campaignEx.getLandingType());
                        contentValues.put(CampaignEx.JSON_KEY_LINK_TYPE, Integer.valueOf(campaignEx.getLinkType()));
                        contentValues.put("star", Double.valueOf(campaignEx.getRating()));
                        contentValues.put("cti", Integer.valueOf(campaignEx.getClickInterval()));
                        contentValues.put("cpti", Integer.valueOf(campaignEx.getPreClickInterval()));
                        contentValues.put("preclick", Boolean.valueOf(campaignEx.isPreClick()));
                        contentValues.put("level", Integer.valueOf(campaignEx.getCacheLevel()));
                        contentValues.put("adSource", Integer.valueOf(campaignEx.getType()));
                        contentValues.put("ad_call", campaignEx.getAdCall());
                        contentValues.put("fc_a", Integer.valueOf(campaignEx.getFca()));
                        contentValues.put(CampaignEx.JSON_KEY_AD_URL_LIST, campaignEx.getAd_url_list());
                        contentValues.put("video_url", campaignEx.getVideoUrlEncode());
                        contentValues.put("total_size", Long.valueOf(j));
                        contentValues.put("video_state", (Integer) 0);
                        contentValues.put("video_download_start", Long.valueOf(System.currentTimeMillis() / 1000));
                        if (!c(campaignEx.getVideoUrlEncode())) {
                            jInsert = b().insert("video", null, contentValues);
                        }
                    }
                } catch (Exception e) {
                    jInsert = -1;
                }
            }
        }
        return jInsert;
    }

    private synchronized boolean c(String str) {
        boolean z;
        Cursor cursorRawQuery = a().rawQuery("SELECT id FROM video WHERE video_url = '" + str + "'", null);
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

    public final synchronized long a(String str, long j, int i) {
        long jUpdate = -1;
        synchronized (this) {
            try {
                if (b() != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("pregeress_size", Long.valueOf(j));
                    contentValues.put("video_state", Integer.valueOf(i));
                    if (c(str)) {
                        jUpdate = b().update("video", contentValues, "video_url = '" + str + "'", null);
                    }
                }
            } catch (Exception e) {
            }
        }
        return jUpdate;
    }
}
