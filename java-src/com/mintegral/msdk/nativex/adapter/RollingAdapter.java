package com.mintegral.msdk.nativex.adapter;

import android.support.v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.mintegral.msdk.nativex.view.MTGNativeRollView;
import com.mintegral.msdk.out.Frame;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RollingAdapter extends PagerAdapter {
    private List<Frame> a;
    private List<View> b = new ArrayList();
    private MTGNativeRollView.a c;

    public final void a(MTGNativeRollView.a aVar) {
        this.c = aVar;
    }

    public RollingAdapter(List<Frame> list) {
        this.a = new ArrayList();
        this.a = list;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.a.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.c != null && this.a != null && this.a.size() > 0) {
            MTGNativeRollView.a aVar = this.c;
            this.a.get(i);
            View viewA = aVar.a();
            if (viewA != null) {
                this.b.add(viewA);
                if (viewA != null) {
                    viewGroup.addView(viewA);
                    return viewA;
                }
                return viewA;
            }
        }
        return null;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView(this.b.get(i));
    }
}
