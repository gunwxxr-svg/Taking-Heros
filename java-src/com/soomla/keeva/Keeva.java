package com.soomla.keeva;

import android.content.Context;
import android.text.TextUtils;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Keeva {
    private static final String TAG = "KEEVA Keeva";
    private Context mAppContext;
    private KeevaDatabase mKvDatabase;
    private AESObfuscator mObfuscator;
    private String mSecret;
    private String mStorageName;

    public Keeva(Context context, String storageName, String secret) {
        if (secret == null) {
            throw new InvalidParameterException("You must initialize Keeva with a secret. storageName: " + this.mStorageName);
        }
        this.mAppContext = context.getApplicationContext();
        this.mStorageName = storageName;
        this.mSecret = secret;
        this.mKvDatabase = new KeevaDatabase(this.mAppContext, storageName);
        this.mObfuscator = new AESObfuscator(KeevaConfig.obfuscationSalt, this.mAppContext.getPackageName(), KeevaUtils.deviceId(this.mAppContext), this.mSecret);
    }

    public void purgeStorage() {
        KeevaUtils.LogDebug(TAG, "purging database" + (this.mStorageName != null ? " in storage: " + this.mStorageName : ""));
        this.mKvDatabase.purgeDatabaseEntries(this.mAppContext);
    }

    public void remove(String key) {
        KeevaUtils.LogDebug(TAG, "deleting " + key + (this.mStorageName != null ? " from storage: " + this.mStorageName : ""));
        this.mKvDatabase.deleteKeyVal(this.mObfuscator.obfuscateString(key));
    }

    public void put(String key, String val) {
        KeevaUtils.LogDebug(TAG, "setting " + val + " for key: " + key + (this.mStorageName != null ? " in storage: " + this.mStorageName : ""));
        this.mKvDatabase.setKeyVal(this.mObfuscator.obfuscateString(key), this.mObfuscator.obfuscateString(val));
    }

    public String get(String key) {
        KeevaUtils.LogDebug(TAG, "trying to fetch a value for key: " + key + (this.mStorageName != null ? " from storage: " + this.mStorageName : ""));
        String val = this.mKvDatabase.getKeyVal(this.mObfuscator.obfuscateString(key));
        if (val != null && !TextUtils.isEmpty(val)) {
            try {
                val = this.mObfuscator.unobfuscateToString(val);
            } catch (AESObfuscator.ValidationException e) {
                KeevaUtils.LogError(TAG, e.getMessage());
                val = "";
            }
            KeevaUtils.LogDebug(TAG, "the fetched value is " + val);
        }
        return val;
    }

    public List<String> getOnlyEncryptedKeys() {
        KeevaUtils.LogDebug(TAG, "trying to fetch all keys" + (this.mStorageName != null ? " from storage: " + this.mStorageName : ""));
        List<String> encryptedKeys = this.mKvDatabase.getAllKeys();
        List<String> resultKeys = new ArrayList<>();
        for (String encryptedKey : encryptedKeys) {
            try {
                String unencryptedKey = this.mObfuscator.unobfuscateToString(encryptedKey);
                resultKeys.add(unencryptedKey);
            } catch (AESObfuscator.ValidationException e) {
                KeevaUtils.LogDebug(TAG, e.getMessage());
            } catch (RuntimeException e2) {
                KeevaUtils.LogError(TAG, e2.getMessage());
            }
        }
        return resultKeys;
    }

    public int countForNonEncryptedQuery(String query) {
        KeevaUtils.LogDebug(TAG, "trying to fetch count for query: " + query + (this.mStorageName != null ? " from storage: " + this.mStorageName : ""));
        return this.mKvDatabase.getQueryCount(query);
    }

    public String oneForNonEncryptedQuery(String query) {
        KeevaUtils.LogDebug(TAG, "trying to fetch one for query: " + query + (this.mStorageName != null ? " from storage: " + this.mStorageName : ""));
        String val = this.mKvDatabase.getQueryOne(query);
        if (val != null && !TextUtils.isEmpty(val)) {
            try {
                return this.mObfuscator.unobfuscateToString(val);
            } catch (AESObfuscator.ValidationException e) {
                KeevaUtils.LogError(TAG, e.getMessage());
            }
        }
        return null;
    }

    public HashMap<String, String> getForNonEncryptedQuery(String query) {
        return getForNonEncryptedQuery(query, 0);
    }

    public HashMap<String, String> getForNonEncryptedQuery(String query, int limit) {
        KeevaUtils.LogDebug(TAG, "trying to fetch values for query: " + query + (limit > 0 ? " with limit: " + limit : "") + (this.mStorageName != null ? " from storage: " + this.mStorageName : ""));
        HashMap<String, String> vals = this.mKvDatabase.getQueryVals(query, limit);
        HashMap<String, String> results = new HashMap<>();
        for (String key : vals.keySet()) {
            String val = vals.get(key);
            if (val != null && !TextUtils.isEmpty(val)) {
                try {
                    results.put(key, this.mObfuscator.unobfuscateToString(val));
                } catch (AESObfuscator.ValidationException e) {
                    KeevaUtils.LogError(TAG, e.getMessage());
                }
            }
        }
        KeevaUtils.LogDebug(TAG, "fetched " + results.size() + " results");
        return results;
    }

    public String getForNonEncryptedKey(String key) {
        KeevaUtils.LogDebug(TAG, "trying to fetch a value for key: " + key + (this.mStorageName != null ? " from storage: " + this.mStorageName : ""));
        String val = this.mKvDatabase.getKeyVal(key);
        if (val != null && !TextUtils.isEmpty(val)) {
            try {
                val = this.mObfuscator.unobfuscateToString(val);
            } catch (AESObfuscator.ValidationException e) {
                KeevaUtils.LogError(TAG, e.getMessage());
                val = "";
            }
            KeevaUtils.LogDebug(TAG, "the fetched value is " + val);
        }
        return val;
    }

    public void removeForNonEncryptedKey(String key) {
        KeevaUtils.LogDebug(TAG, "deleting " + key + (this.mStorageName != null ? " from storage: " + this.mStorageName : ""));
        this.mKvDatabase.deleteKeyVal(key);
    }

    public void putForNonEncryptedKey(String key, String val) {
        KeevaUtils.LogDebug(TAG, "setting " + val + " for key: " + key + (this.mStorageName != null ? " in storage: " + this.mStorageName : ""));
        this.mKvDatabase.setKeyVal(key, this.mObfuscator.obfuscateString(val));
    }
}
