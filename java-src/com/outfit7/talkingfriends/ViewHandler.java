package com.outfit7.talkingfriends;

import android.content.Intent;
import com.outfit7.engine.Engine;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ViewHandler {
    protected boolean activityAlreadyPaused = false;
    protected boolean externalAppLaunched = false;

    public abstract boolean isViewVisible();

    public abstract boolean onPause();

    public abstract boolean onResume();

    public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        return true;
    }

    public void showView() {
    }

    public void hideView() {
    }

    public boolean onBackPressed() {
        return true;
    }

    public void setFlagExternalAppLaunched() {
        Engine.getEngine().releaseMicrophone();
        this.externalAppLaunched = true;
    }

    public boolean isExternalAppLaunched() {
        return this.externalAppLaunched;
    }
}
