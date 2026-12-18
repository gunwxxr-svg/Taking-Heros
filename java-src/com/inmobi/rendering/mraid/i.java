package com.inmobi.rendering.mraid;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Vibrator;
import com.inmobi.rendering.RenderView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SystemTasksProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {
    private static final String b = null;
    public RenderView a;
    private a c;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/i;-><clinit>()V");
            safedk_i_clinit_356ffcc7cb3c22d3e3cdd2dd9d604383();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/i;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    static void safedk_i_clinit_356ffcc7cb3c22d3e3cdd2dd9d604383() {
        b = i.class.getSimpleName();
    }

    public i(RenderView renderView) {
        this.a = renderView;
        HandlerThread handlerThread = new HandlerThread("SystemTasksHandlerThread");
        inMobiThreadBridge.threadStart(handlerThread);
        this.c = new a(handlerThread.getLooper(), renderView);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:5:0x0027  */
    public static void a(Context context, int i, String str, String str2, String str3) {
        String str4 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str3;
        String str5 = null;
        try {
            switch (i) {
                case 1:
                    str5 = "https://www.facebook.com/dialog/feed?app_id=181821551957328&link=" + URLEncoder.encode(str2, "UTF-8") + "&picture=" + URLEncoder.encode(str3, "UTF-8") + "&name=&description=" + URLEncoder.encode(str, "UTF-8") + "&redirect_uri=" + URLEncoder.encode(str2, "UTF-8");
                    break;
                case 2:
                    str5 = "https://m.google.com/app/plus/x/?v=compose&content=" + URLEncoder.encode(str4, "UTF-8");
                    break;
                case 3:
                    str5 = "http://twitter.com/home?status=" + URLEncoder.encode(str4, "UTF-8");
                    break;
                default:
                    if (str5 != null) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str5));
                        try {
                            com.inmobi.commons.a.a.a(context, intent);
                        } catch (ActivityNotFoundException e) {
                            e.getMessage();
                            return;
                        }
                    }
                    Intent intent2 = new Intent();
                    safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent2, "text/plain");
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent2, "android.intent.extra.TEXT", str4);
                    try {
                        com.inmobi.commons.a.a.a(context, intent2);
                    } catch (ActivityNotFoundException e2) {
                        e2.getMessage();
                        return;
                    }
            }
            if (str5 != null) {
                Intent intent3 = new Intent("android.intent.action.VIEW");
                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent3, Uri.parse(str5));
                com.inmobi.commons.a.a.a(context, intent3);
            } else {
                Intent intent4 = new Intent();
                safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent4, "text/plain");
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent4, "android.intent.extra.TEXT", str4);
                com.inmobi.commons.a.a.a(context, intent4);
            }
        } catch (UnsupportedEncodingException e3) {
        }
    }

    public final void a(Context context) {
        if (this.c != null && this.c.hasMessages(1)) {
            this.c.removeMessages(1);
            ((Vibrator) context.getSystemService("vibrator")).cancel();
        }
    }

    public static String a(String str) {
        String strA;
        String strA2;
        String strA3;
        String strA4;
        String strA5;
        StringBuilder sb = new StringBuilder();
        if (str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("frequency");
                if (strOptString != null && !"".equals(strOptString)) {
                    if ("daily".equals(strOptString) || "weekly".equals(strOptString) || "monthly".equals(strOptString) || "yearly".equals(strOptString)) {
                        sb.append("freq=").append(strOptString).append(";");
                        String strOptString2 = jSONObject.optString("interval");
                        if (strOptString2 != null && !"".equals(strOptString2)) {
                            sb.append("interval=").append(Integer.parseInt(strOptString2)).append(";");
                        }
                        String strA6 = com.inmobi.rendering.mraid.a.a(jSONObject.optString("expires"));
                        if (strA6 != null) {
                            sb.append("until=").append(strA6.replace("+", "Z+").replace("-", "Z-")).append(";");
                        }
                        if (strOptString.equals("weekly") && (strA5 = com.inmobi.rendering.mraid.a.a(jSONObject.optJSONArray("daysInWeek"))) != null) {
                            sb.append("byday=").append(strA5).append(";");
                        }
                        if (strOptString.equals("monthly") && (strA4 = com.inmobi.rendering.mraid.a.a(jSONObject.optJSONArray("daysInMonth"), -31, 31)) != null) {
                            sb.append("bymonthday=").append(strA4).append(";");
                        }
                        if (strOptString.equals("yearly") && (strA3 = com.inmobi.rendering.mraid.a.a(jSONObject.optJSONArray("daysInYear"), -366, 366)) != null) {
                            sb.append("byyearday=").append(strA3).append(";");
                        }
                        if (strOptString.equals("monthly") && (strA2 = com.inmobi.rendering.mraid.a.a(jSONObject.optJSONArray("weeksInMonth"), -4, 4)) != null) {
                            sb.append("byweekno=").append(strA2).append(";");
                        }
                        if (strOptString.equals("yearly") && (strA = com.inmobi.rendering.mraid.a.a(jSONObject.optJSONArray("monthsInYear"), 1, 12)) != null) {
                            sb.append("bymonth=").append(strA).append(";");
                        }
                        return sb.toString();
                    }
                    return "";
                }
                return "";
            } catch (JSONException e) {
                new StringBuilder("Error Parsing recurrence string").append(e.toString());
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: compiled from: SystemTasksProcessor.java */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a extends Handler {
        private static final String a = null;
        private WeakReference<RenderView> b;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/i$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/i$a;-><clinit>()V");
                safedk_i$a_clinit_7f49cbf5488e8c451e3efd5b00581eed();
                startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/i$a;-><clinit>()V");
            }
        }

        static void safedk_i$a_clinit_7f49cbf5488e8c451e3efd5b00581eed() {
            a = a.class.getSimpleName();
        }

        public a(Looper looper, RenderView renderView) {
            super(looper);
            this.b = new WeakReference<>(renderView);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    String str = (String) message.obj;
                    RenderView renderView = this.b.get();
                    if (renderView != null) {
                        renderView.a(str, "broadcastEvent('vibrateComplete');");
                    }
                    break;
            }
        }
    }
}
