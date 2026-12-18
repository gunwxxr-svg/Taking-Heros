package com.google.obf;

import com.applovin.sdk.AppLovinErrorCodes;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.gms.drive.MetadataChangeSet;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.outfit7.talkingfriends.MainProxy;
import com.tonyodev.fetch.FetchConst;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class cv {
    private static final int[] a = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] b = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] c = {193, FetchConst.NETWORK_WIFI, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, MainProxy.MICROPHONE_PERMISSION_REQUEST, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, IronSourceConstants.INTERSTITIAL_SHOW_CHANCE, 171, 187};
    private static final int[] d = {MainProxy.STORAGE_PERMISSION_REQUEST, IronSourceConstants.INTERSTITIAL_AD_LOAD_FAILED, 205, AppLovinErrorCodes.NO_FILL, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    public static boolean a(int i, int i2, dw dwVar) {
        if (i != 4 || i2 < 8) {
            return false;
        }
        int iD = dwVar.d();
        int iF = dwVar.f();
        int iG = dwVar.g();
        int iM = dwVar.m();
        int iF2 = dwVar.f();
        dwVar.c(iD);
        return iF == 181 && iG == 49 && iM == 1195456820 && iF2 == 3;
    }
}
