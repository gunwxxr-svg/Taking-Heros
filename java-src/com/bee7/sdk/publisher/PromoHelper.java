package com.bee7.sdk.publisher;

import android.content.Context;
import android.content.Intent;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PromoHelper {
    private static final String CDN_ICON = "http://cdn.outfit7.com/gw/%s_icon.png";
    private static final String CDN_VCICON = "http://cdn.outfit7.com/gw/%s_vc.png";
    private static final String PREF_PROMO_DATA = "bee7PromoData";

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    public static String getIconUrl(String appId) {
        return String.format(CDN_ICON, appId);
    }

    public static String getVcIconUrl(String appId) {
        return String.format(CDN_VCICON, appId);
    }

    public static void updatePromoData(Context context, JSONObject promoDataJ) {
        if (context != null && promoDataJ != null) {
            try {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Updating promo data {0}", promoDataJ);
                setRequestedPromoData(context);
                String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Locale promo data {0}", localData);
                JSONObject localDataJ = Utils.hasText(localData) ? new JSONObject(localData) : new JSONObject();
                JSONObject connectionsJ = promoDataJ.optJSONObject("connections");
                if (connectionsJ != null) {
                    Iterator<String> i = connectionsJ.keys();
                    while (i.hasNext()) {
                        String key = i.next();
                        JSONObject publisherJ = connectionsJ.getJSONObject(key);
                        localDataJ.put(key, publisherJ);
                    }
                    context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).edit().putString(PREF_PROMO_DATA, localDataJ.toString()).commit();
                }
                String sender = promoDataJ.optString("sender", "");
                if (promoDataJ.optBoolean("request", false) && Utils.hasText(sender)) {
                    sendPromoData(context, sender, false);
                }
            } catch (JSONException e) {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to parse local data", new Object[0]);
            } catch (Exception e2) {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to update local data", new Object[0]);
            }
        }
    }

    public static void sendPromoData(Context context, String receiverAppId, boolean request) {
        if (context != null) {
            try {
                String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Sending promo data {0} {1} {2}", receiverAppId, Boolean.valueOf(request), localData);
                JSONObject data = new JSONObject();
                if (Utils.hasText(localData)) {
                    data.put("connections", new JSONObject(localData));
                }
                data.put("sender", context.getPackageName());
                if (request) {
                    data.put("request", true);
                }
                Intent intent = new Intent();
                if (Utils.hasText(receiverAppId)) {
                    safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, receiverAppId);
                }
                safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "com.bee7.action.REWARD");
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "promoData", data.toString());
                safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(context, intent);
            } catch (JSONException e) {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to prepare local data", new Object[0]);
            } catch (Exception e2) {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to send local data", new Object[0]);
            }
        }
    }

    public static boolean hasPendingClick(Context context, String appId) {
        boolean res = false;
        try {
            String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
            if (Utils.hasText(localData)) {
                JSONObject localDataJ = new JSONObject(localData);
                if (localDataJ.has(appId)) {
                    JSONObject publisherJ = localDataJ.getJSONObject(appId);
                    res = context.getPackageName().equals(publisherJ.optString("appId", ""));
                    if (res && localDataJ.has(context.getPackageName())) {
                        JSONObject publisherJ2 = localDataJ.getJSONObject(context.getPackageName());
                        res = !appId.equals(publisherJ2.optString("appId", ""));
                    }
                }
            }
        } catch (JSONException e) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to load promo data", new Object[0]);
        }
        com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Has pending click {0} {1}", appId, Boolean.valueOf(res));
        return res;
    }

    public static boolean isAppConnected(Context context, String appId, String appName, boolean autoConnect, float exchangeRate) {
        JSONObject publisherJ;
        boolean res = false;
        if (!Utils.hasText(appId)) {
            return false;
        }
        try {
            String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
            JSONObject localDataJ = Utils.hasText(localData) ? new JSONObject(localData) : new JSONObject();
            if (localDataJ.has(appId)) {
                String pubId = localDataJ.getJSONObject(appId).optString("appId", "");
                res = context.getPackageName().equals(pubId);
                if (res && localDataJ.has(context.getPackageName())) {
                    res = !appId.equals(localDataJ.getJSONObject(context.getPackageName()).optString("appId", ""));
                    if (!res) {
                        JSONObject publisherJ2 = localDataJ.getJSONObject(appId);
                        publisherJ2.put("appId", "rejected");
                        localDataJ.put(appId, publisherJ2);
                        context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).edit().putString(PREF_PROMO_DATA, localDataJ.toString()).commit();
                        sendPromoData(context, null, false);
                    }
                } else if (!res && "rejected".equals(pubId) && autoConnect && ((publisherJ = localDataJ.optJSONObject(context.getPackageName())) == null || !appId.equals(publisherJ.optString("appId", "")))) {
                    JSONObject publisherJ3 = new JSONObject();
                    publisherJ3.put("appId", context.getPackageName());
                    publisherJ3.put("appName", appName);
                    publisherJ3.put("er", exchangeRate);
                    localDataJ.put(appId, publisherJ3);
                    context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).edit().putString(PREF_PROMO_DATA, localDataJ.toString()).commit();
                    res = true;
                    sendPromoData(context, null, false);
                }
            } else {
                boolean tmpAdv = false;
                if (localDataJ.has(context.getPackageName())) {
                    tmpAdv = appId.equals(localDataJ.getJSONObject(context.getPackageName()).optString("appId", ""));
                }
                if (autoConnect && !tmpAdv) {
                    JSONObject publisherJ4 = new JSONObject();
                    publisherJ4.put("appId", context.getPackageName());
                    publisherJ4.put("appName", appName);
                    publisherJ4.put("er", exchangeRate);
                    localDataJ.put(appId, publisherJ4);
                    context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).edit().putString(PREF_PROMO_DATA, localDataJ.toString()).commit();
                    res = true;
                    sendPromoData(context, null, false);
                }
            }
        } catch (JSONException e) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to load promo data", new Object[0]);
        } catch (Exception e2) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to check if app is connected", new Object[0]);
        }
        com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Is app connected {0} {1} {2}", appId, Boolean.valueOf(autoConnect), Boolean.valueOf(res));
        return res;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006c A[Catch: JSONException -> 0x0050, Exception -> 0x0061, TRY_ENTER, TRY_LEAVE, TryCatch #2 {JSONException -> 0x0050, Exception -> 0x0061, blocks: (B:5:0x0008, B:7:0x0020, B:8:0x0025, B:10:0x002f, B:12:0x0045, B:20:0x006c, B:16:0x005b), top: B:22:0x0008 }] */
    public static boolean markOfferClick(Context context, String appId, String appName, float exchangeRate) {
        if (Utils.hasText(appId)) {
            try {
                String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
                JSONObject localDataJ = Utils.hasText(localData) ? new JSONObject(localData) : new JSONObject();
                if (localDataJ.has(context.getPackageName())) {
                    boolean tmpRes = appId.equals(localDataJ.getJSONObject(context.getPackageName()).optString("appId", ""));
                    if (tmpRes) {
                        com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Mark offer clicked failed", new Object[0]);
                    } else {
                        JSONObject publisherJ = new JSONObject();
                        publisherJ.put("appId", context.getPackageName());
                        publisherJ.put("appName", appName);
                        publisherJ.put("er", exchangeRate);
                        localDataJ.put(appId, publisherJ);
                        context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).edit().putString(PREF_PROMO_DATA, localDataJ.toString()).commit();
                        com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Mark app connected {0} ", appId);
                        sendPromoData(context, null, false);
                    }
                } else {
                    JSONObject publisherJ2 = new JSONObject();
                    publisherJ2.put("appId", context.getPackageName());
                    publisherJ2.put("appName", appName);
                    publisherJ2.put("er", exchangeRate);
                    localDataJ.put(appId, publisherJ2);
                    context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).edit().putString(PREF_PROMO_DATA, localDataJ.toString()).commit();
                    com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Mark app connected {0} ", appId);
                    sendPromoData(context, null, false);
                }
            } catch (JSONException e) {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to load promo data", new Object[0]);
            } catch (Exception e2) {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to check if app is connected", new Object[0]);
            }
        }
        return false;
    }

    public static void markOfferRejected(Context context) {
        try {
            String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
            JSONObject localDataJ = Utils.hasText(localData) ? new JSONObject(localData) : new JSONObject();
            if (localDataJ.has(context.getPackageName())) {
                boolean tmpRes = "rejected".equals(localDataJ.getJSONObject(context.getPackageName()).optString("appId", ""));
                if (tmpRes) {
                    com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Mark offer rejected done before", new Object[0]);
                    return;
                } else {
                    com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Mark offer rejected failed", new Object[0]);
                    return;
                }
            }
            JSONObject publisherJ = new JSONObject();
            publisherJ.put("appId", "rejected");
            publisherJ.put("appName", "");
            publisherJ.put("er", 0);
            localDataJ.put(context.getPackageName(), publisherJ);
            context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).edit().putString(PREF_PROMO_DATA, localDataJ.toString()).commit();
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Mark app rejected", new Object[0]);
            sendPromoData(context, null, false);
        } catch (JSONException e) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to load promo data", new Object[0]);
        } catch (Exception e2) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to mark app rejected", new Object[0]);
        }
    }

    public static void markOfferConnected(Context context, String pubId, String pubName, float exchangeRate) {
        if (Utils.hasText(pubId)) {
            try {
                String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
                JSONObject localDataJ = Utils.hasText(localData) ? new JSONObject(localData) : new JSONObject();
                JSONObject publisherJ = new JSONObject();
                publisherJ.put("appId", pubId);
                publisherJ.put("appName", pubName);
                publisherJ.put("er", exchangeRate);
                localDataJ.put(context.getPackageName(), publisherJ);
                context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).edit().putString(PREF_PROMO_DATA, localDataJ.toString()).commit();
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Mark app connected {0}", pubId);
                sendPromoData(context, null, false);
            } catch (JSONException e) {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to load promo data", new Object[0]);
            } catch (Exception e2) {
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to mark app rejected", new Object[0]);
            }
        }
    }

    public static Map<String, JSONObject> getConnectedApps(Context context) {
        HashMap<String, JSONObject> res = new HashMap<>(0);
        try {
            String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
            if (Utils.hasText(localData)) {
                JSONObject localDataJ = new JSONObject(localData);
                if (localDataJ.length() > 0) {
                    String pId = context.getPackageName();
                    Iterator<String> keys = localDataJ.keys();
                    while (keys.hasNext()) {
                        String appId = keys.next();
                        JSONObject publisherJ = localDataJ.getJSONObject(appId);
                        if (pId.equals(publisherJ.getString("appId"))) {
                            res.put(appId, publisherJ);
                        }
                    }
                }
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Connected apps {0} ", res);
            }
        } catch (JSONException e) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to load promo data", new Object[0]);
        } catch (Exception e2) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to get connected apps", new Object[0]);
        }
        return res;
    }

    public static String getConnectionAppId(Context context, String appId) {
        if (!Utils.hasText(appId)) {
            return null;
        }
        try {
            String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
            JSONObject localDataJ = Utils.hasText(localData) ? new JSONObject(localData) : new JSONObject();
            if (localDataJ.has(appId)) {
                JSONObject publisherJ = localDataJ.getJSONObject(appId);
                String pubId = publisherJ.optString("appId", "");
                com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Connection pub id {0}", pubId);
                if (Utils.hasText(pubId) && !"rejected".equals(pubId)) {
                    return pubId;
                }
            }
        } catch (JSONException e) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to load promo data", new Object[0]);
        } catch (Exception e2) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to check if app is connected", new Object[0]);
        }
        return null;
    }

    public static double getExchangeRate(Context context, String appId) {
        double dOptDouble = 0.0d;
        if (!Utils.hasText(appId)) {
            return 0.0d;
        }
        try {
            String localData = context.getSharedPreferences(PREF_PROMO_DATA, Utils.getMultiProcessPrefMode()).getString(PREF_PROMO_DATA, "");
            JSONObject localDataJ = Utils.hasText(localData) ? new JSONObject(localData) : new JSONObject();
            if (!localDataJ.has(appId)) {
                return 0.0d;
            }
            JSONObject publisherJ = localDataJ.getJSONObject(appId);
            dOptDouble = publisherJ.optDouble("er", 0.0d);
            return dOptDouble;
        } catch (JSONException e) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e, "Failed to load promo data", new Object[0]);
            return dOptDouble;
        } catch (Exception e2) {
            com.bee7.sdk.common.util.Logger.debug("PromoHelper", e2, "Failed to check if app is connected", new Object[0]);
            return dOptDouble;
        }
    }

    public static boolean hasRequestedPromoData(Context context) {
        if (context.getSharedPreferences("bee7PromoDataRequest", Utils.getMultiProcessPrefMode()).contains("requested")) {
            return context.getSharedPreferences("bee7PromoDataRequest", Utils.getMultiProcessPrefMode()).getBoolean("requested", false);
        }
        sendPromoData(context, null, true);
        context.getSharedPreferences("bee7PromoDataRequest", Utils.getMultiProcessPrefMode()).edit().putBoolean("requested", false).commit();
        com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Requesting promo data", new Object[0]);
        return false;
    }

    public static void setRequestedPromoData(Context context) {
        context.getSharedPreferences("bee7PromoDataRequest", Utils.getMultiProcessPrefMode()).edit().putBoolean("requested", true).commit();
        com.bee7.sdk.common.util.Logger.debug("PromoHelper", "Requested promo data set", new Object[0]);
    }
}
