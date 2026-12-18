package com.my.target.core.controllers;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.my.target.aj;
import com.my.target.bv;
import com.my.target.ch;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.cz;
import com.my.target.da;
import com.my.target.nativeads.views.MediaAdView;
import com.my.target.nativeads.views.PromoCardRecyclerView;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: NativeAdViewController.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    @Nullable
    private WeakReference<View> A;

    @Nullable
    private WeakReference<da> B;

    @Nullable
    private HashSet<WeakReference<View>> C;

    @Nullable
    private com.my.target.core.controllers.a D;

    @Nullable
    private WeakReference<MediaAdView> E;
    private boolean F;

    @Nullable
    private Parcelable G;
    private final boolean v;
    private final boolean w;

    @NonNull
    private final a x;

    @NonNull
    private final com.my.target.core.models.banners.a y;
    private int z = 0;

    /* JADX INFO: compiled from: NativeAdViewController.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a extends View.OnClickListener, com.my.target.core.controllers.a.c, da.a {
    }

    public static b a(@NonNull com.my.target.core.models.banners.a aVar, @NonNull a aVar2) {
        return new b(aVar, aVar2);
    }

    private b(@NonNull com.my.target.core.models.banners.a aVar, @NonNull a aVar2) {
        this.x = aVar2;
        this.y = aVar;
        this.v = aVar.getNativeAdCards().size() > 0;
        aj<VideoData> videoBanner = aVar.getVideoBanner();
        this.w = (videoBanner == null || videoBanner.getMediaData() == null) ? false : true;
    }

    @Nullable
    public final Context getContext() {
        View view;
        if (this.A == null || (view = this.A.get()) == null) {
            return null;
        }
        return view.getContext();
    }

    public final int q() {
        return this.z;
    }

    public final void b(boolean z) {
        if (this.D != null) {
            if (z) {
                this.D.g();
            } else {
                this.D.i();
            }
        }
    }

    public final int r() {
        View view = null;
        if (this.A != null) {
            view = this.A.get();
        }
        if (view == null) {
            return -1;
        }
        if (view.getVisibility() != 0 || view.getParent() == null || view.getAlpha() < 0.5f) {
            return 0;
        }
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            if (rect.height() * rect.width() >= ((double) (view.getHeight() * view.getWidth())) * 0.6000000238418579d) {
                return 1;
            }
        }
        return 0;
    }

    public final void s() {
        if (this.D != null) {
            this.D.unregister();
        }
    }

    public final void unregisterView() {
        View view;
        View view2;
        s();
        if (this.B != null) {
            da daVar = this.B.get();
            if (daVar != null) {
                daVar.setPromoCardSliderListener(null);
                this.G = daVar.getState();
                daVar.dispose();
            }
            this.B = null;
        }
        if (this.E != null) {
            MediaAdView mediaAdView = this.E.get();
            if (mediaAdView != null) {
                ImageData image = this.y.getImage();
                bv bvVar = (bv) mediaAdView.getImageView();
                if (image != null) {
                    ch.b(image, bvVar);
                }
                mediaAdView.getProgressBarView().setVisibility(8);
                mediaAdView.getPlayButtonView().setVisibility(8);
                bvVar.setImageData(null);
                mediaAdView.setPlaceHolderDimension(0, 0);
                mediaAdView.setOnClickListener(null);
                mediaAdView.setBackgroundColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
                cz czVarC = c(mediaAdView);
                if (czVarC != null) {
                    czVarC.dispose();
                    czVarC.setVisibility(8);
                }
            }
            this.E = null;
        }
        if (this.C != null) {
            for (WeakReference<View> weakReference : this.C) {
                if (weakReference != null && (view2 = weakReference.get()) != null) {
                    view2.setOnClickListener(null);
                }
            }
            this.C = null;
        } else if (this.A != null && (view = this.A.get()) != null) {
            c(view);
        }
        if (this.A != null) {
            this.A.clear();
            this.A = null;
        }
    }

    @Nullable
    public final int[] t() {
        MediaAdView mediaAdView;
        cz czVarC;
        da daVar;
        if (this.z == 2) {
            if (this.B != null && (daVar = this.B.get()) != null) {
                return daVar.getVisibleCardNumbers();
            }
        } else if (this.z == 3 && this.E != null && (mediaAdView = this.E.get()) != null && (czVarC = c(mediaAdView)) != null) {
            return czVarC.getVisibleCardNumbers();
        }
        return null;
    }

    public final void registerView(@NonNull View view, @Nullable List<View> clickableViews) {
        if (clickableViews != null) {
            this.C = new HashSet<>();
            for (View view2 : clickableViews) {
                this.C.add(new WeakReference<>(view2));
                if (view2 instanceof MediaAdView) {
                    this.F = true;
                } else {
                    view2.setOnClickListener(this.x);
                }
            }
        }
        this.A = new WeakReference<>(view);
        b(view);
    }

    private void b(@NonNull View view) {
        if (view instanceof ViewGroup) {
            a((ViewGroup) view);
        } else if (this.C == null) {
            view.setOnClickListener(this.x);
        }
    }

    private void a(@NonNull ViewGroup viewGroup) {
        if (viewGroup instanceof PromoCardRecyclerView) {
            a((da) viewGroup);
            return;
        }
        if (viewGroup instanceof MediaAdView) {
            b((MediaAdView) viewGroup);
            return;
        }
        if (this.C == null) {
            viewGroup.setOnClickListener(this.x);
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                b(childAt);
            }
        }
    }

    private void a(@NonNull da daVar) {
        this.z = 2;
        daVar.setPromoCardSliderListener(this.x);
        if (this.G != null) {
            daVar.restoreState(this.G);
        }
        this.B = new WeakReference<>(daVar);
    }

    private void b(@NonNull MediaAdView mediaAdView) {
        int height;
        int i;
        VideoData videoData;
        this.E = new WeakReference<>(mediaAdView);
        ImageData image = this.y.getImage();
        if (image != null) {
            int width = image.getWidth();
            height = image.getHeight();
            mediaAdView.setPlaceHolderDimension(width, height);
            i = width;
        } else {
            height = 0;
            i = 0;
        }
        if (this.v) {
            if (this.z != 2) {
                this.z = 3;
                a(this.y, mediaAdView);
                return;
            }
            return;
        }
        a(mediaAdView, image);
        if (this.w) {
            aj<VideoData> videoBanner = this.y.getVideoBanner();
            if (videoBanner == null) {
                videoData = null;
            } else {
                if (height == 0 || i == 0) {
                    mediaAdView.setPlaceHolderDimension(videoBanner.getWidth(), videoBanner.getHeight());
                }
                videoData = (VideoData) videoBanner.getMediaData();
            }
            if (this.D == null && videoData != null) {
                this.z = 1;
                this.D = new com.my.target.core.controllers.a(this.y, videoBanner, videoData);
            }
            if (this.D != null) {
                a(mediaAdView, this.x);
                return;
            }
            return;
        }
        if (this.C == null || this.F) {
            mediaAdView.setOnClickListener(this.x);
        }
    }

    private void a(@NonNull com.my.target.core.models.banners.a aVar, @NonNull MediaAdView mediaAdView) {
        Context context = mediaAdView.getContext();
        cz czVarC = c(mediaAdView);
        if (czVarC == null) {
            czVarC = new cz(context);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (czVarC != null) {
                mediaAdView.addView(czVarC, layoutParams);
            }
        }
        czVarC.setClickable(this.C == null || this.F);
        czVarC.setupCards(aVar.getNativeAdCards());
        czVarC.setPromoCardSliderListener(this.x);
        mediaAdView.setBackgroundColor(0);
        czVarC.setVisibility(0);
    }

    @Nullable
    private static cz c(@NonNull MediaAdView mediaAdView) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < mediaAdView.getChildCount()) {
                View childAt = mediaAdView.getChildAt(i2);
                if (!(childAt instanceof cz)) {
                    i = i2 + 1;
                } else {
                    return (cz) childAt;
                }
            } else {
                return null;
            }
        }
    }

    private static void a(@NonNull MediaAdView mediaAdView, @Nullable ImageData imageData) {
        bv bvVar = (bv) mediaAdView.getImageView();
        if (imageData != null) {
            Bitmap bitmap = imageData.getBitmap();
            if (bitmap != null) {
                bvVar.setImageBitmap(bitmap);
                return;
            } else {
                bvVar.setImageBitmap(null);
                ch.a(imageData, bvVar);
                return;
            }
        }
        bvVar.setImageBitmap(null);
    }

    private void a(@NonNull MediaAdView mediaAdView, @NonNull com.my.target.core.controllers.a.c cVar) {
        if (this.D != null) {
            this.D.a(cVar);
            a(mediaAdView, this.D);
        }
    }

    private void a(@NonNull MediaAdView mediaAdView, @NonNull com.my.target.core.controllers.a aVar) {
        aVar.a((View.OnClickListener) this.x);
        aVar.a(mediaAdView);
    }

    private void c(@NonNull View view) {
        if (view instanceof ViewGroup) {
            if (!(view instanceof RecyclerView) && !(view instanceof MediaAdView)) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != null) {
                        c(childAt);
                    }
                }
                viewGroup.setOnClickListener(null);
                return;
            }
            return;
        }
        view.setOnClickListener(null);
    }
}
