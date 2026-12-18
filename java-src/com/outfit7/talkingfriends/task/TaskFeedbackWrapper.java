package com.outfit7.talkingfriends.task;

import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class TaskFeedbackWrapper<V> implements TaskFeedback<V> {
    private final TaskFeedback<V> feedback;

    public TaskFeedbackWrapper(TaskFeedback<V> feedback) {
        Preconditions.checkNotNull(feedback, "feedback must not be null");
        this.feedback = feedback;
    }

    @Override // com.outfit7.talkingfriends.task.TaskFeedback
    public void onStart() {
        this.feedback.onStart();
    }

    @Override // com.outfit7.talkingfriends.task.TaskFeedback
    public void onCancel() {
        this.feedback.onCancel();
    }

    @Override // com.outfit7.talkingfriends.task.TaskFeedback
    public void onFinish(V result) {
        this.feedback.onFinish(result);
    }

    @Override // com.outfit7.talkingfriends.task.TaskFeedback
    public void onError(Exception e) {
        this.feedback.onError(e);
    }

    public TaskFeedback<V> getFeedback() {
        return this.feedback;
    }
}
