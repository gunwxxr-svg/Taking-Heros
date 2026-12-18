package com.outfit7.engine.animation;

import android.graphics.Matrix;
import com.outfit7.engine.Engine;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.addon.AddOn;
import com.outfit7.talkingfriends.animations.AddOnLessAnimation;
import com.outfit7.util.Util;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AuxAddOnAnimation extends AddOnLessAnimation {
    protected String addOnAnimDir;
    protected String[] animList;
    protected List<float[]> coords;
    private float[] defaultCoords;
    protected boolean forceDefaultAnimation;
    private float[] fullDefaultCoords;
    protected List<float[]> loadedCoords;
    private List<Boolean> loadedDefinedCoordinates;
    protected Matrix m;
    protected int maxCoordsLoaded;
    int nImagesToLoad;
    protected int nPlayReq;
    public static final String TAG = AuxAddOnAnimation.class.getName();
    public static float ADDON_TRANSLATE_X = -43.0f;
    public static float ADDON_TRANSLATE_Y = 0.0f;
    public static String DEFAULT_ANIM_DIR = "default";

    public AuxAddOnAnimation(AddOn addOn) {
        this.loadedDefinedCoordinates = new ArrayList();
        this.maxCoordsLoaded = Integer.MAX_VALUE;
        this.addOnAnimDir = addOn.getId();
        this.loadedCoords = new ArrayList();
        this.coords = new ArrayList();
        this.actualHeight = addOn.getOldHeight();
        this.z = addOn.getZ();
    }

    public AuxAddOnAnimation(int z) {
        this.loadedDefinedCoordinates = new ArrayList();
        this.maxCoordsLoaded = Integer.MAX_VALUE;
        this.addOnAnimDir = "";
        this.loadedCoords = new ArrayList();
        this.coords = new ArrayList();
        this.z = z;
    }

    private void loadAndCacheDefaultCoords(String imgPath) {
        float[] defaultCoords = AddOnCoordinateBuffer.getDefaultCoordinates(imgPath);
        float[] fullDefaultCoords = AddOnCoordinateBuffer.getFullDefaultCoordinates(imgPath);
        if (defaultCoords != null) {
            this.fullDefaultCoords = fullDefaultCoords;
            this.defaultCoords = defaultCoords;
            return;
        }
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(Util.getAssetInputStream(TalkingFriendsApplication.getSdCardAssetsDir(), TalkingFriendsApplication.getAppAssets(), AnimatingThread.PATH_TO_ANIMATIONS + DEFAULT_ANIM_DIR + "/" + this.addOnAnimDir + "/coordsIpad.csv")));
            try {
                String ln = r.readLine();
                if (ln != null) {
                    String[] sa = ln.split(",", 5);
                    try {
                        float[] defaultCoords2 = new float[3];
                        defaultCoords2[0] = Float.parseFloat(sa[0]);
                        defaultCoords2[1] = Float.parseFloat(sa[1]);
                        defaultCoords2[2] = sa.length == 5 ? Float.parseFloat(sa[4]) : this.z;
                        defaultCoords = defaultCoords2;
                    } catch (NumberFormatException e) {
                        defaultCoords = new float[]{0.0f, 0.0f, this.z};
                    }
                    fullDefaultCoords = new float[sa.length];
                    for (int i = 0; i < fullDefaultCoords.length; i++) {
                        try {
                            fullDefaultCoords[i] = Float.parseFloat(sa[i]);
                        } catch (NumberFormatException e2) {
                            fullDefaultCoords[i] = 0.0f;
                        }
                    }
                }
                r.close();
            } catch (Throwable th) {
                r.close();
                throw th;
            }
        } catch (FileNotFoundException e3) {
            AddOnCoordinateBuffer.addDefaultCoordinates(imgPath, defaultCoords);
            AddOnCoordinateBuffer.addFullDefaultCoordinates(imgPath, fullDefaultCoords);
        } catch (IOException e4) {
            Logger.error(TAG, "", (Throwable) e4);
        }
        if (defaultCoords != null) {
            AddOnCoordinateBuffer.addDefaultCoordinates(imgPath, defaultCoords);
        }
        if (fullDefaultCoords != null) {
            AddOnCoordinateBuffer.addFullDefaultCoordinates(imgPath, fullDefaultCoords);
        }
        this.fullDefaultCoords = fullDefaultCoords;
        this.defaultCoords = defaultCoords;
    }

    public float[] getFullDefaultCoords() {
        return this.fullDefaultCoords;
    }

    public Matrix getM() {
        return this.m;
    }

    protected void loadCoords(String dir, String animDir) {
        float[] pts;
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(Util.getAssetInputStream(TalkingFriendsApplication.getSdCardAssetsDir(), TalkingFriendsApplication.getAppAssets(), AnimatingThread.PATH_TO_ANIMATIONS + dir + "/coordsIpad.csv")));
            int coordsRead = 0;
            while (true) {
                try {
                    String ln = r.readLine();
                    if (ln == null || coordsRead >= this.maxCoordsLoaded) {
                        break;
                    }
                    if (ln.equals("def")) {
                        this.loadedCoords.add(this.defaultCoords);
                        this.loadedDefinedCoordinates.add(false);
                    } else {
                        String[] sa = ln.split(",", 5);
                        try {
                            pts = new float[3];
                            pts[0] = Float.parseFloat(sa[0]);
                            pts[1] = Float.parseFloat(sa[1]);
                            pts[2] = sa.length == 5 ? Float.parseFloat(sa[4]) : this.z;
                        } catch (NumberFormatException e) {
                            pts = new float[]{0.0f, 0.0f, this.z};
                        }
                        this.loadedCoords.add(pts);
                        this.loadedDefinedCoordinates.add(true);
                    }
                    coordsRead++;
                } catch (Throwable th) {
                    r.close();
                    throw th;
                }
            }
            for (int i = coordsRead; i < this.animList.length; i++) {
                this.loadedCoords.add(this.defaultCoords);
                this.loadedDefinedCoordinates.add(false);
            }
            r.close();
        } catch (FileNotFoundException e2) {
            for (String str : this.animList) {
                this.loadedCoords.add(this.defaultCoords);
                this.loadedDefinedCoordinates.add(true);
            }
        } catch (IOException e3) {
            Logger.error(TAG, "", (Throwable) e3);
        }
    }

    protected void loadAnimList(String dir, FilenameFilter filenameFilter) {
        synchronized (Engine.getEngine().imageCache) {
            this.animList = new String[this.nImagesToLoad];
        }
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public AnimatingThread loadImageDir(String animationFolderName, FilenameFilter filenameFilter) {
        if (animationFolderName != null) {
            if (this.m == null) {
                float r = this.referenceImageHeight / 1024.0f;
                this.m = new Matrix();
                this.m.preTranslate(ADDON_TRANSLATE_X, ADDON_TRANSLATE_Y);
                this.m.postScale(r, r);
            }
            String imgPath = animationFolderName + "/" + this.addOnAnimDir;
            new File(TalkingFriendsApplication.getSdCardAssetsDir(), AnimatingThread.PATH_TO_ANIMATIONS + animationFolderName);
            loadAnimList(animationFolderName, filenameFilter);
            loadAndCacheDefaultCoords(imgPath);
            loadCoords(imgPath, animationFolderName);
            String str = AnimatingThread.PATH_TO_ANIMATIONS + imgPath;
            return loadAddonImages(animationFolderName, imgPath, filenameFilter);
        }
        return this;
    }

    protected String[] setupAssetList(String imgPath, FilenameFilter filenameFilter) {
        return Util.getAssetsList(TalkingFriendsApplication.getSdCardAssetsDir(), TalkingFriendsApplication.getAppAssets(), AnimatingThread.PATH_TO_ANIMATIONS + imgPath, filenameFilter);
    }

    protected String imageCacheKey(String key) {
        return key;
    }

    private AnimatingThread loadAddonImages(String animationFolderName, String imgPath, FilenameFilter filenameFilter) {
        int j;
        int i;
        if (imgPath != null) {
            List<String> images = null;
            if (!this.dontUseCache) {
                synchronized (Engine.getEngine().imageCache) {
                    images = Engine.getEngine().imageCache.get(imageCacheKey(imgPath));
                }
            }
            if (images == null || images.size() == 0) {
                images = new ArrayList<>();
                try {
                    if (this.forceDefaultAnimation) {
                        throw new Exception();
                    }
                    String[] assetsList = setupAssetList(imgPath, filenameFilter);
                    String[] defaultAddOn = new String[0];
                    try {
                        String assetPath = TalkingFriendsApplication.getSdCardAssetsDir() + "/" + AnimatingThread.PATH_TO_ANIMATIONS + DEFAULT_ANIM_DIR + "/" + this.addOnAnimDir;
                        File assetFile = new File(assetPath);
                        if (assetFile.exists()) {
                            defaultAddOn = Util.getAssetsList(TalkingFriendsApplication.getSdCardAssetsDir(), TalkingFriendsApplication.getAppAssets(), AnimatingThread.PATH_TO_ANIMATIONS + DEFAULT_ANIM_DIR + "/" + this.addOnAnimDir, filenameFilter);
                        }
                    } catch (Exception e) {
                    }
                    Preconditions.checkArgument(defaultAddOn.length <= 1, "Wrong default addOn anim size ");
                    if (defaultAddOn.length == 1) {
                        String defaultImage = defaultAddOn[0];
                        int i2 = 0 + 1;
                        boolean definedCoord = this.loadedDefinedCoordinates.get(0).booleanValue();
                        String[] _animList = this.animList.length == 0 ? new String[]{""} : this.animList;
                        int length = _animList.length;
                        int i3 = 0;
                        int j2 = 0;
                        while (i3 < length) {
                            String str = _animList[i3];
                            if (definedCoord) {
                                j = j2 + 1;
                                images.add(AnimatingThread.PATH_TO_ANIMATIONS + animationFolderName + "/" + this.addOnAnimDir + "/" + assetsList[j2]);
                            } else {
                                if (!definedCoord) {
                                    images.add(AnimatingThread.PATH_TO_ANIMATIONS + DEFAULT_ANIM_DIR + "/" + this.addOnAnimDir + "/" + defaultImage);
                                }
                                j = j2;
                            }
                            if (i2 < this.loadedDefinedCoordinates.size()) {
                                i = i2 + 1;
                                definedCoord = this.loadedDefinedCoordinates.get(i2).booleanValue();
                            } else {
                                definedCoord = false;
                                i = i2;
                            }
                            i3++;
                            j2 = j;
                            i2 = i;
                        }
                    } else {
                        String[] _animList2 = this.animList.length == 0 ? new String[]{""} : this.animList;
                        int length2 = _animList2.length;
                        int i4 = 0;
                        int j3 = 0;
                        while (i4 < length2) {
                            String str2 = _animList2[i4];
                            images.add(AnimatingThread.PATH_TO_ANIMATIONS + animationFolderName + "/" + this.addOnAnimDir + "/" + assetsList[j3]);
                            i4++;
                            j3++;
                        }
                    }
                    if (!this.dontUseCache) {
                        synchronized (Engine.getEngine().imageCache) {
                            Engine.getEngine().imageCache.put(imageCacheKey(imgPath), images);
                        }
                    }
                } catch (Exception e2) {
                    List<String> imagesInDefaultDir = loadImagesFromDefaultAnimDir(animationFolderName, filenameFilter);
                    if (imagesInDefaultDir.size() != 0) {
                        images = imagesInDefaultDir;
                    }
                }
            }
            this.images.addAll(images);
            for (AuxAddOnAnimation addOnAnim : this.addOnAnims) {
                addOnAnim.referenceImageHeight = this.referenceImageHeight;
                addOnAnim.loadImageDir(imgPath);
            }
        }
        return this;
    }

    private List<String> loadImagesFromDefaultAnimDir(String animationFolderName, FilenameFilter filenameFilter) {
        List<String> images = new ArrayList<>();
        try {
            String[] defaultAddOn = Util.getAssetsList(TalkingFriendsApplication.getSdCardAssetsDir(), TalkingFriendsApplication.getAppAssets(), AnimatingThread.PATH_TO_ANIMATIONS + DEFAULT_ANIM_DIR + "/" + this.addOnAnimDir, filenameFilter);
            new File(TalkingFriendsApplication.getSdCardAssetsDir(), AnimatingThread.PATH_TO_ANIMATIONS + animationFolderName);
            Preconditions.checkArgument(defaultAddOn.length == 1, "Wrong default addOn anim size ");
            String defaultImage = defaultAddOn[0];
            String defaultAddOnPath = AnimatingThread.PATH_TO_ANIMATIONS + DEFAULT_ANIM_DIR + "/" + this.addOnAnimDir + "/" + defaultImage;
            for (String str : this.animList) {
                images.add(defaultAddOnPath);
            }
        } catch (Exception e) {
            Logger.warning(TAG, "", (Throwable) e);
        }
        return images;
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    protected AnimatingThread addImages(int firstImage, int lastImage) {
        return super.addImages(firstImage, lastImage);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    protected void addCoords(int i) {
        if (i < this.loadedCoords.size()) {
            this.coords.add(this.loadedCoords.get(i));
        }
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void playAnimation() {
        synchronized (this) {
            int i = this.nPlayReq;
            this.nPlayReq = i + 1;
            if (i <= 0) {
                super.playAuxAnimation();
            }
        }
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public synchronized AnimationElt getNextAnimationElt(boolean isSkip) {
        throw new RuntimeException("Can't be called on this one!");
    }

    public synchronized AnimationElt getElt(int idx) {
        AnimationElt elt;
        elt = this.elts.get(idx);
        if (this.coords != null && idx < this.coords.size()) {
            float[] pts = new float[2];
            while (this.coords.get(idx) == null && idx > 0) {
                idx--;
            }
            this.m.mapPoints(pts, new float[]{this.coords.get(idx)[0], this.coords.get(idx)[1]});
            this.xPre = Math.round(pts[0]);
            this.yPre = Math.round(pts[1]);
            elt.z = (int) this.coords.get(idx)[2];
        }
        return elt;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.engine.animation.AuxAddOnAnimation$1] */
    @Override // com.outfit7.engine.animation.ActionThread
    public void quit() {
        super.quit();
        new Thread() { // from class: com.outfit7.engine.animation.AuxAddOnAnimation.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                AuxAddOnAnimation.this.cleanUp();
            }
        }.start();
    }
}
