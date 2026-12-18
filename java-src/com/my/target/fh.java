package com.my.target;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Base64;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AdTitle.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fh extends RelativeLayout {

    @NonNull
    private final TextView n;

    @NonNull
    private final View o;

    @Nullable
    private a p;

    @Nullable
    private String title;

    /* JADX INFO: compiled from: AdTitle.java */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        void bh();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fh(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/fh;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ a a(fh fhVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;->a(Lcom/my/target/fh;)Lcom/my/target/fh$a;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fh;->a(Lcom/my/target/fh;)Lcom/my/target/fh$a;");
        a aVarSafedk_fh_a_20a5a6ff22344ceb76c8f5b856393da1 = safedk_fh_a_20a5a6ff22344ceb76c8f5b856393da1(fhVar);
        startTimeStats.stopMeasure("Lcom/my/target/fh;->a(Lcom/my/target/fh;)Lcom/my/target/fh$a;");
        return aVarSafedk_fh_a_20a5a6ff22344ceb76c8f5b856393da1;
    }

    @Nullable
    public final a getOnCloseClickListener() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;->getOnCloseClickListener()Lcom/my/target/fh$a;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fh;->getOnCloseClickListener()Lcom/my/target/fh$a;");
        a aVarSafedk_fh_getOnCloseClickListener_c7f6cf04fbe5bdbaad5363c20202b3ac = safedk_fh_getOnCloseClickListener_c7f6cf04fbe5bdbaad5363c20202b3ac();
        startTimeStats.stopMeasure("Lcom/my/target/fh;->getOnCloseClickListener()Lcom/my/target/fh$a;");
        return aVarSafedk_fh_getOnCloseClickListener_c7f6cf04fbe5bdbaad5363c20202b3ac;
    }

    @Nullable
    public final String getTitle() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;->getTitle()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fh;->getTitle()Ljava/lang/String;");
        String strSafedk_fh_getTitle_2abe6590e7e898d077d51917e1ea3e7a = safedk_fh_getTitle_2abe6590e7e898d077d51917e1ea3e7a();
        startTimeStats.stopMeasure("Lcom/my/target/fh;->getTitle()Ljava/lang/String;");
        return strSafedk_fh_getTitle_2abe6590e7e898d077d51917e1ea3e7a;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void setMainColor(int color) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;->setMainColor(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fh;->setMainColor(I)V");
            safedk_fh_setMainColor_c9527c68bdef5c350cb5afb8e9ba14ad(color);
            startTimeStats.stopMeasure("Lcom/my/target/fh;->setMainColor(I)V");
        }
    }

    public final void setOnCloseClickListener(@Nullable a onCloseClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;->setOnCloseClickListener(Lcom/my/target/fh$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fh;->setOnCloseClickListener(Lcom/my/target/fh$a;)V");
            safedk_fh_setOnCloseClickListener_1dcd843804c2de57553ecc7a0f8062f9(onCloseClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/fh;->setOnCloseClickListener(Lcom/my/target/fh$a;)V");
        }
    }

    public final void setStripeColor(int color) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;->setStripeColor(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fh;->setStripeColor(I)V");
            safedk_fh_setStripeColor_39ec34074211e8b8b14018ae4607a518(color);
            startTimeStats.stopMeasure("Lcom/my/target/fh;->setStripeColor(I)V");
        }
    }

    public final void setTitle(@Nullable String title) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;->setTitle(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fh;->setTitle(Ljava/lang/String;)V");
            safedk_fh_setTitle_e02a020fc795d493d9608134b90790d8(title);
            startTimeStats.stopMeasure("Lcom/my/target/fh;->setTitle(Ljava/lang/String;)V");
        }
    }

    public final void setTitleColor(int color) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;->setTitleColor(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fh;->setTitleColor(I)V");
            safedk_fh_setTitleColor_61204af6e590ea82d726a9bc93da06b3(color);
            startTimeStats.stopMeasure("Lcom/my/target/fh;->setTitleColor(I)V");
        }
    }

    static a safedk_fh_a_20a5a6ff22344ceb76c8f5b856393da1(fh p0) {
        return p0.p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private fh(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fh;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/fh;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.n = new TextView(p1);
        this.n.setTextColor(-1);
        this.n.setTypeface(null, 1);
        this.n.setTextSize(2, 20.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) TypedValue.applyDimension(1, 8.0f, getContext().getResources().getDisplayMetrics());
        layoutParams.addRule(15);
        layoutParams.addRule(1, 256);
        View view = this.n;
        if (view != null) {
            addView(view, layoutParams);
        }
        setBackgroundColor(-7829368);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (p1.getResources().getDisplayMetrics().density + 0.5f));
        layoutParams2.addRule(12);
        this.o = new View(p1);
        this.o.setBackgroundColor(-10066330);
        View view2 = this.o;
        if (view2 != null) {
            addView(view2, layoutParams2);
        }
        by byVar = new by(p1);
        byte[] bArrDecode = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAAGXRFWHRTb2Z0d2FyZQBBZG9iZSBJbWFnZVJlYWR5ccllPAAAARNJREFUeNrs2osNgCAMhGFK3H/lGhcwKC30jmOD/1PkEc3d28mjt8OHAAQgAAEIQAACEMCO4ScDeBWEXuDJ+0kAXm069EJz3pkBRuKMFaBs/AqA0vHZAOXjMwEg4rMAYOIzAKDiowHg4iMBIOOjAGDjIwCg42cB4ONnACji/wLQxD/jSojfer7/+iB6QjzU6CfHr7oPoAAwvQGkCF9XAWNbBv98A0binBmACmFmFaBAmF0G4REi9gHQCFEbIViEyJ0gJEL0VhgOIeMsAIWQdRiCQcg8DUIgZB+HyyOsuA8ojbDqQqQswsobIQtAggZ4izT2KfAWS/uLzAgC7S8yUR9GaoAmAAEIQAACEIAABLBz3AIMAMj9LYGJKTxCAAAAAElFTkSuQmCC", 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = 420;
        options.inTargetDensity = p1.getResources().getDisplayMetrics().densityDpi;
        byVar.b(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), false);
        byVar.setId(256);
        byVar.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.fh.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                if (fh.a(fh.this) != null) {
                    fh.a(fh.this).bh();
                }
            }
        });
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = (int) TypedValue.applyDimension(1, 5.0f, getContext().getResources().getDisplayMetrics());
        layoutParams3.addRule(15);
        layoutParams3.addRule(9);
        byVar.setLayoutParams(layoutParams3);
        if (byVar != null) {
            addView(byVar);
        }
    }

    @Nullable
    public String safedk_fh_getTitle_2abe6590e7e898d077d51917e1ea3e7a() {
        return this.title;
    }

    public void safedk_fh_setTitle_e02a020fc795d493d9608134b90790d8(String p0) {
        this.title = p0;
        this.n.setText(p0);
    }

    public void safedk_fh_setStripeColor_39ec34074211e8b8b14018ae4607a518(int p0) {
        this.o.setBackgroundColor(p0);
    }

    public void safedk_fh_setMainColor_c9527c68bdef5c350cb5afb8e9ba14ad(int p0) {
        setBackgroundColor(p0);
    }

    public void safedk_fh_setTitleColor_61204af6e590ea82d726a9bc93da06b3(int p0) {
        this.n.setTextColor(p0);
    }

    @Nullable
    public a safedk_fh_getOnCloseClickListener_c7f6cf04fbe5bdbaad5363c20202b3ac() {
        return this.p;
    }

    public void safedk_fh_setOnCloseClickListener_1dcd843804c2de57553ecc7a0f8062f9(a p0) {
        this.p = p0;
    }
}
