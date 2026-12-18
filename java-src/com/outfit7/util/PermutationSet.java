package com.outfit7.util;

import com.outfit7.engine.Engine;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PermutationSet<T> {
    private List<T> currentElements;
    private List<T> usedElements;

    public PermutationSet() {
        this.currentElements = new ArrayList();
        this.usedElements = new ArrayList();
    }

    public PermutationSet(List<T> elements) {
        this.currentElements = new ArrayList();
        this.usedElements = new ArrayList();
        this.currentElements = new ArrayList(elements);
    }

    public PermutationSet(T[] elements) {
        this.currentElements = new ArrayList();
        this.usedElements = new ArrayList();
        for (T t : elements) {
            this.currentElements.add(t);
        }
    }

    public synchronized PermutationSet<T> add(T elt) {
        this.currentElements.add(elt);
        return this;
    }

    public synchronized T get() {
        T elt;
        int i = 1;
        synchronized (this) {
            boolean switched = false;
            if (this.currentElements.size() == 0) {
                if (this.usedElements.size() == 0) {
                    elt = null;
                } else {
                    this.currentElements = this.usedElements;
                    this.usedElements = new ArrayList();
                    switched = true;
                    List<T> list = this.currentElements;
                    Engine engine = Engine.getEngine();
                    int size = this.currentElements.size();
                    if (switched) {
                        i = 2;
                    }
                    elt = list.remove(engine.rand(0, size - i));
                    this.usedElements.add(elt);
                }
            } else {
                List<T> list2 = this.currentElements;
                Engine engine2 = Engine.getEngine();
                int size2 = this.currentElements.size();
                if (switched && this.currentElements.size() > 1) {
                    i = 2;
                }
                elt = list2.remove(engine2.rand(0, size2 - i));
                this.usedElements.add(elt);
            }
        }
        return elt;
    }

    public synchronized void reset() {
        for (int i = 0; i < this.usedElements.size(); i++) {
            this.currentElements.add(this.usedElements.remove(i));
        }
    }

    public List<T> getCurrentElements() {
        return this.currentElements;
    }

    public List<T> getUsedElements() {
        return this.usedElements;
    }

    public synchronized int size() {
        return this.currentElements.size() + this.usedElements.size();
    }
}
