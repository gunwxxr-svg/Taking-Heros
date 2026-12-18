package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.mintegral.msdk.out.Campaign;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.dialog.RateThisAppNowDialog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CampaignDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends a<Campaign> {
    private static final String b = null;
    private static f c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/f;-><clinit>()V");
            safedk_f_clinit_cd09fe1922ef3ab3b9d2975750ae4ed4();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_cd09fe1922ef3ab3b9d2975750ae4ed4() {
        b = f.class.getName();
    }

    protected f(h hVar) {
        super(hVar);
    }

    public static f a(h hVar) {
        if (c == null) {
            c = new f(hVar);
        }
        return c;
    }

    public final synchronized void a(String str, int i, int i2) {
        try {
            String str2 = "unitid = " + str + " AND level = " + i + " AND adSource = " + i2;
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str2, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized void a(String str, String str2) {
        try {
            String str3 = "id = '" + str + "' AND unitid = " + str2;
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str3, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized void a(String str) {
        try {
            String str2 = "id = '" + str + "'";
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str2, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.mintegral.msdk.base.utils.h.d(b, e.getMessage());
        }
    }

    public final synchronized void a(String str, String str2, int i, int i2) {
        try {
            String str3 = "id = '" + str + "' AND unitid = " + str2 + " AND level = " + i + " AND adSource = " + i2;
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str3, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized void a(int i, String str) {
        try {
            String str2 = "tab = " + i + " AND unitid = " + str;
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str2, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized void b(String str) {
        try {
            String str2 = "unitid = " + str;
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str2, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized void c(String str) {
        try {
            String str2 = "unitid = " + str + " AND short_ctime<" + (System.currentTimeMillis() - 604800000);
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str2, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized void a(String str, ContentValues contentValues) {
        try {
            b().update(MTGInterstitialActivity.INTENT_CAMAPIGN, contentValues, "id = ?", new String[]{str});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final synchronized String d(String str) {
        JSONObject jSONObject;
        Throwable th;
        Cursor cursor;
        jSONObject = new JSONObject();
        try {
            String str2 = "SELECT * FROM campaign WHERE unitid = '" + str + "'";
            Cursor cursor2 = null;
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObject6 = new JSONObject();
            JSONObject jSONObject7 = new JSONObject();
            JSONObject jSONObject8 = new JSONObject();
            JSONObject jSONObject9 = new JSONObject();
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            long jLongValue = lValueOf.longValue() - GridManager.GRID_CHECK_INTERVAL_MILLIS;
            long jLongValue2 = lValueOf.longValue() - 172800000;
            long jLongValue3 = lValueOf.longValue() - 259200000;
            long jLongValue4 = lValueOf.longValue() - 345600000;
            long jLongValue5 = lValueOf.longValue() - RateThisAppNowDialog.RATE_DIALOG_DISPLAY_INTERVAL;
            long jLongValue6 = lValueOf.longValue() - 518400000;
            long jLongValue7 = lValueOf.longValue() - 604800000;
            try {
                Cursor cursorRawQuery = a().rawQuery(str2, null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            int i = 0;
                            int i2 = 0;
                            int i3 = 0;
                            int i4 = 0;
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            while (cursorRawQuery.moveToNext()) {
                                if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_deleted")) == 0) {
                                    jSONArray.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
                                }
                                long j = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("short_ctime"));
                                if (j > jLongValue && i7 < 10) {
                                    jSONObject3.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                                    i7++;
                                } else if (j < jLongValue && j > jLongValue2 && i6 < 10) {
                                    jSONObject4.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                                    i6++;
                                } else if (j < jLongValue2 && j > jLongValue3 && i5 < 10) {
                                    jSONObject5.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                                    i5++;
                                } else if (j < jLongValue3 && j > jLongValue4 && i4 < 10) {
                                    jSONObject6.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                                    i4++;
                                } else if (j < jLongValue4 && j > jLongValue5 && i3 < 10) {
                                    jSONObject7.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                                    i3++;
                                } else if (j < jLongValue5 && j > jLongValue6 && i2 < 10) {
                                    jSONObject8.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                                    i2++;
                                } else if (j < jLongValue6 && j > jLongValue7 && i < 10) {
                                    i++;
                                    jSONObject9.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                                }
                            }
                            jSONObject2.put("1", jSONObject3);
                            jSONObject2.put("2", jSONObject4);
                            jSONObject2.put("3", jSONObject5);
                            jSONObject2.put(Values.VAST_VERSION, jSONObject6);
                            jSONObject2.put(CampaignEx.CLICKMODE_ON, jSONObject7);
                            jSONObject2.put("6", jSONObject8);
                            jSONObject2.put("7", jSONObject9);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorRawQuery;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th3) {
            }
            jSONObject.put("dp", jSONArray);
            jSONObject.put("c", jSONObject2);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[Catch: all -> 0x005c, TryCatch #2 {, blocks: (B:4:0x0003, B:12:0x0043, B:23:0x0058, B:24:0x005b, B:19:0x004f), top: B:34:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    public final synchronized int b(int i, String str) {
        Cursor cursorQuery;
        int i2;
        try {
            cursorQuery = a().query(MTGInterstitialActivity.INTENT_CAMAPIGN, new String[]{" count(id) "}, "tab = " + i + " AND unitid = " + str, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            i2 = cursorQuery.getInt(0);
                        } else {
                            i2 = 0;
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            i2 = 0;
                        } else {
                            i2 = 0;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } else {
                i2 = 0;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return i2;
    }

    public final synchronized void c() {
        try {
            String str = "ts<" + (System.currentTimeMillis() - 3600000) + " AND ts>0";
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str, null);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized void a(long j, String str) {
        try {
            String str2 = "ts<" + (System.currentTimeMillis() - j) + " and unitid=?";
            String[] strArr = {str};
            if (b() != null) {
                b().delete(MTGInterstitialActivity.INTENT_CAMAPIGN, str2, strArr);
            }
        } catch (Exception e) {
        }
    }

    public final synchronized long a(CampaignEx campaignEx, String str, int i) {
        long jInsert;
        if (campaignEx == null) {
            jInsert = 0;
        } else {
            try {
                if (b() == null) {
                    jInsert = -1;
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", campaignEx.getId());
                    contentValues.put("unitid", str);
                    contentValues.put("tab", Integer.valueOf(campaignEx.getTab()));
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
                    contentValues.put("fc_b", Integer.valueOf(campaignEx.getFcb()));
                    contentValues.put(CampaignEx.JSON_KEY_AD_URL_LIST, campaignEx.getAd_url_list());
                    contentValues.put("video_url", campaignEx.getVideoUrlEncode());
                    contentValues.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Integer.valueOf(campaignEx.getVideoSize()));
                    contentValues.put(CampaignEx.JSON_KEY_VIDEO_LENGTHL, Integer.valueOf(campaignEx.getVideoLength()));
                    contentValues.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, campaignEx.getVideoResolution());
                    contentValues.put(CampaignEx.JSON_KEY_ENDCARD_CLICK, Integer.valueOf(campaignEx.getEndcard_click_result()));
                    contentValues.put(CampaignEx.JSON_KEY_WATCH_MILE, Integer.valueOf(campaignEx.getWatchMile()));
                    contentValues.put("advImp", campaignEx.getAdvImp());
                    contentValues.put("bty", Integer.valueOf(campaignEx.getBty()));
                    contentValues.put(CampaignEx.JSON_KEY_T_IMP, Integer.valueOf(campaignEx.getTImp()));
                    contentValues.put(CampaignEx.JSON_KEY_GUIDELINES, campaignEx.getGuidelines());
                    contentValues.put(CampaignEx.JSON_KEY_OFFER_TYPE, Integer.valueOf(campaignEx.getOfferType()));
                    contentValues.put("html_url", campaignEx.getHtmlUrl());
                    contentValues.put("end_screen_url", campaignEx.getEndScreenUrl());
                    contentValues.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, Integer.valueOf(campaignEx.getRewardAmount()));
                    contentValues.put(CampaignEx.JSON_KEY_REWARD_NAME, campaignEx.getRewardName());
                    contentValues.put("reward_play_status", Integer.valueOf(campaignEx.getRewardPlayStatus()));
                    contentValues.put(CampaignEx.JSON_KEY_ADV_ID, campaignEx.getAdvId());
                    contentValues.put(CampaignEx.JSON_KEY_TTC_CT2, Integer.valueOf(campaignEx.getTtc_ct2() * 1000));
                    contentValues.put(CampaignEx.JSON_KEY_TTC_TYPE, Integer.valueOf(campaignEx.getTtc_type()));
                    contentValues.put("retarget", Integer.valueOf(campaignEx.getRetarget_offer()));
                    contentValues.put("native_ad_tracking", campaignEx.getNativeVideoTrackingString());
                    contentValues.put(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO, Integer.valueOf(campaignEx.getPlayable_ads_without_video()));
                    contentValues.put(CampaignEx.ENDCARD_URL, campaignEx.getendcard_url());
                    contentValues.put(CampaignEx.VIDEO_END_TYPE, Integer.valueOf(campaignEx.getVideo_end_type()));
                    contentValues.put(CampaignEx.LOOPBACK, campaignEx.getLoopbackString());
                    contentValues.put(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5, campaignEx.getVideoMD5Value());
                    contentValues.put(CampaignEx.JSON_KEY_NV_T2, Integer.valueOf(campaignEx.getNvT2()));
                    contentValues.put(CampaignEx.JSON_KEY_GIF_URL, campaignEx.getGifUrl());
                    if (campaignEx.getRewardTemplateMode() != null) {
                        contentValues.put("reward_teamplate", campaignEx.getRewardTemplateMode().a());
                    }
                    contentValues.put("c_coi", Integer.valueOf(campaignEx.getClickTimeOutInterval()));
                    contentValues.put(CampaignEx.JSON_KEY_C_UA, Integer.valueOf(campaignEx.getcUA()));
                    contentValues.put(CampaignEx.JSON_KEY_IMP_UA, Integer.valueOf(campaignEx.getImpUA()));
                    contentValues.put(CampaignEx.JSON_KEY_JM_PD, Integer.valueOf(campaignEx.getJmPd()));
                    contentValues.put("is_deleted", Integer.valueOf(campaignEx.getIsDeleted()));
                    contentValues.put("is_click", Integer.valueOf(campaignEx.getIsClick()));
                    contentValues.put("is_add_sucesful", Integer.valueOf(campaignEx.getIsAddSuccesful()));
                    contentValues.put("short_ctime", String.valueOf(System.currentTimeMillis()));
                    if (a(campaignEx.getId(), campaignEx.getTab(), str, i, campaignEx.getType())) {
                        jInsert = b().update(MTGInterstitialActivity.INTENT_CAMAPIGN, contentValues, "id = " + campaignEx.getId() + " AND unitid = " + str, null);
                    } else {
                        jInsert = b().insert(MTGInterstitialActivity.INTENT_CAMAPIGN, null, contentValues);
                    }
                }
            } catch (Exception e) {
                jInsert = -1;
            }
        }
        return jInsert;
    }

    public final synchronized void a(final List<CampaignEx> list, final String str) {
        if (list.size() != 0) {
            MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.b.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        f.this.a((CampaignEx) it.next(), str, 0);
                    }
                }
            }));
        }
    }

    public final synchronized boolean a(String str, int i, String str2, int i2, int i3) {
        boolean z;
        Cursor cursorRawQuery = a().rawQuery("SELECT id FROM campaign WHERE id='" + str + "' AND tab=" + i + " AND unitid = '" + str2 + "' AND level = " + i2 + " AND adSource = " + i3, null);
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

    public final synchronized List<CampaignEx> a(String str, int i, int i2, int i3) {
        Cursor cursorRawQuery;
        Cursor cursor;
        ArrayList arrayList;
        try {
            cursorRawQuery = a().rawQuery("SELECT * FROM campaign" + (" WHERE unitid = '" + str + "' AND level = " + i2 + " AND adSource = " + i3) + (i > 0 ? " LIMIT " + i : ""), null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            CampaignEx campaignEx = new CampaignEx();
                            campaignEx.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
                            campaignEx.setTab(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("tab")));
                            campaignEx.setPackageName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME)));
                            campaignEx.setAppName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_name")));
                            campaignEx.setAppDesc(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_desc")));
                            campaignEx.setSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_APP_SIZE)));
                            campaignEx.setImageSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_SIZE)));
                            campaignEx.setIconUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ICON_URL)));
                            campaignEx.setImageUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("image_url")));
                            campaignEx.setImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMPRESSION_URL)));
                            campaignEx.setNoticeUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NOTICE_URL)));
                            campaignEx.setClickURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("download_url")));
                            campaignEx.setOnlyImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("only_impression")));
                            campaignEx.setPreClick(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("preclick")) == 1);
                            campaignEx.setTemplate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("template")));
                            campaignEx.setLandingType(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LANDING_TYPE)));
                            campaignEx.setLinkType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LINK_TYPE)));
                            campaignEx.setClick_mode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_CLICK_MODE)));
                            campaignEx.setRating(Double.parseDouble(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("star"))));
                            campaignEx.setClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cti")));
                            campaignEx.setPreClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cpti")));
                            campaignEx.setTimestamp(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ST_TS)));
                            campaignEx.setCacheLevel(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("level")));
                            campaignEx.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("adSource")));
                            campaignEx.setAdCall(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ad_call")));
                            campaignEx.setFca(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_a")));
                            campaignEx.setFcb(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_b")));
                            campaignEx.setAd_url_list(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_AD_URL_LIST)));
                            campaignEx.setVideoLength(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_LENGTHL)));
                            campaignEx.setVideoSize(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_SIZE)));
                            campaignEx.setVideoResolution(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_RESOLUTION)));
                            campaignEx.setEndcard_click_result(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ENDCARD_CLICK)));
                            campaignEx.setVideoUrlEncode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("video_url")));
                            campaignEx.setWatchMile(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_WATCH_MILE)));
                            campaignEx.setTImp(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_T_IMP)));
                            campaignEx.setBty(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("bty")));
                            campaignEx.setAdvImp(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("advImp")));
                            campaignEx.setOfferType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_OFFER_TYPE)));
                            campaignEx.setGuidelines(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
                            campaignEx.setHtmlUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("html_url")));
                            campaignEx.setEndScreenUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("end_screen_url")));
                            campaignEx.setRewardName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_NAME)));
                            campaignEx.setRewardAmount(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_AMOUNT)));
                            campaignEx.setRewardPlayStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("reward_play_status")));
                            campaignEx.setAdvId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ADV_ID)));
                            campaignEx.setTtc_ct2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_CT2)));
                            campaignEx.setTtc_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_TYPE)));
                            campaignEx.setRetarget_offer(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("retarget")));
                            campaignEx.setCampaignUnitId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("unitid")));
                            campaignEx.setNativeVideoTracking(CampaignEx.TrackingStr2Object(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking"))));
                            campaignEx.setNativeVideoTrackingString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking")));
                            campaignEx.setVideo_end_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.VIDEO_END_TYPE)));
                            campaignEx.setendcard_url(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.ENDCARD_URL)));
                            campaignEx.setPlayable_ads_without_video(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO)));
                            campaignEx.setLoopbackString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK)));
                            campaignEx.setLoopbackMap(CampaignEx.loopbackStrToMap(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK))));
                            campaignEx.setRewardTemplateMode(CampaignEx.b.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("reward_teamplate"))));
                            campaignEx.setVideoMD5Value(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5)));
                            campaignEx.setGifUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GIF_URL)));
                            campaignEx.setNvT2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NV_T2)));
                            campaignEx.setClickTimeOutInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("c_coi")));
                            campaignEx.setcUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_C_UA)));
                            campaignEx.setImpUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMP_UA)));
                            arrayList.add(campaignEx);
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                } catch (Exception e) {
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e2) {
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        arrayList = null;
        return arrayList;
    }

    public final synchronized List<CampaignEx> e(String str) {
        Cursor cursorRawQuery;
        Cursor cursor;
        ArrayList arrayList;
        try {
            cursorRawQuery = a().rawQuery("SELECT * FROM campaign" + (" WHERE unitid = '" + str + "' AND level = 0 AND adSource = 1 AND reward_play_status = 0") + "", null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            CampaignEx campaignEx = new CampaignEx();
                            campaignEx.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
                            campaignEx.setTab(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("tab")));
                            campaignEx.setPackageName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME)));
                            campaignEx.setAppName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_name")));
                            campaignEx.setAppDesc(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_desc")));
                            campaignEx.setSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_APP_SIZE)));
                            campaignEx.setImageSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_SIZE)));
                            campaignEx.setIconUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ICON_URL)));
                            campaignEx.setImageUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("image_url")));
                            campaignEx.setImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMPRESSION_URL)));
                            campaignEx.setNoticeUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NOTICE_URL)));
                            campaignEx.setClickURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("download_url")));
                            campaignEx.setOnlyImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("only_impression")));
                            campaignEx.setPreClick(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("preclick")) == 1);
                            campaignEx.setTemplate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("template")));
                            campaignEx.setLandingType(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LANDING_TYPE)));
                            campaignEx.setLinkType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LINK_TYPE)));
                            campaignEx.setClick_mode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_CLICK_MODE)));
                            campaignEx.setRating(Double.parseDouble(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("star"))));
                            campaignEx.setClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cti")));
                            campaignEx.setPreClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cpti")));
                            campaignEx.setTimestamp(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ST_TS)));
                            campaignEx.setCacheLevel(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("level")));
                            campaignEx.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("adSource")));
                            campaignEx.setAdCall(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ad_call")));
                            campaignEx.setFca(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_a")));
                            campaignEx.setFcb(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_b")));
                            campaignEx.setAd_url_list(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_AD_URL_LIST)));
                            campaignEx.setVideoLength(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_LENGTHL)));
                            campaignEx.setVideoSize(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_SIZE)));
                            campaignEx.setVideoResolution(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_RESOLUTION)));
                            campaignEx.setEndcard_click_result(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ENDCARD_CLICK)));
                            campaignEx.setVideoUrlEncode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("video_url")));
                            campaignEx.setWatchMile(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_WATCH_MILE)));
                            campaignEx.setTImp(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_T_IMP)));
                            campaignEx.setBty(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("bty")));
                            campaignEx.setAdvImp(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("advImp")));
                            campaignEx.setOfferType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_OFFER_TYPE)));
                            campaignEx.setGuidelines(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
                            campaignEx.setHtmlUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("html_url")));
                            campaignEx.setEndScreenUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("end_screen_url")));
                            campaignEx.setRewardName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_NAME)));
                            campaignEx.setRewardAmount(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_AMOUNT)));
                            campaignEx.setRewardPlayStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("reward_play_status")));
                            campaignEx.setAdvId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ADV_ID)));
                            campaignEx.setTtc_ct2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_CT2)));
                            campaignEx.setTtc_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_TYPE)));
                            campaignEx.setRetarget_offer(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("retarget")));
                            campaignEx.setCampaignUnitId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("unitid")));
                            campaignEx.setNativeVideoTracking(CampaignEx.TrackingStr2Object(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking"))));
                            campaignEx.setNativeVideoTrackingString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking")));
                            campaignEx.setVideo_end_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.VIDEO_END_TYPE)));
                            campaignEx.setendcard_url(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.ENDCARD_URL)));
                            campaignEx.setPlayable_ads_without_video(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO)));
                            campaignEx.setLoopbackString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK)));
                            campaignEx.setLoopbackMap(CampaignEx.loopbackStrToMap(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK))));
                            campaignEx.setRewardTemplateMode(CampaignEx.b.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("reward_teamplate"))));
                            campaignEx.setVideoMD5Value(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5)));
                            campaignEx.setGifUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GIF_URL)));
                            campaignEx.setNvT2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NV_T2)));
                            campaignEx.setClickTimeOutInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("c_coi")));
                            campaignEx.setcUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_C_UA)));
                            campaignEx.setImpUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMP_UA)));
                            arrayList.add(campaignEx);
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                } catch (Exception e) {
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e2) {
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        arrayList = null;
        return arrayList;
    }

    public final synchronized List<CampaignEx> c(int i, String str) {
        Cursor cursorRawQuery;
        Cursor cursor;
        ArrayList arrayList;
        try {
            cursorRawQuery = a().rawQuery("SELECT * FROM campaign" + (" WHERE tab = " + i + " AND unitid = '" + str + "'") + " LIMIT 20", null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            CampaignEx campaignEx = new CampaignEx();
                            campaignEx.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
                            campaignEx.setTab(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("tab")));
                            campaignEx.setPackageName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME)));
                            campaignEx.setAppName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_name")));
                            campaignEx.setAppDesc(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_desc")));
                            campaignEx.setSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_APP_SIZE)));
                            campaignEx.setImageSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_SIZE)));
                            campaignEx.setIconUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ICON_URL)));
                            campaignEx.setImageUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("image_url")));
                            campaignEx.setImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMPRESSION_URL)));
                            campaignEx.setNoticeUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NOTICE_URL)));
                            campaignEx.setClickURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("download_url")));
                            campaignEx.setOnlyImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("only_impression")));
                            campaignEx.setPreClick(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("preclick")) == 1);
                            campaignEx.setTemplate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("template")));
                            campaignEx.setLandingType(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LANDING_TYPE)));
                            campaignEx.setLinkType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LINK_TYPE)));
                            campaignEx.setClick_mode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_CLICK_MODE)));
                            campaignEx.setRating(Double.parseDouble(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("star"))));
                            campaignEx.setClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cti")));
                            campaignEx.setPreClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cpti")));
                            campaignEx.setTimestamp(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ST_TS)));
                            campaignEx.setCacheLevel(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("level")));
                            campaignEx.setAdCall(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ad_call")));
                            campaignEx.setFca(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_a")));
                            campaignEx.setFcb(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_b")));
                            campaignEx.setAd_url_list(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_AD_URL_LIST)));
                            campaignEx.setVideoLength(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_LENGTHL)));
                            campaignEx.setVideoSize(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_SIZE)));
                            campaignEx.setVideoResolution(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_RESOLUTION)));
                            campaignEx.setEndcard_click_result(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ENDCARD_CLICK)));
                            campaignEx.setVideoUrlEncode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("video_url")));
                            campaignEx.setWatchMile(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_WATCH_MILE)));
                            campaignEx.setTImp(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_T_IMP)));
                            campaignEx.setBty(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("bty")));
                            campaignEx.setAdvImp(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("advImp")));
                            campaignEx.setGuidelines(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
                            campaignEx.setOfferType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_OFFER_TYPE)));
                            campaignEx.setHtmlUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("html_url")));
                            campaignEx.setGuidelines(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
                            campaignEx.setHtmlUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("html_url")));
                            campaignEx.setEndScreenUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("end_screen_url")));
                            campaignEx.setRewardName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_NAME)));
                            campaignEx.setRewardAmount(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_AMOUNT)));
                            campaignEx.setRewardPlayStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("reward_play_status")));
                            campaignEx.setAdvId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ADV_ID)));
                            campaignEx.setTtc_ct2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_CT2)));
                            campaignEx.setTtc_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_TYPE)));
                            campaignEx.setRetarget_offer(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("retarget")));
                            campaignEx.setCampaignUnitId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("unitid")));
                            campaignEx.setNativeVideoTracking(CampaignEx.TrackingStr2Object(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking"))));
                            campaignEx.setNativeVideoTrackingString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking")));
                            campaignEx.setVideo_end_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.VIDEO_END_TYPE)));
                            campaignEx.setendcard_url(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.ENDCARD_URL)));
                            campaignEx.setPlayable_ads_without_video(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO)));
                            campaignEx.setLoopbackString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK)));
                            campaignEx.setLoopbackMap(CampaignEx.loopbackStrToMap(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK))));
                            campaignEx.setRewardTemplateMode(CampaignEx.b.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("reward_teamplate"))));
                            campaignEx.setVideoMD5Value(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5)));
                            campaignEx.setGifUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GIF_URL)));
                            campaignEx.setNvT2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NV_T2)));
                            campaignEx.setClickTimeOutInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("c_coi")));
                            campaignEx.setcUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_C_UA)));
                            campaignEx.setImpUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMP_UA)));
                            arrayList.add(campaignEx);
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                } catch (Exception e) {
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e2) {
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        arrayList = null;
        return arrayList;
    }

    public final synchronized List<CampaignEx> f(String str) {
        Cursor cursorRawQuery;
        Cursor cursor;
        ArrayList arrayList;
        try {
            cursorRawQuery = a().rawQuery("SELECT * FROM campaign" + (" WHERE unitid = '" + str + "' AND is_deleted=0"), null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            CampaignEx campaignEx = new CampaignEx();
                            campaignEx.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
                            campaignEx.setTab(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("tab")));
                            campaignEx.setPackageName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME)));
                            campaignEx.setAppName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_name")));
                            campaignEx.setAppDesc(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_desc")));
                            campaignEx.setSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_APP_SIZE)));
                            campaignEx.setImageSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_SIZE)));
                            campaignEx.setIconUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ICON_URL)));
                            campaignEx.setImageUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("image_url")));
                            campaignEx.setImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMPRESSION_URL)));
                            campaignEx.setNoticeUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NOTICE_URL)));
                            campaignEx.setClickURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("download_url")));
                            campaignEx.setOnlyImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("only_impression")));
                            campaignEx.setPreClick(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("preclick")) == 1);
                            campaignEx.setTemplate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("template")));
                            campaignEx.setLandingType(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LANDING_TYPE)));
                            campaignEx.setLinkType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LINK_TYPE)));
                            campaignEx.setClick_mode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_CLICK_MODE)));
                            campaignEx.setRating(Double.parseDouble(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("star"))));
                            campaignEx.setClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cti")));
                            campaignEx.setPreClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cpti")));
                            campaignEx.setTimestamp(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ST_TS)));
                            campaignEx.setCacheLevel(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("level")));
                            campaignEx.setAdCall(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ad_call")));
                            campaignEx.setFca(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_a")));
                            campaignEx.setFcb(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_b")));
                            campaignEx.setAd_url_list(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_AD_URL_LIST)));
                            campaignEx.setVideoLength(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_LENGTHL)));
                            campaignEx.setVideoSize(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_SIZE)));
                            campaignEx.setVideoResolution(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_RESOLUTION)));
                            campaignEx.setEndcard_click_result(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ENDCARD_CLICK)));
                            campaignEx.setVideoUrlEncode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("video_url")));
                            campaignEx.setWatchMile(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_WATCH_MILE)));
                            campaignEx.setTImp(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_T_IMP)));
                            campaignEx.setBty(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("bty")));
                            campaignEx.setAdvImp(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("advImp")));
                            campaignEx.setGuidelines(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
                            campaignEx.setOfferType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_OFFER_TYPE)));
                            campaignEx.setHtmlUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("html_url")));
                            campaignEx.setGuidelines(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
                            campaignEx.setHtmlUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("html_url")));
                            campaignEx.setEndScreenUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("end_screen_url")));
                            campaignEx.setRewardName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_NAME)));
                            campaignEx.setRewardAmount(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_AMOUNT)));
                            campaignEx.setRewardPlayStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("reward_play_status")));
                            campaignEx.setAdvId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ADV_ID)));
                            campaignEx.setTtc_ct2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_CT2)));
                            campaignEx.setTtc_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_TYPE)));
                            campaignEx.setRetarget_offer(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("retarget")));
                            campaignEx.setCampaignUnitId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("unitid")));
                            campaignEx.setNativeVideoTracking(CampaignEx.TrackingStr2Object(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking"))));
                            campaignEx.setNativeVideoTrackingString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking")));
                            campaignEx.setVideo_end_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.VIDEO_END_TYPE)));
                            campaignEx.setendcard_url(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.ENDCARD_URL)));
                            campaignEx.setPlayable_ads_without_video(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO)));
                            campaignEx.setLoopbackString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK)));
                            campaignEx.setLoopbackMap(CampaignEx.loopbackStrToMap(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK))));
                            campaignEx.setRewardTemplateMode(CampaignEx.b.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("reward_teamplate"))));
                            campaignEx.setVideoMD5Value(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5)));
                            campaignEx.setGifUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GIF_URL)));
                            campaignEx.setNvT2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NV_T2)));
                            campaignEx.setClickTimeOutInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("c_coi")));
                            campaignEx.setcUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_C_UA)));
                            campaignEx.setImpUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMP_UA)));
                            campaignEx.setIsDeleted(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_deleted")));
                            campaignEx.setIsClick(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                            campaignEx.setIsAddSuccesful(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_add_sucesful")));
                            arrayList.add(campaignEx);
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                } catch (Exception e) {
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e2) {
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        arrayList = null;
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    public final List<String> g(String str) throws Throwable {
        Cursor cursorRawQuery;
        ArrayList arrayList;
        try {
            cursorRawQuery = a().rawQuery("select id from campaign where unitid='" + str + "' and reward_play_status=1", null);
            if (cursorRawQuery != null) {
                try {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            arrayList = new ArrayList();
                            while (cursorRawQuery.moveToNext()) {
                                try {
                                    arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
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
        } catch (Exception e3) {
            e = e3;
            cursorRawQuery = null;
            arrayList = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x03f0  */
    public final CampaignEx b(String str, String str2) throws Throwable {
        Cursor cursorRawQuery;
        CampaignEx campaignEx;
        CampaignEx campaignEx2 = null;
        try {
            cursorRawQuery = a().rawQuery("SELECT * FROM campaign where unitid ='" + str2 + "' and id = '" + str + "'", null);
            if (cursorRawQuery != null) {
                try {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            while (cursorRawQuery.moveToNext()) {
                                try {
                                    campaignEx = new CampaignEx();
                                    try {
                                        campaignEx.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
                                        campaignEx.setTab(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("tab")));
                                        campaignEx.setPackageName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_PACKAGE_NAME)));
                                        campaignEx.setAppName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_name")));
                                        campaignEx.setAppDesc(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("app_desc")));
                                        campaignEx.setSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_APP_SIZE)));
                                        campaignEx.setImageSize(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_SIZE)));
                                        campaignEx.setIconUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ICON_URL)));
                                        campaignEx.setImageUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("image_url")));
                                        campaignEx.setImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMPRESSION_URL)));
                                        campaignEx.setNoticeUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NOTICE_URL)));
                                        campaignEx.setClickURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("download_url")));
                                        campaignEx.setOnlyImpressionURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("only_impression")));
                                        campaignEx.setPreClick(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("preclick")) == 1);
                                        campaignEx.setTemplate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("template")));
                                        campaignEx.setLandingType(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LANDING_TYPE)));
                                        campaignEx.setLinkType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_LINK_TYPE)));
                                        campaignEx.setClick_mode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_CLICK_MODE)));
                                        campaignEx.setRating(Double.parseDouble(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("star"))));
                                        campaignEx.setClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cti")));
                                        campaignEx.setPreClickInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("cpti")));
                                        campaignEx.setTimestamp(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ST_TS)));
                                        campaignEx.setCacheLevel(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("level")));
                                        campaignEx.setAdCall(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ad_call")));
                                        campaignEx.setFcb(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fc_b")));
                                        campaignEx.setAd_url_list(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_AD_URL_LIST)));
                                        campaignEx.setVideoLength(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_LENGTHL)));
                                        campaignEx.setVideoSize(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_SIZE)));
                                        campaignEx.setVideoResolution(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_RESOLUTION)));
                                        campaignEx.setEndcard_click_result(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ENDCARD_CLICK)));
                                        campaignEx.setVideoUrlEncode(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("video_url")));
                                        campaignEx.setWatchMile(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_WATCH_MILE)));
                                        campaignEx.setTImp(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_T_IMP)));
                                        campaignEx.setBty(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("bty")));
                                        campaignEx.setAdvImp(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("advImp")));
                                        campaignEx.setGuidelines(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
                                        campaignEx.setOfferType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_OFFER_TYPE)));
                                        campaignEx.setHtmlUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("html_url")));
                                        campaignEx.setGuidelines(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
                                        campaignEx.setHtmlUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("html_url")));
                                        campaignEx.setEndScreenUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("end_screen_url")));
                                        campaignEx.setRewardName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_NAME)));
                                        campaignEx.setRewardAmount(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_AMOUNT)));
                                        campaignEx.setRewardPlayStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("reward_play_status")));
                                        campaignEx.setAdvId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ADV_ID)));
                                        campaignEx.setTtc_ct2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_CT2)));
                                        campaignEx.setTtc_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_TTC_TYPE)));
                                        campaignEx.setRetarget_offer(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("retarget")));
                                        campaignEx.setCampaignUnitId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("unitid")));
                                        campaignEx.setNativeVideoTracking(CampaignEx.TrackingStr2Object(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking"))));
                                        campaignEx.setNativeVideoTrackingString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("native_ad_tracking")));
                                        campaignEx.setVideo_end_type(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.VIDEO_END_TYPE)));
                                        campaignEx.setendcard_url(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.ENDCARD_URL)));
                                        campaignEx.setPlayable_ads_without_video(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO)));
                                        campaignEx.setLoopbackString(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK)));
                                        campaignEx.setLoopbackMap(CampaignEx.loopbackStrToMap(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.LOOPBACK))));
                                        campaignEx.setRewardTemplateMode(CampaignEx.b.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("reward_teamplate"))));
                                        campaignEx.setVideoMD5Value(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5)));
                                        campaignEx.setGifUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_GIF_URL)));
                                        campaignEx.setNvT2(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_NV_T2)));
                                        campaignEx.setClickTimeOutInterval(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("c_coi")));
                                        campaignEx.setcUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_C_UA)));
                                        campaignEx.setImpUA(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_IMP_UA)));
                                        campaignEx.setJmPd(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_JM_PD)));
                                        campaignEx.setIsDeleted(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_deleted")));
                                        campaignEx.setIsClick(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_click")));
                                        campaignEx.setIsAddSuccesful(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_add_sucesful")));
                                        campaignEx2 = campaignEx;
                                    } catch (Exception e) {
                                        e = e;
                                        e.printStackTrace();
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        return campaignEx;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    campaignEx = campaignEx2;
                                }
                            }
                            campaignEx = campaignEx2;
                        } else {
                            campaignEx = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    campaignEx = null;
                }
            } else {
                campaignEx = null;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e4) {
            e = e4;
            campaignEx = null;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return campaignEx;
    }
}
