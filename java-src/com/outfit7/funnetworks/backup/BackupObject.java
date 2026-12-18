package com.outfit7.funnetworks.backup;

import android.app.backup.BackupHelper;
import android.content.Context;
import android.support.annotation.NonNull;
import org.codehaus.jackson.annotate.JsonCreator;
import org.codehaus.jackson.annotate.JsonProperty;
import org.codehaus.jackson.annotate.JsonSubTypes;
import org.codehaus.jackson.annotate.JsonTypeInfo;
import org.codehaus.jackson.map.annotate.JacksonInject;

/* JADX INFO: loaded from: classes.dex */
@JsonSubTypes({@JsonSubTypes.Type(name = "localFile", value = FileBackupObject.class), @JsonSubTypes.Type(name = "sharedPreferences", value = PreferencesBackupObject.class)})
@JsonTypeInfo(include = JsonTypeInfo.As.WRAPPER_OBJECT, use = JsonTypeInfo.Id.NAME)
public abstract class BackupObject {
    private static final String KEY_POSTFIX = "_backupKey";
    String originName;

    abstract BackupHelper createBackupHelper(Context context);

    @JsonCreator
    BackupObject(@JsonProperty("originName") @NonNull String originName, @JacksonInject @NonNull Context context) {
        this.originName = interpolateString(originName, context);
    }

    String interpolateString(@NonNull String text, @NonNull Context context) {
        return text.replace("${packageName}", context.getPackageName());
    }

    public String getKey() {
        return this.originName + KEY_POSTFIX;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BackupObject)) {
            return false;
        }
        BackupObject that = (BackupObject) o;
        return this.originName.equals(that.originName);
    }

    public int hashCode() {
        return this.originName.hashCode();
    }
}
