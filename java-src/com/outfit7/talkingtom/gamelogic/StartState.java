package com.outfit7.talkingtom.gamelogic;

import android.app.Dialog;
import com.outfit7.engine.Engine;
import com.outfit7.engine.MessageHandler;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.funnetworks.consent.ConsentTool;
import com.outfit7.funnetworks.consent.ConsentToolShow;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.gamelogic.State;
import com.outfit7.gamelogic.StateManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.animations.DefaultListenAnimation;
import com.outfit7.talkingfriends.animations.IdleAnimation;
import com.outfit7.talkingfriends.animations.ListenAnimation;
import com.outfit7.talkingfriends.animations.ListenAnimationFactory;
import com.outfit7.talkingfriends.animations.SpeechAnimation;
import com.outfit7.talkingfriends.animations.TalkAnimation;
import com.outfit7.talkingfriends.animations.TalkAnimationFactory;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Images;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.animations.KOAnimation;
import com.outfit7.talkingtom.animations.ScratchAnimation;
import com.outfit7.talkingtom.animations.TrashCanAnimation;
import com.outfit7.talkingtom.animations.fart.FartAnimation;
import com.outfit7.talkingtom.animations.food.BaseFoodAnimation;
import com.outfit7.talkingtom.animations.food.CakeAnimation;
import com.outfit7.talkingtom.animations.food.ChiliAnimation;
import com.outfit7.talkingtom.animations.food.FrenchSandwichAnimation;
import com.outfit7.talkingtom.animations.food.IceCreamAnimation;
import com.outfit7.talkingtom.animations.food.MilkAnimation;
import com.outfit7.talkingtom.animations.food.WatermelonAnimation;
import com.outfit7.talkingtom.animations.idle.BlinkAnimation;
import com.outfit7.talkingtom.animations.idle.HungryAnimation;
import com.outfit7.talkingtom.animations.idle.YawnAnimation;
import com.outfit7.talkingtom.animations.poke.PokeBellyAnimation;
import com.outfit7.talkingtom.animations.poke.PokeFootLeftAnimation;
import com.outfit7.talkingtom.animations.poke.PokeFootRightAnimation;
import com.outfit7.talkingtom.animations.poke.PokeHeadAnimation;
import com.outfit7.talkingtom.animations.poke.PokeTailAnimation;
import com.outfit7.talkingtom.animations.speech.TomSpeechAnimation;
import com.outfit7.talkingtom.animations.speech.TomTalkAnimation;
import com.outfit7.talkingtom.animations.stroke.StrokeAnimation;
import com.outfit7.util.Util;
import java.util.EnumSet;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class StartState extends State implements MessageHandler.Callback {
    private static final int HUNGRY_ANIMATION_PLAY_INTERVAL = 45000;
    private static final int NUM_OF_EATEN_FOOD_TO_TRIGGER_HUNGRY_ANIMATION = 5;
    private static final int NUM_OF_POKES_TO_KO = 2;
    private static Random random = new Random();
    FartAnimation fartAnimation;
    PokeFootLeftAnimation footLeftAnimation;
    PokeFootRightAnimation footRightAnimation;
    private int idle;
    private int idleFloaterShown;
    KOAnimation koAnimation;
    private final Main main;
    private final StateManager stateManager;
    protected int pokeHeadCount = 0;
    private boolean useDefaultTrashCanSound = true;
    private boolean useDefaultPokeTailSound = true;
    private PokeTailAnimation pokeTailAnimation = new PokeTailAnimation(this);
    private ScratchAnimation scratchAnimation = new ScratchAnimation(this);
    private StrokeAnimation strokeAnimation = new StrokeAnimation();
    private int amountOfFoodEatenInSession = 0;
    private long lastFoodAnimStartTS = 0;
    private int nonBlinkIdleAnimInterval = 0;
    private long lastNonBlinkIdleAnimTS = 0;
    private boolean skipFramesOnFartAnim = false;
    private final ListenAnimationFactory listenAnimationFactory = new ListenAnimationFactory() { // from class: com.outfit7.talkingtom.gamelogic.StartState.1
        @Override // com.outfit7.talkingfriends.animations.ListenAnimationFactory
        public ListenAnimation newListenAnimation() {
            return new DefaultListenAnimation(StartState.this.getSpeechAnimation());
        }
    };
    private final TalkAnimationFactory talkAnimationFactory = new TalkAnimationFactory() { // from class: com.outfit7.talkingtom.gamelogic.StartState.2
        @Override // com.outfit7.talkingfriends.animations.TalkAnimationFactory
        public TalkAnimation newTalkAnimation() {
            return new TomTalkAnimation(StartState.this.getSpeechAnimation());
        }
    };

    public StartState(Main main) {
        this.main = main;
        this.stateManager = main.getStateManager();
    }

    @Override // com.outfit7.gamelogic.State
    public void onEnter(Integer action, State previousState) {
        super.onEnter(action, previousState);
        Engine.getEngine().msgLooper.getMsgHandler().setCallback(this);
        Logger.debug("==010==", "onEnter(), action = " + action);
        this.main.getSceneManager().onMainStateEnter(previousState, action != null && action.intValue() == -2);
        if (action != null && action.intValue() != -1) {
            if (action.intValue() != -2 || previousState != null) {
                this.main.getStateManager().fireAction(action.intValue());
                this.lastNonBlinkIdleAnimTS = System.currentTimeMillis();
                this.nonBlinkIdleAnimInterval = calculateNextNonBlinkIdleAnimInterval();
            }
        }
    }

    @Override // com.outfit7.gamelogic.State
    public void onExit(Integer action, State newState) {
        super.onExit(action, newState);
        this.main.getSceneManager().onMainStateExit(newState);
        hideFloater();
    }

    @Override // com.outfit7.gamelogic.State
    public State onAction(int action) {
        if (!TalkingFriendsApplication.isViolenceAllowed()) {
            action = TomActions.replaceViolentAction(action);
        }
        switch (action) {
            case -5:
                debug();
                return this;
            case -4:
            case 0:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            default:
                throw new IllegalStateException("Unknown action " + action);
            case -3:
                idleAction();
                return this;
            case -2:
                resume();
                return this;
            case -1:
                start();
                return this;
            case 1:
                pokeHead();
                this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                return this;
            case 2:
                new PokeBellyAnimation().playAnimation();
                this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                return this;
            case 3:
                pokeTail();
                this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                return this;
            case 4:
                if (!this.scratchAnimation.isAnimationExecuting()) {
                    if (Util.isAnimationRunning(this.footLeftAnimation)) {
                        this.footLeftAnimation.pokeAgain();
                    } else {
                        this.footLeftAnimation = new PokeFootLeftAnimation();
                        this.footLeftAnimation.playAnimation();
                    }
                    this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                }
                return this;
            case 5:
                if (!this.scratchAnimation.isAnimationExecuting()) {
                    if (Util.isAnimationRunning(this.footRightAnimation)) {
                        this.footRightAnimation.pokeAgain();
                    } else {
                        this.footRightAnimation = new PokeFootRightAnimation();
                        this.footRightAnimation.playAnimation();
                    }
                    this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                }
                return this;
            case 6:
                strokeAnimation();
                this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                return this;
            case 8:
                this.main.getEventTracker().logEvent(EventTrackerEvents.eventButton, "p1", Images.FART, "p2", Images.FART);
                if (Util.isAnimationRunning(this.fartAnimation)) {
                    this.fartAnimation.newFart();
                } else {
                    if (this.skipFramesOnFartAnim) {
                        this.fartAnimation = new FartAnimation(4);
                    } else {
                        this.fartAnimation = new FartAnimation();
                    }
                    this.fartAnimation.playAnimation();
                }
                this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                return this;
            case 13:
                this.main.getEventTracker().logEvent(EventTrackerEvents.eventButton, "p1", "scratch", "p2", Images.SCRATCH);
                scratch();
                this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                return this;
            case 15:
                openGrid();
                return this;
            case 16:
                openInfo();
                return this;
            case 17:
                this.main.getVideoSharingGalleryView().showView();
                return this;
            case 18:
                if (!Engine.getEngine().getRecorder().isRecording()) {
                    this.main.getEventTracker().logEvent(EventTrackerEvents.eventRecordingStart, new String[0]);
                }
                Engine.getEngine().getRecorder().toggleRecording();
                return this;
            case 19:
                openPurchaseScreen();
                return this;
            case 20:
                new ChiliAnimation(this, this.main.getSceneManager().getMainScene()).playAnimation();
                return this;
            case 21:
                new FrenchSandwichAnimation(this, this.main.getSceneManager().getMainScene()).playAnimation();
                return this;
            case 22:
                new MilkAnimation(this, this.main.getSceneManager().getMainScene()).playAnimation();
                return this;
            case 23:
                new CakeAnimation(this, this.main.getSceneManager().getMainScene()).playAnimation();
                return this;
            case 24:
                new IceCreamAnimation(this, this.main.getSceneManager().getMainScene()).playAnimation();
                return this;
            case 25:
                new WatermelonAnimation(this, this.main.getSceneManager().getMainScene()).playAnimation();
                return this;
            case 26:
                trashCan();
                return this;
            case 27:
                this.main.getSceneManager().getMainScene().showFoodRewardHand(false);
                return this;
            case 28:
                this.main.getSceneManager().getMainScene().showFoodRewardHand(true);
                return this;
            case 29:
                this.main.getSceneManager().getMainScene().hideFoodRewardHand();
                return this;
        }
    }

    public void debug() {
    }

    public void openInfo() {
        this.main.checkAndOpenSoftView(-1);
    }

    private void strokeAnimation() {
        if (this.strokeAnimation.isAnimationExecuting()) {
            this.strokeAnimation.swipeAnimation();
        } else {
            this.strokeAnimation = new StrokeAnimation();
            this.strokeAnimation.playAnimation();
        }
    }

    private void pokeHead() {
        this.pokeHeadCount++;
        if (this.pokeHeadCount > 2) {
            if (Util.isAnimationRunning(this.koAnimation)) {
                this.koAnimation.pokeAgain();
                return;
            } else {
                this.koAnimation = new KOAnimation();
                this.koAnimation.playAnimation();
                return;
            }
        }
        new PokeHeadAnimation().playAnimation();
    }

    private void pokeTail() {
        if (!this.scratchAnimation.isAnimationExecuting()) {
            if (this.pokeTailAnimation.isAnimationExecuting()) {
                this.pokeTailAnimation.pokeAgain();
                return;
            }
            this.pokeTailAnimation = new PokeTailAnimation(this);
            this.pokeTailAnimation.playAnimation();
            togglePokeTailSound();
        }
    }

    private void scratch() {
        if (this.scratchAnimation.isAnimationExecuting()) {
            this.scratchAnimation.pokeAgain();
        } else {
            this.scratchAnimation = new ScratchAnimation(this);
            this.scratchAnimation.playAnimation();
        }
    }

    private void idleAction() {
        if (System.currentTimeMillis() - this.lastNonBlinkIdleAnimTS > this.nonBlinkIdleAnimInterval) {
            playNonBlinkIdleAnim();
            this.lastNonBlinkIdleAnimTS = System.currentTimeMillis();
            this.nonBlinkIdleAnimInterval = calculateNextNonBlinkIdleAnimInterval();
            return;
        }
        new BlinkAnimation().playAnimation();
    }

    private void playNonBlinkIdleAnim() {
        if (this.amountOfFoodEatenInSession < 5) {
            if (random.nextBoolean()) {
                new HungryAnimation().playAnimation();
                return;
            } else {
                new YawnAnimation().playAnimation();
                return;
            }
        }
        if (System.currentTimeMillis() - this.lastFoodAnimStartTS > 45000) {
            if (random.nextBoolean()) {
                new HungryAnimation().playAnimation();
                return;
            } else {
                new YawnAnimation().playAnimation();
                return;
            }
        }
        new YawnAnimation().playAnimation();
    }

    private void trashCan() {
        TrashCanAnimation tca = new TrashCanAnimation(this.useDefaultTrashCanSound);
        tca.playAuxAnimation();
        this.useDefaultTrashCanSound = !this.useDefaultTrashCanSound;
    }

    private void start() {
        Logger.debug("MainState.start");
        Logger.debug("TOUCH", "MainState.start");
        com.outfit7.funnetworks.util.Util.onGamePlayStart(this.main);
        Runnable afterStartRunner = new Runnable() { // from class: com.outfit7.talkingtom.gamelogic.StartState.3
            @Override // java.lang.Runnable
            public void run() {
                if (StartState.this.isEntered()) {
                    Dialog dialog = StartState.this.main.checkAndOpenDialog(-28);
                    if (dialog == null) {
                        if (StartState.this.main.getAutoNewsReady()) {
                            StartState.this.main.openAutoNews();
                            return;
                        }
                        if (!StartState.this.main.askForMicrophonePermission()) {
                            EnumSet<ConsentToolShow> consentToolShow = ConsentTool.getInstance(StartState.this.main).getShowConsentTool();
                            if (ConsentToolShow.isShow(consentToolShow)) {
                                StartState.this.main.checkAndOpenDialog(-32);
                            } else {
                                StartState.this.main.getSceneManager().getBaseScene().checkAndShowUpdateAppPopUp();
                                StartState.this.main.getSceneManager().onMainStateEnteringContinue();
                            }
                        }
                    }
                }
            }
        };
        Engine.getEngine().setOnNextDrawRunner(afterStartRunner);
        YawnAnimation yawnAnimation = new YawnAnimation();
        yawnAnimation.setActionPriority(50);
        yawnAnimation.playAnimation();
    }

    private void resume() {
        Logger.debug("MainState.resume");
        com.outfit7.funnetworks.util.Util.onGamePlayStart(this.main);
        Runnable afterResumeRunner = new Runnable() { // from class: com.outfit7.talkingtom.gamelogic.StartState.4
            @Override // java.lang.Runnable
            public void run() {
                if (StartState.this.isEntered()) {
                    Dialog dialog = StartState.this.main.checkAndOpenDialog(-28);
                    if (dialog == null) {
                        if (StartState.this.main.getAutoNewsReady()) {
                            StartState.this.main.openAutoNews();
                            return;
                        }
                        if (!StartState.this.main.askForMicrophonePermission()) {
                            EnumSet<ConsentToolShow> consentToolShow = ConsentTool.getInstance(StartState.this.main).getShowConsentTool();
                            if (ConsentToolShow.isShow(consentToolShow)) {
                                StartState.this.main.checkAndOpenDialog(-32);
                            } else {
                                StartState.this.main.getSceneManager().onMainStateEnteringContinue();
                            }
                        }
                    }
                }
            }
        };
        Engine.getEngine().setOnNextDrawRunner(afterResumeRunner);
        new IdleAnimation(this.main.getStateManager(), null, Images.BLINK, 0).playAnimation();
        this.idle = 0;
    }

    public void openGrid() {
        this.main.getEventTracker().logEvent(EventTrackerEvents.eventButton, "p1", "grid");
        if (!com.outfit7.funnetworks.util.Util.isOnline(this.main)) {
            this.main.checkAndOpenDialog(-8);
        } else {
            this.main.openManualNews();
        }
    }

    @Override // com.outfit7.gamelogic.State
    public boolean shouldListen() {
        return true;
    }

    @Override // com.outfit7.gamelogic.State
    public ListenAnimationFactory getListenAnimationFactory() {
        return this.listenAnimationFactory;
    }

    @Override // com.outfit7.gamelogic.State
    public TalkAnimationFactory getTalkAnimationFactory() {
        return this.talkAnimationFactory;
    }

    @Override // com.outfit7.gamelogic.State
    public SpeechAnimation getSpeechAnimation() {
        return new TomSpeechAnimation();
    }

    @Override // com.outfit7.gamelogic.State
    public AnimatingThread newIdleAnimation() {
        return new IdleAnimation(this.stateManager, this, Images.TALK02_DC, 0) { // from class: com.outfit7.talkingtom.gamelogic.StartState.5
            @Override // com.outfit7.talkingfriends.animations.IdleAnimation, com.outfit7.engine.animation.AnimatingThread
            public void onEntry() {
                super.onEntry();
                if (StartState.this.main.canShowPremium() || StartState.this.main.isInDebugMode()) {
                    StartState.this.main.showPremium("o7_ad_pos_idle_anims");
                }
            }
        };
    }

    public synchronized void hideFloater() {
        this.main.hidePremium(false);
    }

    public void resetHeadPokeCount() {
        this.pokeHeadCount = 0;
    }

    public State openPurchaseScreen() {
        this.main.checkAndOpenSoftView(3);
        return this;
    }

    @Override // com.outfit7.engine.MessageHandler.Callback
    public void onAnimationStarted(Object animatingThread) {
        if (animatingThread instanceof AnimatingThread) {
            this.skipFramesOnFartAnim = ((animatingThread instanceof BlinkAnimation) || (animatingThread instanceof TalkAnimation) || (animatingThread instanceof IdleAnimation)) ? false : true;
            if (animatingThread instanceof BaseFoodAnimation) {
                this.amountOfFoodEatenInSession++;
                this.lastFoodAnimStartTS = System.currentTimeMillis();
            }
            if (!(animatingThread instanceof PokeTailAnimation) && !(animatingThread instanceof IdleAnimation)) {
                this.useDefaultPokeTailSound = true;
            }
        }
    }

    public void togglePokeTailSound() {
        this.useDefaultPokeTailSound = !this.useDefaultPokeTailSound;
    }

    public boolean isUseDefaultPokeTailSound() {
        return this.useDefaultPokeTailSound;
    }

    public void foodAnimationExit() {
        if (this.main.getFoodManager().getNumber() == 0 && this.amountOfFoodEatenInSession < 5) {
            new HungryAnimation().playAnimation();
        }
        this.main.getSceneManager().getMainScene().setCanShowAdHand(true);
    }

    public void scratchAnimationExit() {
        this.main.getSceneManager().getMainScene().setCanShowAdHand(true);
    }

    public boolean canStartFoodAnim() {
        return !Util.isAnimationRunning(this.koAnimation);
    }

    private int calculateNextNonBlinkIdleAnimInterval() {
        return (random.nextInt(16) + 10) * 1000;
    }
}
