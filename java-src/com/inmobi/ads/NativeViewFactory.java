package com.inmobi.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.inmobi.rendering.CustomView;
import com.inmobi.rendering.InMobiAdActivity;
import com.inmobi.rendering.RenderView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
class NativeViewFactory {
    private static final String a = null;

    @NonNull
    private static final Map<Class, Integer> c = null;

    @Nullable
    private static volatile WeakReference<NativeViewFactory> e;
    private static WeakReference<Context> f;
    private static int g;
    private static int h;
    private int b;

    @NonNull
    private Map<Integer, c> d;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeViewFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeViewFactory;-><clinit>()V");
            safedk_NativeViewFactory_clinit_0c178b060f1b2c2334821cc638b6af07();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeViewFactory;-><clinit>()V");
        }
    }

    public static RequestCreator safedk_Picasso_load_d97368331abef2da89bcfffedb5e1ffb(Picasso p0, String p1) {
        Logger.d("Picasso|SafeDK: Call> Lcom/squareup/picasso/Picasso;->load(Ljava/lang/String;)Lcom/squareup/picasso/RequestCreator;");
        if (!DexBridge.isSDKEnabled("com.squareup.picasso")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/Picasso;->load(Ljava/lang/String;)Lcom/squareup/picasso/RequestCreator;");
        RequestCreator requestCreatorLoad = p0.load(p1);
        startTimeStats.stopMeasure("Lcom/squareup/picasso/Picasso;->load(Ljava/lang/String;)Lcom/squareup/picasso/RequestCreator;");
        return requestCreatorLoad;
    }

    public static void safedk_RequestCreator_into_e35802f3a6cdf12af63c81513de1c71d(RequestCreator p0, ImageView p1, Callback p2) {
        Logger.d("Picasso|SafeDK: Call> Lcom/squareup/picasso/RequestCreator;->into(Landroid/widget/ImageView;Lcom/squareup/picasso/Callback;)V");
        if (DexBridge.isSDKEnabled("com.squareup.picasso")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/RequestCreator;->into(Landroid/widget/ImageView;Lcom/squareup/picasso/Callback;)V");
            p0.into(p1, p2);
            startTimeStats.stopMeasure("Lcom/squareup/picasso/RequestCreator;->into(Landroid/widget/ImageView;Lcom/squareup/picasso/Callback;)V");
        }
    }

    static /* synthetic */ int a(NativeViewFactory nativeViewFactory) {
        int i = nativeViewFactory.b;
        nativeViewFactory.b = i + 1;
        return i;
    }

    static /* synthetic */ int b(NativeViewFactory nativeViewFactory) {
        int i = nativeViewFactory.b;
        nativeViewFactory.b = i - 1;
        return i;
    }

    static void safedk_NativeViewFactory_clinit_0c178b060f1b2c2334821cc638b6af07() {
        a = NativeViewFactory.class.getSimpleName();
        g = 1;
        h = 1;
        HashMap map = new HashMap();
        c = map;
        map.put(at.class, 0);
        c.put(bl.class, 1);
        c.put(bk.class, 2);
        c.put(NativeContainerLayout.class, 3);
        c.put(ImageView.class, 6);
        c.put(NativeVideoWrapper.class, 7);
        c.put(b.class, 4);
        c.put(Button.class, 5);
        c.put(NativeTimerView.class, 8);
        c.put(RenderView.class, 9);
        c.put(GifView.class, 10);
    }

    private abstract class c {

        @NonNull
        LinkedList<View> b = new LinkedList<>();
        private int a = 0;
        private int d = 0;

        protected abstract View a(@NonNull Context context);

        public c() {
        }

        public boolean a(@NonNull View view) {
            NativeViewFactory.b(view);
            view.setOnClickListener(null);
            this.b.addLast(view);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            NativeViewFactory.a(NativeViewFactory.this);
            return true;
        }

        public final View a(@NonNull Context context, ag agVar, com.inmobi.ads.b bVar) {
            View viewRemoveFirst;
            WeakReference unused = NativeViewFactory.f = new WeakReference(context);
            if (this.b.isEmpty()) {
                this.a++;
                viewRemoveFirst = a(context);
            } else {
                this.d++;
                viewRemoveFirst = this.b.removeFirst();
                NativeViewFactory.b(NativeViewFactory.this);
            }
            a(viewRemoveFirst, agVar, bVar);
            return viewRemoveFirst;
        }

        public String toString() {
            return "Size:" + this.b.size() + " Miss Count:" + this.a + " Hit Count:" + this.d;
        }

        protected void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
            view.setVisibility(agVar.x);
            view.setOnClickListener(null);
        }
    }

    static void a(int i) {
        g = i;
    }

    static void b(int i) {
        h = i;
    }

    static int c(int i) {
        Context context = f.get();
        return ((context == null || !(context instanceof InMobiAdActivity)) && g != 0) ? (int) (((double) i) * ((((double) g) * 1.0d) / ((double) h))) : i;
    }

    @SuppressLint({"UseSparseArrays"})
    private NativeViewFactory(Context context) {
        f = new WeakReference<>(context);
        this.d = new HashMap();
        this.d.put(0, new c() { // from class: com.inmobi.ads.NativeViewFactory.1
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new at(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a(view, agVar.c);
            }
        });
        this.d.put(3, new c() { // from class: com.inmobi.ads.NativeViewFactory.6
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new NativeContainerLayout(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a(view, agVar.c);
            }
        });
        this.d.put(1, new c() { // from class: com.inmobi.ads.NativeViewFactory.7
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new bl(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a(view, agVar.c);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            public final boolean a(@NonNull View view) {
                ((bl) view).a = null;
                return super.a(view);
            }
        });
        this.d.put(2, new c() { // from class: com.inmobi.ads.NativeViewFactory.8
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new bk(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a(view, agVar.c);
            }
        });
        this.d.put(6, new c() { // from class: com.inmobi.ads.NativeViewFactory.9
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new ImageView(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a((ImageView) view, agVar);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            public final boolean a(@NonNull View view) {
                if (!(view instanceof ImageView)) {
                    return false;
                }
                ((ImageView) view).setImageDrawable(null);
                return super.a(view);
            }
        });
        this.d.put(10, new c() { // from class: com.inmobi.ads.NativeViewFactory.10
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new GifView(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a(NativeViewFactory.this, (GifView) view, agVar);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            public final boolean a(@NonNull View view) {
                if (!(view instanceof GifView)) {
                    return false;
                }
                ((GifView) view).setMovie(null);
                return super.a(view);
            }
        });
        this.d.put(7, new c() { // from class: com.inmobi.ads.NativeViewFactory.11
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new NativeVideoWrapper(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a((NativeVideoWrapper) view, agVar);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            @TargetApi(15)
            public final boolean a(@NonNull View view) {
                if (!(view instanceof NativeVideoWrapper)) {
                    return false;
                }
                ((NativeVideoWrapper) view).getProgressBar().setVisibility(8);
                ((NativeVideoWrapper) view).getPoster().setImageBitmap(null);
                ((NativeVideoWrapper) view).getVideoView().a();
                return super.a(view);
            }
        });
        this.d.put(4, new c() { // from class: com.inmobi.ads.NativeViewFactory.12
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new b(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a((TextView) view, agVar);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            public final boolean a(@NonNull View view) {
                if (!(view instanceof TextView)) {
                    return false;
                }
                NativeViewFactory.a((TextView) view);
                return super.a(view);
            }
        });
        this.d.put(5, new c() { // from class: com.inmobi.ads.NativeViewFactory.13
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new Button(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.b((Button) view, agVar);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            public final boolean a(@NonNull View view) {
                if (!(view instanceof Button)) {
                    return false;
                }
                NativeViewFactory.a((TextView) view);
                return super.a(view);
            }
        });
        this.d.put(8, new c() { // from class: com.inmobi.ads.NativeViewFactory.2
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new NativeTimerView(context2.getApplicationContext());
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a(NativeViewFactory.this, (NativeTimerView) view, agVar);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            public final boolean a(@NonNull View view) {
                return (view instanceof NativeTimerView) && super.a(view);
            }
        });
        this.d.put(9, new c() { // from class: com.inmobi.ads.NativeViewFactory.3
            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final View a(@NonNull Context context2) {
                return new RenderView(context2.getApplicationContext(), new AdContainer.RenderingProperties(AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE), null, null);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            protected final void a(@NonNull View view, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
                super.a(view, agVar, bVar);
                NativeViewFactory.a((RenderView) view, agVar, bVar);
            }

            @Override // com.inmobi.ads.NativeViewFactory.c
            public final boolean a(@NonNull View view) {
                return (view instanceof RenderView) && !((RenderView) view).v && super.a(view);
            }
        });
    }

    public static NativeViewFactory a(Context context) {
        NativeViewFactory nativeViewFactory = e == null ? null : e.get();
        if (nativeViewFactory == null) {
            synchronized (NativeViewFactory.class) {
                nativeViewFactory = e == null ? null : e.get();
                if (nativeViewFactory == null) {
                    nativeViewFactory = new NativeViewFactory(context);
                    e = new WeakReference<>(nativeViewFactory);
                }
            }
        }
        return nativeViewFactory;
    }

    public final void a(@NonNull View view) {
        if ((view instanceof at) || (view instanceof NativeContainerLayout)) {
            NativeContainerLayout nativeContainerLayout = (NativeContainerLayout) view;
            if (nativeContainerLayout.getChildCount() != 0) {
                Stack stack = new Stack();
                stack.push(nativeContainerLayout);
                while (!stack.isEmpty()) {
                    NativeContainerLayout nativeContainerLayout2 = (NativeContainerLayout) stack.pop();
                    for (int childCount = nativeContainerLayout2.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = nativeContainerLayout2.getChildAt(childCount);
                        nativeContainerLayout2.removeViewAt(childCount);
                        if (childAt instanceof NativeContainerLayout) {
                            stack.push((NativeContainerLayout) childAt);
                        } else {
                            c(childAt);
                        }
                    }
                    c(nativeContainerLayout2);
                }
                return;
            }
        }
        c(view);
    }

    private void c(@NonNull View view) {
        c cVarB;
        int iIntValue = c.get(view.getClass()).intValue();
        if (-1 == iIntValue) {
            new StringBuilder("View type unknown, ignoring recycle:").append(view);
            return;
        }
        c cVar = this.d.get(Integer.valueOf(iIntValue));
        if (cVar == null) {
            new StringBuilder("Unsupported AssetType:").append(iIntValue).append(" failed to recycle view");
            return;
        }
        if (this.b >= 300 && (cVarB = b()) != null && cVarB.b.size() > 0) {
            cVarB.b.removeFirst();
        }
        cVar.a(view);
    }

    @Nullable
    private c b() {
        c value;
        int size;
        int i = 0;
        c cVar = null;
        for (Map.Entry<Integer, c> entry : this.d.entrySet()) {
            if (entry.getValue().b.size() > i) {
                value = entry.getValue();
                size = value.b.size();
            } else {
                value = cVar;
                size = i;
            }
            cVar = value;
            i = size;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, ImageView imageView) {
        if (imageView.getDrawable() != null) {
            return;
        }
        float f2 = com.inmobi.commons.core.utilities.b.c.a().c;
        CustomView customView = new CustomView(context, f2, 0);
        customView.layout(0, 0, (int) (c(40) * f2), (int) (f2 * c(40)));
        customView.setDrawingCacheEnabled(true);
        customView.buildDrawingCache();
        imageView.setImageBitmap(customView.getDrawingCache());
    }

    /* JADX INFO: loaded from: classes.dex */
    static class PicassoCallback implements Callback {
        private WeakReference<Context> a;
        private WeakReference<ImageView> b;
        private ag c;

        PicassoCallback(Context context, ImageView imageView, ag agVar) {
            this.a = new WeakReference<>(context);
            this.b = new WeakReference<>(imageView);
            this.c = agVar;
        }

        @Override // com.squareup.picasso.Callback
        public void onSuccess() {
        }

        @Override // com.squareup.picasso.Callback
        public void onError() {
            NativeViewFactory.a(this.a.get(), this.b.get(), this.c);
        }
    }

    private static final class a implements Runnable {
        private WeakReference<Context> a;
        private WeakReference<ImageView> b;

        a(Context context, ImageView imageView) {
            this.a = new WeakReference<>(context);
            this.b = new WeakReference<>(imageView);
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.a.get();
            ImageView imageView = this.b.get();
            if (context != null && imageView != null) {
                NativeViewFactory.b(context, imageView);
            }
        }
    }

    private static void a(@NonNull TextView textView, String[] strArr) {
        int paintFlags = textView.getPaintFlags();
        int i = 0;
        for (String str : strArr) {
            switch (str) {
                case "bold":
                    i |= 1;
                    break;
                case "italic":
                    i |= 2;
                    break;
                case "strike":
                    paintFlags |= 16;
                    break;
                case "underline":
                    paintFlags |= 8;
                    break;
            }
        }
        textView.setTypeface(Typeface.DEFAULT, i);
        textView.setPaintFlags(paintFlags);
    }

    @TargetApi(21)
    static void a(View view, @NonNull ah ahVar) {
        int color = Color.parseColor("#00000000");
        try {
            color = Color.parseColor(ahVar.e());
        } catch (IllegalArgumentException e2) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
        }
        view.setBackgroundColor(color);
        if ("line" == ahVar.a()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(color);
            if ("curved" == ahVar.b()) {
                gradientDrawable.setCornerRadius(ahVar.c());
            }
            int color2 = Color.parseColor("#ff000000");
            try {
                color2 = Color.parseColor(ahVar.d());
            } catch (IllegalArgumentException e3) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
            }
            gradientDrawable.setStroke(1, color2);
            if (Build.VERSION.SDK_INT < 16) {
                view.setBackgroundDrawable(gradientDrawable);
            } else {
                view.setBackground(gradientDrawable);
            }
        }
    }

    @SuppressLint({"AppCompatCustomView"})
    private static final class b extends TextView {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(Context context) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeViewFactory$b;-><init>(Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeViewFactory$b;-><init>(Landroid/content/Context;)V");
        }

        @Override // android.widget.TextView, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        @Override // android.view.View
        protected final void onSizeChanged(int i, int i2, int i3, int i4) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeViewFactory$b;->onSizeChanged(IIII)V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                super.onSizeChanged(i, i2, i3, i4);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeViewFactory$b;->onSizeChanged(IIII)V");
            safedk_NativeViewFactory$b_onSizeChanged_a694bf9e69a70a37b2cd02c194317fef(i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeViewFactory$b;->onSizeChanged(IIII)V");
        }

        @Override // android.widget.TextView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeViewFactory$b;->onTouchEvent(Landroid/view/MotionEvent;)Z");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                super.onTouchEvent(motionEvent);
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeViewFactory$b;->onTouchEvent(Landroid/view/MotionEvent;)Z");
            boolean zSafedk_NativeViewFactory$b_onTouchEvent_c844de14b79ad48750f1f5cb94b12632 = safedk_NativeViewFactory$b_onTouchEvent_c844de14b79ad48750f1f5cb94b12632(motionEvent);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeViewFactory$b;->onTouchEvent(Landroid/view/MotionEvent;)Z");
            return zSafedk_NativeViewFactory$b_onTouchEvent_c844de14b79ad48750f1f5cb94b12632;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private b(Context p1, StartTimeStats p2) {
            super(p1);
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeViewFactory$b;-><init>(Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeViewFactory$b;-><init>(Landroid/content/Context;)V")) {
                super(p1);
            }
        }

        public boolean safedk_NativeViewFactory$b_onTouchEvent_c844de14b79ad48750f1f5cb94b12632(MotionEvent p0) {
            return false;
        }

        protected void safedk_NativeViewFactory$b_onSizeChanged_a694bf9e69a70a37b2cd02c194317fef(int p0, int p1, int p2, int p3) {
            super.onSizeChanged(p0, p1, p2, p3);
            int lineHeight = getLineHeight() > 0 ? p1 / getLineHeight() : 0;
            if (lineHeight > 0) {
                setSingleLine(false);
                setLines(lineHeight);
            }
            if (lineHeight == 1) {
                setSingleLine();
            }
        }
    }

    @Nullable
    public final View a(@NonNull Context context, @NonNull ag agVar, @NonNull com.inmobi.ads.b bVar) {
        int i;
        if (agVar instanceof ai) {
            ai aiVar = (ai) agVar;
            if ("root".equalsIgnoreCase(aiVar.d)) {
                i = 0;
            } else if ("card_scrollable".equalsIgnoreCase(aiVar.d)) {
                switch (aiVar.A) {
                    case 1:
                        i = 2;
                        break;
                    default:
                        i = 1;
                        break;
                }
            } else {
                i = 3;
            }
        } else {
            switch (agVar.b) {
                case "TEXT":
                    i = 4;
                    break;
                case "IMAGE":
                case "ICON":
                    i = 6;
                    break;
                case "VIDEO":
                    i = 7;
                    break;
                case "CTA":
                    i = 5;
                    break;
                case "TIMER":
                    i = 8;
                    break;
                case "WEBVIEW":
                    i = 9;
                    break;
                case "GIF":
                    i = 10;
                    break;
                default:
                    i = -1;
                    break;
            }
        }
        if (-1 == i) {
            new StringBuilder("Unsupported AssetType:").append(agVar.b).append(" failed to instantiate view ");
            return null;
        }
        return this.d.get(Integer.valueOf(i)).a(context, agVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(17)
    public static Button b(@NonNull Button button, @NonNull ag agVar) {
        aj.a aVar = (aj.a) agVar.c;
        button.setLayoutParams(new ViewGroup.LayoutParams(c(aVar.a.x), c(aVar.a.y)));
        button.setText((CharSequence) agVar.e);
        button.setTextSize(1, c(aVar.h()));
        int color = Color.parseColor("#ff000000");
        try {
            color = Color.parseColor(aVar.i());
        } catch (IllegalArgumentException e2) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
        }
        button.setTextColor(color);
        int color2 = Color.parseColor("#00000000");
        try {
            color2 = Color.parseColor(aVar.e());
        } catch (IllegalArgumentException e3) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
        }
        button.setBackgroundColor(color2);
        if (Build.VERSION.SDK_INT >= 17) {
            button.setTextAlignment(4);
        }
        button.setGravity(17);
        a(button, aVar.j());
        a(button, aVar);
        return button;
    }

    public static ViewGroup.LayoutParams a(@NonNull ag agVar, @NonNull ViewGroup viewGroup) {
        Point point = agVar.c.a;
        Point point2 = agVar.c.c;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(c(point.x), c(point.y));
        if (viewGroup instanceof NativeContainerLayout) {
            NativeContainerLayout.a aVar = new NativeContainerLayout.a(c(point.x), c(point.y));
            NativeContainerLayout.a aVar2 = aVar;
            int iC = c(point2.x);
            int iC2 = c(point2.y);
            aVar2.a = iC;
            aVar2.b = iC2;
            return aVar;
        }
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(c(point.x), c(point.y));
            layoutParams2.setMargins(c(point2.x), c(point2.y), 0, 0);
            return layoutParams2;
        }
        if (viewGroup instanceof AbsListView) {
            return new AbsListView.LayoutParams(c(point.x), c(point.y));
        }
        if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(c(point.x), c(point.y));
            layoutParams3.setMargins(c(point2.x), c(point2.y), 0, 0);
            return layoutParams3;
        }
        new StringBuilder("Could not set layout params for Parent:").append(viewGroup.getClass().getSimpleName());
        return layoutParams;
    }

    static /* synthetic */ void b(View view) {
        if (Build.VERSION.SDK_INT < 16) {
            view.setBackgroundDrawable(null);
        } else {
            view.setBackground(null);
        }
    }

    static /* synthetic */ void a(ImageView imageView, ag agVar) {
        int i;
        int i2;
        int i3;
        int i4;
        String str = (String) agVar.e;
        if (str == null) {
            return;
        }
        int iC = c(agVar.c.a.x);
        int iC2 = c(agVar.c.a.y);
        switch (agVar.c.f()) {
            case "aspectFit":
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                break;
            case "aspectFill":
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                break;
            default:
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                break;
        }
        Context context = f.get();
        if (context != null && iC > 0 && iC2 > 0 && str.trim().length() != 0) {
            safedk_RequestCreator_into_e35802f3a6cdf12af63c81513de1c71d(safedk_Picasso_load_d97368331abef2da89bcfffedb5e1ffb(be.a(context), str), imageView, new PicassoCallback(context, imageView, agVar));
            if ("cross_button".equalsIgnoreCase(agVar.d) && agVar.r.length() == 0) {
                new Handler().postDelayed(new a(context, imageView), 2000L);
            }
        }
        ag agVar2 = agVar.t;
        if (agVar2 == null || "line" != agVar2.c.a()) {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        } else {
            i4 = agVar2.c.c.x == agVar.c.c.x ? 1 : 0;
            i2 = c(agVar2.c.a.x) == c(agVar.c.a.x) + agVar.c.c.x ? 1 : 0;
            i3 = c(agVar2.c.c.y) == c(agVar.c.c.y) ? 1 : 0;
            int i5 = c(agVar2.c.a.y) == c(agVar.c.a.y) + c(agVar.c.c.y) ? 1 : 0;
            if (c(agVar2.c.a.x) == c(agVar.c.a.x)) {
                i = i5;
                i2 = 1;
                i4 = 1;
            } else {
                i = i5;
            }
        }
        if (Build.VERSION.SDK_INT < 17) {
            imageView.setPadding(i4, i3, i2, i);
        } else {
            imageView.setPaddingRelative(i4, i3, i2, i);
        }
        a(imageView, agVar.c);
    }

    static /* synthetic */ void a(NativeViewFactory nativeViewFactory, final GifView gifView, ag agVar) {
        gifView.setLayoutParams(new ViewGroup.LayoutParams(c(agVar.c.a.x), c(agVar.c.a.y)));
        gifView.setMovie(((am) agVar).z);
        gifView.setGifCallbacks(new GifView.a() { // from class: com.inmobi.ads.NativeViewFactory.5
            @Override // com.inmobi.ads.GifView.a
            public final void a() {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.NativeViewFactory.5.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        gifView.setMovieTime(0);
                        gifView.setPaused(false);
                    }
                });
            }
        });
        a(gifView, agVar.c);
    }

    static /* synthetic */ void a(NativeVideoWrapper nativeVideoWrapper, ag agVar) {
        if (Build.VERSION.SDK_INT < 15) {
            return;
        }
        a(nativeVideoWrapper, agVar.c);
        if (agVar.w != null) {
            nativeVideoWrapper.setPosterImage((Bitmap) agVar.w);
        }
        nativeVideoWrapper.getProgressBar().setVisibility(0);
    }

    static /* synthetic */ void a(TextView textView, ag agVar) {
        aw.a aVar = (aw.a) agVar.c;
        textView.setLayoutParams(new ViewGroup.LayoutParams(c(aVar.a.x), c(aVar.a.y)));
        textView.setText((CharSequence) agVar.e);
        textView.setTypeface(Typeface.DEFAULT);
        switch (aVar.p) {
            case 1:
                textView.setGravity(8388629);
                break;
            case 2:
                textView.setGravity(17);
                break;
            default:
                textView.setGravity(8388627);
                break;
        }
        textView.setTextSize(1, c(aVar.h()));
        int color = Color.parseColor("#ff000000");
        try {
            color = Color.parseColor(aVar.i());
        } catch (IllegalArgumentException e2) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
        }
        textView.setTextColor(color);
        int color2 = Color.parseColor("#00000000");
        try {
            color2 = Color.parseColor(aVar.e());
        } catch (IllegalArgumentException e3) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
        }
        textView.setBackgroundColor(color2);
        if (Build.VERSION.SDK_INT >= 17) {
            textView.setTextAlignment(1);
        }
        a(textView, aVar.j());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setHorizontallyScrolling(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        a(textView, aVar);
    }

    static /* synthetic */ void a(TextView textView) {
        textView.setTypeface(Typeface.DEFAULT, 0);
        textView.setPaintFlags(textView.getPaintFlags() & (-17));
        textView.setPaintFlags(textView.getPaintFlags() & (-9));
    }

    static /* synthetic */ void a(NativeViewFactory nativeViewFactory, final NativeTimerView nativeTimerView, ag agVar) {
        long jA;
        nativeTimerView.setVisibility(4);
        final ay ayVar = (ay) agVar;
        ax.a aVar = ayVar.A.a;
        ax.a aVar2 = ayVar.A.b;
        if (aVar != null) {
            try {
                jA = aVar.a();
            } catch (Exception e2) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                return;
            }
        } else {
            jA = 0;
        }
        long jA2 = aVar2 != null ? aVar2.a() : 0L;
        if (jA2 >= 0) {
            nativeTimerView.setTimerValue(jA2);
            new Handler().postDelayed(new Runnable() { // from class: com.inmobi.ads.NativeViewFactory.4
                @Override // java.lang.Runnable
                public final void run() {
                    if (NativeViewFactory.f.get() != null) {
                        if (ayVar.z) {
                            nativeTimerView.setVisibility(0);
                        }
                        nativeTimerView.a();
                    }
                }
            }, 1000 * jA);
        }
    }

    static /* synthetic */ void a(RenderView renderView, ag agVar, com.inmobi.ads.b bVar) {
        try {
            renderView.a(RenderView.a, bVar);
            renderView.j = true;
            String str = (String) agVar.e;
            switch (((bc) agVar).z) {
                case "REF_HTML":
                case "HTML":
                    renderView.a(str);
                    break;
                case "REF_IFRAME":
                case "URL":
                default:
                    renderView.b(str);
                    break;
            }
        } catch (Exception e2) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
        }
    }

    static /* synthetic */ void a(Context context, ImageView imageView, ag agVar) {
        if (context != null && imageView != null) {
            String str = agVar.r;
            if ("cross_button".equalsIgnoreCase(agVar.d) && str.trim().length() == 0) {
                b(context, imageView);
            }
        }
        HashMap map = new HashMap();
        map.put("[ERRORCODE]", "603");
        agVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_ERROR, map);
    }
}
