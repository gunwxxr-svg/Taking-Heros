package com.soomla.traceback.i;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.google.android.gms.drive.MetadataChangeSet;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.i.av.AnonymousClass2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ap {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f942;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f943;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f944;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private av f945;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f946;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f947;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private long f948 = -1;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private long f949 = -1;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ap;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ap;-><clinit>()V");
            safedk_ap_clinit_d96af0fb3894b5830616f8a235d00779();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ap;-><clinit>()V");
        }
    }

    static void safedk_ap_clinit_d96af0fb3894b5830616f8a235d00779() {
        f942 = 0;
        f944 = 1;
        f943 = 4;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ int m770(ap apVar) {
        int i = f944 + 69;
        f942 = i % 128;
        switch (i % 2 != 0 ? (char) 28 : '`') {
            case 28:
                int i2 = apVar.f947;
                Object obj = null;
                super.hashCode();
                return i2;
            default:
                return apVar.f947;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ int m771(ap apVar, int i) {
        int i2 = f942 + 103;
        f944 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                apVar.f947 = i;
                Object obj = null;
                super.hashCode();
                return i;
            default:
                apVar.f947 = i;
                return i;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ int m777(ap apVar, int i) {
        int i2 = f942 + 67;
        f944 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        apVar.f946 = i;
        int i3 = f944 + 97;
        f942 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 26 : '\n') {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case '\n':
                return i;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ long m778(ap apVar, long j) {
        int i = f942 + 107;
        f944 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                apVar.f949 = j;
                int i2 = 69 / 0;
                return j;
            default:
                apVar.f949 = j;
                return j;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ int m780(ap apVar) {
        int i;
        int i2 = f944 + 109;
        f942 = i2 % 128;
        switch (i2 % 2 != 0 ? 'J' : '5') {
            case 'J':
                i = apVar.f946;
                int i3 = 60 / 0;
                break;
            default:
                i = apVar.f946;
                break;
        }
        int i4 = f942 + 83;
        f944 = i4 % 128;
        switch (i4 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super.hashCode();
            default:
                return i;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ long m781(ap apVar, long j) {
        int i = f944 + 41;
        f942 = i % 128;
        if (i % 2 != 0) {
        }
        apVar.f948 = j;
        int i2 = f942 + 91;
        f944 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return j;
    }

    public ap(av avVar) {
        this.f945 = avVar;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m782() {
        new Handler(Looper.getMainLooper()).post(this.f945.new AnonymousClass2(new av.d() { // from class: com.soomla.traceback.i.ap.2
            @Override // com.soomla.traceback.i.av.d
            /* JADX INFO: renamed from: ॱ */
            public final void mo727(View view) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroupM775 = (ViewGroup) view;
                    if (viewGroupM775.getContext() instanceof Activity) {
                        viewGroupM775 = ap.m775(viewGroupM775, (ViewGroup) ((Activity) viewGroupM775.getContext()).findViewById(R.id.content));
                    }
                    ap.m779(ap.this, viewGroupM775, ap.m772(ap.this, viewGroupM775));
                }
            }

            @Override // com.soomla.traceback.i.av.d
            /* JADX INFO: renamed from: ˏ */
            public final void mo726(View view) {
            }
        }));
        int i = f944 + 9;
        f942 = i % 128;
        switch (i % 2 != 0 ? (char) 30 : 'W') {
            case 30:
                int i2 = 85 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final JSONObject m783() {
        JSONObject jSONObject = new JSONObject();
        try {
            synchronized (ap.class) {
                if (this.f948 > -1) {
                    jSONObject.put(m773(1, true, "\u0000", 1, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES).intern(), this.f946);
                    jSONObject.put(m773(1, false, "\u0000", 1, 125).intern(), this.f947);
                    jSONObject.put(m773(1, false, "\u0000", 1, 120).intern(), this.f948);
                    jSONObject.put(m773(1, false, "\u0000", 1, 121).intern(), this.f949);
                } else {
                    jSONObject.put(m773(1, true, "\u0000", 1, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES).intern(), -1);
                    jSONObject.put(m773(1, false, "\u0000", 1, 125).intern(), -1);
                    jSONObject.put(m773(1, false, "\u0000", 1, 120).intern(), -1);
                    jSONObject.put(m773(1, false, "\u0000", 1, 121).intern(), -1);
                }
            }
        } catch (JSONException e) {
            LogUtils.LogError(m773(4, false, "\ufff9\u0006\ufffe\u0006", 3, 82).intern(), new StringBuilder().append(m773(28, true, "\u0014\u0017\u0017￪ￅ\uffdf\u0013\u0014\u0018\u000fￅ\u0014\u0019ￅ\r\b\u001a\u0014\u0019ￅ\f\u0013\u000e\t\t\u0006ￅ\u0017", 4, 95).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.ap$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    final class AnonymousClass1 extends RelativeLayout {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static byte[] f950;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f951;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static int f952;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static int f953;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static int f954;

        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
        private static int f955;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private /* synthetic */ ap f956;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ ViewGroup f957;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ap$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ap$1;-><clinit>()V");
                safedk_ap$1_clinit_9e4796cc9be081d6d2ebea8d5477e7fb();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ap$1;-><clinit>()V");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(ap apVar, Context context, ViewGroup viewGroup) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ap$1;-><init>(Lcom/soomla/traceback/i/ap;Landroid/content/Context;Landroid/view/ViewGroup;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(apVar, context, viewGroup, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ap$1;-><init>(Lcom/soomla/traceback/i/ap;Landroid/content/Context;Landroid/view/ViewGroup;)V");
        }

        static void safedk_ap$1_clinit_9e4796cc9be081d6d2ebea8d5477e7fb() {
            f954 = 0;
            f955 = 1;
            f952 = 225189800;
            f951 = 99;
            f950 = new byte[]{-73, -71, -93, -75, -99, -83, -74, -55, -112, -79, -102, -78, -57, -108, -73, -85, -97, -81, -47, -45, -117, -95, -85, -86, -84, -88, -80, 39, -41, 36, 13, 37, 26, 115, -37, 30, 16, 35, 42, 33, 16, 44, 16, 37, 68, -97, -4, -98, -69, -16, -13, -39, 27, -57, -17, -40, -16, 5, -54, -18, -11, -20, -37, -9, -37, -16, 15, -59, -23, 57, -100, -17, 51, -104, -19, -25, -22, 23};
            f953 = 860286018;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static String m785(short s, int i, int i2, byte b, int i3) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ap$1;->ˎ(SIIBI)Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.soomla")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ap$1;->ˎ(SIIBI)Ljava/lang/String;");
            String strM784safedk_ap$1__3df0b25d80dbc3a677022bd489789a6f = m784safedk_ap$1__3df0b25d80dbc3a677022bd489789a6f(s, i, i2, b, i3);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ap$1;->ˎ(SIIBI)Ljava/lang/String;");
            return strM784safedk_ap$1__3df0b25d80dbc3a677022bd489789a6f;
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ap$1;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
            if (!DexBridge.isSDKEnabled("com.soomla")) {
                super.onInterceptTouchEvent(motionEvent);
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ap$1;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
            boolean zSafedk_ap$1_onInterceptTouchEvent_f5617bd76ee553f6bebaee3dcd097f51 = safedk_ap$1_onInterceptTouchEvent_f5617bd76ee553f6bebaee3dcd097f51(motionEvent);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ap$1;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
            return zSafedk_ap$1_onInterceptTouchEvent_f5617bd76ee553f6bebaee3dcd097f51;
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled("com.soomla")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private AnonymousClass1(ap p1, Context p2, ViewGroup p3, StartTimeStats p4) {
            super(p2);
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ap$1;-><init>(Lcom/soomla/traceback/i/ap;Landroid/content/Context;Landroid/view/ViewGroup;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/i/ap$1;-><init>(Lcom/soomla/traceback/i/ap;Landroid/content/Context;Landroid/view/ViewGroup;)V")) {
                this.f956 = p1;
                this.f957 = p3;
                super(p2);
            } else {
                this.f956 = p1;
                this.f957 = p3;
            }
        }

        public boolean safedk_ap$1_onInterceptTouchEvent_f5617bd76ee553f6bebaee3dcd097f51(MotionEvent p0) {
            try {
                if (s.m1210().m1229()) {
                    ap.m776(this.f957);
                }
                synchronized (ap.class) {
                    ap.m777(this.f956, Math.round(p0.getRawX()));
                    ap.m771(this.f956, Math.round(p0.getRawY()));
                    ap.m781(this.f956, bt.m1070());
                    ap.m778(this.f956, bt.m1050());
                    if (LogUtils.logDebug && s.m1210().m1218()) {
                        LogUtils.LogDebug(m785((short) 84, -860285935, -225189800, (byte) 0, -100).intern(), new StringBuilder().append(m785((short) -31, -860285945, -225189774, (byte) 0, -100).intern()).append(ap.m780(this.f956)).append(m785((short) -8, -860285974, -225189755, (byte) 0, -100).intern()).append(ap.m770(this.f956)).append(m785((short) -114, -860285977, -225189753, (byte) 0, -100).intern()).toString());
                    }
                }
            } catch (Throwable th) {
                bo.m976(m785((short) 84, -860285935, -225189800, (byte) 0, -100).intern(), m785((short) 22, -860285949, -225189752, (byte) 0, -100).intern(), th, false);
            }
            return super.onInterceptTouchEvent(p0);
        }

        /* JADX INFO: renamed from: safedk_ap$1_ˎ_3df0b25d80dbc3a677022bd489789a6f, reason: contains not printable characters */
        private static String m784safedk_ap$1__3df0b25d80dbc3a677022bd489789a6f(short p0, int p1, int p2, byte p3, int p4) {
            boolean z;
            int i;
            int i2;
            int i3;
            int i4;
            short[] sArr = null;
            StringBuilder sb = new StringBuilder();
            int i5 = f951 + p4;
            if (i5 == -1) {
                int i6 = f954 + 105;
                f955 = i6 % 128;
                z = i6 % 2 == 0 ? true : true;
            } else {
                z = false;
            }
            if (z) {
                i = f950 != null ? (byte) (f950[f952 + p2] + f951) : (short) (sArr[f952 + p2] + f951);
            } else {
                i = i5;
            }
            switch (i > 0 ? (char) 0 : 'V') {
                case 'V':
                    break;
                default:
                    int i7 = f954 + 125;
                    f955 = i7 % 128;
                    if (i7 % 2 == 0) {
                    }
                    int i8 = f952 + ((p2 + i) - 2);
                    switch (z ? 'Y' : 'F') {
                        case 'Y':
                            i2 = 1;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    int i9 = i2 + i8;
                    char c = (char) (f953 + p1);
                    sb.append(c);
                    int i10 = f954 + 121;
                    f955 = i10 % 128;
                    if (i10 % 2 == 0) {
                    }
                    int i11 = i9;
                    int i12 = 1;
                    while (i12 < i) {
                        switch (f950 != null ? (char) 1 : (char) 0) {
                            case 1:
                                i3 = i11 - 1;
                                i4 = (byte) (f950[i11] + p0);
                                break;
                            default:
                                i3 = i11 - 1;
                                i4 = (short) (sArr[i11] + p0);
                                break;
                        }
                        c = (char) (c + (i4 ^ p3));
                        sb.append(c);
                        i12++;
                        i11 = i3;
                    }
                    break;
            }
            return sb.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b A[Catch: Throwable -> 0x0049, TRY_LEAVE, TryCatch #0 {Throwable -> 0x0049, blocks: (B:4:0x0010, B:13:0x0025, B:15:0x002b, B:7:0x0019, B:10:0x0020), top: B:32:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0045 A[SYNTHETIC] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x002b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m774(android.view.ViewGroup r7) {
        /*
            r3 = 22
            r1 = 1
            r0 = 0
            int r2 = com.soomla.traceback.i.ap.f942
            int r2 = r2 + 65
            int r4 = r2 % 128
            com.soomla.traceback.i.ap.f944 = r4
            int r2 = r2 % 2
            if (r2 != 0) goto L19
            int r2 = r7.getChildCount()     // Catch: java.lang.Throwable -> L49
            r4 = 0
            int r4 = r4.length     // Catch: java.lang.Throwable -> L49
            if (r2 != 0) goto L24
        L18:
            return r0
        L19:
            int r2 = r7.getChildCount()     // Catch: java.lang.Throwable -> L49
            if (r2 != 0) goto L7e
            r2 = r3
        L20:
            switch(r2) {
                case 80: goto L24;
                default: goto L23;
            }     // Catch: java.lang.Throwable -> L49
        L23:
            goto L18
        L24:
            r4 = r0
        L25:
            int r2 = r7.getChildCount()     // Catch: java.lang.Throwable -> L49
            if (r4 >= r2) goto L47
            android.view.View r2 = r7.getChildAt(r4)     // Catch: java.lang.Throwable -> L49
            boolean r2 = r2 instanceof android.widget.TextView     // Catch: java.lang.Throwable -> L49
            if (r2 != 0) goto L7c
            r2 = r1
        L34:
            switch(r2) {
                case 1: goto L6e;
                default: goto L37;
            }
        L37:
            int r2 = r4 + 1
            int r4 = com.soomla.traceback.i.ap.f944
            int r4 = r4 + 83
            int r5 = r4 % 128
            com.soomla.traceback.i.ap.f942 = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L6c
            r4 = r2
            goto L25
        L47:
            r0 = r1
            goto L18
        L49:
            r2 = move-exception
            r2 = 26
            java.lang.String r4 = "\u0017\u0016\f\uffef\u000b\u0006\u0018\u0012\ufff7\u000f\u0004\u0005\u0012\u000f￪ￃ￤\uffef\ufff0\ufff2\ufff2\ufff6\u0015\b\u0011\b"
            r5 = 97
            java.lang.String r2 = m773(r2, r1, r4, r3, r5)
            java.lang.String r2 = r2.intern()
            r3 = 51
            java.lang.String r4 = "\u0018\u0005\ufff4\uffc0\u0019\f\u000e\u000f\uffc0\u0013\u000e\t\u0001\u0014\u000e\u000f\u0003\uffc0\u0010\u0015\u000f\u0012\uffe7\u0017\u0005\t\ufff6\uffc0\u0006\t\uffc0\u0007\u000e\t\u000b\u0003\u0005\b\u0003\uffc0\u0012\u000f\u0012\u0012￥\u0013\u0017\u0005\t\ufff6\u0014"
            r5 = 45
            r6 = 100
            java.lang.String r1 = m773(r3, r1, r4, r5, r6)
            java.lang.String r1 = r1.intern()
            com.soomla.traceback.LogUtils.LogError(r2, r1)
            goto L18
        L6c:
            r4 = r2
            goto L25
        L6e:
            int r1 = com.soomla.traceback.i.ap.f944
            int r1 = r1 + 87
            int r2 = r1 % 128
            com.soomla.traceback.i.ap.f942 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L7a
        L7a:
        L7b:
            goto L18
        L7c:
            r2 = r0
            goto L34
        L7e:
            r2 = 80
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ap.m774(android.view.ViewGroup):boolean");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ ViewGroup m775(ViewGroup viewGroup, ViewGroup viewGroup2) {
        int i = f944 + 65;
        f942 = i % 128;
        if (i % 2 != 0) {
        }
        if (viewGroup2 == null) {
            int i2 = f944 + 27;
            f942 = i2 % 128;
            switch (i2 % 2 != 0 ? '0' : '8') {
                case '0':
                    int i3 = 94 / 0;
                    return viewGroup;
                default:
                    return viewGroup;
            }
        }
        ViewGroup viewGroup3 = viewGroup2;
        ViewGroup viewGroup4 = viewGroup2;
        while (true) {
            switch (viewGroup4 != null ? '2' : '>') {
                case '>':
                    break;
                default:
                    int i4 = f944 + 109;
                    f942 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    ViewParent parent = viewGroup4.getParent();
                    switch (parent == viewGroup ? (char) 1 : (char) 0) {
                        case 0:
                            switch (parent instanceof ViewGroup ? (char) 0 : (char) 1) {
                                case 1:
                                    break;
                                default:
                                    viewGroup3 = viewGroup4;
                                    viewGroup4 = (ViewGroup) parent;
                                    break;
                            }
                            break;
                        default:
                            switch (viewGroup3 != viewGroup4 ? '/' : ')') {
                                case '/':
                                    return viewGroup3;
                            }
                    }
                    break;
            }
        }
        return viewGroup4;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ View.OnLayoutChangeListener m772(ap apVar, final ViewGroup viewGroup) {
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.soomla.traceback.i.ap.5

            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static long f965;

            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static int f966;

            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            private static int f967;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ap$5;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ap$5;-><clinit>()V");
                    safedk_ap$5_clinit_b45c77cbae313c440f1f59791d892259();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ap$5;-><clinit>()V");
                }
            }

            static void safedk_ap$5_clinit_b45c77cbae313c440f1f59791d892259() {
                f966 = 0;
                f967 = 1;
                f965 = -4026405863185996356L;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = f966 + 17;
                f967 = i9 % 128;
                if (i9 % 2 == 0) {
                }
                try {
                    ap.m779(ap.this, viewGroup, this);
                    int i10 = f966 + 95;
                    f967 = i10 % 128;
                    switch (i10 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            break;
                        default:
                            int i11 = 54 / 0;
                            break;
                    }
                } catch (Throwable th) {
                    bo.m976(m786((char) 20810, "ꖼ䌿唳젟", "䱷孏\udd73䦨䘱舺\uee56័\ue12d濅薷\ueb00\ue05bﯵÊ렉텮᎖쮦\ue7c9甼䅂㝟\uea23嗼뚂", 0, "蝼⻨䪷⅑").intern(), m786((char) 0, "ꖼ䌿唳젟", "騊쒴\ued34⯞芙ꘔ鳞곇㶂⸫旣\u177f嘥ޗ髋隙叢\ue362샜⏬埦吞ᕴ", 47677686, "\uf61a힀Ă᧒").intern(), th, false);
                }
            }

            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static String m786(char c, String str, String str2, int i, String str3) {
                char[] charArray;
                char[] charArray2;
                int i2 = f966 + 9;
                f967 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                switch (str3 != null ? (char) 7 : '5') {
                    case '5':
                        charArray = str3;
                        break;
                    default:
                        int i3 = f966 + 107;
                        f967 = i3 % 128;
                        if (i3 % 2 == 0) {
                            charArray = str3.toCharArray();
                            Object obj = null;
                            super.hashCode();
                        } else {
                            charArray = str3.toCharArray();
                        }
                        break;
                }
                char[] cArr = charArray;
                char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
                switch (str != null ? (char) 0 : (char) 1) {
                    case 1:
                        charArray2 = str;
                        break;
                    default:
                        charArray2 = str.toCharArray();
                        break;
                }
                char[] cArr2 = (char[]) cArr.clone();
                char[] cArr3 = (char[]) charArray2.clone();
                cArr2[0] = (char) (cArr2[0] ^ c);
                cArr3[2] = (char) (cArr3[2] + ((char) i));
                int length = charArray3.length;
                char[] cArr4 = new char[length];
                for (int i4 = 0; i4 < length; i4++) {
                    a.m575(cArr2, cArr3, i4);
                    cArr4[i4] = (char) (((long) (charArray3[i4] ^ cArr2[(i4 + 3) % 4])) ^ f965);
                }
                return new String(cArr4);
            }
        };
        int i = f944 + 25;
        f942 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                Object obj = null;
                super.hashCode();
            case 1:
                return onLayoutChangeListener;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (r0 != false) goto L6;
     */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void m779(com.soomla.traceback.i.ap r6, final android.view.ViewGroup r7, final android.view.View.OnLayoutChangeListener r8) {
        /*
            r5 = 0
            r2 = 1
            r1 = 0
            r4 = 160766228(0x9951914, float:3.589403E-33)
            int r0 = com.soomla.traceback.i.ap.f944
            int r0 = r0 + 33
            int r3 = r0 % 128
            com.soomla.traceback.i.ap.f942 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L38
            com.soomla.traceback.i.s r0 = com.soomla.traceback.i.s.m1210()
            boolean r0 = r0.m1229()
            super.hashCode()
            if (r0 == 0) goto L48
        L1f:
            if (r7 == 0) goto L36
            int r0 = com.soomla.traceback.i.ap.f942
            int r0 = r0 + 59
            int r3 = r0 % 128
            com.soomla.traceback.i.ap.f944 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L2d
        L2d:
            android.view.View r0 = r7.findViewById(r4)
            if (r0 == 0) goto La6
        L33:
            switch(r2) {
                case 1: goto L97;
                default: goto L37;
            }
        L36:
        L37:
            return
        L38:
            com.soomla.traceback.i.s r0 = com.soomla.traceback.i.s.m1210()
            boolean r0 = r0.m1229()
            if (r0 == 0) goto Laa
            r0 = 50
        L44:
            switch(r0) {
                case 67: goto L48;
                default: goto L47;
            }
        L47:
            goto L1f
        L48:
            if (r7 == 0) goto L37
            android.view.View r0 = r7.findViewById(r4)
            if (r0 != 0) goto La8
            r0 = r1
        L51:
            switch(r0) {
                case 0: goto L55;
                default: goto L54;
            }
        L54:
            goto L37
        L55:
            int r0 = com.soomla.traceback.i.ap.f944
            int r0 = r0 + 77
            int r1 = r0 % 128
            com.soomla.traceback.i.ap.f942 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto Lad
            r0 = 99
        L63:
            switch(r0) {
                case 54: goto L9f;
                default: goto L66;
            }
        L66:
            boolean r0 = m774(r7)
            super.hashCode()
            if (r0 != 0) goto L37
        L6f:
            com.soomla.traceback.i.ap$1 r0 = new com.soomla.traceback.i.ap$1
            android.content.Context r1 = r7.getContext()
            r0.<init>(r6, r1, r7)
            r0.setId(r4)
            com.soomla.traceback.i.ap$3 r1 = new com.soomla.traceback.i.ap$3
            r1.<init>()
            r1.run()     // Catch: java.lang.Exception -> L84
            goto L37
        L84:
            r0 = move-exception
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r0.<init>(r2)
            com.soomla.traceback.i.ap$4 r2 = new com.soomla.traceback.i.ap$4
            r2.<init>()
            r0.post(r2)
            goto L37
        L97:
            android.view.View r0 = r7.findViewById(r4)
            r7.removeView(r0)
            goto L36
        L9f:
            boolean r0 = m774(r7)
            if (r0 == 0) goto L6f
            goto L37
        La6:
            r2 = r1
            goto L33
        La8:
            r0 = r2
            goto L51
        Laa:
            r0 = 67
            goto L44
        Lad:
            r0 = 54
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.ap.m779(com.soomla.traceback.i.ap, android.view.ViewGroup, android.view.View$OnLayoutChangeListener):void");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m776(ViewGroup viewGroup) {
        int i = f944 + 61;
        f942 = i % 128;
        if (i % 2 == 0) {
            switch (viewGroup != null ? (char) 26 : '2') {
            }
        }
        Object[] objArr = null;
        int length = objArr.length;
        switch (viewGroup != null ? (char) 1 : (char) 0) {
        }
        if (viewGroup.findViewById(160766228) != null) {
            int i2 = f942 + 49;
            f944 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            viewGroup.removeView(viewGroup.findViewById(160766228));
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m773(int i, boolean z, String str, int i2, int i3) {
        char[] charArray;
        char[] cArr;
        if (str != null) {
            int i4 = f944 + 19;
            f942 = i4 % 128;
            if (i4 % 2 != 0) {
                charArray = str.toCharArray();
                int i5 = 46 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        char[] cArr3 = new char[i];
        int i6 = 0;
        while (true) {
            switch (i6 < i ? (char) 30 : (char) 31) {
                case 31:
                    switch (i2 > 0 ? (char) 30 : (char) 3) {
                        case 30:
                            char[] cArr4 = new char[i];
                            System.arraycopy(cArr3, 0, cArr4, 0, i);
                            System.arraycopy(cArr4, 0, cArr3, i - i2, i2);
                            System.arraycopy(cArr4, i2, cArr3, 0, i - i2);
                            break;
                    }
                    switch (z ? ']' : '%') {
                        case '%':
                            cArr = cArr3;
                            break;
                        default:
                            int i7 = f942 + 41;
                            f944 = i7 % 128;
                            cArr = i7 % 2 == 0 ? new char[i] : new char[i];
                            for (int i8 = 0; i8 < i; i8++) {
                                cArr[i8] = cArr3[(i - i8) - 1];
                            }
                            break;
                    }
                    return new String(cArr);
                default:
                    cArr3[i6] = (char) (cArr2[i6] + i3);
                    cArr3[i6] = (char) (cArr3[i6] - f943);
                    i6++;
                    break;
            }
        }
    }
}
