package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbo extends zzau {
    private volatile String zzup;
    private Future<String> zzyd;

    protected zzbo(zzaw zzawVar) {
        super(zzawVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
    }

    public final String zzdr() {
        String str;
        zzcl();
        synchronized (this) {
            if (this.zzup == null) {
                this.zzyd = zzca().zza(new zzbp(this));
            }
            if (this.zzyd != null) {
                try {
                    this.zzup = this.zzyd.get();
                } catch (InterruptedException e) {
                    zzd("ClientId loading or generation was interrupted", e);
                    this.zzup = "0";
                } catch (ExecutionException e2) {
                    zze("Failed to load or generate client id", e2);
                    this.zzup = "0";
                }
                if (this.zzup == null) {
                    this.zzup = "0";
                }
                zza("Loaded clientId", this.zzup);
                this.zzyd = null;
                str = this.zzup;
            } else {
                str = this.zzup;
            }
            throw th;
        }
        return str;
    }

    final String zzds() {
        synchronized (this) {
            this.zzup = null;
            this.zzyd = zzca().zza(new zzbq(this));
        }
        return zzdr();
    }

    @VisibleForTesting
    final String zzdt() throws Throwable {
        String strZzd = zzd(zzca().getContext());
        if (strZzd == null) {
            return zzdu();
        }
        return strZzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @VisibleForTesting
    public final String zzdu() {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        try {
            if (!zzb(zzca().getContext(), lowerCase)) {
                return "0";
            }
            return lowerCase;
        } catch (Exception e) {
            zze("Error saving clientId file", e);
            return "0";
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:71:0x002f */
    /* JADX WARN: Code duplicated, block: B:59:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v27 */
    private final String zzd(Context context) throws Throwable {
        ?? r2;
        FileInputStream fileInputStreamOpenFileInput;
        FileInputStream fileInputStream;
        Object obj;
        String str = null;
        Preconditions.checkNotMainThread("ClientId should be loaded from worker thread");
        try {
            try {
                fileInputStreamOpenFileInput = context.openFileInput("gaClientId");
                try {
                    byte[] bArr = new byte[36];
                    int i = fileInputStreamOpenFileInput.read(bArr, 0, 36);
                    if (fileInputStreamOpenFileInput.available() > 0) {
                        zzt("clientId file seems corrupted, deleting it.");
                        fileInputStreamOpenFileInput.close();
                        context.deleteFile("gaClientId");
                        obj = fileInputStreamOpenFileInput;
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                                obj = fileInputStreamOpenFileInput;
                            } catch (IOException e) {
                                zze("Failed to close client id reading stream", e);
                                obj = "Failed to close client id reading stream";
                            }
                        }
                    } else if (i < 14) {
                        zzt("clientId file is empty, deleting it.");
                        fileInputStreamOpenFileInput.close();
                        context.deleteFile("gaClientId");
                        obj = fileInputStreamOpenFileInput;
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                                obj = fileInputStreamOpenFileInput;
                            } catch (IOException e2) {
                                zze("Failed to close client id reading stream", e2);
                                obj = "Failed to close client id reading stream";
                            }
                        }
                    } else {
                        fileInputStreamOpenFileInput.close();
                        String str2 = new String(bArr, 0, i);
                        zza("Read client id from disk", str2);
                        Object obj2 = fileInputStreamOpenFileInput;
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                                obj2 = fileInputStreamOpenFileInput;
                            } catch (IOException e3) {
                                zze("Failed to close client id reading stream", e3);
                                obj2 = "Failed to close client id reading stream";
                            }
                        }
                        str = str2;
                        obj = obj2;
                    }
                } catch (FileNotFoundException e4) {
                    fileInputStream = fileInputStreamOpenFileInput;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e5) {
                            zze("Failed to close client id reading stream", e5);
                        }
                    }
                    return str;
                } catch (IOException e6) {
                    e = e6;
                    zze("Error reading client id file, deleting it", e);
                    context.deleteFile("gaClientId");
                    obj = fileInputStreamOpenFileInput;
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                            obj = fileInputStreamOpenFileInput;
                        } catch (IOException e7) {
                            zze("Failed to close client id reading stream", e7);
                            obj = "Failed to close client id reading stream";
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                r2 = obj;
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (IOException e8) {
                        zze("Failed to close client id reading stream", e8);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e9) {
            fileInputStream = null;
        } catch (IOException e10) {
            e = e10;
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th2) {
            th = th2;
            r2 = 0;
            if (r2 != 0) {
                r2.close();
            }
            throw th;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zzb(Context context, String str) {
        boolean z = false;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotMainThread("ClientId should be saved from worker thread");
        FileOutputStream fileOutputStreamOpenFileOutput = 0;
        fileOutputStreamOpenFileOutput = 0;
        fileOutputStreamOpenFileOutput = 0;
        try {
            try {
                try {
                    zza("Storing clientId", str);
                    fileOutputStreamOpenFileOutput = context.openFileOutput("gaClientId", 0);
                    fileOutputStreamOpenFileOutput.write(str.getBytes());
                    if (fileOutputStreamOpenFileOutput != 0) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e) {
                            zze("Failed to close clientId writing stream", e);
                        }
                    }
                    z = true;
                    fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != 0) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e2) {
                            zze("Failed to close clientId writing stream", e2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                zze("Error writing to clientId file", e3);
                fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
                if (fileOutputStreamOpenFileOutput != 0) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                        fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
                    } catch (IOException e4) {
                        zze("Failed to close clientId writing stream", e4);
                        fileOutputStreamOpenFileOutput = "Failed to close clientId writing stream";
                    }
                }
            }
        } catch (FileNotFoundException e5) {
            zze("Error creating clientId file", e5);
            fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
            if (fileOutputStreamOpenFileOutput != 0) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                    fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
                } catch (IOException e6) {
                    zze("Failed to close clientId writing stream", e6);
                    fileOutputStreamOpenFileOutput = "Failed to close clientId writing stream";
                }
            }
        }
        return z;
    }
}
