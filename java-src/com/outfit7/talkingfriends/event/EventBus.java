package com.outfit7.talkingfriends.event;

import android.os.Handler;
import com.outfit7.funnetworks.util.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class EventBus {
    private static final String TAG = EventBus.class.getName();
    private static EventBus instance;
    private final EventListenerList eventListenerList;
    private final Handler handler;

    public static EventBus getInstance() {
        if (instance == null) {
            instance = new EventBus();
        }
        return instance;
    }

    public void destroyInstance() {
        ensureOriginalThread();
        removeAllListeners();
        instance = null;
    }

    public EventBus() {
        this(new Handler());
    }

    public EventBus(Handler handler) {
        this.handler = handler;
        this.eventListenerList = new EventListenerList();
    }

    public void fireEvent(int eventId) {
        fireEvent(eventId, null);
    }

    public void fireEvent(int eventId, Object eventData) {
        ensureOriginalThread();
        Set<EventListener> listeners = this.eventListenerList.getAllListeners(eventId);
        if (listeners == null || listeners.isEmpty()) {
            Logger.debug(TAG, "No listeners to fire eventId=%s on", (Object) Integer.valueOf(eventId));
            return;
        }
        Logger.debug(TAG, "Firing eventId=%s on %s listeners", Integer.valueOf(eventId), Integer.valueOf(listeners.size()));
        List<EventListener> copy = new ArrayList<>(listeners);
        for (EventListener listener : copy) {
            listener.onEvent(eventId, eventData);
        }
    }

    public void postEvent(int eventId) {
        postEvent(eventId, null);
    }

    public void postEvent(final int eventId, final Object eventData) {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.event.EventBus.1
            @Override // java.lang.Runnable
            public void run() {
                EventBus.this.fireEvent(eventId, eventData);
            }
        });
    }

    public void addListener(int eventId, EventListener listener) {
        ensureOriginalThread();
        this.eventListenerList.add(eventId, listener);
    }

    public void postAddListener(final int eventId, final EventListener listener) {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.event.EventBus.2
            @Override // java.lang.Runnable
            public void run() {
                EventBus.this.addListener(eventId, listener);
            }
        });
    }

    public void removeListener(int eventId, EventListener listener) {
        ensureOriginalThread();
        this.eventListenerList.remove(eventId, listener);
    }

    public void postRemoveListener(final int eventId, final EventListener listener) {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.event.EventBus.3
            @Override // java.lang.Runnable
            public void run() {
                EventBus.this.removeListener(eventId, listener);
            }
        });
    }

    private void ensureOriginalThread() {
        if (Thread.currentThread() != this.handler.getLooper().getThread()) {
            throw new IllegalStateException("Not called from same thread that created " + getClass().getSimpleName());
        }
    }

    public void removeAllListeners() {
        ensureOriginalThread();
        this.eventListenerList.clear();
    }
}
