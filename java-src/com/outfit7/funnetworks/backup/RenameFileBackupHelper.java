package com.outfit7.funnetworks.backup;

import android.app.backup.BackupDataInputStream;
import android.app.backup.FileBackupHelper;
import android.content.Context;
import com.outfit7.funnetworks.util.Logger;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class RenameFileBackupHelper extends FileBackupHelper {
    private static final String TAG = RenameFileBackupHelper.class.getSimpleName();
    private Context mContext;
    private String mFileName;
    private String mRenamedFileName;

    RenameFileBackupHelper(Context context, String fileName, String renamedFileName) {
        super(context, fileName);
        this.mContext = context;
        this.mFileName = fileName;
        this.mRenamedFileName = renamedFileName;
    }

    @Override // android.app.backup.FileBackupHelper, android.app.backup.BackupHelper
    public void restoreEntity(BackupDataInputStream data) {
        super.restoreEntity(data);
        renameFile();
    }

    void renameFile() {
        File file = new File(this.mContext.getFilesDir(), this.mFileName);
        File renamedFile = new File(this.mContext.getFilesDir(), this.mRenamedFileName);
        if (file.exists()) {
            if (file.renameTo(renamedFile) && !file.exists() && renamedFile.exists()) {
                Logger.debug(TAG, "File '%s' renamed to '%s' successfully", this.mFileName, this.mRenamedFileName);
            } else {
                Logger.debug(TAG, "Unable to rename file '%s' to '%s'", this.mFileName, this.mRenamedFileName);
            }
        }
    }
}
