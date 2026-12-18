package com.safedk.android.analytics;

import android.content.SharedPreferences;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static final String a = "SERIALIZED_EVENTS";
    public static final String b = "%$%";
    public static final String c = "SET_SIZE";
    private static final String d = d.class.getSimpleName();
    private static final Set<StatsCollector.EventType> e = new HashSet(Arrays.asList(StatsCollector.EventType.Launch, StatsCollector.EventType.Thread));
    private int f;
    private int g;
    private int h = 0;
    private Set<StatsEvent> i = Collections.newSetFromMap(new ConcurrentHashMap());
    private SharedPreferences j;

    public d(SharedPreferences sharedPreferences, int i, int i2) {
        this.j = sharedPreferences;
        this.f = i;
        this.g = i2;
    }

    public void a(int i) {
        this.f = i;
    }

    public synchronized Set<StatsEvent> a() {
        return this.i;
    }

    public void a(Set<StatsEvent> set, boolean z, boolean z2) {
        try {
            if (!set.isEmpty()) {
                if (z) {
                    a(e(), set, this.f);
                    if (e(set.size())) {
                        if (this.h >= this.g) {
                            Logger.d(d, "above threshold: starting aggregation. threshold: #" + this.g + " threshold counter: #" + this.h);
                            h();
                            if (d(set.size())) {
                                Logger.d(d, "adding event after aggregation");
                                b(set, z2, true);
                            } else {
                                Logger.d(d, "aggregation wasn't enough. prefs size: #" + e());
                            }
                        } else if (d(set.size())) {
                            b(set, z2, true);
                        } else {
                            Logger.e(d, "can't aggregate and can't add #" + set.size() + " events. events in prefs: #" + e());
                        }
                    } else {
                        Logger.e(d, "not enough storage memory. can't add #" + set.size() + " events. events in prefs: #" + e());
                    }
                } else {
                    a(set, z2);
                }
            } else {
                Logger.d(d, "eventsToAdd is empty");
            }
        } catch (Throwable th) {
            Logger.e(d, "Failed to add events");
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private void a(Set<StatsEvent> set, boolean z) {
        a(this.i.size(), set, this.f);
        int size = this.i.size();
        if (set.size() + size <= this.f) {
            this.i.addAll(set);
            Logger.d(d, "added: #" + set.size() + " events foreground. All events in memory: #" + this.i.size());
            c(set.size());
        } else {
            Logger.e(d, "can't add events. events to add: #" + set.size() + " events in memory: #" + size + " maximum event size: #" + this.f);
        }
        if (z) {
            set.clear();
        }
    }

    private boolean d(int i) {
        return e() + i <= this.f;
    }

    public void b() {
        this.h = 0;
    }

    private void h() {
        Set<StatsEvent> setA = a(false);
        a(setA);
        b();
        b(setA, true, true);
    }

    public static void a(Set<StatsEvent> set) {
        try {
            Logger.d(d, "Number of events before aggregation: " + set.size());
            HashMap map = new HashMap();
            int iE = SafeDK.e();
            for (StatsEvent statsEvent : set) {
                if (statsEvent.g() == iE) {
                    String strB = statsEvent.b();
                    StatsEvent statsEvent2 = (StatsEvent) map.get(strB);
                    if (statsEvent2 == null) {
                        map.put(strB, statsEvent);
                    } else {
                        statsEvent2.b(statsEvent);
                    }
                }
            }
            set.clear();
            set.addAll(map.values());
            Logger.d(d, "Number of events after aggregation: " + set.size());
        } catch (Throwable th) {
            Logger.e(d, "failed during aggregateEvents()", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private boolean e(int i) {
        try {
            return com.safedk.android.utils.a.b() > ((long) (i * com.safedk.android.utils.a.a));
        } catch (Throwable th) {
            Logger.e(d, "exception during checkEnoughStorageMemory()");
            new com.safedk.android.analytics.a.c().b(th);
            return true;
        }
    }

    public Set<StatsEvent> a(Set<StatsEvent> set, long j, boolean z, List<StatsCollector.EventType> list) {
        HashSet hashSet = new HashSet();
        try {
            int size = set.size();
            Iterator<StatsEvent> it = set.iterator();
            while (it.hasNext()) {
                StatsEvent next = it.next();
                if (next.f() < j || list.contains(next.a())) {
                    hashSet.add(next);
                    it.remove();
                }
            }
            int size2 = size - hashSet.size();
            if (size < hashSet.size()) {
                Logger.d(d, "sizeBeforeRemove: #" + size + " eventsToSend: #" + hashSet);
                Logger.d(d, "maybe eventsToSend wasn't cleared");
            }
            Logger.d(d, "removed events from last minute: #" + size2);
            if (z) {
                Logger.d(d, "saving back events to prefs: #" + size2);
                a(set, true, true);
            }
        } catch (Throwable th) {
            Logger.e(d, "failed during removeEventsFromLastMinute()", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
        return hashSet;
    }

    public synchronized Set<StatsEvent> a(boolean z) {
        Set<StatsEvent> hashSet;
        try {
            String strF = f();
            com.safedk.android.utils.a.a(strF);
            if (!strF.isEmpty()) {
                hashSet = a(strF);
                Logger.d(d, "loadEvents() Loaded: #" + hashSet.size() + " events");
                i();
                if (!z) {
                    this.i.addAll(hashSet);
                    hashSet = this.i;
                }
            } else {
                Logger.d(d, "LoadSetEventsTask.load(): serialized string is empty. SharedPreferences events empty");
                if (!z) {
                    this.i.clear();
                    hashSet = this.i;
                } else {
                    hashSet = new HashSet<>();
                }
            }
        } catch (Throwable th) {
            Logger.e(d, "failed during loadSet", th);
            new com.safedk.android.analytics.a.c().b(th);
            if (z) {
                hashSet = new HashSet<>();
            } else {
                this.i.clear();
                hashSet = this.i;
            }
        }
        return hashSet;
    }

    private void i() {
        g().clear().commit();
    }

    public void c() {
        b(this.i, true, false);
    }

    private void b(Set<StatsEvent> set, boolean z, boolean z2) {
        int i;
        int iE;
        String strA;
        if (!set.isEmpty()) {
            Iterator<StatsEvent> it = set.iterator();
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (true) {
                i = i2;
                if (!it.hasNext()) {
                    break;
                }
                if (sb.length() > 0) {
                    sb.append(b);
                }
                StatsEvent next = it.next();
                if (next != null && (strA = com.safedk.android.utils.c.a(next)) != null) {
                    sb.append(strA);
                    i++;
                }
                i2 = i;
            }
            String strF = f();
            com.safedk.android.utils.a.a(strF);
            String string = sb.toString();
            if (strF.isEmpty()) {
                iE = i;
            } else {
                string = strF + b + string;
                iE = e() + i;
            }
            Logger.d(d, "was " + e() + " events in prefs saved: # " + i + " now " + iE + " events in prefs");
            com.safedk.android.utils.a.b(string);
            SharedPreferences.Editor editorG = g();
            editorG.putString(a, string);
            editorG.putInt(c, iE);
            editorG.commit();
            if (z2) {
                c(i);
            }
            if (z) {
                set.clear();
            }
        }
    }

    public void d() {
        this.i.clear();
        this.j.edit().clear().commit();
        this.h = 0;
    }

    public void b(int i) {
        this.g = i;
    }

    public int e() {
        return this.j.getInt(c, 0);
    }

    public String f() {
        return this.j.getString(a, "");
    }

    public SharedPreferences.Editor g() {
        return this.j.edit();
    }

    public void c(int i) {
        this.h += i;
    }

    public static int a(int i, Set<StatsEvent> set, int i2) {
        int size;
        int i3;
        int i4 = 0;
        if (i < i2 && (size = (set.size() + i) - i2) >= 1) {
            ArrayList arrayList = new ArrayList(set);
            Collections.sort(arrayList);
            int size2 = arrayList.size();
            int i5 = 0;
            while (i5 < size2 && i4 < size) {
                StatsEvent statsEvent = (StatsEvent) arrayList.get(i5);
                if (e.contains(statsEvent.a())) {
                    i3 = i4;
                } else {
                    set.remove(statsEvent);
                    i3 = i4 + 1;
                }
                i5++;
                i4 = i3;
            }
        }
        if (i4 > 0) {
            Logger.d(d, "trimmed out events: " + i4);
        }
        return i4;
    }

    private Set<StatsEvent> a(String str) {
        HashSet hashSet = new HashSet();
        try {
            for (String str2 : str.split(Pattern.quote(b))) {
                StatsEvent statsEvent = (StatsEvent) com.safedk.android.utils.c.a(str2);
                if (statsEvent == null) {
                    Logger.d(d, "Deserialized a null event, returning an empty hash set");
                    hashSet.clear();
                    return hashSet;
                }
                hashSet.add(statsEvent);
            }
        } catch (IOException e2) {
            Logger.e(d, "failed during generateSetFromPrefsString()", e2);
            hashSet.clear();
        } catch (ClassNotFoundException e3) {
            Logger.e(d, "failed during generateSetFromPrefsString()", e3);
            hashSet.clear();
        } catch (Throwable th) {
            Logger.e(d, "failed during generateSetFromPrefsString()", th);
            hashSet.clear();
        }
        return hashSet;
    }
}
