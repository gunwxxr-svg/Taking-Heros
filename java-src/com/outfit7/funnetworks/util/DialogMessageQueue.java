package com.outfit7.funnetworks.util;

import com.outfit7.funnetworks.ui.ViewHelper;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class DialogMessageQueue {
    private static DialogMessageQueue appDialogQueue = new DialogMessageQueue();
    private LinkedList<ViewHelper> viewHelpersList = new LinkedList<>();

    public synchronized boolean canShowView(ViewHelper viewHelper) {
        boolean z;
        if (this.viewHelpersList.isEmpty()) {
            addViewToList(viewHelper);
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public void addViewToList(ViewHelper viewHelper) {
        if (!this.viewHelpersList.contains(viewHelper)) {
            this.viewHelpersList.add(viewHelper);
        }
    }

    public void removeViewFromList(ViewHelper viewHelper) {
        this.viewHelpersList.remove(viewHelper);
    }

    public static DialogMessageQueue getAppDialogQueue() {
        return appDialogQueue;
    }
}
