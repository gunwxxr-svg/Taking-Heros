package com.mintegral.msdk.video.module.a.a;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: DefaultImageLoaderListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class e implements com.mintegral.msdk.base.common.c.c {
    private CampaignEx a;
    protected WeakReference<ImageView> b;
    private String c;

    public e(ImageView imageView) {
        this.b = new WeakReference<>(imageView);
    }

    public e(ImageView imageView, CampaignEx campaignEx, String str) {
        this.b = new WeakReference<>(imageView);
        this.a = campaignEx;
        this.c = str;
    }

    @Override // com.mintegral.msdk.base.common.c.c
    public void onSuccessLoad(Bitmap bitmap, String str) {
        try {
            if (bitmap == null) {
                com.mintegral.msdk.base.utils.h.d("ImageLoaderListener", "bitmap=null");
            } else if (this.b != null && this.b.get() != null) {
                this.b.get().setImageBitmap(bitmap);
                this.b.get().setVisibility(0);
            }
        } catch (Throwable th) {
            if (MIntegralConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.mintegral.msdk.base.common.c.c
    public void onFailedLoad(String str, String str2) {
        try {
            u uVarA = u.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i()));
            if (this.a == null) {
                com.mintegral.msdk.base.utils.h.a("ImageLoaderListener", "campaign is null");
                return;
            }
            com.mintegral.msdk.base.entity.n nVar = new com.mintegral.msdk.base.entity.n();
            nVar.i("2000044");
            nVar.a(com.mintegral.msdk.base.utils.c.n(com.mintegral.msdk.base.controller.a.d().i()));
            nVar.h(this.a.getId());
            nVar.a(this.a.getImageUrl());
            nVar.f(this.a.getRequestIdNotice());
            nVar.g(this.c);
            nVar.j(str);
            uVarA.a(nVar);
            com.mintegral.msdk.base.utils.h.d("ImageLoaderListener", "desc:" + str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
