package com.outfit7.talkingfriends.task;

/* JADX INFO: loaded from: classes.dex */
public interface TaskFeedback<V> {
    void onCancel();

    void onError(Exception exc);

    void onFinish(V v);

    void onStart();
}
