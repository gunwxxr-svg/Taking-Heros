package com.outfit7.talkingfriends.vca.db;

import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.my.target.i;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.repackaged.com.google.gson.Gson;
import com.outfit7.repackaged.com.google.gson.JsonSyntaxException;
import com.outfit7.talkingfriends.db.KeyValueHashTable;
import com.outfit7.talkingfriends.vca.AddOnStock;
import com.outfit7.talkingfriends.vca.VcaAccount;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
public class VcaStateTable extends KeyValueHashTable {
    private static final String KEY_ACCOUNT = "account";
    private static final String KEY_ADD_ONS_STOCK = "stock";
    private static final String TABLE_NAME = "state";
    private static final String TAG = VcaStateTable.class.getName();

    public static String safedk_StringUtils_collectionToCommaDelimitedString_57cfa353b0532ff387c3b7e2d3e63aad(Collection p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->collectionToCommaDelimitedString(Ljava/util/Collection;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->collectionToCommaDelimitedString(Ljava/util/Collection;)Ljava/lang/String;");
        String strCollectionToCommaDelimitedString = StringUtils.collectionToCommaDelimitedString(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->collectionToCommaDelimitedString(Ljava/util/Collection;)Ljava/lang/String;");
        return strCollectionToCommaDelimitedString;
    }

    public static String[] safedk_StringUtils_commaDelimitedListToStringArray_4b32bf8ba2aec03a1e4b7572cae67036(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->commaDelimitedListToStringArray(Ljava/lang/String;)[Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (String[]) DexBridge.generateEmptyObject("[Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->commaDelimitedListToStringArray(Ljava/lang/String;)[Ljava/lang/String;");
        String[] strArrCommaDelimitedListToStringArray = StringUtils.commaDelimitedListToStringArray(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->commaDelimitedListToStringArray(Ljava/lang/String;)[Ljava/lang/String;");
        return strArrCommaDelimitedListToStringArray;
    }

    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    public VcaStateTable(String hashSuffix) {
        super("state", hashSuffix);
    }

    public void putAccount(SQLiteDatabase db, VcaAccount account) {
        String accountJ = new Gson().toJson(account);
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(accountJ));
        put(db, "account", accountJ);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "VCA account saved; " + account);
    }

    public void putStock(SQLiteDatabase db, AddOnStock stock) {
        String list = safedk_StringUtils_collectionToCommaDelimitedString_57cfa353b0532ff387c3b7e2d3e63aad(stock);
        put(db, KEY_ADD_ONS_STOCK, list);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on stock saved; " + stock);
    }

    public Pair<VcaAccount, Boolean> loadAccount(SQLiteDatabase db, boolean checkHash) {
        Pair<String, Boolean> pair = get(db, "account", checkHash);
        if (pair == null) {
            return null;
        }
        String accountJson = (String) pair.first;
        try {
            JSONObject obj = new JSONObject(accountJson);
            if (obj.has(i.N)) {
                obj.put("balance", obj.getInt(i.N));
                obj.put("totalPurchased", obj.getInt("b"));
                obj.put("facebookLikeRewarded", obj.getBoolean("c"));
                obj.put("newsletterRewarded", obj.getBoolean("d"));
                obj.put("pushRewarded", obj.getBoolean("e"));
                accountJson = obj.toString();
            }
        } catch (JSONException e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Obfuscated VCA account is not parsable", (Throwable) e);
        }
        try {
            VcaAccount account = (VcaAccount) new Gson().fromJson(accountJson, VcaAccount.class);
            return new Pair<>(account, pair.second);
        } catch (JsonSyntaxException e2) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "VCA account is not parsable", (Throwable) e2);
            return null;
        }
    }

    public Pair<AddOnStock, Boolean> loadStock(SQLiteDatabase db, boolean checkHash) {
        Pair<String, Boolean> pair = get(db, KEY_ADD_ONS_STOCK, checkHash);
        if (pair == null) {
            return null;
        }
        String[] ids = safedk_StringUtils_commaDelimitedListToStringArray_4b32bf8ba2aec03a1e4b7572cae67036((String) pair.first);
        return new Pair<>(new AddOnStock(ids), pair.second);
    }
}
