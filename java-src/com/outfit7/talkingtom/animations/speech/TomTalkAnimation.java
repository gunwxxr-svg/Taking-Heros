package com.outfit7.talkingtom.animations.speech;

import com.outfit7.engine.Engine;
import com.outfit7.engine.sound.Speech;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.animations.CompleteTalkAnimation;
import com.outfit7.talkingfriends.animations.DefaultTalkAnimation;
import com.outfit7.talkingfriends.animations.SpeechAnimation;
import com.outfit7.talkingtom.Images;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class TomTalkAnimation extends DefaultTalkAnimation implements CompleteTalkAnimation {
    private static final int CORNER_ANIMATION_LENGTH_MAX = 4;
    private static final int CORNER_ANIMATION_LENGTH_MIN = 2;
    private static final float DEFAULT_CORNER_CHANCE_WEIGHT = 0.7f;
    private static final float DEFAULT_CORNER_HIGH_INDEX_CHANCE_WEIGHT = 0.3f;
    private static final int EXTREME_ANIMATION_SWITCH = 13;
    private static final int EXTREME_ANIMATION_SWITCH_NOT_LOWER_THAN = 2;
    private static final int HIGH_INDEX = 10;
    private static final int MAIN_ANIMATION_LENGTH_MAX = 15;
    private static final int MAIN_ANIMATION_LENGTH_MIN = 5;
    private static final int TALK_ANIMATION_STACK_SIZE = 17;
    private List<Integer> availableIndexes;
    private int currentAnimIndex;
    private int currentAnimLength;
    private int currentAnimMainIndex;
    private int numberOfMainAnims;
    private List<Integer> previousImageIndexes;
    private Random random;
    private int wholeAnimLength;

    public TomTalkAnimation(SpeechAnimation speechAnimation) {
        super(speechAnimation);
        this.numberOfMainAnims = 4;
        this.random = new Random();
    }

    @Override // com.outfit7.talkingfriends.animations.DefaultTalkAnimation, com.outfit7.talkingfriends.animations.TalkAnimation
    public void setup() {
        Engine engine = Engine.getEngine();
        this.availableIndexes = new LinkedList();
        this.previousImageIndexes = new LinkedList();
        int[] ampChunks = engine.listener.getAudioAmplitudeChunks();
        short[] sa = engine.listener.readSPData();
        engine.listener.clearSPBuffer();
        setSpeech(new Speech(sa, sa.length));
        int nSamplesProcessed = sa.length + getSpeechAnimation().processSpeech((Speech) getSpeech());
        loadImageDir(Images.TALK02_DC);
        loadImageDir(Images.TALK02_IC);
        loadImageDir(Images.TALK04_DC);
        loadImageDir(Images.TALK04_IC);
        for (int i = 0; i < nSamplesProcessed / (TalkingFriendsApplication.sRate / 10); i++) {
            int audioNum = (int) (((double) engine.listener.getMouthIndex(i, ampChunks)) * 1.25d);
            if (audioNum > 16) {
                audioNum = 16;
            }
            getImageAtIndex(audioNum);
        }
        if (this.elts.size() > 0) {
            getAnimationElt(0).setSound(getSpeech());
        }
    }

    private void getImageAtIndex(int index) {
        int currentAnimImages = getCurrentAnimImagesWithFrameIndex(index);
        try {
            if (this.previousImageIndexes.get(this.previousImageIndexes.size() - 1).intValue() >= 13 && index < 2) {
                float randomNum = this.random.nextFloat();
                if (randomNum < 0.5f) {
                    index = 1;
                } else {
                    index = 2;
                }
            }
        } catch (Exception e) {
        }
        this.previousImageIndexes.add(Integer.valueOf(index));
        addImage((currentAnimImages * 17) + index);
    }

    private int calculateCurrentAnimIndexWithFrameIndex(int frameIndex) {
        if (this.wholeAnimLength == 0 && this.currentAnimLength == 0) {
            this.availableIndexes.clear();
            this.currentAnimMainIndex = randomMainAnimIndex();
            this.availableIndexes.add(Integer.valueOf(this.currentAnimMainIndex));
            this.availableIndexes.add(Integer.valueOf(this.currentAnimMainIndex + 1));
            this.currentAnimIndex = mainAnimIndex();
        } else if (isCurrentlyMainAnim() && this.currentAnimLength <= 5) {
            this.currentAnimIndex = mainAnimIndex();
        } else if (isCurrentlyMainAnim() && this.currentAnimLength > 15) {
            this.currentAnimIndex = cornerAnimIndex();
            this.currentAnimLength = 0;
        } else if (!isCurrentlyMainAnim() && this.currentAnimLength <= 2) {
            this.currentAnimIndex = cornerAnimIndex();
        } else if (!isCurrentlyMainAnim() && this.currentAnimLength > 4) {
            this.currentAnimIndex = mainAnimIndex();
            this.currentAnimLength = 0;
        } else if (shouldSwitchAnimationOnFrameIndex(frameIndex)) {
            if (isCurrentlyMainAnim()) {
                this.currentAnimIndex = cornerAnimIndex();
                this.currentAnimLength = 0;
            } else {
                this.currentAnimIndex = mainAnimIndex();
                this.currentAnimLength = 0;
            }
        }
        this.wholeAnimLength++;
        this.currentAnimLength++;
        return this.currentAnimIndex;
    }

    private boolean shouldSwitchAnimationOnFrameIndex(int frameIndex) {
        float randomVal = this.random.nextFloat();
        if (frameIndex < 10) {
            if (isCurrentlyMainAnim()) {
                return randomVal > DEFAULT_CORNER_CHANCE_WEIGHT;
            }
            return randomVal < DEFAULT_CORNER_CHANCE_WEIGHT;
        }
        if (isCurrentlyMainAnim()) {
            return randomVal > DEFAULT_CORNER_HIGH_INDEX_CHANCE_WEIGHT;
        }
        return randomVal < DEFAULT_CORNER_HIGH_INDEX_CHANCE_WEIGHT;
    }

    private boolean isCurrentlyMainAnim() {
        return this.currentAnimIndex % 2 == 0;
    }

    private int mainAnimIndex() {
        return this.availableIndexes.get(0).intValue();
    }

    private int cornerAnimIndex() {
        return this.availableIndexes.get(1).intValue();
    }

    private int getCurrentAnimImagesWithFrameIndex(int frameIndex) {
        int index = calculateCurrentAnimIndexWithFrameIndex(frameIndex);
        return index;
    }

    private int randomMainAnimIndex() {
        List<Integer> indexArray = new ArrayList<>();
        for (int i = 0; i < this.numberOfMainAnims; i++) {
            if (i % 2 == 0) {
                indexArray.add(Integer.valueOf(i));
            }
        }
        int randomIndexInArray = this.random.nextInt(indexArray.size());
        int randomIndex = indexArray.get(randomIndexInArray).intValue();
        return randomIndex;
    }

    @Override // com.outfit7.talkingfriends.animations.CompleteTalkAnimation
    public void makeComplete() {
        addImage(0);
    }
}
