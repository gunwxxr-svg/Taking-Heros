package com.outfit7.funnetworks.ui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.my.target.m;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class SoftViewPlaceholderView extends RelativeLayout {
    private static final String TAG = SoftViewPlaceholderView.class.getSimpleName();

    public SoftViewPlaceholderView(Context context) {
        super(context);
    }

    public SoftViewPlaceholderView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SoftViewPlaceholderView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        init();
    }

    private void init() {
        setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.funnetworks.ui.SoftViewPlaceholderView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Logger.verbose(SoftViewPlaceholderView.TAG, m.at);
            }
        });
        setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.outfit7.funnetworks.ui.SoftViewPlaceholderView.2
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View parent, View child) {
                Logger.verbose(SoftViewPlaceholderView.TAG, "parent = %s, child = %s", parent, child);
                if (!SoftViewPlaceholderView.this.isShown()) {
                    SoftViewPlaceholderView.this.setVisibility(0);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View parent, View child) {
                Logger.verbose(SoftViewPlaceholderView.TAG, "parent = %s, child = %s", parent, child);
                if (SoftViewPlaceholderView.this.getChildCount() <= (Build.VERSION.SDK_INT >= 18 ? 0 : 1)) {
                    SoftViewPlaceholderView.this.setVisibility(8);
                }
            }
        });
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
    }
}
