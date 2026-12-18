package com.soomla.traceback.integrations.vungle;

import android.R;
import android.app.Activity;
import android.media.MediaPlayer;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.VideoView;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends ConnectorAdListener {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static long f2589;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f2590;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f2591;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f2592;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public String f2593;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public String f2594;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public JSONObject f2595;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public Advertising.AdType f2596;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/c;-><clinit>()V");
            safedk_c_clinit_79be765d706959299d277052b6b79690();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_79be765d706959299d277052b6b79690() {
        f2590 = 0;
        f2592 = 1;
        f2589 = -5935616442365167777L;
        f2591 = new char[]{'a', 14139, 28415, 42622, 56584, 5298, 19532, 33776, 47756, 61998, 10744, 24948, 38937, 53174, 52362, 64466, 41513, 27291, 4600, 55370, 32952, 20238, 30322, 16091, 58683, 44477, 21746, 841, 17908, 29357, 11098, 58315, 39064, 20792, 2541, 50801, 65308, 47009, 27764, 9464, 56732, 35383, 17117, 31588, 21936, 25331, 15122, 62387, 35027, 16761, 6649, 54830, 61289, 42965, 31798, 13459, 52725, 39505, 21170, 27417, 8261, 63705, 45347, 18825, 1763, 57165, 38795, 44043, 25976, 15809, 54988, 57764, 47173, 28923, 2951, 49778, 39632, 21858, 27668, 9407, 65355, 47093, 20115, 6461, 53659, 59499, 41756, 31666, 12882, 51956, 34245, 23602, 5314, 12146, 58880, 48803, 18780, 438, 55501, ' ', 14194, 28318, 'v', 14136, 28370, 42588, 56588, 5291, 19571, 33789, 'p', 14131, 28383, 42622, 56601, 5302, 19551, 33783, 47756, 61982, 10706, 'v', 14122, 28368, 42618, 56592, 5310, '4', 14193, 28302, 42547, 56650, 'E', 14125, 28364, 42610, 56590, 5371, 19545, 33771, 47773, 62006, 10690, 24956, 38938, 53172, 1810, 16116, 30086, 44330, 58560, 7289, 21324, 35489, 49753, 63974, 12422, 26749, 40838, 56618, 'E', 14125, 28364, 42610, 56590, 5371, 19539, 33783, 47832, 61989, 10707, 24933, 38936, 53170, 1873, 16120, 30110, 44328, 58510, 7234, 21250, 35464, 49733, 63972, 12440, 26667, 40899, 55153, 3597, 17836, 32076, 46241, 60300, 9046, 23277, 37257, 51513, 213, 14463, 28427, 'a', 14140, 28362, 42612, 56595, 5301, 25274, 21994, 3086, 50340, 'm', 14125, 28383, 42612, 56600, 5345, 19477, 33718, 47767, 61991, 10707, 24955, 38948, 53153, 1883, 16103, 30097, 44332, 58583, 'p', 14125, 28375, 42603, 56605, 5304, 19523, 'm', 14125, 28383, 42612, 56600, 'm', 14125, 28383, 42612, 56600, 5345, 19477, 33718, 47767, 61991, 10707, 24955, 60698, 55898, 33704, 19203, 12399, 63894, 41314, 28353, 22523, 8016, 50336, 35862, 30012, 8897, 59955, 54147, 39145, 16460, 2532, 61721, 48755, 26585, 12094, 5269, 56815, 34143, 29368, 14876, 58215, 43162, 36964, 22982, 1703};
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public abstract String mo1972();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public abstract JSONObject mo1973(WebView webView);

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public abstract void mo1974(Activity activity);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public abstract JSONObject mo1975(Activity activity);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1964(c cVar) {
        int i = f2592 + 105;
        f2590 = i % 128;
        if (i % 2 != 0) {
        }
        cVar.m1967();
        int i2 = f2590 + 65;
        f2592 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    public c(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public JSONObject mo1970(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1961(14, 0, (char) 0).intern(), str);
            jSONObject.put(m1961(14, 14, (char) 52451).intern(), str2);
            jSONObject.put(m1961(16, 28, (char) 17793).intern(), true);
            int i = f2590 + 99;
            f2592 = i % 128;
            if (i % 2 == 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1961(26, 44, (char) 21987).intern(), new StringBuilder().append(m1961(29, 70, (char) 54921).intern()).append(e).append(m1961(3, 99, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject m1963(JSONObject jSONObject, Advertising.AdType adType, String str) {
        Integer numValueOf;
        try {
            switch (this.f2593 == null ? 'Y' : 'W') {
                case 'Y':
                    int i = f2590 + 33;
                    f2592 = i % 128;
                    switch (i % 2 == 0 ? (char) 2 : 'R') {
                        case 2:
                            this.f2593 = mo1972();
                            int i2 = 78 / 0;
                            break;
                        default:
                            this.f2593 = mo1972();
                            break;
                    }
                    break;
            }
            jSONObject.put(m1961(8, 102, (char) 0).intern(), this.f2593);
            jSONObject.put(m1961(11, 110, (char) 0).intern(), str);
            String str2 = this.EVENT_KEY_AD_TYPE;
            switch (adType != null ? ',' : '\\') {
                case '\\':
                    int i3 = f2592 + 3;
                    f2590 = i3 % 128;
                    numValueOf = i3 % 2 == 0 ? null : null;
                    break;
                default:
                    int i4 = f2592 + 91;
                    f2590 = i4 % 128;
                    if (i4 % 2 == 0) {
                        numValueOf = Integer.valueOf(adType.getValue());
                    } else {
                        numValueOf = Integer.valueOf(adType.getValue());
                        Object[] objArr = null;
                        int length = objArr.length;
                    }
                    break;
            }
            jSONObject.put(str2, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, m1961(6, 121, (char) 0).intern());
            jSONObject.put(this.EVENT_KEY_IV, m1961(5, 127, (char) 0).intern());
            jSONObject.put(this.EVENT_KEY_SIV, ((d) getConnector()).mo1981());
        } catch (JSONException e) {
            LogUtils.LogError(m1961(26, 44, (char) 21987).intern(), new StringBuilder().append(m1961(27, 132, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void mo1971(String str) {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1961(1, 159, (char) 56592).intern()).append(str).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.vungle.c.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                c.m1965(c.this, jSONObject, (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(m1961(1, 159, (char) 56592).intern()).append(str).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.vungle.c.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                c.m1969(c.this, jSONObject, (WebView) getParam(0, objArr), (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1961(1, 159, (char) 56592).intern()).append(str).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.vungle.c.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                c.this.m1976(jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1961(1, 159, (char) 56592).intern()).append(str).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.vungle.c.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                c.m1968(c.this, jSONObject);
            }
        });
        int i = f2592 + 43;
        f2590 = i % 128;
        switch (i % 2 != 0 ? '2' : '_') {
            case '_':
                break;
            default:
                int i2 = 19 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m1962(Activity activity) {
        MediaPlayer mediaPlayer;
        int i = f2592 + 99;
        f2590 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            VideoView videoView = (VideoView) getAgent().getView(activity.findViewById(R.id.content), VideoView.class, true);
            switch (videoView != null ? '\\' : ']') {
                case ']':
                    return;
                default:
                    int i2 = f2590 + 39;
                    f2592 = i2 % 128;
                    switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 1:
                            mediaPlayer = (MediaPlayer) getAgent().getField(VideoView.class, getAgent().createFieldDefBuilder().setTypeToFind(MediaPlayer.class).build()).get(videoView);
                            if (mediaPlayer == null) {
                                return;
                            }
                            break;
                        default:
                            mediaPlayer = (MediaPlayer) getAgent().getField(VideoView.class, getAgent().createFieldDefBuilder().setTypeToFind(MediaPlayer.class).build()).get(videoView);
                            Object[] objArr = null;
                            int length = objArr.length;
                            if (mediaPlayer == null) {
                                return;
                            }
                            break;
                    }
                    replaceOnMediaCompletionListener(mediaPlayer, new MediaPlayer.OnCompletionListener() { // from class: com.soomla.traceback.integrations.vungle.c.4

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static int f2600;

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static char f2601;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static char[] f2602;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static int f2603;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/c$4;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/c$4;-><clinit>()V");
                                safedk_c$4_clinit_c6c0b9b22128587716847df191dab9fb();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/c$4;-><clinit>()V");
                            }
                        }

                        static void safedk_c$4_clinit_c6c0b9b22128587716847df191dab9fb() {
                            f2600 = 0;
                            f2603 = 1;
                            f2602 = new char[]{'S', 'O', 'M', 'L', 'A', ' ', 'T', 'r', 'a', 'c', 'e', 'b', 'k', 'V', 'u', 'n', 'g', 'l', 'B', 's', 'E', 'o', 'i', 'C', 'm', 'p', 't', 'U', 'W', 'X', 'Y', 'Z', '[', '\\', ']', '^'};
                            f2601 = (char) 6;
                        }

                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public final void onCompletion(MediaPlayer mediaPlayer2) {
                            int i3 = f2603 + 63;
                            f2600 = i3 % 128;
                            try {
                                switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                                    case 0:
                                        c.m1964(c.this);
                                        break;
                                    default:
                                        c.m1964(c.this);
                                        Object obj = null;
                                        super.hashCode();
                                        break;
                                }
                                int i4 = f2600 + 3;
                                f2603 = i4 % 128;
                                if (i4 % 2 == 0) {
                                }
                            } catch (Exception e) {
                                c.this.getAgent().sendErrorForIntegration(m1977(26, "\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\u0006\t\u0006\u000f\u000e\u000f\u0010\u0011\u0010\u000b\u0014\u0006\u0016\u0007", (byte) 39).intern(), m1977(24, "\u0013\b\t\u0013\u000b\u0001\u0015\u0010\u0003\u0017\u0011\u0015\u0012\u001b\u001d\r\b\u001c\u0017\u0016\u0011\u0003\n\u0006", (byte) 124).intern(), c.this.getConnector().getConnectorDisplayName(), e);
                            }
                        }

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static String m1977(int i3, String str, byte b) {
                            char[] charArray;
                            int i4 = f2603 + 65;
                            f2600 = i4 % 128;
                            if (i4 % 2 != 0) {
                            }
                            switch (str != null ? (char) 24 : (char) 0) {
                                case 0:
                                    charArray = str;
                                    break;
                                default:
                                    charArray = str.toCharArray();
                                    break;
                            }
                            char[] cArr = charArray;
                            char[] cArr2 = f2602;
                            char c = f2601;
                            char[] cArr3 = new char[i3];
                            if (i3 % 2 != 0) {
                                int i5 = f2603 + 83;
                                f2600 = i5 % 128;
                                if (i5 % 2 != 0) {
                                }
                                i3--;
                                cArr3[i3] = (char) (cArr[i3] - b);
                            }
                            switch (i3 > 1 ? (char) 1 : '@') {
                                case '@':
                                    break;
                                default:
                                    int i6 = f2603 + 65;
                                    f2600 = i6 % 128;
                                    switch (i6 % 2 != 0 ? (char) 1 : (char) 0) {
                                        case 1:
                                        default:
                                            int i7 = 0;
                                            while (true) {
                                                switch (i7 < i3 ? (char) 0 : (char) 1) {
                                                    case 1:
                                                        break;
                                                    default:
                                                        char c2 = cArr[i7];
                                                        char c3 = cArr[i7 + 1];
                                                        if (c2 == c3) {
                                                            cArr3[i7] = (char) (c2 - b);
                                                            cArr3[i7 + 1] = (char) (c3 - b);
                                                        } else {
                                                            int iM1959 = b.m1959(c2, c);
                                                            int iM1960 = b.m1960(c2, c);
                                                            int iM19510 = b.m1959(c3, c);
                                                            int iM1961 = b.m1960(c3, c);
                                                            if (iM1960 == iM1961) {
                                                                int iM1957 = b.m1957(iM1959, c);
                                                                int iM1958 = b.m1957(iM19510, c);
                                                                int iM19511 = b.m1958(iM1957, iM1960, c);
                                                                int iM19512 = b.m1958(iM1958, iM1961, c);
                                                                cArr3[i7] = cArr2[iM19511];
                                                                cArr3[i7 + 1] = cArr2[iM19512];
                                                            } else if (iM1959 == iM19510) {
                                                                int i8 = f2603 + 11;
                                                                f2600 = i8 % 128;
                                                                if (i8 % 2 != 0) {
                                                                }
                                                                int iM19513 = b.m1957(iM1960, c);
                                                                int iM19514 = b.m1957(iM1961, c);
                                                                int iM19515 = b.m1958(iM1959, iM19513, c);
                                                                int iM19516 = b.m1958(iM19510, iM19514, c);
                                                                cArr3[i7] = cArr2[iM19515];
                                                                cArr3[i7 + 1] = cArr2[iM19516];
                                                                int i9 = f2603 + 49;
                                                                f2600 = i9 % 128;
                                                                if (i9 % 2 != 0) {
                                                                }
                                                            } else {
                                                                int iM19517 = b.m1958(iM1959, iM1961, c);
                                                                int iM19518 = b.m1958(iM19510, iM1960, c);
                                                                cArr3[i7] = cArr2[iM19517];
                                                                cArr3[i7 + 1] = cArr2[iM19518];
                                                            }
                                                        }
                                                        i7 += 2;
                                                        break;
                                                }
                                            }
                                            break;
                                    }
                                    break;
                            }
                            return new String(cArr3);
                        }
                    });
                    return;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1961(26, 44, (char) 21987).intern(), m1961(40, GridNativeAdView.MIN_CELL_SIZE_IN_DP, (char) 0).intern(), getConnector().getConnectorDisplayName(), e);
        }
        getAgent().sendErrorForIntegration(m1961(26, 44, (char) 21987).intern(), m1961(40, GridNativeAdView.MIN_CELL_SIZE_IN_DP, (char) 0).intern(), getConnector().getConnectorDisplayName(), e);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m1966(final android.view.View r4) {
        /*
            r3 = this;
            int r0 = com.soomla.traceback.integrations.vungle.c.f2590
            int r0 = r0 + 123
            int r1 = r0 % 128
            com.soomla.traceback.integrations.vungle.c.f2592 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L26
            boolean r0 = r4 instanceof android.widget.ImageView
            r1 = 0
            super.hashCode()
            if (r0 == 0) goto L1c
        L14:
            com.soomla.traceback.integrations.vungle.c$9 r0 = new com.soomla.traceback.integrations.vungle.c$9
            r0.<init>()
            r3.postOnMainThread(r0)
        L1c:
            boolean r0 = r4 instanceof android.view.ViewGroup
            if (r0 == 0) goto L68
            r0 = 45
        L22:
            switch(r0) {
                case 45: goto L2b;
                default: goto L25;
            }
        L25:
            return
        L26:
            boolean r0 = r4 instanceof android.widget.ImageView
            if (r0 == 0) goto L1c
            goto L14
        L2b:
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r0 = 0
        L2e:
            int r1 = r4.getChildCount()
            if (r0 >= r1) goto L25
            int r1 = com.soomla.traceback.integrations.vungle.c.f2592
            int r1 = r1 + 37
            int r2 = r1 % 128
            com.soomla.traceback.integrations.vungle.c.f2590 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L65
            r1 = 49
        L42:
            switch(r1) {
                case 49: goto L5b;
                default: goto L45;
            }
        L45:
            android.view.View r1 = r4.getChildAt(r0)
            r3.m1966(r1)
            int r0 = r0 + 1
        L4e:
            int r1 = com.soomla.traceback.integrations.vungle.c.f2590
            int r1 = r1 + 5
            int r2 = r1 % 128
            com.soomla.traceback.integrations.vungle.c.f2592 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L2e
            goto L2e
        L5b:
            android.view.View r1 = r4.getChildAt(r0)
            r3.m1966(r1)
            int r0 = r0 + 8
            goto L4e
        L65:
            r1 = 76
            goto L42
        L68:
            r0 = 77
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.vungle.c.m1966(android.view.View):void");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0055  */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1976(JSONObject jSONObject) {
        boolean z;
        String str;
        String strOptString = jSONObject.optString(this.EVENT_KEY_CLICK_URL);
        String strOptString2 = jSONObject.optString(m1961(6, 200, (char) 0).intern());
        switch (!strOptString.startsWith(m1961(4, 206, (char) 25308).intern()) ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                if (strOptString.startsWith(m1961(5, 236, (char) 0).intern())) {
                    switch (strOptString.startsWith(m1961(12, 241, (char) 0).intern()) ? (char) 0 : (char) 1) {
                        case 1:
                            int i = f2590 + 57;
                            f2592 = i % 128;
                            if (i % 2 == 0) {
                            }
                            z = false;
                            break;
                        default:
                            z = true;
                            break;
                    }
                } else {
                    z = true;
                }
                switch (z ? '%' : '-') {
                    case '-':
                        switch (strOptString.equals(m1961(33, 253, (char) 60791).intern()) ? 'O' : (char) 1) {
                            case 1:
                                break;
                            default:
                                m1967();
                                break;
                        }
                        break;
                    default:
                        int i2 = f2592 + 85;
                        f2590 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        if (strOptString.startsWith(m1961(19, 210, (char) 0).intern()) || strOptString2.equals(m1961(7, 229, (char) 0).intern())) {
                            str = this.EVENT_I_CLICKED;
                        } else {
                            str = this.EVENT_AD_CLICKED;
                            if (this.f2595 != null) {
                                int i3 = f2590 + 67;
                                f2592 = i3 % 128;
                                if (i3 % 2 == 0) {
                                }
                                getAgent().copyJSONEntries(jSONObject, this.f2595);
                            }
                        }
                        sendEvent(str, m1963(jSONObject, this.f2596, this.f2594));
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a A[PHI: r0
      0x001a: PHI (r0v11 org.json.JSONObject) = (r0v5 org.json.JSONObject), (r0v12 org.json.JSONObject) binds: [B:16:0x0056, B:7:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1967() {
        JSONObject currentJson;
        int i;
        int i2 = f2590 + 119;
        f2592 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                currentJson = getCurrentJson();
                JSONObject jSONObject = this.f2595;
                Object obj = null;
                super.hashCode();
                switch (jSONObject == null ? (char) 1 : (char) 0) {
                    case 0:
                        getAgent().copyJSONEntries(currentJson, this.f2595);
                        i = f2592 + 7;
                        f2590 = i % 128;
                        if (i % 2 != 0) {
                        }
                        break;
                }
                break;
            default:
                currentJson = getCurrentJson();
                if (this.f2595 != null) {
                    getAgent().copyJSONEntries(currentJson, this.f2595);
                    i = f2592 + 7;
                    f2590 = i % 128;
                    if (i % 2 != 0) {
                    }
                }
                break;
        }
        sendEvent(this.EVENT_VIDEO_COMPLETED, m1963(currentJson, this.f2596, this.f2594));
        int i3 = f2592 + 25;
        f2590 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private View.OnClickListener f2608;

        a(View.OnClickListener onClickListener) {
            this.f2608 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.vungle.c.a.4

                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                private static int f2610;

                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                private static int f2611;

                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static long f2612;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/c$a$4;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/c$a$4;-><clinit>()V");
                        safedk_c$a$4_clinit_4849e647cf539cf0a4bdf19a240b6f6a();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/c$a$4;-><clinit>()V");
                    }
                }

                static void safedk_c$a$4_clinit_4849e647cf539cf0a4bdf19a240b6f6a() {
                    f2610 = 0;
                    f2611 = 1;
                    f2612 = 582297779997391827L;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x005b  */
                /* JADX WARN: Code duplicated, block: B:21:0x0078  */
                /* JADX WARN: Code duplicated, block: B:23:0x0084  */
                /* JADX WARN: Code duplicated, block: B:25:0x0092  */
                /* JADX WARN: Code duplicated, block: B:29:0x009b  */
                /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
                    java.lang.UnsupportedOperationException
                    	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
                    	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
                    	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
                    	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
                    	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                    	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
                    	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
                    */
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    /*
                        r5 = this;
                        r2 = 1
                        r1 = 0
                        com.soomla.traceback.integrations.vungle.c$a r0 = com.soomla.traceback.integrations.vungle.c.a.this
                        android.view.View$OnClickListener r0 = com.soomla.traceback.integrations.vungle.c.a.m1978(r0)
                        java.lang.Class r0 = r0.getClass()
                        java.lang.reflect.Field[] r3 = r0.getDeclaredFields()
                        int r0 = r3.length
                        r4 = 2
                        if (r0 != r4) goto L5a
                        int r0 = com.soomla.traceback.integrations.vungle.c.a.AnonymousClass4.f2610
                        int r0 = r0 + 45
                        int r4 = r0 % 128
                        com.soomla.traceback.integrations.vungle.c.a.AnonymousClass4.f2611 = r4
                        int r0 = r0 % 2
                        if (r0 != 0) goto L9e
                        r0 = r1
                    L21:
                        switch(r0) {
                            case 0: goto L6a;
                            default: goto L24;
                        }
                    L24:
                        r0 = r3[r1]
                        java.lang.Class r0 = r0.getType()
                        java.lang.Class<android.widget.ImageView> r1 = android.widget.ImageView.class
                        boolean r0 = r0.equals(r1)
                        if (r0 != 0) goto L98
                        r0 = 40
                    L34:
                        switch(r0) {
                            case 40: goto L78;
                            default: goto L37;
                        }
                    L37:
                        com.soomla.traceback.integrations.vungle.c$a r0 = com.soomla.traceback.integrations.vungle.c.a.this
                        com.soomla.traceback.integrations.vungle.c r0 = com.soomla.traceback.integrations.vungle.c.this
                        org.json.JSONObject r0 = r0.getCurrentJson()
                        com.soomla.traceback.integrations.vungle.c$a r1 = com.soomla.traceback.integrations.vungle.c.a.this     // Catch: org.json.JSONException -> La0
                        com.soomla.traceback.integrations.vungle.c r1 = com.soomla.traceback.integrations.vungle.c.this     // Catch: org.json.JSONException -> La0
                        java.lang.String r1 = r1.EVENT_KEY_CLICK_SOURCE     // Catch: org.json.JSONException -> La0
                        java.lang.String r2 = "瑕\udec6琶\ue57a걅\udb87엖益鬴\uf5b6쫔板"
                        java.lang.String r2 = m1979(r2)     // Catch: org.json.JSONException -> La0
                        java.lang.String r2 = r2.intern()     // Catch: org.json.JSONException -> La0
                        r0.put(r1, r2)     // Catch: org.json.JSONException -> La0
                    L53:
                        com.soomla.traceback.integrations.vungle.c$a r1 = com.soomla.traceback.integrations.vungle.c.a.this
                        com.soomla.traceback.integrations.vungle.c r1 = com.soomla.traceback.integrations.vungle.c.this
                        r1.m1976(r0)
                    L5a:
                        return
                    L5b:
                        r0 = r3[r2]
                        java.lang.Class r0 = r0.getType()
                        java.lang.Class<android.widget.ImageView> r1 = android.widget.ImageView.class
                        boolean r0 = r0.equals(r1)
                        if (r0 == 0) goto L5a
                        goto L37
                    L6a:
                        r0 = r3[r1]
                        java.lang.Class r0 = r0.getType()
                        java.lang.Class<android.widget.ImageView> r1 = android.widget.ImageView.class
                        boolean r0 = r0.equals(r1)
                        if (r0 != 0) goto L37
                    L78:
                        int r0 = com.soomla.traceback.integrations.vungle.c.a.AnonymousClass4.f2610
                        int r0 = r0 + 109
                        int r1 = r0 % 128
                        com.soomla.traceback.integrations.vungle.c.a.AnonymousClass4.f2611 = r1
                        int r0 = r0 % 2
                        if (r0 != 0) goto L5b
                        r0 = r3[r2]
                        java.lang.Class r0 = r0.getType()
                        java.lang.Class<android.widget.ImageView> r1 = android.widget.ImageView.class
                        boolean r0 = r0.equals(r1)
                        if (r0 == 0) goto L9b
                        r0 = 20
                    L94:
                        switch(r0) {
                            case 20: goto L37;
                            default: goto L97;
                        }
                    L97:
                        goto L5a
                    L98:
                        r0 = 34
                        goto L34
                    L9b:
                        r0 = 70
                        goto L94
                    L9e:
                        r0 = r2
                        goto L21
                    La0:
                        r1 = move-exception
                        goto L53
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.vungle.c.a.AnonymousClass4.safeRun():void");
                }

                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                private static String m1979(String str) {
                    char[] charArray;
                    int i = f2610 + 5;
                    f2611 = i % 128;
                    if (i % 2 == 0) {
                    }
                    switch (str != null ? (char) 0 : (char) 1) {
                        case 1:
                            charArray = str;
                            break;
                        default:
                            int i2 = f2610 + 13;
                            f2611 = i2 % 128;
                            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                                case 1:
                                    charArray = str.toCharArray();
                                    Object obj = null;
                                    super.hashCode();
                                    break;
                                default:
                                    charArray = str.toCharArray();
                                    break;
                            }
                            break;
                    }
                    char[] cArrM1982 = e.m1982(f2612, charArray);
                    int i3 = 4;
                    while (i3 < cArrM1982.length) {
                        int i4 = f2610 + 123;
                        f2611 = i4 % 128;
                        switch (i4 % 2 == 0 ? (char) 25 : 'O') {
                            case 'O':
                                cArrM1982[i3] = (char) (((long) (cArrM1982[i3] ^ cArrM1982[i3 % 4])) ^ (((long) (i3 - 4)) * f2612));
                                i3++;
                                break;
                            default:
                                cArrM1982[i3] = (char) (((long) (cArrM1982[i3] | cArrM1982[i3 >>> 4])) - (((long) (i3 - 4)) + f2612));
                                i3 += 61;
                                break;
                        }
                    }
                    return new String(cArrM1982, 4, cArrM1982.length - 4);
                }
            });
            if (this.f2608 != null) {
                this.f2608.onClick(view);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1965(c cVar, JSONObject jSONObject, Activity activity) {
        boolean z = true;
        int i = f2592 + 31;
        f2590 = i % 128;
        if (i % 2 != 0) {
        }
        cVar.setCurrentJson(jSONObject);
        cVar.mo1974(activity);
        View viewFindViewById = activity.findViewById(R.id.content);
        switch (viewFindViewById != null ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                switch (viewFindViewById instanceof ViewGroup ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                            int i3 = f2592 + 107;
                            f2590 = i3 % 128;
                            if (i3 % 2 != 0) {
                            }
                            cVar.m1966(viewGroup.getChildAt(i2));
                        }
                        break;
                }
                break;
        }
        cVar.m1962(activity);
        cVar.sendEvent(cVar.EVENT_AD_DISPLAYED, cVar.m1963(jSONObject, cVar.f2596, cVar.f2594));
        JSONObject jSONObject2 = cVar.f2595;
        if (jSONObject2 == null || !cVar.getAgent().hasImpExtra(jSONObject2)) {
            int i4 = f2590 + 107;
            f2592 = i4 % 128;
            if (i4 % 2 == 0) {
            }
            z = false;
        } else {
            int i5 = f2590 + 85;
            f2592 = i5 % 128;
            if (i5 % 2 == 0) {
            }
            int i6 = f2592 + 91;
            f2590 = i6 % 128;
            if (i6 % 2 != 0) {
            }
        }
        if (z) {
            JSONObject currentJson = cVar.getCurrentJson();
            cVar.getAgent().copyJSONEntries(currentJson, cVar.f2595);
            cVar.sendEvent(cVar.EVENT_IMP_EXTRA, cVar.m1963(currentJson, cVar.f2596, cVar.f2594));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1969(c cVar, JSONObject jSONObject, WebView webView, Activity activity) {
        Object[] objArr;
        Object[] objArr2;
        int i;
        Object[] objArr3 = null;
        Object[] objArr4 = 0;
        cVar.m1962(activity);
        JSONObject jSONObject2 = cVar.f2595;
        if ((jSONObject2 != null && cVar.getAgent().hasImpExtra(jSONObject2)) == true) {
            return;
        }
        cVar.f2595 = cVar.mo1973(webView);
        JSONObject jSONObject3 = cVar.f2595;
        if (jSONObject3 != null) {
            int i2 = f2590 + 5;
            f2592 = i2 % 128;
            if (i2 % 2 == 0) {
                boolean zHasImpExtra = cVar.getAgent().hasImpExtra(jSONObject3);
                int length = (objArr4 == true ? 1 : 0).length;
                if (zHasImpExtra) {
                    objArr = true;
                } else {
                    objArr = false;
                }
            } else if (cVar.getAgent().hasImpExtra(jSONObject3)) {
                objArr = true;
            } else {
                objArr = false;
            }
        } else {
            objArr = false;
        }
        if (objArr == false) {
            int i3 = f2592 + 17;
            f2590 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            cVar.f2595 = cVar.mo1975(activity);
        }
        JSONObject jSONObject4 = cVar.f2595;
        if (jSONObject4 != null) {
            int i4 = f2592 + 71;
            f2590 = i4 % 128;
            if (i4 % 2 == 0) {
                switch (cVar.getAgent().hasImpExtra(jSONObject4) ? 'E' : 'a') {
                    case 'a':
                        objArr2 = false;
                        break;
                    default:
                        i = f2590 + 53;
                        f2592 = i % 128;
                        if (i % 2 == 0) {
                        }
                        objArr2 = true;
                        break;
                }
            } else {
                boolean zHasImpExtra2 = cVar.getAgent().hasImpExtra(jSONObject4);
                int length2 = objArr3.length;
                switch (zHasImpExtra2 ? 'H' : '?') {
                    case '?':
                        objArr2 = false;
                        break;
                    default:
                        i = f2590 + 53;
                        f2592 = i % 128;
                        if (i % 2 == 0) {
                        }
                        objArr2 = true;
                        break;
                }
            }
        } else {
            objArr2 = false;
        }
        if (objArr2 == true) {
            cVar.getAgent().copyJSONEntries(jSONObject, cVar.f2595);
            cVar.sendEvent(cVar.EVENT_IMP_EXTRA, cVar.m1963(jSONObject, cVar.f2596, cVar.f2594));
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1968(c cVar, JSONObject jSONObject) {
        switch (cVar.f2595 != null ? (char) 1 : (char) 0) {
            case 1:
                int i = f2592 + 29;
                f2590 = i % 128;
                switch (i % 2 != 0 ? '2' : 'Q') {
                    case 'Q':
                        cVar.getAgent().copyJSONEntries(jSONObject, cVar.f2595);
                        break;
                    default:
                        cVar.getAgent().copyJSONEntries(jSONObject, cVar.f2595);
                        Object[] objArr = null;
                        int length = objArr.length;
                        break;
                }
                break;
        }
        cVar.sendEvent(cVar.EVENT_AD_CLOSED, cVar.m1963(jSONObject, cVar.f2596, cVar.f2594));
        int i2 = f2592 + 1;
        f2590 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:7:0x001d for B:9:0x0020 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1961(int i, int i2, char c) {
        int i3 = f2592 + 13;
        f2590 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        char[] cArr = new char[i];
        int i4 = f2592 + 97;
        f2590 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        int i5 = 0;
        while (true) {
            switch (i5 < i ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i6 = f2592 + 95;
                    f2590 = i6 % 128;
                    switch (i6 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 1:
                            cArr[i5] = (char) ((((long) f2591[i2 >>> i5]) ^ (((long) i5) * f2589)) % ((long) c));
                            i5 += 54;
                            break;
                        default:
                            cArr[i5] = (char) ((((long) f2591[i2 + i5]) ^ (((long) i5) * f2589)) ^ ((long) c));
                            i5++;
                            break;
                    }
                    break;
            }
            return new String(cArr);
        }
    }
}
