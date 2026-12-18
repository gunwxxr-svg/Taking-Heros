package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: BodyView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class ea extends LinearLayout implements View.OnTouchListener {

    @NonNull
    private final TextView aP;

    @NonNull
    private final TextView aQ;

    @NonNull
    private final TextView aR;

    @NonNull
    private final LinearLayout aS;

    @NonNull
    private final TextView aT;

    @NonNull
    private final ca aU;

    @NonNull
    private final TextView aV;
    private final boolean aW;

    @NonNull
    private final HashMap<View, Boolean> aX;

    @Nullable
    private LinearLayout.LayoutParams aY;

    @Nullable
    private LinearLayout.LayoutParams aZ;

    @NonNull
    private final cm aw;

    @Nullable
    private LinearLayout.LayoutParams ba;

    @Nullable
    private LinearLayout.LayoutParams bb;

    @Nullable
    private LinearLayout.LayoutParams bc;

    @Nullable
    private LinearLayout.LayoutParams bd;

    @Nullable
    private View.OnClickListener be;

    @Nullable
    private String navigationType;

    /* JADX WARN: Illegal instructions before constructor call */
    public ea(@NonNull Context context, @NonNull cm cmVar, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ea;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cmVar, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ea;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@NonNull af afVar, @NonNull View.OnClickListener onClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ea;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ea;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
            safedk_ea_a_1a9b52587347e52b0679dcd224f3b8bc(afVar, onClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/ea;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
        }
    }

    final void e(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ea;->e(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ea;->e(Z)V");
            safedk_ea_e_40f60b2722d250cc02add709ddb38939(z);
            startTimeStats.stopMeasure("Lcom/my/target/ea;->e(Z)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ea;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ea;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_ea_onTouch_d6f100d663a6a2a68634991018c850bf = safedk_ea_onTouch_d6f100d663a6a2a68634991018c850bf(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/ea;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_ea_onTouch_d6f100d663a6a2a68634991018c850bf;
    }

    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ea;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ea;->setBanner(Lcom/my/target/core/models/banners/h;)V");
            safedk_ea_setBanner_ea92db71231f41b676d3a65328393b1d(banner);
            startTimeStats.stopMeasure("Lcom/my/target/ea;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ea(Context p1, cm p2, boolean p3, StartTimeStats p4) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ea;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ea;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V")) {
            return;
        }
        super(p1);
        this.aX = new HashMap<>();
        this.aP = new TextView(p1);
        this.aQ = new TextView(p1);
        this.aR = new TextView(p1);
        this.aS = new LinearLayout(p1);
        this.aT = new TextView(p1);
        this.aU = new ca(p1);
        this.aV = new TextView(p1);
        cm.a(this.aP, "title_text");
        cm.a(this.aR, "description_text");
        cm.a(this.aT, "disclaimer_text");
        cm.a(this.aU, "stars_view");
        cm.a(this.aV, "votes_text");
        this.aw = p2;
        this.aW = p3;
    }

    public void safedk_ea_setBanner_ea92db71231f41b676d3a65328393b1d(com.my.target.core.models.banners.h p0) {
        this.navigationType = p0.getNavigationType();
        this.aP.setText(p0.getTitle());
        this.aR.setText(p0.getDescription());
        this.aU.setRating(p0.getRating());
        this.aV.setText(String.valueOf(p0.getVotes()));
        if ("store".equals(p0.getNavigationType())) {
            cm.a(this.aQ, "category_text");
            String category = p0.getCategory();
            String subCategory = p0.getSubCategory();
            String str = TextUtils.isEmpty(category) ? "" : "" + category;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(subCategory)) {
                str = str + ", ";
            }
            if (!TextUtils.isEmpty(subCategory)) {
                str = str + subCategory;
            }
            if (!TextUtils.isEmpty(str)) {
                this.aQ.setText(str);
                this.aQ.setVisibility(0);
            } else {
                this.aQ.setVisibility(8);
            }
            this.aS.setVisibility(0);
            if (p0.getVotes() != 0 && p0.getRating() > 0.0f) {
                this.aS.setVisibility(0);
            } else {
                this.aS.setVisibility(8);
            }
            this.aQ.setTextColor(-3355444);
        } else {
            cm.a(this.aQ, "domain_text");
            this.aS.setVisibility(8);
            this.aQ.setText(p0.getDomain());
            this.aS.setVisibility(8);
            this.aQ.setTextColor(-16733198);
        }
        if (TextUtils.isEmpty(p0.getDisclaimer())) {
            this.aT.setVisibility(8);
        } else {
            this.aT.setVisibility(0);
            this.aT.setText(p0.getDisclaimer());
        }
        if (this.aW) {
            this.aP.setTextSize(2, 32.0f);
            this.aR.setTextSize(2, 24.0f);
            this.aT.setTextSize(2, 18.0f);
            this.aQ.setTextSize(2, 18.0f);
            return;
        }
        this.aP.setTextSize(2, 20.0f);
        this.aR.setTextSize(2, 16.0f);
        this.aT.setTextSize(2, 14.0f);
        this.aQ.setTextSize(2, 16.0f);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_ea_a_1a9b52587347e52b0679dcd224f3b8bc(af p0, View.OnClickListener p1) {
        if (p0.cE) {
            setOnClickListener(p1);
            cm.a(this, -1, -3806472);
            return;
        }
        this.be = p1;
        this.aP.setOnTouchListener(this);
        this.aQ.setOnTouchListener(this);
        this.aR.setOnTouchListener(this);
        this.aU.setOnTouchListener(this);
        this.aV.setOnTouchListener(this);
        setOnTouchListener(this);
        this.aX.put(this.aP, Boolean.valueOf(p0.cs));
        if ("store".equals(this.navigationType)) {
            this.aX.put(this.aQ, Boolean.valueOf(p0.cC));
        } else {
            this.aX.put(this.aQ, Boolean.valueOf(p0.cB));
        }
        this.aX.put(this.aR, Boolean.valueOf(p0.ct));
        this.aX.put(this.aU, Boolean.valueOf(p0.cw));
        this.aX.put(this.aV, Boolean.valueOf(p0.cx));
        this.aX.put(this, Boolean.valueOf(p0.cD));
    }

    public boolean safedk_ea_onTouch_d6f100d663a6a2a68634991018c850bf(View p0, MotionEvent p1) {
        if (!this.aX.containsKey(p0)) {
            return false;
        }
        if (!this.aX.get(p0).booleanValue()) {
            return true;
        }
        switch (p1.getAction()) {
            case 0:
                setBackgroundColor(-3806472);
                break;
            case 1:
                setBackgroundColor(-1);
                if (this.be != null) {
                    this.be.onClick(p0);
                }
                break;
            case 3:
                setBackgroundColor(-1);
                break;
        }
        return true;
    }

    void safedk_ea_e_40f60b2722d250cc02add709ddb38939(boolean p0) {
        this.aP.setGravity(1);
        this.aP.setTextColor(-16777216);
        this.aY = new LinearLayout.LayoutParams(-2, -2);
        this.aY.gravity = 1;
        this.aY.leftMargin = this.aw.n(8);
        this.aY.rightMargin = this.aw.n(8);
        if (p0) {
            this.aY.topMargin = this.aw.n(4);
        } else {
            this.aY.topMargin = this.aw.n(32);
        }
        this.aP.setLayoutParams(this.aY);
        this.aZ = new LinearLayout.LayoutParams(-2, -2);
        this.aZ.gravity = 1;
        this.aQ.setLayoutParams(this.aZ);
        this.aR.setGravity(1);
        this.aR.setTextColor(-16777216);
        this.ba = new LinearLayout.LayoutParams(-2, -2);
        if (p0) {
            this.ba.topMargin = this.aw.n(4);
        } else {
            this.ba.topMargin = this.aw.n(8);
        }
        this.ba.gravity = 1;
        if (p0) {
            this.ba.leftMargin = this.aw.n(4);
            this.ba.rightMargin = this.aw.n(4);
        } else {
            this.ba.leftMargin = this.aw.n(16);
            this.ba.rightMargin = this.aw.n(16);
        }
        this.aR.setLayoutParams(this.ba);
        this.aS.setOrientation(0);
        this.bc = new LinearLayout.LayoutParams(-2, -2);
        this.bc.gravity = 1;
        this.aS.setLayoutParams(this.bc);
        this.bb = new LinearLayout.LayoutParams(this.aw.n(73), this.aw.n(12));
        this.bb.topMargin = this.aw.n(4);
        this.bb.rightMargin = this.aw.n(4);
        this.aU.setLayoutParams(this.bb);
        this.aV.setTextColor(-6710887);
        this.aV.setTextSize(2, 14.0f);
        this.aT.setTextColor(-6710887);
        this.aT.setGravity(1);
        this.bd = new LinearLayout.LayoutParams(-2, -2);
        this.bd.gravity = 1;
        if (p0) {
            this.bd.leftMargin = this.aw.n(4);
            this.bd.rightMargin = this.aw.n(4);
        } else {
            this.bd.leftMargin = this.aw.n(16);
            this.bd.rightMargin = this.aw.n(16);
        }
        this.bd.gravity = 1;
        this.aT.setLayoutParams(this.bd);
        TextView textView = this.aP;
        if (textView != null) {
            addView(textView);
        }
        TextView textView2 = this.aQ;
        if (textView2 != null) {
            addView(textView2);
        }
        LinearLayout linearLayout = this.aS;
        if (linearLayout != null) {
            addView(linearLayout);
        }
        TextView textView3 = this.aR;
        if (textView3 != null) {
            addView(textView3);
        }
        TextView textView4 = this.aT;
        if (textView4 != null) {
            addView(textView4);
        }
        LinearLayout linearLayout2 = this.aS;
        ca caVar = this.aU;
        if (caVar != null) {
            linearLayout2.addView(caVar);
        }
        LinearLayout linearLayout3 = this.aS;
        TextView textView5 = this.aV;
        if (textView5 != null) {
            linearLayout3.addView(textView5);
        }
    }
}
