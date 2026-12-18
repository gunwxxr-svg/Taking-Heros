package com.soomla.traceback.i;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.i.av.AnonymousClass2;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends aw {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f998;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f999;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f1000;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String f1001;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Class f1002;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private WeakHashMap<View, Boolean> f1003;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/at;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/at;-><clinit>()V");
            safedk_at_clinit_1b4d5da137492edc7ffea665b41b9e5b();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/at;-><clinit>()V");
        }
    }

    static void safedk_at_clinit_1b4d5da137492edc7ffea665b41b9e5b() {
        f1000 = 0;
        f998 = 1;
        f999 = -589697303;
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˏ */
    protected final void mo807(JSONObject jSONObject, WebView webView) {
        int i = f998 + 19;
        f1000 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ WebView m813(at atVar, View view) {
        int i = f998 + 79;
        f1000 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                WebView webViewM815 = atVar.m815(view);
                Object[] objArr = null;
                int length = objArr.length;
                return webViewM815;
            default:
                return atVar.m815(view);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ Class m814(at atVar) {
        int i = f1000 + 43;
        f998 = i % 128;
        if (i % 2 == 0) {
        }
        Class cls = atVar.f1002;
        int i2 = f1000 + 81;
        f998 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return cls;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ View m817(at atVar, View view, Class cls) {
        int i = f998 + 85;
        f1000 = i % 128;
        if (i % 2 != 0) {
        }
        View viewM816 = atVar.m816(view, cls);
        int i2 = f1000 + 17;
        f998 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 86 / 0;
            default:
                return viewM816;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ WeakHashMap m819(at atVar) {
        WeakHashMap<View, Boolean> weakHashMap;
        Object obj = null;
        int i = f1000 + 9;
        f998 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                weakHashMap = atVar.f1003;
                break;
            default:
                weakHashMap = atVar.f1003;
                super.hashCode();
                break;
        }
        int i2 = f998 + 13;
        f1000 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                super.hashCode();
            default:
                return weakHashMap;
        }
    }

    public at(Context context, av avVar, af afVar, String str, String str2) {
        super(context, afVar, str2);
        this.f1003 = new WeakHashMap<>();
        try {
            this.f1002 = Class.forName(str);
            new Handler(Looper.getMainLooper()).post(avVar.new AnonymousClass2(new av.d() { // from class: com.soomla.traceback.i.at.2
                @Override // com.soomla.traceback.i.av.d
                /* JADX INFO: renamed from: ॱ */
                public final void mo727(View view) {
                    View viewM817 = at.m817(at.this, view, at.m814(at.this));
                    if (viewM817 != null && !at.m819(at.this).containsKey(viewM817)) {
                        at.m819(at.this).put(viewM817, Boolean.TRUE);
                        at.m820(at.this, viewM817);
                    }
                }

                @Override // com.soomla.traceback.i.av.d
                /* JADX INFO: renamed from: ˏ */
                public final void mo726(View view) {
                    View viewM817 = at.m817(at.this, view, at.m814(at.this));
                    if (viewM817 != null && at.m819(at.this).remove(viewM817) != null) {
                        at.m818(at.this, view);
                    }
                }
            }));
        } catch (ClassNotFoundException e) {
            LogUtils.LogDebug(m821((char) 16166, "\u0000\u0000\u0000\u0000", "湻犗钭䟸뇕즧恆☍ꦓ\uf068⨃\ue820\u05cb\uf79c⧔赐쏯路儶\uf2acᙧ\ueb7d⾒ꢝ謒외靣咦", 0, "赎ᶚ☟ꬿ").intern(), new StringBuilder().append(m821((char) 49167, "\u0000\u0000\u0000\u0000", "荦菠ॶ\uec93늵ょꄝ乒\uea50⒌룎퐪卙먗括ᮼⷿ휿\udd20郱㾥㥿줊䮗Ꮵ걠泎懤,\u2067\u0cd4", 528064873, "椐禡༟\ue4c0").intern()).append(str).append(m821((char) 4908, "\u0000\u0000\u0000\u0000", "봽饝", 0, "\uea0d\uf00bⲶ쐓").intern()).append(e.getLocalizedMessage()).toString());
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m822(String str, boolean z, boolean z2, List<String> list, String str2, boolean z3, boolean z4, List<String> list2) {
        int i = f998 + 79;
        f1000 = i % 128;
        if (i % 2 != 0) {
        }
        super.m860(str, z, z2, list, list2, z3, z4, null, false);
        this.f1001 = str2;
        int i2 = f1000 + 79;
        f998 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e A[LOOP:0: B:7:0x0016->B:23:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x004e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private android.view.View m816(android.view.View r7, java.lang.Class r8) {
        /*
            r6 = this;
            r4 = 0
            r1 = 1
            r2 = 0
            boolean r0 = r7 instanceof android.view.ViewGroup
            if (r0 == 0) goto L51
            int r0 = com.soomla.traceback.i.at.f1000
            int r0 = r0 + 125
            int r3 = r0 % 128
            com.soomla.traceback.i.at.f998 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L38
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            r0 = r1
        L16:
            int r3 = r7.getChildCount()
            if (r0 >= r3) goto L51
            android.view.View r3 = r7.getChildAt(r0)
            java.lang.Class r5 = r3.getClass()
            boolean r5 = r8.isAssignableFrom(r5)
            if (r5 == 0) goto L58
            r5 = 10
        L2c:
            switch(r5) {
                case 10: goto L3c;
                default: goto L2f;
            }
        L2f:
            android.view.View r3 = r6.m816(r3, r8)
            if (r3 == 0) goto L4e
        L36:
            r0 = r3
        L37:
            return r0
        L38:
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            r0 = r2
            goto L16
        L3c:
            int r0 = com.soomla.traceback.i.at.f1000
            int r0 = r0 + 29
            int r5 = r0 % 128
            com.soomla.traceback.i.at.f998 = r5
            int r0 = r0 % 2
            if (r0 != 0) goto L56
        L48:
            switch(r1) {
                case 1: goto L53;
                default: goto L4b;
            }
        L4b:
            r0 = r3
        L4c:
            goto L37
        L4e:
            int r0 = r0 + 1
            goto L16
        L51:
            r0 = r4
            goto L37
        L53:
            int r0 = r4.length
            r0 = r3
            goto L4c
        L56:
            r1 = r2
            goto L48
        L58:
            r5 = 83
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.at.m816(android.view.View, java.lang.Class):android.view.View");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private WebView m815(View view) {
        List listM1019;
        int i = f998 + 25;
        f1000 = i % 128;
        switch (i % 2 != 0 ? '<' : 'T') {
            case 'T':
                listM1019 = bs.m1019(view, WebView.class, this.f1001, true, false, null);
                switch (listM1019 != null ? (char) 0 : (char) 1) {
                    case 1:
                        return null;
                }
            default:
                listM1019 = bs.m1019(view, WebView.class, this.f1001, true, false, null);
                switch (listM1019 != null ? (char) 6 : '6') {
                    case '6':
                        return null;
                }
        }
        int i2 = f998 + 55;
        f1000 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 68 / 0;
            if (listM1019.size() <= 0) {
                return null;
            }
        } else if (listM1019.size() <= 0) {
            return null;
        }
        return (WebView) listM1019.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˏ */
    protected final void mo805(WebView webView) {
        int i;
        int i2 = f1000 + 105;
        f998 = i2 % 128;
        switch (i2 % 2 == 0 ? 'c' : (char) 23) {
            case 'c':
                int i3 = 97 / 0;
                if (m864()) {
                    i = f1000 + 81;
                    f998 = i % 128;
                    if (i % 2 == 0) {
                    }
                    super.mo805(webView);
                }
                break;
            default:
                if (m864()) {
                    i = f1000 + 81;
                    f998 = i % 128;
                    if (i % 2 == 0) {
                    }
                    super.mo805(webView);
                }
                break;
        }
        int i4 = f1000 + 77;
        f998 = i4 % 128;
        switch (i4 % 2 == 0 ? '<' : '(') {
            case '(':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˎ */
    protected final boolean mo802() {
        boolean zIsEmpty;
        int i = f998 + 13;
        f1000 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                zIsEmpty = this.f1003.isEmpty();
                break;
            default:
                zIsEmpty = this.f1003.isEmpty();
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1000 + 25;
        f998 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return zIsEmpty;
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˋ */
    protected final boolean mo800() {
        int i = f1000 + 89;
        f998 = i % 128;
        if (i % 2 == 0) {
        }
        int i2 = f998 + 27;
        f1000 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return false;
    }

    @Override // com.soomla.traceback.i.aw
    /* JADX INFO: renamed from: ˏ */
    protected final String mo803(String str) {
        int i = f998 + 83;
        f1000 = i % 128;
        if (i % 2 != 0) {
        }
        String str2 = m855(str);
        int i2 = f1000 + 89;
        f998 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:6:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x0028  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
    
        if (r3.m854() == false) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void m820(com.soomla.traceback.i.at r3, final android.view.View r4) {
        /*
            r2 = 0
            int r0 = com.soomla.traceback.i.at.f1000
            int r0 = r0 + 83
            int r1 = r0 % 128
            com.soomla.traceback.i.at.f998 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L5a
            r3.m856()
            int r0 = r4.hashCode()
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r3.m859(r0)
            boolean r0 = r3.m864()
            int r1 = r2.length
            if (r0 != 0) goto L6e
        L22:
            boolean r0 = r3.m853()
            if (r0 != 0) goto L6e
            int r0 = com.soomla.traceback.i.at.f998
            int r0 = r0 + 53
            int r1 = r0 % 128
            com.soomla.traceback.i.at.f1000 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L80
            boolean r0 = r3.m854()
            r1 = 12
            int r1 = r1 / 0
            if (r0 != 0) goto L9f
            r0 = 89
        L40:
            switch(r0) {
                case 59: goto L6e;
                default: goto L43;
            }
        L43:
            int r0 = com.soomla.traceback.i.at.f1000
            int r0 = r0 + 51
            int r1 = r0 % 128
            com.soomla.traceback.i.at.f998 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto La2
            r0 = 0
        L50:
            switch(r0) {
                case 1: goto L87;
                default: goto L53;
            }
        L53:
            r3.mo806(r2, r4)
            super.hashCode()
        L59:
            return
        L5a:
            r3.m856()
            int r0 = r4.hashCode()
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r3.m859(r0)
            boolean r0 = r3.m864()
            if (r0 == 0) goto L22
        L6e:
            android.webkit.WebView r0 = r3.m815(r4)
            if (r0 != 0) goto L8b
            com.soomla.traceback.i.at$1 r0 = new com.soomla.traceback.i.at$1
            r0.<init>()
            r4.addOnLayoutChangeListener(r0)
            r3.mo806(r2, r4)
            goto L59
        L80:
            boolean r0 = r3.m854()
            if (r0 != 0) goto L6e
            goto L43
        L87:
            r3.mo806(r2, r4)
            goto L59
        L8b:
            r3.m857(r0)
            r3.mo806(r0, r4)
            int r0 = com.soomla.traceback.i.at.f998
            int r0 = r0 + 89
            int r1 = r0 % 128
            com.soomla.traceback.i.at.f1000 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L9d
        L9d:
        L9e:
            goto L59
        L9f:
            r0 = 59
            goto L40
        La2:
            r0 = 1
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.at.m820(com.soomla.traceback.i.at, android.view.View):void");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m818(at atVar, View view) {
        int i = f998 + 87;
        f1000 = i % 128;
        switch (i % 2 != 0 ? 'F' : '7') {
            case '7':
                atVar.mo809(atVar.m862(), view);
                break;
            default:
                atVar.mo809(atVar.m862(), view);
                int i2 = 11 / 0;
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0071. Please report as an issue. */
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
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static java.lang.String m821(char r10, java.lang.String r11, java.lang.String r12, int r13, java.lang.String r14) {
        /*
            r3 = 0
            if (r14 == 0) goto L81
            r0 = r3
        L4:
            switch(r0) {
                case 0: goto L5f;
                default: goto L7;
            }
        L7:
            r0 = r14
        L8:
            r1 = r0
            char[] r1 = (char[]) r1
            if (r12 == 0) goto L75
            int r0 = com.soomla.traceback.i.at.f1000
            int r0 = r0 + 91
            int r2 = r0 % 128
            com.soomla.traceback.i.at.f998 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L19
        L19:
            char[] r0 = r12.toCharArray()
        L1d:
            r2 = r0
            char[] r2 = (char[]) r2
            if (r11 == 0) goto L77
            char[] r0 = r11.toCharArray()
        L26:
            char[] r0 = (char[]) r0
            java.lang.Object r1 = r1.clone()
            char[] r1 = (char[]) r1
            java.lang.Object r0 = r0.clone()
            char[] r0 = (char[]) r0
            char r4 = r1[r3]
            r4 = r4 ^ r10
            char r4 = (char) r4
            r1[r3] = r4
            r4 = 2
            char r5 = r0[r4]
            char r6 = (char) r13
            int r5 = r5 + r6
            char r5 = (char) r5
            r0[r4] = r5
            int r4 = r2.length
            char[] r5 = new char[r4]
        L45:
            if (r3 >= r4) goto L79
            com.soomla.traceback.i.a.m575(r1, r0, r3)
            char r6 = r2[r3]
            int r7 = r3 + 3
            int r7 = r7 % 4
            char r7 = r1[r7]
            r6 = r6 ^ r7
            long r6 = (long) r6
            int r8 = com.soomla.traceback.i.at.f999
            long r8 = (long) r8
            long r6 = r6 ^ r8
            int r6 = (int) r6
            char r6 = (char) r6
            r5[r3] = r6
            int r3 = r3 + 1
            goto L45
        L5f:
            char[] r0 = r14.toCharArray()
            int r1 = com.soomla.traceback.i.at.f1000
            int r1 = r1 + 77
            int r2 = r1 % 128
            com.soomla.traceback.i.at.f998 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L7f
            r1 = 10
        L71:
            switch(r1) {
                case 10: goto L8;
                default: goto L74;
            }
        L74:
            goto L8
        L75:
            r0 = r12
            goto L1d
        L77:
            r0 = r11
            goto L26
        L79:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r5)
            return r0
        L7f:
            r1 = 7
            goto L71
        L81:
            r0 = 1
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.at.m821(char, java.lang.String, java.lang.String, int, java.lang.String):java.lang.String");
    }
}
