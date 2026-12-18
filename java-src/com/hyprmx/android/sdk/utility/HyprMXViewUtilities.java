package com.hyprmx.android.sdk.utility;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import android.widget.Toast;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity;
import com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity;
import com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity;
import com.hyprmx.android.sdk.api.data.Image;
import com.hyprmx.android.sdk.api.data.ImageWrapper;
import com.hyprmx.android.sdk.api.data.NoOffer;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.api.data.OffersAvailableResponse;
import com.hyprmx.android.sdk.graphics.HyprMXSpriteSheetDrawable;
import com.hyprmx.android.sdk.graphics.HyprMXStretchableSpriteSheetDrawable;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXCameraBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HyprMXViewUtilities {
    public static final String HIGH_DENSITY = "high";
    public static final String LOW_DENSITY = "low";
    private static String a;
    private static Display b;

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.hyprmx");
        HyprMXCameraBridge.activityStartActivityForResult(p0, p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    private HyprMXViewUtilities() {
        throw new AssertionError("No Instances.");
    }

    public static int displayWidth(Context context) {
        Utils.assertRunningOnMainThread();
        if (b == null) {
            b = a(context);
        }
        Point point = new Point();
        b.getSize(point);
        return point.x;
    }

    public static int displayHeight(Context context) {
        Utils.assertRunningOnMainThread();
        if (b == null) {
            b = a(context);
        }
        Point point = new Point();
        b.getSize(point);
        return point.y;
    }

    private static Display a(Context context) {
        if (context.getApplicationContext().getResources().getDisplayMetrics().density > 1.0d) {
            a = HIGH_DENSITY;
        } else {
            a = LOW_DENSITY;
        }
        return ((WindowManager) HyprMXHelper.getContext().getSystemService("window")).getDefaultDisplay();
    }

    public static int convertDpToPixel(int dp, Context context) {
        Utils.assertRunningOnMainThread();
        return (int) TypedValue.applyDimension(1, dp, context.getResources().getDisplayMetrics());
    }

    public static float convertPixelsToDp(int px, Context context) {
        return px / context.getResources().getDisplayMetrics().density;
    }

    public static void handleTransition(Activity activity, Offer offer, boolean isBackPress) {
        OffersAvailableResponse currentOffers;
        Intent intent;
        Utils.assertRunningOnMainThread();
        if (offer == null) {
            currentOffers = DependencyHolder.getInstance().getHyprMXOfferHolder().getCurrentOffers();
            offer = (currentOffers == null || currentOffers.offers == null || currentOffers.offers.size() <= 0) ? null : currentOffers.offers.get(0);
        } else {
            currentOffers = null;
        }
        if (currentOffers != null && currentOffers.hasRequiredInformation && !isBackPress) {
            intent = new Intent(activity, (Class<?>) HyprMXRequiredInformationActivity.class);
            currentOffers.logRequiredInformation();
        } else if (offer == null) {
            intent = new Intent(activity, (Class<?>) HyprMXNoOffersActivity.class);
        } else {
            Utils.assertRunningOnMainThread();
            intent = safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(new Intent(activity, (Class<?>) HyprMXOfferViewerActivity.class), HyprMXConstants.OFFER_KEY, offer);
        }
        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 67108864);
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, intent, 17);
    }

    public static void showProblemToast(Context context, String string) {
        Utils.assertRunningOnMainThread();
        Toast.makeText(context, string, 1).show();
    }

    public static int getColor(float alpha, String color) {
        Utils.assertRunningOnMainThread();
        return Color.parseColor("#" + Integer.toHexString((int) (255.0f * alpha)) + color);
    }

    public static Image fetchAppropriateImageForSize(List<ImageWrapper> images, SizeConstraint size, ImageCacheManager.OnImageLoadedListener onImageLoadedListener) {
        Image image;
        double d;
        Utils.assertRunningOnMainThread();
        HyprMXLog.v("Selecting Image For Size: " + size.width + "," + size.height);
        HyprMXLog.v("Images: " + images);
        if (ImageCacheManager.getInstance() == null) {
            return null;
        }
        Image image2 = null;
        Image image3 = null;
        if (images.size() == 1) {
            HyprMXLog.v("Only one image, use that");
            image = images.get(0).image;
        } else {
            double d2 = Double.MAX_VALUE;
            double d3 = Double.MAX_VALUE;
            Iterator<ImageWrapper> it = images.iterator();
            double d4 = Double.MAX_VALUE;
            Image image4 = null;
            while (it.hasNext()) {
                Image image5 = it.next().image;
                if (size.width == Integer.MAX_VALUE && size.height != Integer.MAX_VALUE) {
                    HyprMXLog.v("Ignoring Width, Height: " + image5.height + " size: " + size.height);
                    d = size.height - image5.height;
                } else if (size.height == Integer.MAX_VALUE && size.width != Integer.MAX_VALUE) {
                    HyprMXLog.v("Ignoring height. Width: " + image5.width + " size: " + size.width);
                    d = size.width - image5.width;
                } else if (size.height == Integer.MAX_VALUE && size.width == Integer.MAX_VALUE) {
                    HyprMXLog.v("Using widht and height. " + image5.width + "," + image5.height + " size: " + size.width + "," + size.height);
                    d = (((double) size.height) - ((double) image5.height)) + (((double) size.width) - ((double) image5.width));
                } else {
                    HyprMXLog.v("Using widht and height. " + image5.width + "," + image5.height + " size: " + size.width + "," + size.height);
                    double d5 = ((double) size.height) - ((double) image5.height);
                    double d6 = ((double) size.width) - ((double) image5.width);
                    double dAbs = Math.abs(((((double) size.height) / ((double) size.width)) * ((double) image5.width)) - ((double) image5.height));
                    if (d5 < 0.0d || d6 < 0.0d) {
                        d = -1.0d;
                    } else {
                        d = d5 + d6 + dAbs;
                    }
                }
                HyprMXLog.v("Difference: " + d);
                HyprMXLog.v("Scale: " + image5.getScale());
                StringBuilder sb = new StringBuilder("Image Density: ");
                image5.getClass();
                HyprMXLog.v(sb.append(LOW_DENSITY).toString());
                HyprMXLog.v("Device Density: " + a);
                image5.getClass();
                if (!LOW_DENSITY.equals(a)) {
                    image5.getClass();
                    if (!a.equals(HIGH_DENSITY)) {
                        if (d <= d3 && d >= 0.0d) {
                            HyprMXLog.v("High Scale Backup");
                            image3 = image5;
                        }
                        d3 = d;
                    } else if (d <= d4 && d >= 0.0d) {
                        HyprMXLog.v("Backup");
                        d4 = d;
                        image4 = image5;
                    }
                    d = d3;
                    d3 = d;
                } else if (d > d2 || d < 0.0d) {
                    d = d3;
                    d3 = d;
                } else {
                    HyprMXLog.v("Difference is better than current difference.");
                    HyprMXLog.v("Selecting");
                    d2 = d;
                    image2 = image5;
                }
            }
            HyprMXLog.v("Image: " + image2);
            if (image2 != null || image4 == null) {
                image = image2;
            } else {
                HyprMXLog.v("Using Backup Image");
                image = image4;
            }
            if (image == null) {
                image = image3;
            }
        }
        if (image != null) {
            HyprMXLog.v("Size: " + image.width + " , " + image.height);
            ImageCacheManager.getInstance().fetchAndNotify(image.url, onImageLoadedListener, image);
            return image;
        }
        if (onImageLoadedListener != null) {
            onImageLoadedListener.onLoadFailure(null, null);
        }
        return null;
    }

    public static Drawable createSpriteSheetDrawable(Image image, int overlayColor, Bitmap bitmap) {
        Utils.assertRunningOnMainThread();
        boolean zIsTiled = image.isTiled();
        if (bitmap != null && image.getScale() > 0.0f) {
            int scale = image.y + ((int) (image.height * image.getScale()));
            int scale2 = image.x + ((int) (image.width * image.getScale()));
            if (scale > bitmap.getHeight()) {
                HyprMXLog.w("Specified height is greater than the image height.");
                scale = bitmap.getHeight();
            }
            if (scale2 > bitmap.getWidth()) {
                HyprMXLog.w("Specified width is greater than the image width.");
                scale2 = bitmap.getWidth();
            }
            int i = scale2 - image.x;
            int i2 = scale - image.y;
            if (i > 0 && i2 > 0) {
                try {
                    return new HyprMXSpriteSheetDrawable(bitmap, image.x, image.y, i, i2, overlayColor, zIsTiled);
                } catch (IllegalArgumentException e) {
                    DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeMissingImageParameterError, "Error getting valid Drawable to display. Width: " + i + " Height: " + i2, 2);
                }
            } else {
                DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeMissingImageParameterError, "Error getting valid Drawable to display. Width: " + i + " Height: " + i2, 2);
            }
        }
        return null;
    }

    public static Drawable createColorOverlayStatelistDrawableForSize(Image image) {
        Utils.assertRunningOnMainThread();
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (ImageCacheManager.getInstance().getBitmapFromCache(image.url) != null) {
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, a(image, -7829368));
            stateListDrawable.addState(StateSet.WILD_CARD, a(image, -1));
        }
        return stateListDrawable;
    }

    public static void preloadRequiredImages(OffersAvailableResponse response) {
        Utils.assertRunningOnMainThread();
        if (response != null) {
            if (response.requiredInformation != null && response.requiredInformation.size() > 0) {
                HyprMXRequiredInformationActivity.preloadRequiredImages(response, HyprMXHelper.getContext());
                return;
            }
            if (response.offers == null || response.offers.size() <= 0) {
                Context context = HyprMXHelper.getContext();
                Utils.assertRunningOnMainThread();
                int iDisplayWidth = displayWidth(context);
                int iDisplayHeight = displayHeight(context);
                if (response == null || response.uiComponents == null || response.uiComponents.noOffer == null) {
                    return;
                }
                NoOffer noOffer = response.uiComponents.noOffer;
                if (noOffer.backgroundImage == null) {
                    return;
                }
                fetchAppropriateImageForSize(noOffer.backgroundImage, SizeConstraint.forWidth(iDisplayWidth), null);
                fetchAppropriateImageForSize(noOffer.backgroundImage, SizeConstraint.forWidth(iDisplayHeight), null);
            }
        }
    }

    private static Drawable a(Image image, int i) {
        Utils.assertRunningOnMainThread();
        Bitmap bitmapFromCache = ImageCacheManager.getInstance().getBitmapFromCache(image.url);
        if (bitmapFromCache != null) {
            return new HyprMXStretchableSpriteSheetDrawable(bitmapFromCache, 0, 0, (int) (image.height * image.getScale()), (int) (image.width * image.getScale()), i);
        }
        return null;
    }

    public static int parseColor(String color) {
        if (color.length() == 8) {
            color = color.substring(6) + color.substring(0, 6);
        }
        return Color.parseColor("#" + color);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int parseTextAlignment(String alignment) {
        byte b2 = -1;
        switch (alignment.hashCode()) {
            case -1364013995:
                if (alignment.equals(TtmlNode.CENTER)) {
                    b2 = 2;
                }
                break;
            case 3317767:
                if (alignment.equals(TtmlNode.LEFT)) {
                    b2 = 0;
                }
                break;
            case 108511772:
                if (alignment.equals(TtmlNode.RIGHT)) {
                    b2 = 1;
                }
                break;
        }
        switch (b2) {
            case 0:
            default:
                return 2;
            case 1:
                return 3;
            case 2:
                return 4;
        }
    }
}
