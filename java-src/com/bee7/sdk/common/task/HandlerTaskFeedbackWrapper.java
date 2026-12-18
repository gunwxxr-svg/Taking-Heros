package com.bee7.sdk.common.task;

import android.os.Handler;
import com.bee7.sdk.common.util.Assert;

/* JADX INFO: loaded from: classes4.dex */
public class HandlerTaskFeedbackWrapper<V> implements TaskFeedback<V> {
    private final TaskFeedback<V> feedback;
    private final Handler handler;

    public HandlerTaskFeedbackWrapper(TaskFeedback<V> feedback) {
        this(feedback, new Handler());
    }

    public HandlerTaskFeedbackWrapper(TaskFeedback<V> feedback, Handler handler) {
        Assert.notNull(feedback, "feedback must not be null");
        Assert.notNull(handler, "handler must not be null");
        this.feedback = feedback;
        this.handler = handler;
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onStart() {
        this.handler.post(new Runnable() { // from class: com.bee7.sdk.common.task.HandlerTaskFeedbackWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                HandlerTaskFeedbackWrapper.this.feedback.onStart();
            }
        });
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onCancel() {
        this.handler.post(new Runnable() { // from class: com.bee7.sdk.common.task.HandlerTaskFeedbackWrapper.2
            @Override // java.lang.Runnable
            public void run() {
                HandlerTaskFeedbackWrapper.this.feedback.onCancel();
            }
        });
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onResults(final V result) {
        this.handler.post(new Runnable() { // from class: com.bee7.sdk.common.task.HandlerTaskFeedbackWrapper.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                HandlerTaskFeedbackWrapper.this.feedback.onResults(result);
            }
        });
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onFinish(final V result) {
        this.handler.post(new Runnable() { // from class: com.bee7.sdk.common.task.HandlerTaskFeedbackWrapper.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                HandlerTaskFeedbackWrapper.this.feedback.onFinish(result);
            }
        });
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onError(final Exception e) {
        this.handler.post(new Runnable() { // from class: com.bee7.sdk.common.task.HandlerTaskFeedbackWrapper.5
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
