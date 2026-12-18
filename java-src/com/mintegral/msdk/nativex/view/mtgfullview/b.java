package com.mintegral.msdk.nativex.view.mtgfullview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: FullViewManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    private static volatile b b;
    private WeakReference<Context> a;

    private b(Context context) {
        this.a = new WeakReference<>(context);
    }

    public static b a(Context context) {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b(context);
                }
            }
        }
        return b;
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.nativex.view.mtgfullview.b$3, reason: invalid class name */
    /* JADX INFO: compiled from: FullViewManager.java */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/b$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/b$3;-><clinit>()V");
                safedk_b$3_clinit_852b04f477f7c216249d270d9d44938a();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/b$3;-><clinit>()V");
            }
        }

        static void safedk_b$3_clinit_852b04f477f7c216249d270d9d44938a() {
            a = new int[BaseView.a.a().length];
            try {
                a[BaseView.a.a - 1] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[BaseView.a.b - 1] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public final void a(int i, CampaignEx campaignEx, BaseView baseView) {
        switch (AnonymousClass3.a[i - 1]) {
            case 1:
                final MIntegralTopFullView mIntegralTopFullView = (MIntegralTopFullView) baseView;
                if (mIntegralTopFullView != null) {
                    Context context = this.a.get();
                    if (context != null) {
                        com.mintegral.msdk.base.common.c.b.a(context).a(campaignEx.getIconUrl(), new com.mintegral.msdk.base.common.c.c() { // from class: com.mintegral.msdk.nativex.view.mtgfullview.b.1
                            @Override // com.mintegral.msdk.base.common.c.c
                            public final void onFailedLoad(String str, String str2) {
                            }

                            @Override // com.mintegral.msdk.base.common.c.c
                            public final void onSuccessLoad(Bitmap bitmap, String str) {
                                mIntegralTopFullView.getMintegralFullViewDisplayIcon().setImageBitmap(b.a(bitmap));
                            }
                        });
                    }
                    mIntegralTopFullView.getMintegralFullViewDisplayTitle().setText(campaignEx.getAppName());
                    mIntegralTopFullView.getMintegralFullViewDisplayDscription().setText(campaignEx.getAppDesc());
                    mIntegralTopFullView.getMintegralFullTvInstall().setText(campaignEx.getAdCall());
                    mIntegralTopFullView.getStarLevelLayoutView().setRating((int) campaignEx.getRating());
                }
                break;
            case 2:
                baseView.getMintegralFullTvInstall().setText(campaignEx.getAdCall());
                break;
        }
    }

    public static void a(boolean z, BaseView baseView) {
        if (baseView instanceof MIntegralTopFullView) {
            MIntegralTopFullView mIntegralTopFullView = (MIntegralTopFullView) baseView;
            int i = z ? 0 : 8;
            mIntegralTopFullView.getMintegralFullViewDisplayIcon().setVisibility(i);
            mIntegralTopFullView.getMintegralFullViewDisplayTitle().setVisibility(i);
            mIntegralTopFullView.getMintegralFullViewDisplayDscription().setVisibility(i);
            mIntegralTopFullView.getStarLevelLayoutView().setVisibility(i);
        }
    }

    public final void a(boolean z, BaseView baseView, int i) {
        RelativeLayout.LayoutParams layoutParams;
        int iA;
        Context context = this.a.get();
        if (context != null) {
            if (z) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (a(z) / 3.0f), l.a(context, 45.0f));
                layoutParams2.addRule(11);
                layoutParams2.addRule(12);
                layoutParams2.bottomMargin = l.a(context, 10.0f);
                if (l.m(context) && i == 0) {
                    iA = l.a(context, 8.0f) + l.l(context);
                } else {
                    iA = l.a(context, 8.0f);
                }
                layoutParams2.rightMargin = iA;
                layoutParams = layoutParams2;
            } else {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, l.a(context, 45.0f));
                layoutParams3.addRule(12);
                layoutParams = layoutParams3;
            }
            baseView.getmAnimationContent().setLayoutParams(layoutParams);
        }
    }

    private float a(boolean z) {
        try {
            Context context = this.a.get();
            if (context == null) {
                return 0.0f;
            }
            float fJ = l.j(context);
            return z ? l.l(context) + fJ : fJ;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    public final void a(final boolean z, boolean z2, final BaseView baseView) {
        int color = Color.parseColor("#ff264870");
        baseView.getmAnimationPlayer().setBackgroundColor(color);
        Context context = this.a.get();
        if (!z) {
            if (baseView.style$161ffeb8 != BaseView.a.b) {
                if (context != null) {
                    baseView.getmAnimationContent().setBackgroundResource(q.a(context, "mintegral_nativex_cta_por_pre", "drawable"));
                    baseView.getmAnimationPlayer().setBackgroundResource(q.a(context, "mintegral_nativex_cta_por_pre", "drawable"));
                    return;
                }
                return;
            }
        } else {
            if (baseView.style$161ffeb8 == BaseView.a.a && context != null) {
                baseView.getmAnimationContent().setBackgroundResource(q.a(context, "mintegral_nativex_fullview_background", "drawable"));
                baseView.getmAnimationPlayer().setBackgroundColor(color);
            }
            if (z2) {
                baseView.getmAnimationPlayer().getBackground().setAlpha(80);
            } else {
                baseView.getmAnimationPlayer().setBackgroundColor(Color.parseColor("#ff4c8fdf"));
                baseView.getmAnimationPlayer().getBackground().setAlpha(200);
            }
        }
        if (!z2) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.mintegral.msdk.nativex.view.mtgfullview.b.2
            @Override // java.lang.Runnable
            public final void run() {
                baseView.getmAnimationPlayer().setBackgroundColor(Color.parseColor("#ff4c8fdf"));
                baseView.getmAnimationPlayer().getBackground().setAlpha(z ? 200 : 255);
                b.a(baseView.getmAnimationPlayer());
            }
        }, 1000L);
    }

    public static void a(BaseView baseView) {
        baseView.getmAnimationPlayer().clearAnimation();
    }

    public static void a(View view, BaseView baseView) {
        if (view != null && baseView != null) {
            view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            RelativeLayout relativeLayout = baseView.i;
            if (view != null) {
                relativeLayout.addView(view);
            }
        }
    }

    public static void a(BaseView baseView, boolean z) {
        if (baseView != null && Build.VERSION.SDK_INT >= 11) {
            baseView.setSystemUiVisibility(z ? 0 : 4098);
        }
    }

    static /* synthetic */ Bitmap a(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        bitmap.getWidth();
        canvas.drawRoundRect(rectF, 25.0f, 25.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    static /* synthetic */ void a(View view) {
        if (view == null) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.2f, 1.0f);
        alphaAnimation.setDuration(800L);
        alphaAnimation.setInterpolator(new LinearInterpolator());
        alphaAnimation.setRepeatCount(2);
        alphaAnimation.setRepeatMode(1);
        view.startAnimation(alphaAnimation);
    }
}
