package com.soomla.traceback.i;

import android.media.MediaPlayer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class bf implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1278;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1279;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static long f1280;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private MediaPlayer.OnPreparedListener f1281;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private MediaPlayer.OnPreparedListener f1282;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bf;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bf;-><clinit>()V");
            safedk_bf_clinit_93ab87196b37e3ee414ad049625c3f45();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bf;-><clinit>()V");
        }
    }

    static void safedk_bf_clinit_93ab87196b37e3ee414ad049625c3f45() {
        f1278 = 0;
        f1279 = 1;
        f1280 = -7496831411278201356L;
    }

    public bf(MediaPlayer.OnPreparedListener onPreparedListener, MediaPlayer.OnPreparedListener onPreparedListener2) {
        this.f1281 = onPreparedListener;
        this.f1282 = onPreparedListener2;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        switch (this.f1281 != null ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i = f1279 + 25;
                f1278 = i % 128;
                switch (i % 2 != 0 ? (char) 23 : 'E') {
                    case 23:
                        this.f1281.onPrepared(mediaPlayer);
                        int i2 = 72 / 0;
                        break;
                    default:
                        this.f1281.onPrepared(mediaPlayer);
                        break;
                }
                break;
        }
        try {
            this.f1282.onPrepared(mediaPlayer);
            int i3 = f1279 + 7;
            f1278 = i3 % 128;
            if (i3 % 2 != 0) {
            }
        } catch (Exception e) {
            bo.m976(m928((char) 1435, "뷴◅\ue78d韵", "댻瑄那\uf4ca̎\uf2ab\u0cd9讍旸ẫ遘㢁⻒⽠꼣⑨\ue544鎮뽃戃昵鴄\ue9c2㗓ᯍ齇\u0adb", -1808181375, "腀㥗鮔섅").intern(), m928((char) 5890, "뷴◅\ue78d韵", "璠뭨凂ၞ្ࣉ吡㬏汖麛椁䱳쏾泠瘄䋵쭡\ud895㻔\udb9d죛\ue4eb䦽ꊨ婆㤦陊គ宅䛄挾", -1205216015, "\uf109⧜ʸ㸗").intern(), e, false);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m928(char c, String str, String str2, int i, String str3) {
        Object charArray;
        char[] charArray2;
        char[] charArray3;
        switch (str3 != null ? (char) 0 : (char) 1) {
            case 0:
                int i2 = f1279 + 71;
                f1278 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 24 : '&') {
                    case '&':
                        charArray = str3.toCharArray();
                        break;
                    default:
                        charArray = str3.toCharArray();
                        Object[] objArr = null;
                        int length = objArr.length;
                        break;
                }
                break;
            default:
                charArray = str3;
                break;
        }
        char[] cArr = (char[]) charArray;
        switch (str2 != null ? '\"' : 'P') {
            case 'P':
                charArray2 = str2;
                break;
            default:
                charArray2 = str2.toCharArray();
                break;
        }
        char[] cArr2 = charArray2;
        if (str != null) {
            int i3 = f1279 + 99;
            f1278 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            charArray3 = str.toCharArray();
        } else {
            charArray3 = str;
        }
        char[] cArr3 = (char[]) cArr.clone();
        char[] cArr4 = (char[]) charArray3.clone();
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length2 = cArr2.length;
        char[] cArr5 = new char[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            int i5 = f1278 + 87;
            f1279 = i5 % 128;
            if (i5 % 2 == 0) {
            }
            a.m575(cArr3, cArr4, i4);
            cArr5[i4] = (char) (((long) (cArr2[i4] ^ cArr3[(i4 + 3) % 4])) ^ f1280);
        }
        return new String(cArr5);
    }
}
