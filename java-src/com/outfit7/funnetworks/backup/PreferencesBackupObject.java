package com.outfit7.funnetworks.backup;

import android.app.backup.BackupHelper;
import android.app.backup.SharedPreferencesBackupHelper;
import android.content.Context;
import java.util.Arrays;
import org.codehaus.jackson.annotate.JsonCreator;
import org.codehaus.jackson.annotate.JsonProperty;
import org.codehaus.jackson.map.annotate.JacksonInject;

/* JADX INFO: loaded from: classes.dex */
class PreferencesBackupObject extends BackupObject {
    private String[] preferenceKeys;

    @JsonCreator
    PreferencesBackupObject(@JsonProperty("originName") String originName, @JsonProperty("preferenceKeys") String[] preferenceKeys, @JacksonInject Context context) {
        super(originName, context);
        this.preferenceKeys = preferenceKeys;
    }

    @Override // com.outfit7.funnetworks.backup.BackupObject
    BackupHelper createBackupHelper(Context context) {
        return (this.preferenceKeys == null || this.preferenceKeys.length == 0) ? new SharedPreferencesBackupHelper(context, this.originName.replace("${packageName}", context.getPackageName())) : new SharedPreferencesPartBackupHelper(context, this.originName.replace("${packageName}", context.getPackageName()), getKey(), this.preferenceKeys);
    }

    @Override // com.outfit7.funnetworks.backup.BackupObject
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PreferencesBackupObject) || !super.equals(o)) {
            return false;
        }
        PreferencesBackupObject that = (PreferencesBackupObject) o;
        return Arrays.equals(this.preferenceKeys, that.preferenceKeys);
    }

    @Override // com.outfit7.funnetworks.backup.BackupObject
    public int hashCode() {
        int result = super.hashCode();
        return (result * 31) + Arrays.hashCode(this.preferenceKeys);
    }
}
