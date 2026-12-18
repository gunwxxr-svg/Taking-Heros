package com.appnext.base.receivers.imp;

import android.os.Handler;
import android.os.HandlerThread;
import com.appnext.base.a.a;
import com.appnext.base.b;
import com.appnext.base.b.i;
import com.appnext.base.b.k;
import com.appnext.base.receivers.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextFilesBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Timer;
import java.util.TimerTask;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class glod implements c {
    private static final String KEY = null;
    private static final int SECOND = 1000;
    private static final String hV = "threshold";
    private static final String il = "last_playing_detected";
    private static final String im = "load_file";
    private static final int in = 25;
    private static final int io = 30000;
    private static final int ip = 5;
    private static final String iq = "scan";
    private static final String ir = "sample";
    private HandlerThread hS;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private int f2if;
    private int is;
    private int it;
    private List<Float> iu;
    private String[] iv = {"/sys/devices/platform/gpusysfs/gpu_busy", "/sys/class/kgsl/kgsl-3d0/gpubusy", "/sys/module/ged/parameters/gpu_loading"};
    private PLAYING_STATE iw = PLAYING_STATE.NoPlaying;
    private Timer ix;
    private Handler mHandler;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/glod;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/glod;-><clinit>()V");
            safedk_glod_clinit_6ba9abbbfdd4499781954919e93f34de();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/glod;-><clinit>()V");
        }
    }

    static void safedk_glod_clinit_6ba9abbbfdd4499781954919e93f34de() {
        KEY = glod.class.getSimpleName();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class PLAYING_STATE {
        private static final /* synthetic */ PLAYING_STATE[] $VALUES = null;
        public static final PLAYING_STATE NoPlaying = null;
        public static final PLAYING_STATE Playing = null;

        static {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/glod$PLAYING_STATE;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/glod$PLAYING_STATE;-><clinit>()V");
            safedk_glod$PLAYING_STATE_clinit_c538fd950d6c92f025f3a936d47f4e5d();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/glod$PLAYING_STATE;-><clinit>()V");
        }

        private PLAYING_STATE(String str, int i) {
            super(str, i);
        }

        public static PLAYING_STATE valueOf(String str) {
            return (PLAYING_STATE) Enum.valueOf(PLAYING_STATE.class, str);
        }

        public static PLAYING_STATE[] values() {
            return (PLAYING_STATE[]) $VALUES.clone();
        }

        static void safedk_glod$PLAYING_STATE_clinit_c538fd950d6c92f025f3a936d47f4e5d() {
            Playing = new PLAYING_STATE("Playing", 0);
            NoPlaying = new PLAYING_STATE("NoPlaying", 1);
            $VALUES = new PLAYING_STATE[]{Playing, NoPlaying};
        }
    }

    @Override // com.appnext.base.receivers.c
    public boolean hasPermission() {
        return true;
    }

    @Override // com.appnext.base.receivers.c
    public boolean register() {
        try {
            com.appnext.base.a.b.c cVarAc = a.aM().aR().ac(KEY);
            if (cVarAc == null) {
                return false;
            }
            this.hS = new HandlerThread("glodThread");
            AppNextThreadBridge.threadStart(this.hS);
            this.mHandler = new Handler(this.hS.getLooper());
            try {
                this.f2if = cVarAc.bh().getInt(hV);
            } catch (JSONException e) {
                this.f2if = 25;
            }
            try {
                this.it = cVarAc.bh().getInt(iq);
            } catch (JSONException e2) {
                this.it = 30000;
            }
            try {
                this.is = cVarAc.bh().getInt(ir);
            } catch (JSONException e3) {
                this.is = 5;
            }
            String string = i.cE().getString(im, null);
            if (string == null) {
                string = ce();
                if (string == null) {
                    return false;
                }
                i.cE().putString(im, string);
            }
            final String str = string;
            this.iu = new ArrayList();
            cg();
            this.ix = new Timer();
            this.ix.schedule(new TimerTask() { // from class: com.appnext.base.receivers.imp.glod.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    glod.this.mHandler.post(new Runnable() { // from class: com.appnext.base.receivers.imp.glod.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                glod.this.iu.add(Float.valueOf(glod.this.ap(str)));
                                int size = glod.this.iu.size();
                                while (glod.this.iu.size() > glod.this.is) {
                                    glod.this.iu.remove(0);
                                }
                                if (size >= glod.this.is) {
                                    double dCd = glod.this.cd();
                                    if (dCd > glod.this.f2if) {
                                        if (glod.this.iw == PLAYING_STATE.NoPlaying) {
                                            i.cE().putLong(glod.il, System.currentTimeMillis());
                                            glod.this.f((int) dCd);
                                            glod.this.iw = PLAYING_STATE.Playing;
                                            return;
                                        }
                                        return;
                                    }
                                    glod.this.iw = PLAYING_STATE.NoPlaying;
                                }
                            } catch (Throwable th) {
                                b.a(th);
                            }
                        }
                    });
                }
            }, 0L, this.it / this.is);
            return true;
        } catch (Throwable th) {
            b.a(th);
            return false;
        }
    }

    @Override // com.appnext.base.receivers.c
    public void unregister() {
        try {
            if (this.ix != null) {
                this.ix.cancel();
            }
            if (this.mHandler != null) {
                this.mHandler.removeCallbacksAndMessages(null);
            }
            if (this.hS != null) {
                this.hS.quit();
            }
            cf();
        } catch (Throwable th) {
            b.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double cd() {
        try {
            if (this.iu == null || this.iu.size() == 0) {
                return 0.0d;
            }
            ArrayList arrayList = new ArrayList(this.iu);
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (((Float) listIterator.next()) == null) {
                    listIterator.set(Float.valueOf(0.0f));
                }
            }
            Collections.sort(arrayList);
            if (arrayList.size() % 2 == 0) {
                return (((double) ((Float) arrayList.get((arrayList.size() / 2) - 1)).floatValue()) + ((double) ((Float) arrayList.get(arrayList.size() / 2)).floatValue())) / 2.0d;
            }
            return ((Float) arrayList.get(arrayList.size() / 2)).floatValue();
        } catch (Throwable th) {
            return 0.0d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i) {
        k.d(KEY, String.valueOf(i), com.appnext.base.b.c.a.Integer);
    }

    private String ce() {
        if (this.iv == null) {
            return null;
        }
        try {
            for (String str : this.iv) {
                if (AppNextFilesBridge.fileExists(new File(str))) {
                    return str;
                }
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float ap(String str) {
        try {
            FileInputStream fileInputStreamFileInputStreamCtor = AppNextFilesBridge.fileInputStreamCtor(new File(str));
            if (fileInputStreamFileInputStreamCtor == null) {
                return 0.0f;
            }
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStreamFileInputStreamCtor);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            String str2 = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                str2 = str2 + line;
            }
            if (fileInputStreamFileInputStreamCtor != null) {
                fileInputStreamFileInputStreamCtor.close();
            }
            if (inputStreamReader != null) {
                inputStreamReader.close();
            }
            String[] strArrSplit = str2.trim().replaceAll("\\s+", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int[] iArr = new int[strArrSplit.length];
            if (iArr.length == 0) {
                return 0.0f;
            }
            for (int i = 0; i < strArrSplit.length; i++) {
                iArr[i] = Integer.parseInt(strArrSplit[i].trim());
            }
            if (iArr.length > 1) {
                if (iArr[0] == 0 || iArr[1] == 0) {
                    return 0.0f;
                }
                return (iArr[0] / iArr[1]) * 100.0f;
            }
            return iArr[0];
        } catch (Exception e) {
            return 0.0f;
        }
    }

    private void cf() {
        if (this.iu != null && this.iu.size() > 0) {
            a.aM().aP().a(new com.appnext.base.a.b.b(KEY, this.iu.toString(), com.appnext.base.b.c.a.Integer.getType()));
        }
    }

    private void cg() {
        String strReplaceAll;
        try {
            List<com.appnext.base.a.b.b> listAe = a.aM().aP().ae(KEY);
            if (listAe != null && listAe.size() > 0) {
                com.appnext.base.a.b.b bVar = listAe.get(0);
                if (System.currentTimeMillis() - bVar.aZ().getTime() < 10000 && (strReplaceAll = bVar.aY().replaceAll("[^0-9,.]", "")) != null && strReplaceAll.length() > 1) {
                    List listAsList = Arrays.asList(strReplaceAll.split("\\s*,\\s*"));
                    if (listAsList != null) {
                        int size = listAsList.size();
                        for (int i = 0; i < size; i++) {
                            this.iu.add(Float.valueOf((String) listAsList.get(i)));
                        }
                    }
                    if (this.iu.size() >= this.is && cd() > this.f2if) {
                        this.iw = PLAYING_STATE.Playing;
                    }
                }
                if (this.iw == PLAYING_STATE.Playing && k.aF(KEY) < i.cE().getLong(il, 0L)) {
                    f((int) cd());
                }
            }
        } catch (Throwable th) {
        }
        a.aM().aP().ad(KEY);
    }
}
