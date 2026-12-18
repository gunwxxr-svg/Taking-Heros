package com.outfit7.talkingfriends.task;

import android.os.Handler;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class HandlerTaskFeedbackWrapper<V> implements TaskFeedback<V> {
    private final TaskFeedback<V> feedback;
    private final Handler handler;

    public HandlerTaskFeedbackWrapper(TaskFeedback<V> feedback) {
        this(feedback, new Handler());
    }

    public HandlerTaskFeedbackWrapper(TaskFeedback<V> feedback, Handler handler) {
        Preconditions.checkNotNull(feedback, "feedback must not be null");
        Preconditions.checkNotNull(handler, "handler must not be null");
        this.feedback = feedback;
        this.handler = handler;
    }

    @Override // com.outfit7.talkingfriends.task.TaskFeedback
    public void onStart() {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.task.HandlerTaskFeedbackWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                HandlerTaskFeedbackWrapper.this.feedback.onStart();
            }
        });
    }

    @Override // com.outfit7.talkingfriends.task.TaskFeedback
    public void onCancel() {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.task.HandlerTaskFeedbackWrapper.2
            @Override // java.lang.Runnable
            public void run() {
                HandlerTaskFeedbackWrapper.this.feedback.onCancel();
            }
        });
    }

    @Override // com.outfit7.talkingfriends.task.TaskFeedback
    public void onFinish(final V result) {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.task.HandlerTaskFeedbackWrapper.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                HandlerTaskFeedbackWrapper.this.feedback.onFinish(result);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.task.TaskFeedback
    public void onError(final Exception e) {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.task.HandlerTaskFeedbackWrapper.4
            @Override // java.lang.Runnable
            public void run() {
                HandlerTaskFeedbackWrapper.this.feedback.onError(e);
            }
        });
    }

    public TaskFeedback<V> getFeedback() {
        return this.feedback;
    }

    public Handler getHandler() {
        return this.handler;
    }
}
