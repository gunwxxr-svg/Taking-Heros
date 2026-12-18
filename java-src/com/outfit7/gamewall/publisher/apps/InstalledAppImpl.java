package com.outfit7.gamewall.publisher.apps;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.outfit7.funnetworks.util.Logger;
import java.net.URL;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class InstalledAppImpl implements InstalledApp {
    private Drawable icon;
    private String name;
    private Callable<Boolean> runMinigame;

    public InstalledAppImpl(Drawable icon, String name, Callable<Boolean> runMinigame) {
        this.icon = icon;
        this.name = name;
        this.runMinigame = runMinigame;
    }

    public static InstalledApp create(Resources resources, int iconRID, int nameRID, Callable<Boolean> runMinigame) {
        return new InstalledAppImpl(resources.getDrawable(iconRID), resources.getString(nameRID), runMinigame);
    }

    @Override // com.outfit7.gamewall.publisher.apps.InstalledApp
    public Drawable getIcon() {
        return this.icon;
    }

    @Override // com.outfit7.gamewall.publisher.apps.InstalledApp
    public URL getIconURL() {
        return null;
    }

    @Override // com.outfit7.gamewall.publisher.apps.InstalledApp
    public String getName() {
        return this.name;
    }

    @Override // com.outfit7.gamewall.publisher.apps.InstalledApp
    public boolean start() {
        try {
            return this.runMinigame.call().booleanValue();
        } catch (Exception e) {
            Logger.error("Can't start minigame '" + this.name + "' because: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
