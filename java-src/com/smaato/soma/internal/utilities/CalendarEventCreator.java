package com.smaato.soma.internal.utilities;

import android.content.Context;
import android.content.Intent;
import com.mopub.mraid.MraidNativeCommandHandler;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CalendarEventCreator {
    String TAG = "CalendarEventCreator";
    Context mContext;
    SomaCalendar mSomaCalendar;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.smaato");
        SmaatoSOMASDKCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public CalendarEventCreator(final SomaCalendar somaCalendar, final Context context) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.utilities.CalendarEventCreator.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                CalendarEventCreator.this.mSomaCalendar = somaCalendar;
                CalendarEventCreator.this.mContext = context;
                CalendarEventCreator.this.addCalendar();
                return null;
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCalendar() {
        try {
            Intent intent = new Intent("android.intent.action.EDIT");
            safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent, MraidNativeCommandHandler.ANDROID_CALENDAR_CONTENT_TYPE);
            String id = this.mSomaCalendar.getId();
            if (id != null && id.length() > 0) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "calendar_id", id);
            }
            String summary = this.mSomaCalendar.getSummary();
            if (summary != null && summary.length() > 0) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "title", summary);
            }
            String description = this.mSomaCalendar.getDescription();
            if (description != null && description.length() > 0) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "description", description);
            }
            String start = this.mSomaCalendar.getStart();
            if (start != null && start.length() > 0) {
                try {
                    safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, "beginTime", Long.parseLong(start + "000"));
                } catch (Exception e) {
                    Debugger.showLog(new LogMessage(this.TAG, "Wrog Date Format !!", 1, DebugCategory.WARNING));
                }
            }
            String end = this.mSomaCalendar.getEnd();
            if (end != null && end.length() > 0) {
                try {
                    safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, "endTime", Long.parseLong(end + "000"));
                } catch (Exception e2) {
                    Debugger.showLog(new LogMessage(this.TAG, "Wrog Date Format !!", 1, DebugCategory.WARNING));
                }
            }
            JSONObject recurrence = this.mSomaCalendar.getRecurrence();
            if (recurrence != null) {
                String frequency = this.mSomaCalendar.getFrequency();
                Debugger.showLog(new LogMessage(this.TAG, "FREQ=" + frequency, 1, DebugCategory.INFO));
                if (frequency != null && frequency.length() > 0) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "rrule", "FREQ=" + frequency);
                }
            }
            String location = this.mSomaCalendar.getLocation();
            if (location != null && location.length() > 0) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "eventLocation", location);
            }
            String status = this.mSomaCalendar.getStatus();
            if (status != null && status.length() > 0) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "eventStatus", status);
            }
            String exceptionDates = this.mSomaCalendar.getExceptionDates();
            if (exceptionDates != null && exceptionDates.length() > 0) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "exrule", exceptionDates);
            }
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.mContext, intent);
        } catch (Throwable th) {
            Debugger.showLog(new LogMessage(this.TAG, "Wrong JSON format !!", 1, DebugCategory.INFO));
        }
    }
}
