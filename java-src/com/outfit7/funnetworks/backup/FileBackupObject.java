package com.outfit7.funnetworks.backup;

import android.app.backup.BackupHelper;
import android.app.backup.FileBackupHelper;
import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import org.codehaus.jackson.annotate.JsonCreator;
import org.codehaus.jackson.annotate.JsonProperty;
import org.codehaus.jackson.map.annotate.JacksonInject;

/* JADX INFO: loaded from: classes.dex */
class FileBackupObject extends BackupObject {
    private String renameTo;

    @JsonCreator
    FileBackupObject(@JsonProperty("originName") @NonNull String originName, @JsonProperty("renameTo") String renameTo, @JacksonInject @NonNull Context context) {
        super(originName, context);
        this.renameTo = renameTo == null ? null : interpolateString(renameTo, context);
    }

    @Override // com.outfit7.funnetworks.backup.BackupObject
    BackupHelper createBackupHelper(@NonNull Context context) {
        return TextUtils.isEmpty(this.renameTo) ? new FileBackupHelper(context, this.originName) : new RenameFileBackupHelper(context, this.originName, this.renameTo);
    }

    @Override // com.outfit7.funnetworks.backup.BackupObject
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if ((o instanceof FileBackupObject) && super.equals(o)) {
            FileBackupObject that = (FileBackupObject) o;
            if (this.renameTo != null) {
                return this.renameTo.equals(that.renameTo);
            }
            return that.renameTo == null;
        }
        return false;
    }

    @Override // com.outfit7.funnetworks.backup.BackupObject
    public int hashCode() {
        int result = super.hashCode();
        return (result * 31) + (this.renameTo != null ? this.renameTo.hashCode() : 0);
    }
}
