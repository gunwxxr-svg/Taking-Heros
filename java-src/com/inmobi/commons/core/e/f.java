package com.inmobi.commons.core.e;

import android.content.ContentValues;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.UUID;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: TelemetryEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static final String g = null;
    int a;
    String b;
    String c;
    String d;
    long e;
    String f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/e/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/e/f;-><clinit>()V");
            safedk_f_clinit_af1a04254f3dec51a7762760e2f38208();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/e/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_af1a04254f3dec51a7762760e2f38208() {
        g = f.class.getSimpleName();
    }

    public f(String str, String str2) {
        this.b = UUID.randomUUID().toString();
        this.d = str;
        this.c = str2;
        this.f = null;
        this.e = System.currentTimeMillis();
    }

    private f(String str, String str2, String str3, String str4) {
        this.b = str;
        this.d = str2;
        this.c = str3;
        this.f = str4;
        this.e = System.currentTimeMillis();
    }

    public final String a() {
        return this.f == null ? "" : this.f;
    }

    public String toString() {
        return this.c + "@" + this.d + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
    }

    public static f a(ContentValues contentValues) {
        String asString = contentValues.getAsString("eventId");
        String asString2 = contentValues.getAsString("eventType");
        String asString3 = contentValues.getAsString("componentType");
        String asString4 = contentValues.getAsString("payload");
        long jLongValue = Long.valueOf(contentValues.getAsString(CampaignEx.JSON_KEY_ST_TS)).longValue();
        f fVar = new f(asString, asString3, asString2, asString4);
        fVar.e = jLongValue;
        fVar.a = contentValues.getAsInteger("id").intValue();
        return fVar;
    }
}
