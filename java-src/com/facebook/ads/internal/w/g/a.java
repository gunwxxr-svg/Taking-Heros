package com.facebook.ads.internal.w.g;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.widget.EditText;
import com.facebook.ads.internal.m.c;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.v.a.p;
import com.facebook.ads.internal.w.b.k;
import com.facebook.ads.internal.w.e.d;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    @Nullable
    private static a a;
    private final b b;
    private final C0068a c;

    /* JADX INFO: renamed from: com.facebook.ads.internal.w.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    private static class C0068a implements b.a {
        private final com.facebook.ads.internal.v.a.a a;
        private final ThreadPoolExecutor b;
        private final c c;

        public C0068a(ThreadPoolExecutor threadPoolExecutor, c cVar, Context context) {
            this.a = d.b(context);
            this.b = threadPoolExecutor;
            this.c = cVar;
        }

        static /* synthetic */ Map a(C0068a c0068a, String str) {
            p pVar = new p();
            p pVar2 = new p();
            p pVar3 = new p();
            pVar.put("user_identifier", com.facebook.ads.internal.g.b.b);
            pVar.put("config_id", "297035420885434");
            pVar.put("category_id", "277149136230712");
            pVar.put("access_token", "693953940997901|9bf29a1f2745746a6c60d707f5bc23c2");
            pVar.put("client_time", (System.currentTimeMillis() / 1000) + "");
            String strF = c0068a.c.f();
            if (strF != null) {
                pVar3.put("client_token", strF);
            }
            pVar2.put("description", str);
            pVar2.put("misc_info", k.a(pVar3));
            pVar.b(TtmlNode.TAG_METADATA, k.a(pVar2));
            return pVar;
        }

        @Override // com.facebook.ads.internal.w.g.b.a
        public void a() {
            Activity activityA = com.facebook.ads.internal.w.a.b.a();
            if (activityA == null) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activityA);
            builder.setTitle("What Happened?");
            final EditText editText = new EditText(activityA);
            editText.setSingleLine(false);
            editText.setImeOptions(1073741824);
            editText.setHint("May others login as you to debug? How do you reproduce the issue?");
            editText.setMaxLines(2);
            editText.setMinLines(2);
            builder.setView(editText);
            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: com.facebook.ads.internal.w.g.a.a.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.cancel();
                }
            });
            builder.setPositiveButton("Send Report", new DialogInterface.OnClickListener() { // from class: com.facebook.ads.internal.w.g.a.a.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(final DialogInterface dialogInterface, int i) {
                    FacebookAudienceNetworkThreadBridge.executorExecute(C0068a.this.b, new Runnable() { // from class: com.facebook.ads.internal.w.g.a.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.facebook.ads.internal.v.a.a aVar = C0068a.this.a;
                            String urlPrefix = AdInternalSettings.getUrlPrefix();
                            aVar.b(TextUtils.isEmpty(urlPrefix) ? "https://graph.facebook.com/693953940997901/bugs" : String.format(Locale.US, "https://graph.%s.facebook.com/693953940997901/bugs", urlPrefix), C0068a.this.a.a().a(C0068a.a(C0068a.this, editText.getText().toString())));
                            dialogInterface.cancel();
                        }
                    });
                }
            });
            builder.create().show();
        }
    }

    public a(Context context, ThreadPoolExecutor threadPoolExecutor, c cVar) {
        this.b = new b(context);
        this.c = new C0068a(threadPoolExecutor, cVar, context);
    }

    public static void a(Context context, ThreadPoolExecutor threadPoolExecutor, c cVar) {
        if (com.facebook.ads.internal.r.a.c(context) && a == null) {
            a = new a(context, threadPoolExecutor, cVar);
            a aVar = a;
            aVar.b.a(aVar.c);
        }
    }
}
