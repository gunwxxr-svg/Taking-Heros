package com.outfit7.funnetworks.util;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class Scope {
    private static final String TAG = Scope.class.getName();

    public static class BitmapIDScope {
        private Activity activity;
        private Map<Integer, RefBitmap> loadedBitmaps;
        private Set<Bitmap> manuallyLoadedBitmaps;

        /* JADX INFO: loaded from: classes2.dex */
        private class RefBitmap {
            private Bitmap bmp;
            private int refNo;

            private RefBitmap() {
            }

            static /* synthetic */ int access$106(RefBitmap x0) {
                int i = x0.refNo - 1;
                x0.refNo = i;
                return i;
            }

            static /* synthetic */ int access$108(RefBitmap x0) {
                int i = x0.refNo;
                x0.refNo = i + 1;
                return i;
            }
        }

        public BitmapIDScope(Activity activity) {
            this.activity = activity;
        }

        public synchronized Bitmap loadBitmap(Bitmap bmp) {
            this.manuallyLoadedBitmaps.add(bmp);
            return bmp;
        }

        public synchronized void unloadBitmap(Bitmap bmp) {
            bmp.recycle();
        }

        public synchronized Bitmap loadBitmap(int bmpID) {
            Bitmap bmp;
            RefBitmap refBM = this.loadedBitmaps.get(Integer.valueOf(bmpID));
            if (refBM == null) {
                refBM = new RefBitmap();
                this.loadedBitmaps.put(Integer.valueOf(bmpID), refBM);
            }
            if (RefBitmap.access$108(refBM) > 0) {
                bmp = refBM.bmp;
            } else {
                bmp = BitmapFactory.decodeResource(this.activity.getResources(), bmpID);
                refBM.bmp = bmp;
            }
            return bmp;
        }

        public synchronized boolean unloadBitmap(int bmpID) {
            boolean z = false;
            synchronized (this) {
                RefBitmap refBM = this.loadedBitmaps.get(Integer.valueOf(bmpID));
                if (refBM != null && refBM.refNo != 0) {
                    RefBitmap.access$106(refBM);
                    if (refBM.refNo == 0) {
                        if (refBM.bmp != null) {
                            refBM.bmp.recycle();
                        }
                    } else {
                        z = true;
                    }
                }
            }
            return z;
        }

        public synchronized BitmapIDScope enter() {
            this.loadedBitmaps = new HashMap();
            this.manuallyLoadedBitmaps = new HashSet();
            return this;
        }

        public synchronized void exit() {
            this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.util.Scope.BitmapIDScope.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = BitmapIDScope.this.loadedBitmaps.keySet().iterator();
                    while (it.hasNext()) {
                        int bmpID = ((Integer) it.next()).intValue();
                        while (BitmapIDScope.this.unloadBitmap(bmpID)) {
                        }
                    }
                    BitmapIDScope.this.loadedBitmaps.clear();
                    for (Bitmap bmp : BitmapIDScope.this.manuallyLoadedBitmaps) {
                        BitmapIDScope.this.unloadBitmap(bmp);
                    }
                    BitmapIDScope.this.manuallyLoadedBitmaps.clear();
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class ImageViewIDScope {
        private Activity activity;
        private Set<ImageView> views;

        public ImageViewIDScope(Activity activity) {
            this.activity = activity;
        }

        public synchronized ImageViewIDScope enter() {
            this.views = new HashSet();
            return this;
        }

        public synchronized void exit() {
            this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.util.Scope.ImageViewIDScope.1
                @Override // java.lang.Runnable
                public void run() {
                    for (ImageView iv : ImageViewIDScope.this.views) {
                        iv.setImageDrawable(null);
                    }
                    ImageViewIDScope.this.views.clear();
                }
            });
        }

        public synchronized ImageViewIDScope setBitmap(int viewID, Bitmap bmp) {
            ImageView iv;
            iv = (ImageView) this.activity.findViewById(viewID);
            return setBitmap(iv, bmp);
        }

        public synchronized ImageViewIDScope setBitmap(ImageView iv, Bitmap bmp) {
            iv.setImageBitmap(bmp);
            this.views.add(iv);
            return this;
        }

        public synchronized ImageViewIDScope setScaledBitmap(ImageView iv, Bitmap bmp, float w, float h) {
            Bitmap scaledBM;
            scaledBM = Bitmap.createScaledBitmap(bmp, (int) w, (int) h, true);
            return setBitmap(iv, scaledBM);
        }

        public synchronized ImageViewIDScope unsetBitmap(int viewID) {
            ImageView iv = (ImageView) this.activity.findViewById(viewID);
            iv.setImageDrawable(null);
            return this;
        }
    }
}
