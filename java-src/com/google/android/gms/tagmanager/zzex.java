package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzrq;
import com.google.android.gms.internal.measurement.zzrs;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.internal.measurement.zzsa;
import com.google.android.gms.internal.measurement.zzzf;
import com.google.android.gms.internal.measurement.zzzg;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
final class zzex implements zzah {
    private final ExecutorService zzaea = Executors.newSingleThreadExecutor();
    private final String zzazf;
    private zzdh<zzrq> zzbeg;
    private final Context zzri;

    zzex(Context context, String str) {
        this.zzri = context;
        this.zzazf = str;
    }

    @Override // com.google.android.gms.tagmanager.zzah
    public final void zza(zzdh<zzrq> zzdhVar) {
        this.zzbeg = zzdhVar;
    }

    @Override // com.google.android.gms.tagmanager.zzah
    public final void zznp() {
        this.zzaea.execute(new zzey(this));
    }

    @VisibleForTesting
    final void zzph() {
        if (this.zzbeg == null) {
            throw new IllegalStateException("Callback must be set before execute");
        }
        this.zzbeg.zzno();
        zzdi.v("Attempting to load resource from disk");
        if ((zzeh.zzpc().zzpd() == zzeh.zza.CONTAINER || zzeh.zzpc().zzpd() == zzeh.zza.CONTAINER_DEBUG) && this.zzazf.equals(zzeh.zzpc().getContainerId())) {
            this.zzbeg.zzt(zzcz.zzbcu);
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(zzpi());
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    zzrs.zza(fileInputStream, byteArrayOutputStream);
                    zzrq zzrqVar = (zzrq) zzzg.zza(new zzrq(), byteArrayOutputStream.toByteArray());
                    if (zzrqVar.zzqg == null && zzrqVar.zzbpt == null) {
                        throw new IllegalArgumentException("Resource and SupplementedResource are NULL.");
                    }
                    this.zzbeg.onSuccess(zzrqVar);
                    try {
                        fileInputStream.close();
                    } catch (IOException e) {
                        zzdi.zzab("Error closing stream for reading resource from disk");
                    }
                    zzdi.v("The Disk resource was successfully read.");
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        zzdi.zzab("Error closing stream for reading resource from disk");
                    }
                    throw th;
                }
            } catch (IOException e3) {
                this.zzbeg.zzt(zzcz.zzbcv);
                zzdi.zzab("Failed to read the resource from disk");
                try {
                    fileInputStream.close();
                } catch (IOException e4) {
                    zzdi.zzab("Error closing stream for reading resource from disk");
                }
            } catch (IllegalArgumentException e5) {
                this.zzbeg.zzt(zzcz.zzbcv);
                zzdi.zzab("Failed to read the resource from disk. The resource is inconsistent");
                try {
                    fileInputStream.close();
                } catch (IOException e6) {
                    zzdi.zzab("Error closing stream for reading resource from disk");
                }
            }
        } catch (FileNotFoundException e7) {
            zzdi.zzdj("Failed to find the resource in the disk");
            this.zzbeg.zzt(zzcz.zzbcu);
        }
    }

    @Override // com.google.android.gms.tagmanager.zzah
    public final void zza(zzrq zzrqVar) {
        this.zzaea.execute(new zzez(this, zzrqVar));
    }

    @Override // com.google.android.gms.tagmanager.zzah
    public final zzrw zzu(int i) {
        try {
            InputStream inputStreamOpenRawResource = this.zzri.getResources().openRawResource(i);
            String resourceName = this.zzri.getResources().getResourceName(i);
            zzdi.v(new StringBuilder(String.valueOf(resourceName).length() + 66).append("Attempting to load a container from the resource ID ").append(i).append(" (").append(resourceName).append(")").toString());
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzrs.zza(inputStreamOpenRawResource, byteArrayOutputStream);
                zzrw zzrwVarZza = zza(byteArrayOutputStream);
                if (zzrwVarZza != null) {
                    zzdi.v("The container was successfully loaded from the resource (using JSON file format)");
                } else {
                    zzrwVarZza = zze(byteArrayOutputStream.toByteArray());
                }
                return zzrwVarZza;
            } catch (IOException e) {
                String resourceName2 = this.zzri.getResources().getResourceName(i);
                zzdi.zzab(new StringBuilder(String.valueOf(resourceName2).length() + 67).append("Error reading the default container with resource ID ").append(i).append(" (").append(resourceName2).append(")").toString());
                return null;
            }
        } catch (Resources.NotFoundException e2) {
            zzdi.zzab(new StringBuilder(98).append("Failed to load the container. No default container resource found with the resource ID ").append(i).toString());
            return null;
        }
    }

    private static zzrw zza(ByteArrayOutputStream byteArrayOutputStream) {
        try {
            return zzda.zzdr(byteArrayOutputStream.toString("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            zzdi.zzdj("Failed to convert binary resource to string for JSON parsing; the file format is not UTF-8 format.");
            return null;
        } catch (JSONException e2) {
            zzdi.zzab("Failed to extract the container from the resource file. Resource is a UTF-8 encoded string but doesn't contain a JSON container");
            return null;
        }
    }

    private static zzrw zze(byte[] bArr) {
        try {
            zzrw zzrwVarZza = zzrs.zza((com.google.android.gms.internal.measurement.zzl) zzzg.zza(new com.google.android.gms.internal.measurement.zzl(), bArr));
            if (zzrwVarZza != null) {
                zzdi.v("The container was successfully loaded from the resource (using binary file)");
                return zzrwVarZza;
            }
            return zzrwVarZza;
        } catch (zzsa e) {
            zzdi.zzab("The resource file is invalid. The container from the binary file is invalid");
            return null;
        } catch (zzzf e2) {
            zzdi.e("The resource file is corrupted. The container cannot be extracted from the binary file");
            return null;
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public final synchronized void release() {
        this.zzaea.shutdown();
    }

    @VisibleForTesting
    final boolean zzb(zzrq zzrqVar) {
        File fileZzpi = zzpi();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileZzpi);
            try {
                byte[] bArr = new byte[zzrqVar.zzvu()];
                zzzg.zza(zzrqVar, bArr, 0, bArr.length);
                fileOutputStream.write(bArr);
                return true;
            } catch (IOException e) {
                zzdi.zzab("Error writing resource to disk. Removing resource from disk.");
                fileZzpi.delete();
                try {
                    return false;
                } catch (IOException e2) {
                    return false;
                }
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    zzdi.zzab("error closing stream for writing resource to disk");
                }
            }
        } catch (FileNotFoundException e4) {
            zzdi.e("Error opening resource file for writing");
            return false;
        }
    }

    @VisibleForTesting
    private final File zzpi() {
        String strValueOf = String.valueOf("resource_");
        String strValueOf2 = String.valueOf(this.zzazf);
        return new File(this.zzri.getDir("google_tagmanager", 0), strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }
}
