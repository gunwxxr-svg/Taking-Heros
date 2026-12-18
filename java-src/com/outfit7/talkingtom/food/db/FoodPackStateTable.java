package com.outfit7.talkingtom.food.db;

import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.repackaged.com.google.gson.Gson;
import com.outfit7.repackaged.com.google.gson.JsonSyntaxException;
import com.outfit7.talkingfriends.db.KeyValueHashTable;
import com.outfit7.talkingtom.food.FoodState;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class FoodPackStateTable extends KeyValueHashTable {
    private static final String KEY_STATE = "state";
    private static final String TABLE_NAME = "state";
    private static final String TAG = FoodPackStateTable.class.getName();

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

    public FoodPackStateTable(String hashSuffix) {
        super("state", hashSuffix);
    }

    public void putState(SQLiteDatabase db, FoodState state) {
        String accountJ = new Gson().toJson(state);
        Preconditions.checkArgument(safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(accountJ));
        put(db, "state", accountJ);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "State saved; " + state);
    }

    public Pair<FoodState, Boolean> loadState(SQLiteDatabase db, boolean checkHash) {
        Pair<String, Boolean> pair = get(db, "state", checkHash);
        if (pair == null) {
            return null;
        }
        try {
            FoodState state = (FoodState) new Gson().fromJson((String) pair.first, FoodState.class);
            return new Pair<>(state, pair.second);
        } catch (JsonSyntaxException e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "State is not parsable", (Throwable) e);
            return null;
        }
    }
}
