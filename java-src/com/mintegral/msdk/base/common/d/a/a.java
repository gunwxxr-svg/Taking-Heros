package com.mintegral.msdk.base.common.d.a;

import android.content.Context;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.format.Formatter;
import com.mintegral.msdk.b.b;
import com.mintegral.msdk.base.common.b.c;
import com.mintegral.msdk.base.common.b.e;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.BufferedWriter;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashHandlerUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Thread.UncaughtExceptionHandler {
    private static volatile a c;
    Handler a = new Handler() { // from class: com.mintegral.msdk.base.common.d.a.a.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            HashMap map;
            super.handleMessage(message);
            switch (message.what) {
                case 101:
                    Context context = (Context) a.this.b.get();
                    if (context != null && (message.obj instanceof HashMap) && (map = (HashMap) message.obj) != null) {
                        new com.mintegral.msdk.base.common.d.a(context).a((String) map.get("crashinfo"), (File) map.get("file"));
                        break;
                    }
                    break;
            }
        }
    };
    private WeakReference<Context> b;
    private Thread.UncaughtExceptionHandler d;
    private Throwable e;

    private a(Context context) {
        this.b = new WeakReference<>(context);
    }

    public static a a(Context context) {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a(context);
                }
            }
        }
        return c;
    }

    public final void a() {
        this.d = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    private String a(Throwable th, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            Context context = this.b.get();
            if (context == null) {
                return "";
            }
            float fMaxMemory = (float) ((Runtime.getRuntime().maxMemory() * 1.0d) / 1048576.0d);
            float f = (float) ((Runtime.getRuntime().totalMemory() * 1.0d) / 1048576.0d);
            float fFreeMemory = (float) ((Runtime.getRuntime().freeMemory() * 1.0d) / 1048576.0d);
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            long usableSpace = externalStorageDirectory.getUsableSpace();
            long totalSpace = externalStorageDirectory.getTotalSpace();
            String fileSize = Formatter.formatFileSize(context, usableSpace);
            String fileSize2 = Formatter.formatFileSize(context, totalSpace);
            jSONObject.put("max_memory", String.valueOf(fMaxMemory));
            jSONObject.put("memoryby_app", String.valueOf(f));
            jSONObject.put("remaining_memory", fFreeMemory);
            jSONObject.put("sdcard_remainder", fileSize);
            jSONObject.put("totalspacestr", fileSize2);
            jSONObject.put("crashtime", str);
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(MintegralFilesBridge.printWriterCtor(stringWriter));
            jSONObject.put("crashinfo", stringWriter.toString());
            String string = jSONObject.toString();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=2000052");
            stringBuffer.append("&exception=" + string);
            return stringBuffer.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            this.e = th;
            b.a();
            com.mintegral.msdk.b.a aVarB = b.b(com.mintegral.msdk.base.controller.a.d().k());
            String strS = aVarB.s() == null ? "mintegral" : aVarB.s();
            List<String> listA = a(strS, "<mvpackage>(.*?)</mvpackage>");
            if (listA.size() > 0) {
                for (int i = 0; i < listA.size(); i++) {
                    a(a(th), listA.get(i), th, thread);
                }
                return;
            }
            a(a(th), strS, th, thread);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String a(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.toString() + "\n");
        }
        return sb.toString();
    }

    private void a(String str, String str2, Throwable th, Thread thread) {
        HashMap<String, Object> mapB;
        if (str.contains(str2) && (mapB = b()) != null && mapB.get("file") != null) {
            Message messageObtain = Message.obtain();
            HashMap map = new HashMap();
            map.put("crashinfo", a(th, (String) mapB.get("time")));
            map.put("file", mapB.get("file"));
            messageObtain.obj = map;
            messageObtain.what = 101;
            this.a.sendMessage(messageObtain);
        }
        if (this.d != null) {
            this.d.uncaughtException(thread, th);
            return;
        }
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Process.killProcess(Process.myPid());
    }

    private static List<String> a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = Pattern.compile(str2).matcher(str);
            while (matcher.find()) {
                arrayList.add(matcher.group(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    private HashMap<String, Object> b() {
        HashMap<String, Object> map = new HashMap<>();
        if (this.e == null) {
            return null;
        }
        String strB = e.b(c.i);
        File file = new File(strB + "/");
        if (!MintegralFilesBridge.fileExists(file)) {
            MintegralFilesBridge.fileMkdirs(file);
        }
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
        File file2 = new File(strB + "/sdkcrash" + str + ".txt");
        try {
            PrintWriter printWriterPrintWriterCtor = MintegralFilesBridge.printWriterCtor(new BufferedWriter(MintegralFilesBridge.fileWriterCtor(file2)));
            printWriterPrintWriterCtor.println(a(this.e, str));
            printWriterPrintWriterCtor.println("====");
            this.e.printStackTrace(printWriterPrintWriterCtor);
            printWriterPrintWriterCtor.close();
            map.put("file", file2);
            map.put("time", str);
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
