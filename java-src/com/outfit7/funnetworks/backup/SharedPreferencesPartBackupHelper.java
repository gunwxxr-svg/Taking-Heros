package com.outfit7.funnetworks.backup;

import android.annotation.SuppressLint;
import android.app.backup.BackupDataInputStream;
import android.app.backup.BackupDataOutput;
import android.app.backup.BackupHelper;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.ParcelFileDescriptor;
import com.outfit7.funnetworks.util.Logger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class SharedPreferencesPartBackupHelper implements BackupHelper {
    private static final String TAG = SharedPreferencesPartBackupHelper.class.getSimpleName();
    private String mBackupKey;
    private Context mContext;
    private String[] mSharedPreferenceKeys;
    private String mSharedPreferencesName;

    SharedPreferencesPartBackupHelper(Context context, String sharedPreferencesName, String backupKey, String[] sharedPreferenceKeys) {
        this.mContext = context;
        this.mSharedPreferencesName = sharedPreferencesName;
        this.mSharedPreferenceKeys = sharedPreferenceKeys;
        this.mBackupKey = backupKey;
    }

    @Override // android.app.backup.BackupHelper
    @SuppressLint({"DefaultLocale"})
    public void performBackup(ParcelFileDescriptor oldState, BackupDataOutput data, ParcelFileDescriptor newState) throws Throwable {
        StringBuffer logKeys = new StringBuffer();
        for (int i = 0; i < this.mSharedPreferenceKeys.length; i++) {
            logKeys.append(this.mSharedPreferenceKeys[i]);
            if (i < this.mSharedPreferenceKeys.length - 1) {
                logKeys.append(", ");
            }
        }
        Logger.debug(TAG, "Performing backup in preferences '%s' for keys [%s]", this.mSharedPreferencesName, logKeys);
        HashSet<String> keySet = new HashSet<>(Arrays.asList(this.mSharedPreferenceKeys));
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(this.mSharedPreferencesName, 0);
        Map<String, ?> toBackupSet = new HashMap<>(sharedPreferences.getAll());
        toBackupSet.keySet().retainAll(keySet);
        if (toBackupSet.size() != keySet.size()) {
            Logger.warning(TAG, "Specified %d preferences to backup, but only %d were found", Integer.valueOf(keySet.size()), Integer.valueOf(toBackupSet.size()));
        }
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutput out = null;
        try {
            try {
                ObjectOutput out2 = new ObjectOutputStream(bos);
                try {
                    out2.writeObject(toBackupSet);
                    out2.flush();
                    byte[] yourBytes = bos.toByteArray();
                    data.writeEntityHeader(this.mBackupKey, yourBytes.length);
                    data.writeEntityData(yourBytes, yourBytes.length);
                    if (out2 != null) {
                        try {
                            out2.close();
                        } catch (IOException e) {
                            out = out2;
                        }
                    }
                    bos.close();
                    out = out2;
                } catch (IOException e2) {
                    e = e2;
                    out = out2;
                    Logger.error(TAG, "Unable to backup shared preferences '%s'", this.mSharedPreferencesName, e);
                    if (out != null) {
                        try {
                            out.close();
                        } catch (IOException e3) {
                        }
                    }
                    bos.close();
                } catch (Throwable th) {
                    th = th;
                    out = out2;
                    if (out != null) {
                        try {
                            out.close();
                        } catch (IOException e4) {
                            throw th;
                        }
                    }
                    bos.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        }
    }

    @Override // android.app.backup.BackupHelper
    @SuppressLint({"DefaultLocale"})
    public void restoreEntity(BackupDataInputStream data) throws Throwable {
        String key = data.getKey();
        int dataSize = data.size();
        if (key.equals(this.mBackupKey)) {
            try {
                byte[] dataBuf = new byte[dataSize];
                int readSize = data.read(dataBuf);
                if (readSize != dataSize) {
                    Logger.error(TAG, "Error reading backed up data for '%s'. More data than expected. Read %d bytes", this.mSharedPreferencesName, Integer.valueOf(readSize));
                    return;
                }
                ByteArrayInputStream bis = new ByteArrayInputStream(dataBuf);
                ObjectInput in = null;
                try {
                    try {
                        ObjectInput in2 = new ObjectInputStream(bis);
                        try {
                            Map<String, ?> toBackupEntries = (Map) in2.readObject();
                            if (toBackupEntries != null && !toBackupEntries.isEmpty()) {
                                SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(this.mSharedPreferencesName, 0);
                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                for (Map.Entry<String, ?> entry : toBackupEntries.entrySet()) {
                                    Logger.debug(TAG, "Restoring key: '%s' with value: '%s'", entry.getKey(), entry.getValue());
                                    if (entry.getValue().getClass().equals(String.class)) {
                                        editor.putString(entry.getKey(), (String) entry.getValue());
                                    } else if (entry.getValue().getClass().equals(Integer.class)) {
                                        editor.putInt(entry.getKey(), ((Integer) entry.getValue()).intValue());
                                    } else if (entry.getValue().getClass().equals(Boolean.class)) {
                                        editor.putBoolean(entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
                                    }
                                }
                                editor.apply();
                            }
                            if (in2 != null) {
                                try {
                                    in2.close();
                                } catch (IOException e) {
                                    in = in2;
                                }
                            }
                            bis.close();
                            in = in2;
                        } catch (ClassNotFoundException e2) {
                            e = e2;
                            in = in2;
                            Logger.error(TAG, "Unknown backed up data format for '%s'", this.mSharedPreferencesName, e);
                            if (in != null) {
                                try {
                                    in.close();
                                } catch (IOException e3) {
                                }
                            }
                            bis.close();
                        } catch (Throwable th) {
                            th = th;
                            in = in2;
                            if (in != null) {
                                try {
                                    in.close();
                                } catch (IOException e4) {
                                    throw th;
                                }
                            }
                            bis.close();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (ClassNotFoundException e5) {
                    e = e5;
                }
            } catch (IOException e6) {
                Logger.error(TAG, "Unable to read backed up data for '%s'", this.mSharedPreferencesName, e6);
            }
        }
    }

    @Override // android.app.backup.BackupHelper
    public void writeNewStateDescription(ParcelFileDescriptor newState) {
    }
}
