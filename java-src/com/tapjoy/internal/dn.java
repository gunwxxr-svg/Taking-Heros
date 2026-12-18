package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dn {
    public static final dn c = null;
    public static final dn d = null;
    public static final dn e = null;
    public static final dn f = null;
    public static final dn g = null;
    public static final dn h = null;
    public static final dn i = null;
    public static final dn j = null;
    public static final dn k = null;
    public static final dn l = null;
    public static final dn m = null;
    public static final dn n = null;
    public static final dn o = null;
    public static final dn p = null;
    public static final dn q = null;
    final Class a;
    dn b;
    private final dk r;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dn;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/dn;-><clinit>()V");
            safedk_dn_clinit_6ca4352d401a3b78cc4ddd5f1eebc403();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/dn;-><clinit>()V");
        }
    }

    public abstract int a(Object obj);

    public abstract Object a(Cdo cdo);

    public abstract void a(dp dpVar, Object obj);

    public dn(dk dkVar, Class cls) {
        this.r = dkVar;
        this.a = cls;
    }

    public int a(int i2, Object obj) {
        int iA = a(obj);
        if (this.r == dk.c) {
            iA += dp.a(iA);
        }
        return iA + dp.a(dp.a(i2, dk.a));
    }

    public void a(dp dpVar, int i2, Object obj) {
        dpVar.c(dp.a(i2, this.r));
        if (this.r == dk.c) {
            dpVar.c(a(obj));
        }
        a(dpVar, obj);
    }

    private void a(hu huVar, Object obj) {
        dm.a(obj, "value == null");
        dm.a(huVar, "sink == null");
        a(new dp(huVar), obj);
    }

    public final byte[] b(Object obj) {
        dm.a(obj, "value == null");
        ht htVar = new ht();
        try {
            a(htVar, obj);
            return htVar.g();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final void a(OutputStream outputStream, Object obj) {
        dm.a(obj, "value == null");
        dm.a(outputStream, "stream == null");
        hu huVarA = hx.a(hx.a(outputStream));
        a(huVarA, obj);
        huVarA.a();
    }

    public final Object a(byte[] bArr) {
        dm.a(bArr, "bytes == null");
        ht htVar = new ht();
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return a((hv) htVar.a(bArr, 0, bArr.length));
    }

    public final Object a(InputStream inputStream) {
        dm.a(inputStream, "stream == null");
        return a(hx.a(hx.a(inputStream)));
    }

    private Object a(hv hvVar) {
        dm.a(hvVar, "source == null");
        return a(new Cdo(hvVar));
    }

    public static String c(Object obj) {
        return obj.toString();
    }

    static void safedk_dn_clinit_6ca4352d401a3b78cc4ddd5f1eebc403() {
        c = new dn(dk.a, Boolean.class) { // from class: com.tapjoy.internal.dn.1
            @Override // com.tapjoy.internal.dn
            public final /* bridge */ /* synthetic */ int a(Object obj) {
                return 1;
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.c(((Boolean) obj).booleanValue() ? 1 : 0);
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) throws IOException {
                int iD = cdo.d();
                if (iD == 0) {
                    return Boolean.FALSE;
                }
                if (iD == 1) {
                    return Boolean.TRUE;
                }
                throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(iD)));
            }
        };
        d = new dn(dk.a, Integer.class) { // from class: com.tapjoy.internal.dn.7
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue >= 0) {
                    return dp.a(iIntValue);
                }
                return 10;
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue >= 0) {
                    dpVar.c(iIntValue);
                } else {
                    dpVar.c(iIntValue);
                }
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Integer.valueOf(cdo.d());
            }
        };
        e = new dn(dk.a, Integer.class) { // from class: com.tapjoy.internal.dn.8
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                return dp.a(((Integer) obj).intValue());
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.c(((Integer) obj).intValue());
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Integer.valueOf(cdo.d());
            }
        };
        f = new dn(dk.a, Integer.class) { // from class: com.tapjoy.internal.dn.9
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                return dp.a(dp.b(((Integer) obj).intValue()));
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.c(dp.b(((Integer) obj).intValue()));
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                int iD = cdo.d();
                return Integer.valueOf((-(iD & 1)) ^ (iD >>> 1));
            }
        };
        dn dnVar = new dn(dk.d, Integer.class) { // from class: com.tapjoy.internal.dn.10
            @Override // com.tapjoy.internal.dn
            public final /* bridge */ /* synthetic */ int a(Object obj) {
                return 4;
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.d(((Integer) obj).intValue());
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Integer.valueOf(cdo.f());
            }
        };
        g = dnVar;
        h = dnVar;
        i = new dn(dk.a, Long.class) { // from class: com.tapjoy.internal.dn.11
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                return dp.a(((Long) obj).longValue());
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.c(((Long) obj).longValue());
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Long.valueOf(cdo.e());
            }
        };
        j = new dn(dk.a, Long.class) { // from class: com.tapjoy.internal.dn.12
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                return dp.a(((Long) obj).longValue());
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.c(((Long) obj).longValue());
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Long.valueOf(cdo.e());
            }
        };
        k = new dn(dk.a, Long.class) { // from class: com.tapjoy.internal.dn.13
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                return dp.a(dp.b(((Long) obj).longValue()));
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.c(dp.b(((Long) obj).longValue()));
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                long jE = cdo.e();
                return Long.valueOf((-(jE & 1)) ^ (jE >>> 1));
            }
        };
        dn dnVar2 = new dn(dk.b, Long.class) { // from class: com.tapjoy.internal.dn.14
            @Override // com.tapjoy.internal.dn
            public final /* bridge */ /* synthetic */ int a(Object obj) {
                return 8;
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.d(((Long) obj).longValue());
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Long.valueOf(cdo.g());
            }
        };
        l = dnVar2;
        m = dnVar2;
        n = new dn(dk.d, Float.class) { // from class: com.tapjoy.internal.dn.2
            @Override // com.tapjoy.internal.dn
            public final /* bridge */ /* synthetic */ int a(Object obj) {
                return 4;
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.d(Float.floatToIntBits(((Float) obj).floatValue()));
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Float.valueOf(Float.intBitsToFloat(cdo.f()));
            }
        };
        o = new dn(dk.b, Double.class) { // from class: com.tapjoy.internal.dn.3
            @Override // com.tapjoy.internal.dn
            public final /* bridge */ /* synthetic */ int a(Object obj) {
                return 8;
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.d(Double.doubleToLongBits(((Double) obj).doubleValue()));
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Double.valueOf(Double.longBitsToDouble(cdo.g()));
            }
        };
        p = new dn(dk.c, String.class) { // from class: com.tapjoy.internal.dn.4
            /* JADX WARN: Code duplicated, block: B:23:0x004b  */
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                int i2;
                String str = (String) obj;
                int length = str.length();
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    char cCharAt = str.charAt(i3);
                    if (cCharAt >= 128) {
                        if (cCharAt < 2048) {
                            i2 = i4 + 2;
                        } else if (cCharAt < 55296 || cCharAt > 57343) {
                            i2 = i4 + 3;
                        } else if (cCharAt <= 56319 && i3 + 1 < length && str.charAt(i3 + 1) >= 56320 && str.charAt(i3 + 1) <= 57343) {
                            i2 = i4 + 4;
                            i3++;
                        } else {
                            i2 = i4 + 1;
                        }
                    } else {
                        i2 = i4 + 1;
                    }
                    i3++;
                    i4 = i2;
                }
                return i4;
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.a.b((String) obj);
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return cdo.a.c(cdo.h());
            }
        };
        q = new dn(dk.c, hw.class) { // from class: com.tapjoy.internal.dn.5
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                return ((hw) obj).c();
            }

            @Override // com.tapjoy.internal.dn
            public final /* bridge */ /* synthetic */ void a(dp dpVar, Object obj) {
                dpVar.a((hw) obj);
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return cdo.a.b(cdo.h());
            }
        };
    }

    public final dn a() {
        dn dnVar = this.b;
        if (dnVar != null) {
            return dnVar;
        }
        dn dnVar2 = new dn(this.r, List.class) { // from class: com.tapjoy.internal.dn.6
            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(int i2, Object obj) {
                List list = (List) obj;
                int size = list.size();
                int i3 = 0;
                int i4 = 0;
                while (i3 < size) {
                    int iA = dn.this.a(i2, list.get(i3)) + i4;
                    i3++;
                    i4 = iA;
                }
                return i4;
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, int i2, Object obj) {
                List list = (List) obj;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    dn.this.a(dpVar, i2, list.get(i3));
                }
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ Object a(Cdo cdo) {
                return Collections.singletonList(dn.this.a(cdo));
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ void a(dp dpVar, Object obj) {
                throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
            }

            @Override // com.tapjoy.internal.dn
            public final /* synthetic */ int a(Object obj) {
                throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
            }
        };
        this.b = dnVar2;
        return dnVar2;
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class a extends IllegalArgumentException {
        public final int a;

        /* JADX WARN: Illegal instructions before constructor call */
        a(int i, Class cls) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dn$a;-><init>(ILjava/lang/Class;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(i, cls, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/dn$a;-><init>(ILjava/lang/Class;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(int p1, Class p2, StartTimeStats p3) {
            super("SafeDK: SDK com.tapjoy has been disabled");
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dn$a;-><init>(ILjava/lang/Class;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/dn$a;-><init>(ILjava/lang/Class;)V")) {
            } else {
                super("Unknown enum tag " + p1 + " for " + p2.getCanonicalName());
                this.a = p1;
            }
        }
    }
}
