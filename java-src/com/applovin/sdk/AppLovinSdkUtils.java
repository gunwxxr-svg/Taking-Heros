package com.applovin.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.widget.ImageView;
import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.impl.sdk.gh;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinCameraBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinSdkUtils {
    public static final String TAG = "AppLovinSdkUtils";
    private static final Handler a = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/sdk/AppLovinSdkUtils;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.g, "Lcom/applovin/sdk/AppLovinSdkUtils;-><clinit>()V");
            safedk_AppLovinSdkUtils_clinit_862e48770fd099fec10af4ffafc41d13();
            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdkUtils;-><clinit>()V");
        }
    }

    public static int dpToPx(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static boolean isLocalFile(Uri uri) {
        return uri != null && "file".equalsIgnoreCase(uri.getScheme());
    }

    public static boolean isValidString(String str) {
        return str != null && str.length() > 1;
    }

    public static boolean openUri(Context context, Uri uri, AppLovinSdkImpl appLovinSdkImpl) {
        boolean z;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!(context instanceof Activity)) {
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
            }
            appLovinSdkImpl.getSessionTracker().a();
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            z = true;
        } catch (Throwable th) {
            appLovinSdkImpl.getLogger().e(TAG, "Unable to open \"" + uri + "\".", th);
            z = false;
        }
        if (!z) {
            appLovinSdkImpl.getSessionTracker().b();
        }
        return z;
    }

    public static void recycleImageView(ImageView imageView) {
        Drawable drawable;
        if (imageView == null || (drawable = imageView.getDrawable()) == null || !(drawable instanceof BitmapDrawable)) {
            return;
        }
        ((BitmapDrawable) drawable).getBitmap().recycle();
    }

    public static String retrieveSdkKey(Context context) {
        Bundle bundleD = gh.d(context);
        if (bundleD == null) {
            return null;
        }
        String string = bundleD.getString("applovin.sdk.key");
        return string != null ? string : "";
    }

    public static void runOnUiThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }

    public static void runOnUiThreadDelayed(Runnable runnable, long j) {
        a.postDelayed(runnable, j);
    }

    public static void safePopulateImageView(Context context, ImageView imageView, int i, int i2) {
        recycleImageView(imageView);
        Bitmap bitmapA = gh.a(context, i, i2);
        if (bitmapA != null) {
            imageView.setImageBitmap(bitmapA);
        }
    }

    public static void safePopulateImageView(ImageView imageView, Bitmap bitmap) {
        recycleImageView(imageView);
        if (imageView == null || bitmap == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public static void safePopulateImageView(ImageView imageView, Uri uri, int i) {
        recycleImageView(imageView);
        Bitmap bitmapA = gh.a(new File(uri.getPath()), i);
        if (bitmapA != null) {
            imageView.setImageBitmap(bitmapA);
        }
    }

    static void safedk_AppLovinSdkUtils_clinit_862e48770fd099fec10af4ffafc41d13() {
        a = new Handler(Looper.getMainLooper());
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.g);
        AppLovinCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }
}
