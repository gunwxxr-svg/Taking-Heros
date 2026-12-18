package com.outfit7.engine.animation;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Vibrator;
import com.outfit7.engine.Engine;
import com.outfit7.engine.JEngine;
import com.outfit7.engine.sound.Sound;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.addon.AddOn;
import com.outfit7.talkingfriends.addon.AddOnManager;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.outfit7.util.MultiLineDebugText;
import com.outfit7.util.Util;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AnimatingThread extends ActionThread {
    public static final String PATH_TO_ANIMATIONS = "animations/";
    private static long cnt;
    public int actualHeight;
    protected List<AuxAddOnAnimation> addOnAnims;
    private List<AnimatingThread> auxAnimations;
    public boolean cantInherit;
    public int currAnimationEltIndex;
    public int currRecPos;
    protected Matrix customMatrix;
    protected int cycleBegin;
    protected int cycleEnd;
    public boolean dontInheritAuxAnimations;
    public boolean dontStartIdle;
    protected boolean dontUseCache;
    protected List<AnimationElt> elts;
    private int frameIndex;
    private boolean frozen;
    protected boolean haveFinishedNormally;
    protected List<String> images;
    private boolean isAnimationExecuting;
    protected boolean isEngineRunning;
    public boolean isRecordable;
    protected boolean isSkip;
    private boolean jump;
    private int jumpToIndex;
    protected int loopEndFrame;
    protected int loopStartFrame;
    private boolean muteOnJump;
    private int nFrame;
    private String newSound;
    public boolean overrideRecordDisable;
    public Paint paint;
    public float rPost;
    public float rPre;
    public volatile float referenceImageHeight;
    private boolean replaceSound;
    public String runq;
    public long timestamp;
    private boolean useFixedScalingRatio;
    private Vibrator vibrator;
    public int x;
    public int xPre;
    public int y;
    public int yPre;
    public int z;
    private static final String TAG = AnimatingThread.class.getName();
    protected static final ImageFilter IMAGE_FILTER = new ImageFilter();

    public void onEntry() {
    }

    public void onFinished() {
    }

    public void onExit() {
        Engine.getEngine().recorder.animFinished(this);
    }

    @Override // com.outfit7.engine.animation.ActionThread
    public void onRefuse() {
    }

    public AnimatingThread() {
        this(null);
    }

    protected void setupAddOns() {
        List<AddOn> addOns;
        AddOnManager addOnManager = TalkingFriendsApplication.getMainActivity().getAddOnManager();
        if (addOnManager != null && (addOns = addOnManager.getEnabledAddOns()) != null && !addOns.isEmpty()) {
            for (AddOn addOn : addOns) {
                this.addOnAnims.add(createAddOnAnimation(addOn));
            }
        }
    }

    protected AuxAddOnAnimation createAddOnAnimation(AddOn addOn) {
        return new AuxAddOnAnimation(addOn);
    }

    public AnimatingThread(String type) {
        this.xPre = 0;
        this.yPre = 0;
        this.z = 0;
        this.cantInherit = false;
        this.cycleBegin = -1;
        this.cycleEnd = -1;
        this.loopStartFrame = -1;
        this.loopEndFrame = -1;
        this.isRecordable = true;
        this.auxAnimations = new O7ArrayList();
        this.x = 0;
        this.y = 0;
        this.jumpToIndex = -1;
        this.muteOnJump = true;
        this.isAnimationExecuting = false;
        this.currRecPos = -1;
        this.rPre = 1.0f;
        this.rPost = 1.0f;
        this.isEngineRunning = true;
        MainProxy main = TalkingFriendsApplication.getMainActivity();
        this.referenceImageHeight = main.imgHeight;
        this.addOnAnims = new LinkedList();
        setupAddOns();
        synchronized (AnimatingThread.class) {
            long j = cnt;
            cnt = 1 + j;
            this.timestamp = j;
        }
        this.type = type;
        this.vibrator = (Vibrator) TalkingFriendsApplication.getMainActivity().getSystemService("vibrator");
        this.elts = new ArrayList();
        this.images = new ArrayList();
        loadImageDir(type);
    }

    /* JADX INFO: loaded from: classes3.dex */
    class O7ArrayList<T> extends ArrayList<T> {
        O7ArrayList() {
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(T elt) {
            return super.add(elt);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object elt) {
            return super.remove(elt);
        }
    }

    public void addAuxAnimation(AnimatingThread auxAnimation) {
        synchronized (this.auxAnimations) {
            auxAnimation.onEntry();
            this.auxAnimations.add(auxAnimation);
        }
    }

    public void addAuxAnimations(List<AnimatingThread> aux) {
        synchronized (this.auxAnimations) {
            for (AnimatingThread auxAnimation : aux) {
                auxAnimation.onEntry();
                this.auxAnimations.add(auxAnimation);
            }
        }
    }

    @Override // com.outfit7.engine.animation.ActionThread
    public void takeOver(ActionThread prevTask) {
        if (prevTask instanceof AnimatingThread) {
            AnimatingThread prevAnimatingThread = (AnimatingThread) prevTask;
            synchronized (prevAnimatingThread.auxAnimations) {
                try {
                    for (AnimatingThread auxAnimation : prevAnimatingThread.auxAnimations) {
                        if (auxAnimation.currAnimationEltIndex >= auxAnimation.elts.size() || this.dontInheritAuxAnimations || auxAnimation.cantInherit) {
                            auxAnimation.quit();
                            auxAnimation.onExit();
                        } else if (this.dontInheritAuxAnimations) {
                            continue;
                        } else {
                            synchronized (this.auxAnimations) {
                                this.auxAnimations.add(auxAnimation);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static class ImageFilter implements FilenameFilter {
        private ImageFilter() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String filename) {
            if (filename.toLowerCase().endsWith(".jpg.sd") || filename.toLowerCase().endsWith(DefaultSpeechAnimation.DOT_JPG) || filename.toLowerCase().endsWith(".png.sd")) {
                return true;
            }
            return filename.toLowerCase().endsWith(".png");
        }
    }

    public AnimatingThread loadImageDir(String type) {
        return loadImageDir(type, IMAGE_FILTER);
    }

    public AnimatingThread loadImageDir(String type, FilenameFilter filenameFilter) {
        if (type != null) {
            int prevImagesSize = this.images.size();
            synchronized (Engine.getEngine().imageCache) {
                List<String> images = Engine.getEngine().imageCache.get(type);
                if (images == null) {
                    images = new ArrayList<>();
                    if (Engine.pixelBuffer != null) {
                        int numFrames = JEngine.getNumFrames(type);
                        for (int i = 0; i < numFrames; i++) {
                            images.add(type + ":" + i);
                        }
                    }
                    if (images.isEmpty()) {
                        try {
                            String[] assetsList = Util.getAssetsList(TalkingFriendsApplication.getSdCardAssetsDir(), TalkingFriendsApplication.getAppAssets(), PATH_TO_ANIMATIONS + type, filenameFilter);
                            for (String image : assetsList) {
                                images.add(PATH_TO_ANIMATIONS + type + "/" + image);
                            }
                        } catch (Exception e) {
                        }
                    }
                    if (!this.dontUseCache) {
                        Engine.getEngine().imageCache.put(type, images);
                    }
                }
                this.images.addAll(images);
            }
            for (AuxAddOnAnimation addOnAnim : this.addOnAnims) {
                addOnAnim.referenceImageHeight = this.referenceImageHeight;
                addOnAnim.nImagesToLoad = this.images.size() - prevImagesSize;
                addOnAnim.loadImageDir(type);
            }
        }
        return this;
    }

    public AnimatingThread addImage(int image) {
        addImages(image, image);
        return this;
    }

    public AnimatingThread addImageNTimes(int image, int times) {
        for (int i = 0; i < times; i++) {
            addImages(image, image);
        }
        return this;
    }

    public void addLastImageNTimes(int times) {
        addImageNTimes(this.images.size() - 1, times);
    }

    protected void addCoords(int i) {
    }

    protected AnimatingThread addImages(int firstImage, int lastImage) {
        try {
            if (this.images.size() != 0) {
                if (lastImage > this.images.size() - 1) {
                    lastImage = this.images.size() - 1;
                }
                int delta = lastImage < firstImage ? -1 : 1;
                int i = firstImage;
                while (true) {
                    if (lastImage >= firstImage) {
                        if (i > lastImage) {
                            break;
                        }
                        this.elts.add(new AnimationElt(this).setImage(i));
                        addCoords(i);
                        i += delta;
                    } else {
                        if (i < lastImage) {
                            break;
                        }
                        this.elts.add(new AnimationElt(this).setImage(i));
                        addCoords(i);
                        i += delta;
                    }
                }
                for (AuxAddOnAnimation addOnAnim : this.addOnAnims) {
                    addOnAnim.addImages(firstImage, lastImage);
                }
            }
            return this;
        } catch (RuntimeException e) {
            throw e;
        }
    }

    public AnimatingThread addImagesFrom(int firstImage) {
        return addImages(firstImage, this.images.size() - 1);
    }

    public AnimatingThread addAllImages() {
        return addImages(0, this.images.size() - 1);
    }

    public AnimationElt getAnimationElt(int index) {
        return this.elts.get(index);
    }

    public List<AnimationElt> getAnimationElts() {
        return this.elts;
    }

    public List<AuxAddOnAnimation> getAddOnAnimations() {
        return this.addOnAnims;
    }

    public void setEltImage(int index, int image) {
        if (this.elts.size() > index) {
            this.elts.get(index).setImage(image);
        }
    }

    @Override // com.outfit7.engine.animation.ActionThread
    public AnimationElt getNextAnimationElt() {
        if (this.currAnimationEltIndex < this.elts.size()) {
            List<AnimationElt> list = this.elts;
            int i = this.currAnimationEltIndex;
            this.currAnimationEltIndex = i + 1;
            return list.get(i);
        }
        this.currAnimationEltIndex++;
        quit();
        return null;
    }

    public AnimationElt getNextAnimationElt(boolean isSkip) {
        this.isSkip = isSkip;
        return getNextAnimationElt();
    }

    public void schedule(LinkedList<Runnable> scheduledTasks) {
    }

    public List<BitmapProxy> layoutAddOns(int eltIndex) {
        List<BitmapProxy> addOnProxies = new LinkedList<>();
        for (AuxAddOnAnimation addOnAnim : this.addOnAnims) {
            if (eltIndex < addOnAnim.elts.size()) {
                AnimationElt auxElt = addOnAnim.getElt(eltIndex);
                if (auxElt.image != null) {
                    BitmapProxy tempBitmapProxy = new BitmapProxy(auxElt.image);
                    tempBitmapProxy.actualHeight = addOnAnim.actualHeight;
                    tempBitmapProxy.customMatrix = addOnAnim.customMatrix;
                    tempBitmapProxy.isRecordable = this.isRecordable;
                    tempBitmapProxy.timestamp = addOnAnim.timestamp;
                    tempBitmapProxy.x = addOnAnim.x;
                    tempBitmapProxy.y = addOnAnim.y;
                    tempBitmapProxy.xPre = addOnAnim.xPre;
                    tempBitmapProxy.yPre = addOnAnim.yPre;
                    tempBitmapProxy.rPre = addOnAnim.rPre;
                    tempBitmapProxy.rPost = addOnAnim.rPost;
                    tempBitmapProxy.z = auxElt.z;
                    tempBitmapProxy.animation = addOnAnim;
                    tempBitmapProxy.shouldSyncWithMain = true;
                    addOnProxies.add(tempBitmapProxy);
                }
            }
        }
        Collections.sort(addOnProxies, new Comparator<BitmapProxy>() { // from class: com.outfit7.engine.animation.AnimatingThread.1
            @Override // java.util.Comparator
            public int compare(BitmapProxy l, BitmapProxy r) {
                return l.z - r.z;
            }
        });
        return addOnProxies;
    }

    private List<AnimatingThread> sortByZOrder(List<AnimatingThread> in) {
        List<AnimatingThread> out = new ArrayList<>(in);
        Collections.sort(out, new Comparator<AnimatingThread>() { // from class: com.outfit7.engine.animation.AnimatingThread.2
            @Override // java.util.Comparator
            public int compare(AnimatingThread l, AnimatingThread r) {
                return l.z - r.z;
            }
        });
        return out;
    }

    public synchronized void freeze() {
        this.frozen = true;
        if (this.currSound != null) {
            this.currSound.stopPlaying();
        }
    }

    public synchronized void thaw() {
        this.frozen = false;
    }

    protected boolean canDisplayAuxAnims() {
        return true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0536 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0539 */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x00d9, code lost:
    
        r22 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02dd, code lost:
    
        r22 = th;
     */
    /* JADX WARN: Type inference failed for: r22v60, types: [com.outfit7.engine.animation.AnimatingThread$3] */
    @Override // com.outfit7.engine.animation.ActionThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void execute() {
        /*
            Method dump skipped, instruction units count: 1349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.outfit7.engine.animation.AnimatingThread.execute():void");
    }

    public void onCycle(int cycle) {
        if (this.elts == null || cycle == this.elts.size()) {
            resetListener();
            this.priority = Integer.MIN_VALUE;
        }
    }

    public void onPreCycle(int cycle) {
    }

    public void vibrate(int duration) {
        if (this.vibrator != null) {
            Engine.getEngine().recorder.addVibration(duration);
            this.vibrator.vibrate(duration);
        }
    }

    public void cancelVibration() {
        if (this.vibrator != null) {
            Engine.getEngine().recorder.cancelVibration();
            this.vibrator.cancel();
        }
    }

    public void setIsEngineRunning(boolean isEngineRunning) {
        this.isEngineRunning = isEngineRunning;
    }

    public void playAnimation() {
        if (TalkingFriendsApplication.isInDebugMode()) {
            MultiLineDebugText.setDebugText(getName());
        }
        Engine.getEngine().playAnimation(this);
    }

    public void playAuxAnimation() {
        Engine.getEngine().playAuxAnimation(this);
    }

    public void jumpToFrame(int index) {
        jumpToFrame(index, true);
    }

    public synchronized void jumpToFrame(int index, boolean mute) {
        this.jump = true;
        this.jumpToIndex = index;
        this.muteOnJump = mute;
    }

    public void setSound(String sound) {
        this.elts.get(this.soundOffset).setSound(sound);
    }

    public void replaceSound(String newSound) {
        this.replaceSound = true;
        this.newSound = newSound;
    }

    public Sound playSound(String sound) {
        if (this.frozen) {
            return null;
        }
        Sound wavSound = Engine.getEngine().wavSounds.getSound(sound);
        playSound(wavSound);
        return wavSound;
    }

    public void playSound(Sound wavSound) {
        wavSound.isRecordable = this.isRecordable;
        if (this.loopStartFrame != -1) {
            wavSound.loopStartFrame = this.loopStartFrame;
            wavSound.loopEndFrame = this.loopEndFrame;
        }
        Engine.getEngine().getRecorder().addLastSpeech(wavSound);
        wavSound.play();
        synchronized (this) {
            if (this.currSound != null) {
                this.currSound.stopPlaying();
                this.currSound = null;
            }
        }
        this.currSound = wavSound;
    }

    public void stopSoundLoop() {
        if (this.currSound != null) {
            this.currSound.stopLooping();
        }
    }

    public int getnFrame() {
        return this.nFrame;
    }

    public void setX(int x) {
        this.x = (int) (x * TalkingFriendsApplication.getMainActivity().fixedRatio);
    }

    public void setX(float x) {
        this.x = (int) (TalkingFriendsApplication.getMainActivity().fixedRatio * x);
    }

    public void setY(int y) {
        this.y = (int) (y * TalkingFriendsApplication.getMainActivity().fixedRatio);
    }

    public void setY(float y) {
        this.y = (int) (TalkingFriendsApplication.getMainActivity().fixedRatio * y);
    }

    public List<String> getImages() {
        return this.images;
    }

    public List<AnimatingThread> getAuxAnimations() {
        return this.auxAnimations;
    }

    public boolean isAnimationExecuting() {
        return this.isAnimationExecuting;
    }

    public AnimatingThread getIdle() {
        return null;
    }
}
