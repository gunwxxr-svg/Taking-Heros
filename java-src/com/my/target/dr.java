package com.my.target;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.Display;
import android.view.WindowManager;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: InterstitialAdResultProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dr extends e<dv> {
    /* JADX WARN: Code duplicated, block: B:78:0x014f  */
    @Override // com.my.target.e
    @Nullable
    public final /* synthetic */ ak a(@NonNull ak akVar, @NonNull b bVar, @NonNull Context context) {
        ImageData closeIcon;
        boolean z;
        boolean z2 = true;
        dv dvVar = (dv) akVar;
        com.my.target.core.models.banners.d dVarJ = dvVar.j();
        if (dVarJ != null) {
            if (dVarJ instanceof com.my.target.core.models.banners.h) {
                com.my.target.core.models.banners.h hVar = (com.my.target.core.models.banners.h) dVarJ;
                ArrayList arrayList = new ArrayList();
                aj<VideoData> videoBanner = hVar.getVideoBanner();
                if (videoBanner != null) {
                    if (videoBanner.getPreview() != null) {
                        arrayList.add(videoBanner.getPreview());
                    }
                    VideoData videoData = (VideoData) videoBanner.getMediaData();
                    if (videoData != null && videoData.isCacheable()) {
                        videoData.setData(ay.an().f(videoData.getUrl(), context));
                    }
                }
                if (hVar.getImage() != null) {
                    arrayList.add(hVar.getImage());
                }
                if (hVar.getIcon() != null) {
                    arrayList.add(hVar.getIcon());
                }
                if (hVar.getCloseIcon() != null) {
                    arrayList.add(hVar.getCloseIcon());
                }
                if (hVar.getPlayIcon() != null) {
                    arrayList.add(hVar.getPlayIcon());
                }
                if (hVar.getStoreIcon() != null) {
                    arrayList.add(hVar.getStoreIcon());
                }
                List<com.my.target.core.models.banners.e> interstitialAdCards = hVar.getInterstitialAdCards();
                if (!interstitialAdCards.isEmpty()) {
                    Iterator<com.my.target.core.models.banners.e> it = interstitialAdCards.iterator();
                    while (it.hasNext()) {
                        ImageData image = it.next().getImage();
                        if (image != null) {
                            arrayList.add(image);
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    ch.a(arrayList).v(context);
                }
            } else if (dVarJ instanceof com.my.target.core.models.banners.g) {
                com.my.target.core.models.banners.g gVar = (com.my.target.core.models.banners.g) dVarJ;
                ArrayList arrayList2 = new ArrayList();
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
                Point point = new Point();
                if (defaultDisplay != null) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        defaultDisplay.getRealSize(point);
                    } else {
                        defaultDisplay.getSize(point);
                    }
                }
                int i = point.x;
                int i2 = point.y;
                ImageData imageDataA = a(gVar.getPortraitImages(), Math.min(i, i2), Math.max(i, i2));
                if (imageDataA != null) {
                    arrayList2.add(imageDataA);
                    gVar.setOptimalPortraitImage(imageDataA);
                }
                ImageData imageDataA2 = a(gVar.getLandscapeImages(), Math.max(i, i2), Math.min(i, i2));
                if (imageDataA2 != null) {
                    arrayList2.add(imageDataA2);
                    gVar.setOptimalLandscapeImage(imageDataA2);
                }
                if ((imageDataA != null || imageDataA2 != null) && (closeIcon = gVar.getCloseIcon()) != null) {
                    arrayList2.add(closeIcon);
                }
                if (arrayList2.size() > 0) {
                    ch.a(arrayList2).v(context);
                    if (imageDataA != null && imageDataA.getBitmap() != null) {
                        z = true;
                    } else if (imageDataA2 == null || imageDataA2.getBitmap() == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                z2 = z;
            } else if (dVarJ instanceof com.my.target.core.models.banners.f) {
                com.my.target.core.models.banners.f fVar = (com.my.target.core.models.banners.f) dVarJ;
                if (fVar.getCloseIcon() != null) {
                    ch.a(fVar.getCloseIcon()).v(context);
                }
            } else {
                z2 = false;
            }
            if (z2) {
                return dvVar;
            }
        }
        return null;
    }

    @NonNull
    public static dr e() {
        return new dr();
    }

    private dr() {
    }

    @Nullable
    private static ImageData a(@NonNull List<ImageData> list, int i, int i2) {
        float f;
        float f2;
        if (list.size() == 0) {
            return null;
        }
        if (i2 == 0 || i == 0) {
            g.a("[InterstitialAdResultProcessor] display size is zero");
            return null;
        }
        float f3 = i / i2;
        float f4 = 0.0f;
        ImageData imageData = null;
        for (ImageData imageData2 : list) {
            if (imageData2.getWidth() > 0 && imageData2.getHeight() > 0) {
                float width = imageData2.getWidth() / imageData2.getHeight();
                if (f3 < width) {
                    float width2 = imageData2.getWidth();
                    if (width2 > i) {
                        width2 = i;
                    }
                    f2 = width2 / width;
                    f = width2;
                } else {
                    float height = imageData2.getHeight();
                    if (height > i2) {
                        height = i2;
                    }
                    f = height * width;
                    f2 = height;
                }
                float f5 = f * f2;
                if (f5 <= f4) {
                    break;
                }
                imageData = imageData2;
                f4 = f5;
            }
        }
        return imageData;
    }
}
