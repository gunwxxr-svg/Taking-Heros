package com.google.obf;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public final class z {
    public static final z a = new z(new int[]{2}, 2);
    private final int[] b;
    private final int c;

    public static z a(Context context) {
        return a(context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public static int[] safedk_Intent_getIntArrayExtra_bd8dac488083c1cf22c5e14b23d61629(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntArrayExtra(Ljava/lang/String;)[I");
        return p0 == null ? (int[]) DexBridge.generateEmptyObject("[I") : p0.getIntArrayExtra(p1);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    @SuppressLint({"InlinedApi"})
    static z a(Intent intent) {
        if (intent == null || safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, "android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            return a;
        }
        return new z(safedk_Intent_getIntArrayExtra_bd8dac488083c1cf22c5e14b23d61629(intent, "android.media.extra.ENCODINGS"), safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, "android.media.extra.MAX_CHANNEL_COUNT", 0));
    }

    z(int[] iArr, int i) {
        if (iArr != null) {
            this.b = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.b);
        } else {
            this.b = new int[0];
        }
        this.c = i;
    }

    public boolean a(int i) {
        return Arrays.binarySearch(this.b, i) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Arrays.equals(this.b, zVar.b) && this.c == zVar.c;
    }

    public int hashCode() {
        return this.c + (Arrays.hashCode(this.b) * 31);
    }

    public String toString() {
        int i = this.c;
        String string = Arrays.toString(this.b);
        return new StringBuilder(String.valueOf(string).length() + 67).append("AudioCapabilities[maxChannelCount=").append(i).append(", supportedEncodings=").append(string).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }
}
