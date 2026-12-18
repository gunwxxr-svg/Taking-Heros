package com.outfit7.talkingfriends.event;

import com.outfit7.funnetworks.util.Logger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class EventListenerList {
    private static final String TAG = EventListenerList.class.getName();
    private final Map<Integer, Set<EventListener>> listenerMap = new HashMap();

    public void add(int eventId, EventListener listener) {
        Set<EventListener> listeners = this.listenerMap.get(Integer.valueOf(eventId));
        if (listeners == null) {
            listeners = new HashSet<>();
            this.listenerMap.put(Integer.valueOf(eventId), listeners);
        }
        boolean added = listeners.add(listener);
        if (added) {
            Logger.debug(TAG, "Added listener %s for eventId=%s", listener, Integer.valueOf(eventId));
        } else {
            Logger.warning(TAG, "Listener %s for eventId=%s already exist", listener, Integer.valueOf(eventId));
        }
    }

    public void remove(int eventId, EventListener listener) {
        Set<EventListener> listeners = this.listenerMap.get(Integer.valueOf(eventId));
        if (listeners == null) {
            Logger.warning(TAG, "Listener %s for eventId=%s does not exist", listener, Integer.valueOf(eventId));
            return;
        }
        boolean removed = listeners.remove(listener);
        if (removed) {
            Logger.debug(TAG, "Removed listener %s for eventId=%s", listener, Integer.valueOf(eventId));
        } else {
            Logger.warning(TAG, "Listener %s for eventId=%s does not exist", listener, Integer.valueOf(eventId));
        }
    }

    public Set<EventListener> getAllListeners(int eventId) {
        return this.listenerMap.get(Integer.valueOf(eventId));
    }

    public void clear() {
        this.listenerMap.clear();
    }
}
