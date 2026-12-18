package iqzone;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: ImageViewAction.java */
/* JADX INFO: loaded from: classes3.dex */
class ka extends jo<ImageView> {
    js m;

    ka(ki picasso, ImageView imageView, kl data, int memoryPolicy, int networkPolicy, int errorResId, Drawable errorDrawable, String key, Object tag, js callback, boolean noFade) {
        super(picasso, imageView, data, memoryPolicy, networkPolicy, errorResId, errorDrawable, key, tag, noFade);
        this.m = callback;
    }

    @Override // iqzone.jo
    public void a(Bitmap result, ki.d from) {
        if (result == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        ImageView target = (ImageView) this.c.get();
        if (target != null) {
            Context context = this.a.c;
            boolean indicatorsEnabled = this.a.k;
            kj.a(target, context, result, from, this.d, indicatorsEnabled);
            if (this.m != null) {
                this.m.a();
            }
        }
    }

    @Override // iqzone.jo
    public void a() {
        ImageView target = (ImageView) this.c.get();
        if (target != null) {
            if (this.g != 0) {
                target.setImageResource(this.g);
            } else if (this.h != null) {
                target.setImageDrawable(this.h);
            }
            if (this.m != null) {
                this.m.b();
            }
        }
    }

    @Override // iqzone.jo
    void b() {
        super.b();
        if (this.m != null) {
            this.m = null;
        }
    }
}
