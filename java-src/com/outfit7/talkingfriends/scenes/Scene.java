package com.outfit7.talkingfriends.scenes;

import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Scene {
    private boolean entered = false;

    public void onEnter() {
        Util.ensureUiThread();
        this.entered = true;
    }

    public void onExit() {
        Util.ensureUiThread();
        this.entered = false;
    }

    public boolean isEntered() {
        return this.entered;
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
