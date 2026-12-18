package com.android.debug.hv;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class HierarchyTreeChangeListener implements ViewGroup.OnHierarchyChangeListener {
    private final ViewGroup.OnHierarchyChangeListener delegate;

    public static HierarchyTreeChangeListener wrap(ViewGroup.OnHierarchyChangeListener delegate) {
        return new HierarchyTreeChangeListener(delegate);
    }

    private HierarchyTreeChangeListener(ViewGroup.OnHierarchyChangeListener delegate) {
        if (delegate == null) {
            throw new NullPointerException("Delegate must not be null.");
        }
        this.delegate = delegate;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View parent, View child) {
        this.delegate.onChildViewAdded(parent, child);
        if (child instanceof ViewGroup) {
            ViewGroup childGroup = (ViewGroup) child;
            childGroup.setOnHierarchyChangeListener(this);
            for (int i = 0; i < childGroup.getChildCount(); i++) {
                onChildViewAdded(childGroup, childGroup.getChildAt(i));
            }
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View parent, View child) {
        if (child instanceof ViewGroup) {
            ViewGroup childGroup = (ViewGroup) child;
            for (int i = 0; i < childGroup.getChildCount(); i++) {
                onChildViewRemoved(childGroup, childGroup.getChildAt(i));
            }
            childGroup.setOnHierarchyChangeListener(null);
        }
        this.delegate.onChildViewRemoved(parent, child);
    }
}
