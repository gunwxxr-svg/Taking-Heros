package com.outfit7.ads.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class NativeAdUtil {
    public static Drawable loadImageFromWeb(String url) {
        try {
            InputStream is = (InputStream) new URL(url).getContent();
            return Drawable.createFromStream(is, "src name");
        } catch (Exception e) {
            return null;
        }
    }

    public static ImageView createImageView(Context context, Drawable drawable, int widthDP, int heightDP) {
        ImageView iv = new ImageView(context);
        iv.setLayoutParams(new LinearLayout.LayoutParams(com.outfit7.funnetworks.util.Util.dpToPx(context, widthDP), com.outfit7.funnetworks.util.Util.dpToPx(context, heightDP)));
        iv.setImageDrawable(drawable);
        return iv;
    }
}
