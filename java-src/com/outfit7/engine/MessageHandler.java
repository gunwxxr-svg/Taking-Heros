package com.outfit7.engine;

import android.os.Handler;
import android.os.Message;
import com.outfit7.engine.animation.ActionThread;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.gamelogic.State;
import com.outfit7.gamelogic.StateManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MessageHandler extends Handler {
    private static final String TAG = MessageHandler.class.getName();
    private ActionThread allowedTaskToRunAfter;
    private Callback callback;
    private ActionThread currTask;
    private List<AnimatingThread> pendingAuxAnims = new ArrayList();

    /* JADX INFO: loaded from: classes3.dex */
    public interface Callback {
        void onAnimationStarted(Object obj);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface RunnableMessage {
        void run();
    }

    public synchronized ActionThread getCurrTask() {
        return this.currTask;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005f A[Catch: all -> 0x003c, LOOP:0: B:34:0x0059->B:36:0x005f, LOOP_END, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:10:0x0014, B:12:0x001a, B:14:0x001e, B:16:0x0024, B:18:0x002a, B:20:0x0032, B:22:0x0038, B:27:0x003f, B:29:0x0043, B:31:0x004b, B:33:0x0053, B:34:0x0059, B:36:0x005f, B:48:0x0090, B:49:0x0095, B:51:0x00a1, B:52:0x00ac, B:54:0x00b2, B:55:0x00b7, B:57:0x00be, B:37:0x006d, B:39:0x0079, B:40:0x007c, B:46:0x0084, B:47:0x0085, B:41:0x007d, B:42:0x0080), top: B:61:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[Catch: all -> 0x003c, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:10:0x0014, B:12:0x001a, B:14:0x001e, B:16:0x0024, B:18:0x002a, B:20:0x0032, B:22:0x0038, B:27:0x003f, B:29:0x0043, B:31:0x004b, B:33:0x0053, B:34:0x0059, B:36:0x005f, B:48:0x0090, B:49:0x0095, B:51:0x00a1, B:52:0x00ac, B:54:0x00b2, B:55:0x00b7, B:57:0x00be, B:37:0x006d, B:39:0x0079, B:40:0x007c, B:46:0x0084, B:47:0x0085, B:41:0x007d, B:42:0x0080), top: B:61:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2 A[Catch: all -> 0x003c, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:10:0x0014, B:12:0x001a, B:14:0x001e, B:16:0x0024, B:18:0x002a, B:20:0x0032, B:22:0x0038, B:27:0x003f, B:29:0x0043, B:31:0x004b, B:33:0x0053, B:34:0x0059, B:36:0x005f, B:48:0x0090, B:49:0x0095, B:51:0x00a1, B:52:0x00ac, B:54:0x00b2, B:55:0x00b7, B:57:0x00be, B:37:0x006d, B:39:0x0079, B:40:0x007c, B:46:0x0084, B:47:0x0085, B:41:0x007d, B:42:0x0080), top: B:61:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7 A[Catch: all -> 0x003c, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:10:0x0014, B:12:0x001a, B:14:0x001e, B:16:0x0024, B:18:0x002a, B:20:0x0032, B:22:0x0038, B:27:0x003f, B:29:0x0043, B:31:0x004b, B:33:0x0053, B:34:0x0059, B:36:0x005f, B:48:0x0090, B:49:0x0095, B:51:0x00a1, B:52:0x00ac, B:54:0x00b2, B:55:0x00b7, B:57:0x00be, B:37:0x006d, B:39:0x0079, B:40:0x007c, B:46:0x0084, B:47:0x0085, B:41:0x007d, B:42:0x0080), top: B:61:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00be A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:10:0x0014, B:12:0x001a, B:14:0x001e, B:16:0x0024, B:18:0x002a, B:20:0x0032, B:22:0x0038, B:27:0x003f, B:29:0x0043, B:31:0x004b, B:33:0x0053, B:34:0x0059, B:36:0x005f, B:48:0x0090, B:49:0x0095, B:51:0x00a1, B:52:0x00ac, B:54:0x00b2, B:55:0x00b7, B:57:0x00be, B:37:0x006d, B:39:0x0079, B:40:0x007c, B:46:0x0084, B:47:0x0085, B:41:0x007d, B:42:0x0080), top: B:61:0x0001, inners: #0 }] */
    @Override // android.os.Handler
    public synchronized void handleMessage(Message message) {
        if (message.obj != null && (message.obj instanceof RunnableMessage)) {
            ((RunnableMessage) message.obj).run();
        } else {
            ActionThread task = (ActionThread) message.obj;
            if (task != null && this.currTask != task && task.shouldRun()) {
                task.taskMsgHandler = this;
                if (this.allowedTaskToRunAfter != null) {
                    if (task.getActionPriority() > 10) {
                        if (this.allowedTaskToRunAfter != this.currTask) {
                            this.allowedTaskToRunAfter = null;
                        }
                    }
                }
                if (this.currTask != null) {
                    if (this.currTask.getActionPriority() > task.getActionPriority()) {
                        task.onRefuse();
                        synchronized (task) {
                            task.notify();
                        }
                    } else {
                        this.currTask.quit();
                        task.takeOver(this.currTask);
                        this.currTask = task;
                        if ((this.currTask instanceof AnimatingThread) && !this.pendingAuxAnims.isEmpty()) {
                            for (AnimatingThread anim : this.pendingAuxAnims) {
                                ((AnimatingThread) this.currTask).addAuxAnimation(anim);
                            }
                            this.pendingAuxAnims.clear();
                        }
                        task.setupListener();
                        task.setInitialPriority();
                        if (TalkingFriendsApplication.isInDebugMode()) {
                            task.setName(task.getClass().getSimpleName());
                        }
                        if (task.dontStart()) {
                            remove(task);
                        } else {
                            task.start();
                            if (this.callback != null) {
                                this.callback.onAnimationStarted(message.obj);
                            }
                        }
                    }
                } else {
                    this.currTask = task;
                    if (this.currTask instanceof AnimatingThread) {
                        while (r3.hasNext()) {
                            ((AnimatingThread) this.currTask).addAuxAnimation(anim);
                        }
                        this.pendingAuxAnims.clear();
                    }
                    task.setupListener();
                    task.setInitialPriority();
                    if (TalkingFriendsApplication.isInDebugMode()) {
                        task.setName(task.getClass().getSimpleName());
                    }
                    if (task.dontStart()) {
                        remove(task);
                    } else {
                        task.start();
                        if (this.callback != null) {
                            this.callback.onAnimationStarted(message.obj);
                        }
                    }
                }
            }
        }
    }

    public synchronized void remove(ActionThread task) {
        if (this.currTask == task) {
            if (!(task instanceof AnimatingThread)) {
                this.currTask = null;
                this.pendingAuxAnims.clear();
            } else {
                this.currTask.setActionPriority(Integer.MIN_VALUE);
                final ActionThread lastAnimation = this.currTask;
                Engine.getEngine().guiHandler.post(new Runnable() { // from class: com.outfit7.engine.MessageHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (MessageHandler.this) {
                            if (lastAnimation == MessageHandler.this.currTask) {
                                State currState = StateManager.getInstance().getCurrentState();
                                if (currState == null) {
                                    MessageHandler.this.pendingAuxAnims.clear();
                                    MessageHandler.this.currTask = null;
                                } else if (lastAnimation.shouldRequestIdleAnimation()) {
                                    Logger.debug("==2011==", "Requesting idle animation.");
                                    AnimatingThread idleAnimation = currState.newIdleAnimation();
                                    MessageHandler.this.playAnimation(idleAnimation);
                                } else {
                                    Logger.debug("==2011==", "Suppressing idle animation.");
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    public synchronized int currentPriority() {
        return this.currTask == null ? Integer.MIN_VALUE : this.currTask.getActionPriority();
    }

    public synchronized boolean isCurrentTask(ActionThread task) {
        return task == this.currTask;
    }

    protected void playAnimation(AnimatingThread animation) {
        sendMessage(obtainMessage(0, animation));
    }

    protected synchronized boolean addAuxAnimation(AnimatingThread animation) {
        boolean z = false;
        synchronized (this) {
            if (this.currTask == null) {
                this.pendingAuxAnims.add(animation);
            } else if (this.currTask instanceof AnimatingThread) {
                ((AnimatingThread) this.currTask).addAuxAnimation(animation);
                z = true;
            }
        }
        return z;
    }

    public ActionThread getAllowedTaskToRunAfter() {
        return this.allowedTaskToRunAfter;
    }

    public void setAllowedTaskToRunAfter(ActionThread allowedTaskToRunAfter) {
        this.allowedTaskToRunAfter = allowedTaskToRunAfter;
    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }
}
