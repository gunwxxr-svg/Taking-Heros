package com.outfit7.funnetworks.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.text.Layout;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.AlignmentSpan;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import com.facebook.ads.AudienceNetworkActivity;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.util.Util;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class EulaDialog {
    private static final String EULA_URL = "http://cdn.outfit7.com/legal/android/eula-%s.txt";

    public static void showEulaMain(final Activity a) {
        final SharedPreferences prefs = a.getSharedPreferences("eula", 0);
        if (!prefs.getBoolean("accept", false)) {
            AlertDialog.Builder builder = new AlertDialog.Builder(a);
            preventClosing(builder);
            builder.setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.ui.EulaDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    prefs.edit().putBoolean("accept", true).apply();
                    dialog.dismiss();
                }
            });
            builder.setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.ui.EulaDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                    a.finish();
                }
            });
            String eula = a.getString(R.string.eula_eula);
            String readMore = a.getString(R.string.eula_read_more);
            String msg = String.format(a.getString(R.string.eula_do_you_accept), eula) + "\n\n" + readMore;
            SpannableString span = new SpannableString(msg);
            final C1C c = new C1C();
            span.setSpan(new ClickableSpan() { // from class: com.outfit7.funnetworks.ui.EulaDialog.3
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    c.d.dismiss();
                    if (Util.isOnline(a)) {
                        EulaDialog.showEulaWebView(a);
                    } else {
                        EulaDialog.showEulaNoInternet(a);
                    }
                }
            }, msg.indexOf(eula), msg.indexOf(eula) + eula.length(), 33);
            int readMoreIndex = msg.indexOf(readMore);
            int readMoreLength = readMore.length();
            span.setSpan(new ClickableSpan() { // from class: com.outfit7.funnetworks.ui.EulaDialog.4
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    c.d.dismiss();
                    if (Util.isOnline(a)) {
                        EulaDialog.showEulaWebView(a);
                    } else {
                        EulaDialog.showEulaNoInternet(a);
                    }
                }
            }, readMoreIndex, readMoreIndex + readMoreLength, 33);
            span.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_OPPOSITE), readMoreIndex, readMoreIndex + readMoreLength, 33);
            builder.setMessage(span);
            AlertDialog d = builder.create();
            c.d = d;
            d.show();
            ((TextView) d.findViewById(android.R.id.message)).setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    /* JADX INFO: renamed from: com.outfit7.funnetworks.ui.EulaDialog$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class C1C {
        AlertDialog d;

        C1C() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showEulaNoInternet(final Activity a) {
        AlertDialog.Builder builder = new AlertDialog.Builder(a);
        preventClosing(builder);
        builder.setNeutralButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.ui.EulaDialog.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                EulaDialog.showEulaMain(a);
            }
        });
        builder.setMessage(R.string.eula_no_internet);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showEulaWebView(final Activity a) {
        AlertDialog.Builder builder = new AlertDialog.Builder(a);
        preventClosing(builder);
        builder.setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.ui.EulaDialog.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                SharedPreferences prefs = a.getSharedPreferences("eula", 0);
                prefs.edit().putBoolean("accept", true).apply();
                dialog.dismiss();
            }
        });
        builder.setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.ui.EulaDialog.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                a.finish();
            }
        });
        builder.setView(a.getLayoutInflater().inflate(R.layout.eula_dialog, (ViewGroup) null));
        AlertDialog d = builder.create();
        d.show();
        if (a.getResources().getConfiguration().orientation != 2) {
            d.getWindow().setLayout(-2, Util.dpToPx(a, 500));
        }
        TextView textView = (TextView) d.findViewById(R.id.eulaTextView);
        textView.setText(String.format(a.getString(R.string.eula_do_you_accept), a.getString(R.string.eula_eula)));
        WebView webView = (WebView) d.findViewById(R.id.eulaWebView);
        webView.setScrollbarFadingEnabled(false);
        WebSettings settings = webView.getSettings();
        settings.setDefaultTextEncodingName(AudienceNetworkActivity.WEBVIEW_ENCODING);
        webView.setWebViewClient(new O7WebViewClient(d));
        webView.loadUrl(String.format(EULA_URL, Locale.getDefault().getLanguage()));
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class O7WebViewClient extends WebViewClient {
        private AlertDialog dialog;

        public O7WebViewClient(AlertDialog dialog) {
            this.dialog = dialog;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            this.dialog.dismiss();
            EulaDialog.showEulaNoInternet((Activity) view.getContext());
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            if (view.getTitle() != null && !view.getTitle().equals("") && !url.equals(String.format(EulaDialog.EULA_URL, Values.LANGUAGE))) {
                view.loadUrl(String.format(EulaDialog.EULA_URL, Values.LANGUAGE));
            } else {
                this.dialog.findViewById(R.id.eulaProgressBar).setVisibility(8);
            }
        }
    }

    private static void preventClosing(AlertDialog.Builder builder) {
        builder.setCancelable(false);
        builder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.outfit7.funnetworks.ui.EulaDialog.8
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                return keyCode == 84 && event.getRepeatCount() == 0;
            }
        });
    }
}
