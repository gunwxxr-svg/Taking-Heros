package com.facebook.ads.internal.adapters;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.view.GravityCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class h extends f implements View.OnTouchListener, com.facebook.ads.internal.view.a {
    static final /* synthetic */ boolean i = false;
    private static final String j = null;

    @Nullable
    private com.facebook.ads.internal.view.i.a.a D;

    @Nullable
    private com.facebook.ads.internal.view.a.InterfaceC0055a k;

    @Nullable
    private Activity l;
    private com.facebook.ads.internal.view.e.a q;
    private TextView r;
    private TextView s;
    private ImageView t;

    @Nullable
    private com.facebook.ads.internal.view.i.c.a.C0065a u;
    private com.facebook.ads.internal.view.i.c.n v;
    private ViewGroup w;
    private com.facebook.ads.internal.view.i.c.d x;
    private com.facebook.ads.internal.view.i.c.j y;
    final int f = 64;
    final int g = 64;
    final int h = 16;
    private AudienceNetworkActivity.BackButtonInterceptor m = new AudienceNetworkActivity.BackButtonInterceptor() { // from class: com.facebook.ads.internal.adapters.h.1
        @Override // com.facebook.ads.AudienceNetworkActivity.BackButtonInterceptor
        public boolean interceptBackButton() {
            if (h.this.y == null) {
                return false;
            }
            if (!h.this.y.a()) {
                return true;
            }
            if (h.this.y.getSkipSeconds() != 0 && h.this.b != null) {
                h.this.b.f();
            }
            if (h.this.b == null) {
                return false;
            }
            h.this.b.g();
            return false;
        }
    };
    private final View.OnTouchListener n = new View.OnTouchListener() { // from class: com.facebook.ads.internal.adapters.h.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (h.this.y == null) {
                    h.this.l.finish();
                } else if (h.this.y.a()) {
                    if (h.this.y.getSkipSeconds() != 0 && h.this.b != null) {
                        h.this.b.f();
                    }
                    if (h.this.b != null) {
                        h.this.b.g();
                    }
                    h.this.l.finish();
                }
            }
            return true;
        }
    };
    private com.facebook.ads.internal.view.c.f o = com.facebook.ads.internal.view.c.f.a;
    private final w p = new w();
    private int z = -1;
    private int A = -10525069;
    private int B = -12286980;
    private boolean C = false;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/h;-><clinit>()V");
            safedk_h_clinit_acabd69d55bcbe438cfc2c3bf647829e();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/h;-><clinit>()V");
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x054a  */
    /* JADX WARN: Code duplicated, block: B:109:0x054e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0551  */
    /* JADX WARN: Code duplicated, block: B:112:0x057c  */
    /* JADX WARN: Code duplicated, block: B:115:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:118:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:121:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:124:0x060f  */
    /* JADX WARN: Code duplicated, block: B:126:0x064b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0669  */
    /* JADX WARN: Code duplicated, block: B:132:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:136:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:138:0x06de  */
    /* JADX WARN: Code duplicated, block: B:139:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0223  */
    /* JADX WARN: Code duplicated, block: B:55:0x0226  */
    /* JADX WARN: Code duplicated, block: B:57:0x0245  */
    /* JADX WARN: Code duplicated, block: B:60:0x0279  */
    /* JADX WARN: Code duplicated, block: B:63:0x028d  */
    /* JADX WARN: Code duplicated, block: B:66:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x0308  */
    /* JADX WARN: Code duplicated, block: B:72:0x032a  */
    /* JADX WARN: Code duplicated, block: B:75:0x036b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0392  */
    /* JADX WARN: Code duplicated, block: B:78:0x039a  */
    /* JADX WARN: Code duplicated, block: B:80:0x03a2  */
    private void a(int i2) {
        float videoWidth;
        boolean z;
        RelativeLayout relativeLayout;
        int i3;
        int i4;
        LinearLayout linearLayout;
        RelativeLayout.LayoutParams layoutParams;
        float f = x.b;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (56.0f * f), (int) (56.0f * f));
        layoutParams2.addRule(10);
        layoutParams2.addRule(11);
        int i5 = (int) (16.0f * f);
        this.y.setPadding(i5, i5, i5, i5);
        this.y.setLayoutParams(layoutParams2);
        com.facebook.ads.internal.view.i.c.d.a aVar = h() ? com.facebook.ads.internal.view.i.c.d.a.c : com.facebook.ads.internal.view.i.c.d.a.a;
        int id = this.b.getId();
        if (i2 == 1) {
            if ((((double) (this.b.getVideoHeight() > 0 ? ((float) this.b.getVideoWidth()) / ((float) this.b.getVideoHeight()) : -1.0f)) <= 0.9d) || k()) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -15658735});
                gradientDrawable.setCornerRadius(0.0f);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams3.addRule(10);
                this.b.setLayoutParams(layoutParams3);
                a(this.b);
                a(this.y);
                if (this.u != null) {
                    a(this.u);
                }
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, (int) (((this.q != null ? 64 : 0) + 60 + 16 + 16 + 16) * f));
                layoutParams4.addRule(12);
                RelativeLayout relativeLayout2 = new RelativeLayout(this.d);
                x.a(relativeLayout2, gradientDrawable);
                relativeLayout2.setLayoutParams(layoutParams4);
                relativeLayout2.setPadding(i5, 0, i5, (int) (((this.q != null ? 64 : 0) + 16 + 16) * f));
                this.w = relativeLayout2;
                if (!this.C) {
                    this.x.a(relativeLayout2, aVar);
                }
                a(relativeLayout2);
                if (this.v != null) {
                    RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int) (6.0f * f));
                    layoutParams5.addRule(12);
                    layoutParams5.topMargin = (int) ((-6.0f) * f);
                    this.v.setLayoutParams(layoutParams5);
                    a(this.v);
                }
                if (this.q != null) {
                    RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, (int) (64.0f * f));
                    layoutParams6.bottomMargin = (int) (16.0f * f);
                    layoutParams6.leftMargin = (int) (16.0f * f);
                    layoutParams6.rightMargin = (int) (16.0f * f);
                    layoutParams6.addRule(1);
                    layoutParams6.addRule(12);
                    this.q.setLayoutParams(layoutParams6);
                    a(this.q);
                }
                if (this.t != null) {
                    RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams((int) (60.0f * f), (int) (60.0f * f));
                    layoutParams7.addRule(12);
                    layoutParams7.addRule(9);
                    this.t.setLayoutParams(layoutParams7);
                    a(relativeLayout2, this.t);
                }
                if (this.r != null) {
                    RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams8.bottomMargin = (int) (36.0f * f);
                    layoutParams8.addRule(12);
                    layoutParams8.addRule(9);
                    this.r.setEllipsize(TextUtils.TruncateAt.END);
                    this.r.setGravity(GravityCompat.START);
                    this.r.setLayoutParams(layoutParams8);
                    this.r.setMaxLines(1);
                    this.r.setPadding((int) (72.0f * f), 0, 0, 0);
                    this.r.setTextColor(-1);
                    this.r.setTextSize(18.0f);
                    a(relativeLayout2, this.r);
                }
                if (this.s != null) {
                    RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams9.addRule(12);
                    layoutParams9.addRule(9);
                    layoutParams9.bottomMargin = (int) (4.0f * f);
                    this.s.setEllipsize(TextUtils.TruncateAt.END);
                    this.s.setGravity(GravityCompat.START);
                    this.s.setLayoutParams(layoutParams9);
                    this.s.setMaxLines(1);
                    this.s.setPadding((int) (72.0f * f), 0, 0, 0);
                    this.s.setTextColor(-1);
                    a(relativeLayout2, this.s);
                }
                x.a((View) this.b.getParent(), -16777216);
            } else if (i2 == 1) {
                RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams10.addRule(10);
                this.b.setLayoutParams(layoutParams10);
                a(this.b);
                a(this.y);
                if (this.u != null) {
                    a(this.u);
                }
                linearLayout = new LinearLayout(this.d);
                this.w = linearLayout;
                linearLayout.setGravity(112);
                linearLayout.setOrientation(1);
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.leftMargin = (int) (33.0f * f);
                layoutParams.rightMargin = (int) (33.0f * f);
                layoutParams.topMargin = (int) (8.0f * f);
                if (this.q == null) {
                    layoutParams.bottomMargin = (int) (16.0f * f);
                } else {
                    layoutParams.bottomMargin = (int) (80.0f * f);
                }
                layoutParams.addRule(3, id);
                linearLayout.setLayoutParams(layoutParams);
                a(linearLayout);
                if (this.q != null) {
                    RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-1, (int) (64.0f * f));
                    layoutParams11.bottomMargin = (int) (16.0f * f);
                    layoutParams11.leftMargin = (int) (33.0f * f);
                    layoutParams11.rightMargin = (int) (33.0f * f);
                    layoutParams11.addRule(1);
                    layoutParams11.addRule(12);
                    this.q.setLayoutParams(layoutParams11);
                    a(this.q);
                }
                if (this.r != null) {
                    LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams12.weight = 2.0f;
                    layoutParams12.gravity = 17;
                    this.r.setEllipsize(TextUtils.TruncateAt.END);
                    this.r.setGravity(17);
                    this.r.setLayoutParams(layoutParams12);
                    this.r.setMaxLines(2);
                    this.r.setPadding(0, 0, 0, 0);
                    this.r.setTextColor(this.A);
                    this.r.setTextSize(24.0f);
                    a(linearLayout, this.r);
                }
                if (this.t != null) {
                    LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams((int) (64.0f * f), (int) (64.0f * f));
                    layoutParams13.weight = 0.0f;
                    layoutParams13.gravity = 17;
                    this.t.setLayoutParams(layoutParams13);
                    a(linearLayout, this.t);
                }
                if (this.s != null) {
                    LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams14.weight = 2.0f;
                    layoutParams14.gravity = 16;
                    this.s.setEllipsize(TextUtils.TruncateAt.END);
                    this.s.setGravity(16);
                    this.s.setLayoutParams(layoutParams14);
                    this.s.setMaxLines(2);
                    this.s.setPadding(0, 0, 0, 0);
                    this.s.setTextColor(this.A);
                    a(linearLayout, this.s);
                }
                if (this.v != null) {
                    RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-1, (int) (f * 6.0f));
                    layoutParams15.addRule(3, id);
                    this.v.setLayoutParams(layoutParams15);
                    a(this.v);
                }
                x.a((View) this.b.getParent(), this.z);
            } else {
                if (this.b.getVideoHeight() > 0) {
                    videoWidth = this.b.getVideoWidth() / this.b.getVideoHeight();
                } else {
                    videoWidth = -1.0f;
                }
                if (videoWidth > 0.9d) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -15658735});
                    gradientDrawable2.setCornerRadius(0.0f);
                    this.b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    a(this.b);
                    a(this.y);
                    if (this.u != null) {
                        a(this.u);
                    }
                    RelativeLayout.LayoutParams layoutParams16 = new RelativeLayout.LayoutParams(-1, (int) (124.0f * f));
                    layoutParams16.addRule(12);
                    relativeLayout = new RelativeLayout(this.d);
                    x.a(relativeLayout, gradientDrawable2);
                    relativeLayout.setLayoutParams(layoutParams16);
                    relativeLayout.setPadding(i5, 0, i5, i5);
                    this.w = relativeLayout;
                    if (!this.C) {
                        this.x.a(relativeLayout, aVar);
                    }
                    a(relativeLayout);
                    if (this.q != null) {
                        RelativeLayout.LayoutParams layoutParams17 = new RelativeLayout.LayoutParams((int) (110.0f * f), (int) (56.0f * f));
                        layoutParams17.rightMargin = (int) (16.0f * f);
                        layoutParams17.bottomMargin = (int) (16.0f * f);
                        layoutParams17.addRule(12);
                        layoutParams17.addRule(11);
                        this.q.setLayoutParams(layoutParams17);
                        a(this.q);
                    }
                    if (this.t != null) {
                        RelativeLayout.LayoutParams layoutParams18 = new RelativeLayout.LayoutParams((int) (64.0f * f), (int) (64.0f * f));
                        layoutParams18.addRule(12);
                        layoutParams18.addRule(9);
                        layoutParams18.bottomMargin = (int) (8.0f * f);
                        this.t.setLayoutParams(layoutParams18);
                        a(relativeLayout, this.t);
                    }
                    if (this.r != null) {
                        RelativeLayout.LayoutParams layoutParams19 = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams19.bottomMargin = (int) (48.0f * f);
                        layoutParams19.addRule(12);
                        layoutParams19.addRule(9);
                        this.r.setEllipsize(TextUtils.TruncateAt.END);
                        this.r.setGravity(GravityCompat.START);
                        this.r.setLayoutParams(layoutParams19);
                        this.r.setMaxLines(1);
                        TextView textView = this.r;
                        int i6 = (int) (80.0f * f);
                        if (this.q != null) {
                            i4 = (int) (126.0f * f);
                        } else {
                            i4 = 0;
                        }
                        textView.setPadding(i6, 0, i4, 0);
                        this.r.setTextColor(-1);
                        this.r.setTextSize(24.0f);
                        a(relativeLayout, this.r);
                    }
                    if (this.s != null) {
                        RelativeLayout.LayoutParams layoutParams20 = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams20.addRule(12);
                        layoutParams20.addRule(9);
                        this.s.setEllipsize(TextUtils.TruncateAt.END);
                        this.s.setGravity(GravityCompat.START);
                        this.s.setLayoutParams(layoutParams20);
                        this.s.setMaxLines(2);
                        this.s.setTextColor(-1);
                        TextView textView2 = this.s;
                        int i7 = (int) (80.0f * f);
                        if (this.q != null) {
                            i3 = (int) (126.0f * f);
                        } else {
                            i3 = 0;
                        }
                        textView2.setPadding(i7, 0, i3, 0);
                        a(relativeLayout, this.s);
                    }
                    if (this.v != null) {
                        RelativeLayout.LayoutParams layoutParams21 = new RelativeLayout.LayoutParams(-1, (int) (f * 6.0f));
                        layoutParams21.addRule(12);
                        this.v.setLayoutParams(layoutParams21);
                        a(this.v);
                    }
                    x.a((View) this.b.getParent(), -16777216);
                } else {
                    GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -15658735});
                    gradientDrawable3.setCornerRadius(0.0f);
                    this.b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    a(this.b);
                    a(this.y);
                    if (this.u != null) {
                        a(this.u);
                    }
                    RelativeLayout.LayoutParams layoutParams110 = new RelativeLayout.LayoutParams(-1, (int) (124.0f * f));
                    layoutParams110.addRule(12);
                    relativeLayout = new RelativeLayout(this.d);
                    x.a(relativeLayout, gradientDrawable3);
                    relativeLayout.setLayoutParams(layoutParams110);
                    relativeLayout.setPadding(i5, 0, i5, i5);
                    this.w = relativeLayout;
                    if (!this.C) {
                        this.x.a(relativeLayout, aVar);
                    }
                    a(relativeLayout);
                    if (this.q != null) {
                        RelativeLayout.LayoutParams layoutParams111 = new RelativeLayout.LayoutParams((int) (110.0f * f), (int) (56.0f * f));
                        layoutParams111.rightMargin = (int) (16.0f * f);
                        layoutParams111.bottomMargin = (int) (16.0f * f);
                        layoutParams111.addRule(12);
                        layoutParams111.addRule(11);
                        this.q.setLayoutParams(layoutParams111);
                        a(this.q);
                    }
                    if (this.t != null) {
                        RelativeLayout.LayoutParams layoutParams112 = new RelativeLayout.LayoutParams((int) (64.0f * f), (int) (64.0f * f));
                        layoutParams112.addRule(12);
                        layoutParams112.addRule(9);
                        layoutParams112.bottomMargin = (int) (8.0f * f);
                        this.t.setLayoutParams(layoutParams112);
                        a(relativeLayout, this.t);
                    }
                    if (this.r != null) {
                        RelativeLayout.LayoutParams layoutParams113 = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams113.bottomMargin = (int) (48.0f * f);
                        layoutParams113.addRule(12);
                        layoutParams113.addRule(9);
                        this.r.setEllipsize(TextUtils.TruncateAt.END);
                        this.r.setGravity(GravityCompat.START);
                        this.r.setLayoutParams(layoutParams113);
                        this.r.setMaxLines(1);
                        TextView textView3 = this.r;
                        int i8 = (int) (80.0f * f);
                        if (this.q != null) {
                            i4 = (int) (126.0f * f);
                        } else {
                            i4 = 0;
                        }
                        textView3.setPadding(i8, 0, i4, 0);
                        this.r.setTextColor(-1);
                        this.r.setTextSize(24.0f);
                        a(relativeLayout, this.r);
                    }
                    if (this.s != null) {
                        RelativeLayout.LayoutParams layoutParams22 = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams22.addRule(12);
                        layoutParams22.addRule(9);
                        this.s.setEllipsize(TextUtils.TruncateAt.END);
                        this.s.setGravity(GravityCompat.START);
                        this.s.setLayoutParams(layoutParams22);
                        this.s.setMaxLines(2);
                        this.s.setTextColor(-1);
                        TextView textView4 = this.s;
                        int i9 = (int) (80.0f * f);
                        if (this.q != null) {
                            i3 = (int) (126.0f * f);
                        } else {
                            i3 = 0;
                        }
                        textView4.setPadding(i9, 0, i3, 0);
                        a(relativeLayout, this.s);
                    }
                    if (this.v != null) {
                        RelativeLayout.LayoutParams layoutParams23 = new RelativeLayout.LayoutParams(-1, (int) (f * 6.0f));
                        layoutParams23.addRule(12);
                        this.v.setLayoutParams(layoutParams23);
                        a(this.v);
                    }
                    x.a((View) this.b.getParent(), -16777216);
                }
            }
        } else if (i2 == 1) {
            RelativeLayout.LayoutParams layoutParams114 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams114.addRule(10);
            this.b.setLayoutParams(layoutParams114);
            a(this.b);
            a(this.y);
            if (this.u != null) {
                a(this.u);
            }
            linearLayout = new LinearLayout(this.d);
            this.w = linearLayout;
            linearLayout.setGravity(112);
            linearLayout.setOrientation(1);
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = (int) (33.0f * f);
            layoutParams.rightMargin = (int) (33.0f * f);
            layoutParams.topMargin = (int) (8.0f * f);
            if (this.q == null) {
                layoutParams.bottomMargin = (int) (16.0f * f);
            } else {
                layoutParams.bottomMargin = (int) (80.0f * f);
            }
            layoutParams.addRule(3, id);
            linearLayout.setLayoutParams(layoutParams);
            a(linearLayout);
            if (this.q != null) {
                RelativeLayout.LayoutParams layoutParams115 = new RelativeLayout.LayoutParams(-1, (int) (64.0f * f));
                layoutParams115.bottomMargin = (int) (16.0f * f);
                layoutParams115.leftMargin = (int) (33.0f * f);
                layoutParams115.rightMargin = (int) (33.0f * f);
                layoutParams115.addRule(1);
                layoutParams115.addRule(12);
                this.q.setLayoutParams(layoutParams115);
                a(this.q);
            }
            if (this.r != null) {
                LinearLayout.LayoutParams layoutParams116 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams116.weight = 2.0f;
                layoutParams116.gravity = 17;
                this.r.setEllipsize(TextUtils.TruncateAt.END);
                this.r.setGravity(17);
                this.r.setLayoutParams(layoutParams116);
                this.r.setMaxLines(2);
                this.r.setPadding(0, 0, 0, 0);
                this.r.setTextColor(this.A);
                this.r.setTextSize(24.0f);
                a(linearLayout, this.r);
            }
            if (this.t != null) {
                LinearLayout.LayoutParams layoutParams117 = new LinearLayout.LayoutParams((int) (64.0f * f), (int) (64.0f * f));
                layoutParams117.weight = 0.0f;
                layoutParams117.gravity = 17;
                this.t.setLayoutParams(layoutParams117);
                a(linearLayout, this.t);
            }
            if (this.s != null) {
                LinearLayout.LayoutParams layoutParams118 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams118.weight = 2.0f;
                layoutParams118.gravity = 16;
                this.s.setEllipsize(TextUtils.TruncateAt.END);
                this.s.setGravity(16);
                this.s.setLayoutParams(layoutParams118);
                this.s.setMaxLines(2);
                this.s.setPadding(0, 0, 0, 0);
                this.s.setTextColor(this.A);
                a(linearLayout, this.s);
            }
            if (this.v != null) {
                RelativeLayout.LayoutParams layoutParams119 = new RelativeLayout.LayoutParams(-1, (int) (f * 6.0f));
                layoutParams119.addRule(3, id);
                this.v.setLayoutParams(layoutParams119);
                a(this.v);
            }
            x.a((View) this.b.getParent(), this.z);
        } else {
            if (this.b.getVideoHeight() > 0) {
                videoWidth = this.b.getVideoWidth() / this.b.getVideoHeight();
            } else {
                videoWidth = -1.0f;
            }
            if (videoWidth > 0.9d || videoWidth >= 1.1d) {
                z = false;
            } else {
                z = true;
            }
            if (z || k()) {
                GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -15658735});
                gradientDrawable4.setCornerRadius(0.0f);
                this.b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                a(this.b);
                a(this.y);
                if (this.u != null) {
                    a(this.u);
                }
                RelativeLayout.LayoutParams layoutParams1110 = new RelativeLayout.LayoutParams(-1, (int) (124.0f * f));
                layoutParams1110.addRule(12);
                relativeLayout = new RelativeLayout(this.d);
                x.a(relativeLayout, gradientDrawable4);
                relativeLayout.setLayoutParams(layoutParams1110);
                relativeLayout.setPadding(i5, 0, i5, i5);
                this.w = relativeLayout;
                if (!this.C) {
                    this.x.a(relativeLayout, aVar);
                }
                a(relativeLayout);
                if (this.q != null) {
                    RelativeLayout.LayoutParams layoutParams1111 = new RelativeLayout.LayoutParams((int) (110.0f * f), (int) (56.0f * f));
                    layoutParams1111.rightMargin = (int) (16.0f * f);
                    layoutParams1111.bottomMargin = (int) (16.0f * f);
                    layoutParams1111.addRule(12);
                    layoutParams1111.addRule(11);
                    this.q.setLayoutParams(layoutParams1111);
                    a(this.q);
                }
                if (this.t != null) {
                    RelativeLayout.LayoutParams layoutParams1112 = new RelativeLayout.LayoutParams((int) (64.0f * f), (int) (64.0f * f));
                    layoutParams1112.addRule(12);
                    layoutParams1112.addRule(9);
                    layoutParams1112.bottomMargin = (int) (8.0f * f);
                    this.t.setLayoutParams(layoutParams1112);
                    a(relativeLayout, this.t);
                }
                if (this.r != null) {
                    RelativeLayout.LayoutParams layoutParams1113 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams1113.bottomMargin = (int) (48.0f * f);
                    layoutParams1113.addRule(12);
                    layoutParams1113.addRule(9);
                    this.r.setEllipsize(TextUtils.TruncateAt.END);
                    this.r.setGravity(GravityCompat.START);
                    this.r.setLayoutParams(layoutParams1113);
                    this.r.setMaxLines(1);
                    TextView textView5 = this.r;
                    int i10 = (int) (80.0f * f);
                    if (this.q != null) {
                        i4 = (int) (126.0f * f);
                    } else {
                        i4 = 0;
                    }
                    textView5.setPadding(i10, 0, i4, 0);
                    this.r.setTextColor(-1);
                    this.r.setTextSize(24.0f);
                    a(relativeLayout, this.r);
                }
                if (this.s != null) {
                    RelativeLayout.LayoutParams layoutParams24 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams24.addRule(12);
                    layoutParams24.addRule(9);
                    this.s.setEllipsize(TextUtils.TruncateAt.END);
                    this.s.setGravity(GravityCompat.START);
                    this.s.setLayoutParams(layoutParams24);
                    this.s.setMaxLines(2);
                    this.s.setTextColor(-1);
                    TextView textView6 = this.s;
                    int i11 = (int) (80.0f * f);
                    if (this.q != null) {
                        i3 = (int) (126.0f * f);
                    } else {
                        i3 = 0;
                    }
                    textView6.setPadding(i11, 0, i3, 0);
                    a(relativeLayout, this.s);
                }
                if (this.v != null) {
                    RelativeLayout.LayoutParams layoutParams25 = new RelativeLayout.LayoutParams(-1, (int) (f * 6.0f));
                    layoutParams25.addRule(12);
                    this.v.setLayoutParams(layoutParams25);
                    a(this.v);
                }
                x.a((View) this.b.getParent(), -16777216);
            } else {
                RelativeLayout.LayoutParams layoutParams26 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams26.addRule(9);
                this.b.setLayoutParams(layoutParams26);
                a(this.b);
                a(this.y);
                if (this.u != null) {
                    a(this.u);
                }
                LinearLayout linearLayout2 = new LinearLayout(this.d);
                this.w = linearLayout2;
                linearLayout2.setGravity(112);
                linearLayout2.setOrientation(1);
                RelativeLayout.LayoutParams layoutParams27 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams27.leftMargin = (int) (16.0f * f);
                layoutParams27.rightMargin = (int) (16.0f * f);
                layoutParams27.topMargin = (int) (8.0f * f);
                layoutParams27.bottomMargin = (int) (80.0f * f);
                layoutParams27.addRule(1, id);
                linearLayout2.setLayoutParams(layoutParams27);
                a(linearLayout2);
                if (this.v != null) {
                    RelativeLayout.LayoutParams layoutParams28 = new RelativeLayout.LayoutParams(-1, (int) (6.0f * f));
                    layoutParams28.addRule(5, id);
                    layoutParams28.addRule(7, id);
                    layoutParams28.addRule(3, id);
                    layoutParams28.topMargin = (int) ((-6.0f) * f);
                    this.v.setLayoutParams(layoutParams28);
                    a(this.v);
                }
                if (this.r != null) {
                    LinearLayout.LayoutParams layoutParams29 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams29.weight = 2.0f;
                    layoutParams29.gravity = 17;
                    this.r.setEllipsize(TextUtils.TruncateAt.END);
                    this.r.setGravity(17);
                    this.r.setLayoutParams(layoutParams29);
                    this.r.setMaxLines(10);
                    this.r.setPadding(0, 0, 0, 0);
                    this.r.setTextColor(this.A);
                    this.r.setTextSize(24.0f);
                    a(linearLayout2, this.r);
                }
                if (this.t != null) {
                    LinearLayout.LayoutParams layoutParams30 = new LinearLayout.LayoutParams((int) (64.0f * f), (int) (64.0f * f));
                    layoutParams30.weight = 0.0f;
                    layoutParams30.gravity = 17;
                    this.t.setLayoutParams(layoutParams30);
                    a(linearLayout2, this.t);
                }
                if (this.s != null) {
                    LinearLayout.LayoutParams layoutParams31 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams31.weight = 2.0f;
                    layoutParams31.gravity = 16;
                    this.s.setEllipsize(TextUtils.TruncateAt.END);
                    this.s.setGravity(17);
                    this.s.setLayoutParams(layoutParams31);
                    this.s.setMaxLines(10);
                    this.s.setPadding(0, 0, 0, 0);
                    this.s.setTextColor(this.A);
                    a(linearLayout2, this.s);
                }
                if (this.q != null) {
                    RelativeLayout.LayoutParams layoutParams32 = new RelativeLayout.LayoutParams(-1, (int) (64.0f * f));
                    layoutParams32.bottomMargin = (int) (16.0f * f);
                    layoutParams32.leftMargin = (int) (16.0f * f);
                    layoutParams32.rightMargin = (int) (16.0f * f);
                    layoutParams32.addRule(1);
                    layoutParams32.addRule(12);
                    layoutParams32.addRule(1, id);
                    this.q.setLayoutParams(layoutParams32);
                    a(this.q);
                }
                x.a((View) this.b.getParent(), this.z);
            }
        }
        View rootView = this.b.getRootView();
        if (rootView != null) {
            rootView.setOnTouchListener(this);
        }
    }

    private void a(View view) {
        if (this.k == null) {
            return;
        }
        this.k.a(view);
    }

    private void a(@Nullable ViewGroup viewGroup, @Nullable View view) {
        if (viewGroup == null || view == null) {
            return;
        }
        viewGroup.addView(view);
    }

    private void b(View view) {
        ViewGroup viewGroup;
        if (view == null || (viewGroup = (ViewGroup) view.getParent()) == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    private boolean k() {
        if (this.b.getVideoHeight() <= 0) {
            return false;
        }
        Rect rect = new Rect();
        this.l.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        if (rect.width() > rect.height()) {
            return ((float) (rect.width() - ((rect.height() * this.b.getVideoWidth()) / this.b.getVideoHeight()))) - (192.0f * x.b) < 0.0f;
        }
        return ((((float) (rect.height() - ((rect.width() * this.b.getVideoHeight()) / this.b.getVideoWidth()))) - (x.b * 64.0f)) - (x.b * 64.0f)) - (40.0f * x.b) < 0.0f;
    }

    private void l() {
        b(this.b);
        b(this.q);
        b(this.r);
        b(this.s);
        b(this.t);
        b(this.v);
        b(this.w);
        b(this.y);
        if (this.u != null) {
            b(this.u);
        }
    }

    static void safedk_h_clinit_acabd69d55bcbe438cfc2c3bf647829e() {
        i = !h.class.desiredAssertionStatus();
        j = h.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.adapters.f
    protected void a() throws JSONException {
        if (this.c == null) {
            Log.e(j, "Unable to add UI without a valid ad response.");
            return;
        }
        String string = this.c.getString("ct");
        String strOptString = this.c.getJSONObject(ApiHelperImpl.PARAM_CONTEXT).optString("orientation");
        if (!strOptString.isEmpty()) {
            this.o = com.facebook.ads.internal.view.c.f.a(Integer.parseInt(strOptString));
        }
        if (this.c.has(TtmlNode.TAG_LAYOUT) && !this.c.isNull(TtmlNode.TAG_LAYOUT)) {
            JSONObject jSONObject = this.c.getJSONObject(TtmlNode.TAG_LAYOUT);
            this.z = (int) jSONObject.optLong("bgColor", this.z);
            this.A = (int) jSONObject.optLong("textColor", this.A);
            this.B = (int) jSONObject.optLong("accentColor", this.B);
            this.C = jSONObject.optBoolean("persistentAdDetails", this.C);
        }
        JSONObject jSONObject2 = this.c.getJSONObject("text");
        this.b.setId(Build.VERSION.SDK_INT >= 17 ? View.generateViewId() : x.a());
        int iC = c();
        Context context = this.d;
        if (iC < 0) {
            iC = 0;
        }
        this.y = new com.facebook.ads.internal.view.i.c.j(context, iC, this.B);
        this.y.setOnTouchListener(this.n);
        this.b.a(this.y);
        if (this.c.has("cta") && !this.c.isNull("cta")) {
            JSONObject jSONObject3 = this.c.getJSONObject("cta");
            this.q = new com.facebook.ads.internal.view.e.a(this.d, this.p, jSONObject3.getString("url"), jSONObject3.getString("text"), this.B, this.b, this.a, string);
            com.facebook.ads.internal.a.c.a(this.d, this.a, string, Uri.parse(jSONObject3.getString("url")), new HashMap());
        }
        if (this.c.has("icon") && !this.c.isNull("icon")) {
            JSONObject jSONObject4 = this.c.getJSONObject("icon");
            this.t = new ImageView(this.d);
            new com.facebook.ads.internal.view.c.d(this.t).a((int) (x.b * 64.0f), (int) (x.b * 64.0f)).a(jSONObject4.getString("url"));
        }
        if (this.c.has("image") && !this.c.isNull("image")) {
            JSONObject jSONObject5 = this.c.getJSONObject("image");
            com.facebook.ads.internal.view.i.c.g gVar = new com.facebook.ads.internal.view.i.c.g(this.d);
            this.b.a(gVar);
            gVar.setImage(jSONObject5.getString("url"));
        }
        String strOptString2 = jSONObject2.optString("title");
        if (!strOptString2.isEmpty()) {
            this.r = new TextView(this.d);
            this.r.setText(strOptString2);
            this.r.setTypeface(Typeface.defaultFromStyle(1));
        }
        String strOptString3 = jSONObject2.optString("subtitle");
        if (!strOptString3.isEmpty()) {
            this.s = new TextView(this.d);
            this.s.setText(strOptString3);
            this.s.setTextSize(16.0f);
        }
        this.v = new com.facebook.ads.internal.view.i.c.n(this.d);
        this.b.a(this.v);
        String strD = d();
        if (!TextUtils.isEmpty(strD)) {
            this.u = new com.facebook.ads.internal.view.i.c.a.C0065a(this.d, "AdChoices", strD, new float[]{0.0f, 0.0f, 8.0f, 0.0f}, string);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
            this.u.setLayoutParams(layoutParams);
        }
        this.b.a(new com.facebook.ads.internal.view.i.c.k(this.d));
        com.facebook.ads.internal.view.i.c.l lVar = new com.facebook.ads.internal.view.i.c.l(this.d);
        this.b.a(lVar);
        com.facebook.ads.internal.view.i.c.d.a aVar = h() ? com.facebook.ads.internal.view.i.c.d.a.c : com.facebook.ads.internal.view.i.c.d.a.a;
        this.b.a(new com.facebook.ads.internal.view.i.c.d(lVar, aVar));
        this.x = new com.facebook.ads.internal.view.i.c.d(new RelativeLayout(this.d), aVar);
        this.b.a(this.x);
    }

    @Override // com.facebook.ads.internal.view.a
    @TargetApi(17)
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        this.l = audienceNetworkActivity;
        if (!i && this.k == null) {
            throw new AssertionError();
        }
        audienceNetworkActivity.addBackButtonInterceptor(this.m);
        l();
        a(this.l.getResources().getConfiguration().orientation);
        if (h()) {
            e();
        } else {
            f();
        }
    }

    public void a(Configuration configuration) {
        l();
        a(configuration.orientation);
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        if (this.b == null || this.b.getState() != com.facebook.ads.internal.view.i.d.d.d) {
            return;
        }
        this.D = this.b.getVideoStartReason();
        this.b.a(false);
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        if (this.b == null || this.D == null) {
            return;
        }
        this.b.a(this.D);
    }

    protected boolean h() {
        if (!i && this.c == null) {
            throw new AssertionError();
        }
        try {
            return this.c.getJSONObject("video").getBoolean("autoplay");
        } catch (Exception e) {
            Log.w(String.valueOf(h.class), "Invalid JSON", e);
            return true;
        }
    }

    public com.facebook.ads.internal.view.c.f i() {
        return this.o;
    }

    public void j() {
        if (this.l != null) {
            this.l.finish();
        }
    }

    @Override // com.facebook.ads.internal.adapters.f, com.facebook.ads.internal.adapters.AdAdapter
    public void onDestroy() {
        if (this.c != null && this.a != null) {
            String strOptString = this.c.optString("ct");
            if (!TextUtils.isEmpty(strOptString)) {
                this.a.l(strOptString, new HashMap());
            }
        }
        if (this.b != null) {
            this.b.g();
        }
        g.a(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.p.a(motionEvent, view.getRootView(), view);
        if (this.b == null) {
            return true;
        }
        this.b.getEventBus().a(new com.facebook.ads.internal.view.i.b.u(view, motionEvent));
        return true;
    }

    @Override // com.facebook.ads.internal.view.a
    public void setListener(com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        this.k = interfaceC0055a;
    }
}
