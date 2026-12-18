package com.my.target.core.engines;

import android.R;
import android.app.ActionBar;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.my.target.br;
import com.my.target.cm;
import com.my.target.common.MyTargetActivity;
import com.my.target.fh;
import com.my.target.nativeads.NativeAppwallAd;
import com.my.target.nativeads.factories.NativeAppwallViewsFactory;
import com.my.target.nativeads.views.AppwallAdView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: NativeAppwallAdEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements br.a, MyTargetActivity.ActivityEngine {

    @NonNull
    private final NativeAppwallAd a;

    @Nullable
    private WeakReference<MyTargetActivity> b;

    @Nullable
    private WeakReference<br> c;

    @NonNull
    public static h a(@NonNull NativeAppwallAd nativeAppwallAd) {
        return new h(nativeAppwallAd);
    }

    private h(@NonNull NativeAppwallAd nativeAppwallAd) {
        this.a = nativeAppwallAd;
    }

    public final void showDialog(Context context) {
        br brVar = this.c == null ? null : this.c.get();
        if (brVar != null && brVar.isShowing()) {
            com.my.target.g.c("NativeAppwallAdEngine.showDialog: dialog already showing");
        } else {
            br.a(this, context).show();
        }
    }

    public final void dismiss() {
        MyTargetActivity myTargetActivity = this.b == null ? null : this.b.get();
        if (myTargetActivity != null) {
            myTargetActivity.finish();
            return;
        }
        br brVar = this.c == null ? null : this.c.get();
        if (brVar != null && brVar.isShowing()) {
            brVar.dismiss();
        }
    }

    public final void destroy() {
        dismiss();
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityCreate(@NonNull MyTargetActivity activity, @NonNull Intent intent, @NonNull FrameLayout rootLayout) {
        this.b = new WeakReference<>(activity);
        Window window = activity.getWindow();
        if (Build.VERSION.SDK_INT >= 21) {
            window.addFlags(Integer.MIN_VALUE);
            activity.setTheme(R.style.Theme.Material.Light.DarkActionBar);
            ActionBar actionBar = activity.getActionBar();
            if (actionBar != null) {
                actionBar.setTitle(this.a.getTitle());
                actionBar.setIcon(R.color.transparent);
                actionBar.setDisplayShowTitleEnabled(true);
                actionBar.setDisplayHomeAsUpEnabled(true);
                actionBar.setBackgroundDrawable(new ColorDrawable(this.a.getTitleBackgroundColor()));
                a(actionBar, this.a.getTitleTextColor());
                actionBar.setElevation(cm.x(activity).n(4));
            }
            window.setStatusBarColor(this.a.getTitleSupplementaryColor());
        } else if (Build.VERSION.SDK_INT >= 14) {
            activity.setTheme(R.style.Theme.Holo.Light.DarkActionBar);
            ActionBar actionBar2 = activity.getActionBar();
            if (actionBar2 != null) {
                actionBar2.setTitle(this.a.getTitle());
                actionBar2.setBackgroundDrawable(new ColorDrawable(this.a.getTitleBackgroundColor()));
                a(actionBar2, this.a.getTitleTextColor());
                actionBar2.setIcon(R.color.transparent);
                actionBar2.setDisplayShowTitleEnabled(true);
                actionBar2.setDisplayHomeAsUpEnabled(true);
            }
        }
        if (activity.getActionBar() == null) {
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            if (linearLayout != null) {
                rootLayout.addView(linearLayout);
            }
            a(linearLayout);
            b(linearLayout);
        } else {
            b(rootLayout);
        }
        NativeAppwallAd.AppwallAdListener listener = this.a.getListener();
        if (listener != null) {
            listener.onDisplay(this.a);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityStart() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityStop() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityPause() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityResume() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final void onActivityDestroy() {
        this.b = null;
        NativeAppwallAd.AppwallAdListener listener = this.a.getListener();
        if (listener != null) {
            listener.onDismiss(this.a);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final boolean onActivityBackPressed() {
        return true;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final boolean onActivityOptionsItemSelected(MenuItem item) {
        MyTargetActivity myTargetActivity;
        if (item.getItemId() != 16908332 || this.b == null || (myTargetActivity = this.b.get()) == null) {
            return false;
        }
        myTargetActivity.finish();
        return true;
    }

    @Override // com.my.target.br.a
    public final void a(@NonNull br dialog, @NonNull FrameLayout rootLayout) {
        this.c = new WeakReference<>(dialog);
        if (this.a.isHideStatusBarInDialog()) {
            dialog.aT();
        }
        LinearLayout linearLayout = new LinearLayout(rootLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        if (linearLayout != null) {
            rootLayout.addView(linearLayout);
        }
        a(linearLayout);
        b(linearLayout);
        NativeAppwallAd.AppwallAdListener listener = this.a.getListener();
        if (listener != null) {
            listener.onDisplay(this.a);
        }
    }

    @Override // com.my.target.br.a
    public final void i(boolean z) {
    }

    @Override // com.my.target.br.a
    public final void aU() {
        this.c = null;
        NativeAppwallAd.AppwallAdListener listener = this.a.getListener();
        if (listener != null) {
            listener.onDismiss(this.a);
        }
    }

    private static void a(@NonNull ActionBar actionBar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(actionBar.getTitle());
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), 0, actionBar.getTitle().length(), 18);
        actionBar.setTitle(spannableStringBuilder);
    }

    private void a(@NonNull ViewGroup viewGroup) {
        fh fhVar = new fh(viewGroup.getContext());
        fhVar.setTitle(this.a.getTitle());
        fhVar.setStripeColor(this.a.getTitleSupplementaryColor());
        fhVar.setMainColor(this.a.getTitleBackgroundColor());
        fhVar.setTitleColor(this.a.getTitleTextColor());
        fhVar.setLayoutParams(new ViewGroup.LayoutParams(-1, cm.x(viewGroup.getContext()).n(52)));
        if (fhVar != null) {
            viewGroup.addView(fhVar);
        }
        fhVar.setOnCloseClickListener(new fh.a() { // from class: com.my.target.core.engines.h.1
            @Override // com.my.target.fh.a
            public final void bh() {
                h.this.dismiss();
            }
        });
    }

    private void b(@NonNull ViewGroup viewGroup) {
        AppwallAdView appwallView = NativeAppwallViewsFactory.getAppwallView(this.a, viewGroup.getContext());
        this.a.registerAppwallAdView(appwallView);
        appwallView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (appwallView != null) {
            viewGroup.addView(appwallView);
        }
    }
}
