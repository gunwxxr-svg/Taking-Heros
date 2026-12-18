package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzrs;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.internal.measurement.zzsa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public class Container {
    private final String zzazf;
    private final DataLayer zzazg;
    private zzfb zzazh;
    private Map<String, FunctionCallMacroCallback> zzazi;
    private Map<String, FunctionCallTagCallback> zzazj;
    private volatile long zzazk;
    private volatile String zzazl;
    private final Context zzri;

    /* JADX INFO: loaded from: classes4.dex */
    public interface FunctionCallMacroCallback {
        Object getValue(String str, Map<String, Object> map);
    }

    public interface FunctionCallTagCallback {
        void execute(String str, Map<String, Object> map);
    }

    /* JADX INFO: loaded from: classes2.dex */
    class zza implements zzan {
        private zza() {
        }

        @Override // com.google.android.gms.tagmanager.zzan
        public final Object zza(String str, Map<String, Object> map) {
            FunctionCallMacroCallback functionCallMacroCallbackZzcy = Container.this.zzcy(str);
            if (functionCallMacroCallbackZzcy == null) {
                return null;
            }
            return functionCallMacroCallbackZzcy.getValue(str, map);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class zzb implements zzan {
        private zzb() {
        }

        @Override // com.google.android.gms.tagmanager.zzan
        public final Object zza(String str, Map<String, Object> map) {
            FunctionCallTagCallback functionCallTagCallbackZzcz = Container.this.zzcz(str);
            if (functionCallTagCallbackZzcz != null) {
                functionCallTagCallbackZzcz.execute(str, map);
            }
            return zzgj.zzqf();
        }
    }

    Container(Context context, DataLayer dataLayer, String str, long j, zzrw zzrwVar) {
        this.zzazi = new HashMap();
        this.zzazj = new HashMap();
        this.zzazl = "";
        this.zzri = context;
        this.zzazg = dataLayer;
        this.zzazf = str;
        this.zzazk = 0L;
        zza(zzrwVar);
    }

    Container(Context context, DataLayer dataLayer, String str, long j, com.google.android.gms.internal.measurement.zzo zzoVar) {
        this.zzazi = new HashMap();
        this.zzazj = new HashMap();
        this.zzazl = "";
        this.zzri = context;
        this.zzazg = dataLayer;
        this.zzazf = str;
        this.zzazk = j;
        com.google.android.gms.internal.measurement.zzl zzlVar = zzoVar.zzqg;
        if (zzlVar == null) {
            throw new NullPointerException();
        }
        try {
            zza(zzrs.zza(zzlVar));
        } catch (zzsa e) {
            String strValueOf = String.valueOf(zzlVar);
            String string = e.toString();
            zzdi.e(new StringBuilder(String.valueOf(strValueOf).length() + 46 + String.valueOf(string).length()).append("Not loading resource: ").append(strValueOf).append(" because it is invalid: ").append(string).toString());
        }
        if (zzoVar.zzqf != null) {
            com.google.android.gms.internal.measurement.zzn[] zznVarArr = zzoVar.zzqf;
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.zzn zznVar : zznVarArr) {
                arrayList.add(zznVar);
            }
            zzng().zzf(arrayList);
        }
    }

    public String getContainerId() {
        return this.zzazf;
    }

    public boolean getBoolean(String str) {
        zzfb zzfbVarZzng = zzng();
        if (zzfbVarZzng == null) {
            zzdi.e("getBoolean called for closed container.");
            return zzgj.zzqd().booleanValue();
        }
        try {
            return zzgj.zzg(zzfbVarZzng.zzdv(str).getObject()).booleanValue();
        } catch (Exception e) {
            String message = e.getMessage();
            zzdi.e(new StringBuilder(String.valueOf(message).length() + 66).append("Calling getBoolean() threw an exception: ").append(message).append(" Returning default value.").toString());
            return zzgj.zzqd().booleanValue();
        }
    }

    public double getDouble(String str) {
        zzfb zzfbVarZzng = zzng();
        if (zzfbVarZzng == null) {
            zzdi.e("getDouble called for closed container.");
            return zzgj.zzqc().doubleValue();
        }
        try {
            return zzgj.zzf(zzfbVarZzng.zzdv(str).getObject()).doubleValue();
        } catch (Exception e) {
            String message = e.getMessage();
            zzdi.e(new StringBuilder(String.valueOf(message).length() + 65).append("Calling getDouble() threw an exception: ").append(message).append(" Returning default value.").toString());
            return zzgj.zzqc().doubleValue();
        }
    }

    public long getLong(String str) {
        zzfb zzfbVarZzng = zzng();
        if (zzfbVarZzng == null) {
            zzdi.e("getLong called for closed container.");
            return zzgj.zzqb().longValue();
        }
        try {
            return zzgj.zze(zzfbVarZzng.zzdv(str).getObject()).longValue();
        } catch (Exception e) {
            String message = e.getMessage();
            zzdi.e(new StringBuilder(String.valueOf(message).length() + 63).append("Calling getLong() threw an exception: ").append(message).append(" Returning default value.").toString());
            return zzgj.zzqb().longValue();
        }
    }

    public String getString(String str) {
        zzfb zzfbVarZzng = zzng();
        if (zzfbVarZzng == null) {
            zzdi.e("getString called for closed container.");
            return zzgj.zzqf();
        }
        try {
            return zzgj.zzc(zzfbVarZzng.zzdv(str).getObject());
        } catch (Exception e) {
            String message = e.getMessage();
            zzdi.e(new StringBuilder(String.valueOf(message).length() + 65).append("Calling getString() threw an exception: ").append(message).append(" Returning default value.").toString());
            return zzgj.zzqf();
        }
    }

    public long getLastRefreshTime() {
        return this.zzazk;
    }

    public boolean isDefault() {
        return getLastRefreshTime() == 0;
    }

    public void registerFunctionCallMacroCallback(String str, FunctionCallMacroCallback functionCallMacroCallback) {
        if (functionCallMacroCallback == null) {
            throw new NullPointerException("Macro handler must be non-null");
        }
        synchronized (this.zzazi) {
            this.zzazi.put(str, functionCallMacroCallback);
        }
    }

    public void unregisterFunctionCallMacroCallback(String str) {
        synchronized (this.zzazi) {
            this.zzazi.remove(str);
        }
    }

    @VisibleForTesting
    final FunctionCallMacroCallback zzcy(String str) {
        FunctionCallMacroCallback functionCallMacroCallback;
        synchronized (this.zzazi) {
            functionCallMacroCallback = this.zzazi.get(str);
        }
        return functionCallMacroCallback;
    }

    public void registerFunctionCallTagCallback(String str, FunctionCallTagCallback functionCallTagCallback) {
        if (functionCallTagCallback == null) {
            throw new NullPointerException("Tag callback must be non-null");
        }
        synchronized (this.zzazj) {
            this.zzazj.put(str, functionCallTagCallback);
        }
    }

    public void unregisterFunctionCallTagCallback(String str) {
        synchronized (this.zzazj) {
            this.zzazj.remove(str);
        }
    }

    @VisibleForTesting
    public final FunctionCallTagCallback zzcz(String str) {
        FunctionCallTagCallback functionCallTagCallback;
        synchronized (this.zzazj) {
            functionCallTagCallback = this.zzazj.get(str);
        }
        return functionCallTagCallback;
    }

    @VisibleForTesting
    public final void zzda(String str) {
        zzng().zzda(str);
    }

    @VisibleForTesting
    public final String zznf() {
        return this.zzazl;
    }

    private final void zza(zzrw zzrwVar) {
        this.zzazl = zzrwVar.getVersion();
        String str = this.zzazl;
        zzeh.zzpc().zzpd().equals(zzeh.zza.CONTAINER_DEBUG);
        zza(new zzfb(this.zzri, zzrwVar, this.zzazg, new zza(), new zzb(), new zzdq()));
        if (getBoolean("_gtm.loadEventEnabled")) {
            this.zzazg.pushEvent("gtm.load", DataLayer.mapOf("gtm.id", this.zzazf));
        }
    }

    private final synchronized void zza(zzfb zzfbVar) {
        this.zzazh = zzfbVar;
    }

    private final synchronized zzfb zzng() {
        return this.zzazh;
    }

    final void release() {
        this.zzazh = null;
    }
}
