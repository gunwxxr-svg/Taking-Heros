package com.bee7.sdk.common.task;

import com.bee7.sdk.common.util.Assert;

/* JADX INFO: loaded from: classes5.dex */
public class TaskFeedbackWrapper<V> implements TaskFeedback<V> {
    private final TaskFeedback<V> feedback;

    public TaskFeedbackWrapper(TaskFeedback<V> feedback) {
        Assert.notNull(feedback, "feedback must not be null");
        this.feedback = feedback;
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onStart() {
        this.feedback.onStart();
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onCancel() {
        this.feedback.onCancel();
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onResults(V result) {
        this.feedback.onResults(result);
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onFinish(V result) {
        this.feedback.onFinish(result);
    }

    @Override // com.bee7.sdk.common.task.TaskFeedback
    public void onError(Exception e) {
        this.feedback.onError(e);
    }

    public TaskFeedback<V> getFeedback() {
        return this.feedback;
    }
}
