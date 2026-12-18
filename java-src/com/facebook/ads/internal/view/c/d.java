package com.facebook.ads.internal.view.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.ads.internal.w.b.p;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class d extends AsyncTask<String, Void, Bitmap[]> {
    private static final String b = null;
    public boolean a;
    private final WeakReference<Context> c;
    private final int d;

    @Nullable
    private final WeakReference<ImageView> e;

    @Nullable
    private final WeakReference<b> f;

    @Nullable
    private final WeakReference<ViewGroup> g;
    private e h;
    private int i;
    private int j;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/d;-><clinit>()V");
            safedk_d_clinit_95cb4ff556bc225b9e8117b84b090ae4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/d;-><clinit>()V");
        }
    }

    public d(ViewGroup viewGroup, int i) {
        this.a = false;
        this.i = -1;
        this.j = -1;
        this.c = new WeakReference<>(viewGroup.getContext());
        this.f = null;
        this.e = null;
        this.g = new WeakReference<>(viewGroup);
        this.d = i;
    }

    public d(ImageView imageView) {
        this.a = false;
        this.i = -1;
        this.j = -1;
        this.c = new WeakReference<>(imageView.getContext());
        this.f = null;
        this.e = new WeakReference<>(imageView);
        this.g = null;
        this.d = 0;
    }

    public d(b bVar) {
        this.a = false;
        this.i = -1;
        this.j = -1;
        this.c = new WeakReference<>(bVar.getContext());
        this.f = new WeakReference<>(bVar);
        this.e = null;
        this.g = null;
        this.d = 0;
    }

    static void safedk_d_clinit_95cb4ff556bc225b9e8117b84b090ae4() {
        b = d.class.getSimpleName();
    }

    public d a() {
        this.i = -1;
        this.j = -1;
        return this;
    }

    public d a(int i, int i2) {
        this.i = i;
        this.j = i2;
        return this;
    }

    public d a(e eVar) {
        this.h = eVar;
        return this;
    }

    public d a(boolean z) {
        this.a = z;
        return this;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            FacebookAudienceNetworkThreadBridge.asyncTaskExecuteOnExecutor(this, p.a, str);
        } else if (this.h != null) {
            this.h.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Bitmap[] bitmapArr) {
        b bVar;
        ImageView imageView;
        if (this.e != null && (imageView = this.e.get()) != null) {
            imageView.setImageBitmap(bitmapArr[0]);
        }
        if (this.f != null && (bVar = this.f.get()) != null) {
            bVar.a(bitmapArr[0], bitmapArr[1]);
        }
        if (this.g != null && this.g.get() != null && bitmapArr[1] != null) {
            x.a(this.g.get(), new BitmapDrawable(this.c.get().getResources(), bitmapArr[1]));
        }
        if (this.h != null) {
            this.h.a(bitmapArr[0] != null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap[] doInBackground(String... strArr) {
        Bitmap bitmapA;
        Bitmap bitmapA2;
        String str = strArr[0];
        Context context = this.c.get();
        if (context == null) {
            return new Bitmap[]{null, null};
        }
        try {
            bitmapA = com.facebook.ads.internal.h.d.a(context).a(str, this.i, this.j);
            try {
                boolean z = (this.f == null || this.f.get() == null) ? false : true;
                boolean z2 = (this.g == null || this.g.get() == null) ? false : true;
                if ((!z && !z2) || bitmapA == null || this.a) {
                    bitmapA2 = null;
                } else {
                    com.facebook.ads.internal.w.c.f fVar = new com.facebook.ads.internal.w.c.f(bitmapA);
                    fVar.a(this.d != 0 ? this.d : Math.round(bitmapA.getWidth() / 40.0f));
                    bitmapA2 = fVar.a();
                }
            } catch (Throwable th) {
                th = th;
                Log.e(b, "Error downloading image: " + str, th);
                com.facebook.ads.internal.o.b.a(com.facebook.ads.internal.o.a.a(th, null));
            }
        } catch (Throwable th2) {
            th = th2;
            bitmapA = null;
        }
        return new Bitmap[]{bitmapA, bitmapA2};
    }
}
