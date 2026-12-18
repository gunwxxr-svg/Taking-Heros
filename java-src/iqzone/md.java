package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: FifoCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class md<Item> implements Queue<Item> {
    private static final Logger a = null;
    private final mb<Long, Item> b;
    private final mz<Long> c;
    private final my<LinkedList<Long>> d;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/md;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/md;-><clinit>()V");
            safedk_md_clinit_5b51505b47944420cc507ce64b1c41b2();
            startTimeStats.stopMeasure("Liqzone/md;-><clinit>()V");
        }
    }

    static void safedk_md_clinit_5b51505b47944420cc507ce64b1c41b2() {
        a = LoggerFactory.getLogger(md.class);
    }

    public md(my<LinkedList<Long>> idQueueProvider, mb<Long, Item> cache) {
        this.b = cache;
        this.d = idQueueProvider;
        long largest = 0;
        try {
            for (Long id : idQueueProvider.b()) {
                if (id.longValue() > largest) {
                    largest = id.longValue();
                }
            }
            final long largestFinal = largest;
            this.c = new mz<Long>() { // from class: iqzone.md.1
                private long c;

                {
                    this.c = largestFinal;
                }

                @Override // iqzone.mz
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Long b() {
                    long j = this.c;
                    this.c = 1 + j;
                    return Long.valueOf(j);
                }
            };
        } catch (lp e) {
            throw new RuntimeException("<FifoCache><1>, There is something wrong with your provider");
        }
    }

    @Override // java.util.Collection
    public int size() {
        try {
            return this.d.b().size();
        } catch (lp e) {
            throw new RuntimeException("<FifoCache><2>, There is something wrong with your provider");
        }
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        try {
            return this.d.b().isEmpty();
        } catch (lp e) {
            throw new RuntimeException("<FifoCache><3>, There is something wrong with your provider");
        }
    }

    @Override // java.util.Collection
    public boolean contains(Object o) {
        try {
            return this.d.b().contains(o);
        } catch (lp e) {
            throw new RuntimeException("<FifoCache><4>, There is something wrong with your provider");
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        throw new RuntimeException("<FifoCache><5>, Not supported");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        try {
            Object[] objArr = new Object[this.d.b().size()];
            for (int i = 0; i < objArr.length; i++) {
                try {
                    objArr[i] = this.b.a(this.d.b().get(i));
                } catch (lp e) {
                    a.error("<FifoCache><6>, ERROR:", (Throwable) e);
                    throw new RuntimeException("<FifoCache><7>, " + e);
                }
            }
            return objArr;
        } catch (lp e2) {
            throw new RuntimeException("<FifoCache><8>, There is something wrong with your provider");
        }
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] a2) {
        return toArray();
    }

    @Override // java.util.Collection
    public boolean remove(Object o) {
        throw new RuntimeException("<FifoCache><9>, not supported");
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection c) {
        throw new RuntimeException("<FifoCache><10>, not supported");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection
    public boolean addAll(Collection c) {
        boolean returnVal = true;
        for (Object cItem : c) {
            if (!add(cItem)) {
                returnVal = false;
            }
        }
        return returnVal;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection c) {
        throw new RuntimeException("<FifoCache><12>, not supported");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection c) {
        throw new RuntimeException("<FifoCache><13>, not supported");
    }

    @Override // java.util.Collection
    public void clear() {
        try {
            LinkedList<Long> idQueue = this.d.b();
            this.b.a();
            idQueue.clear();
            this.d.a(idQueue);
        } catch (lp e) {
            throw new RuntimeException("<FifoCache><14>, There is something wrong with your provider");
        }
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(Item e) {
        if (e == null) {
            throw new NullPointerException("Cannot add null");
        }
        try {
            long id = this.c.b().longValue();
            LinkedList<Long> idQueue = this.d.b();
            this.b.a(Long.valueOf(id), e);
            idQueue.add(Long.valueOf(id));
            this.d.a(idQueue);
            return true;
        } catch (lp e2) {
            throw new RuntimeException("<FifoCache><15>, There is something wrong with your provider");
        }
    }

    @Override // java.util.Queue
    public boolean offer(Item e) {
        add(e);
        return false;
    }

    @Override // java.util.Queue
    public Item remove() {
        Item item = poll();
        if (item == null) {
            throw new IndexOutOfBoundsException("<FifoCache><16>, nothing in the FIFO");
        }
        return item;
    }

    @Override // java.util.Queue
    public Item poll() {
        try {
            LinkedList<Long> idQueue = this.d.b();
            if (idQueue.size() > 0) {
                Long id = idQueue.remove(0);
                this.d.a(idQueue);
                try {
                    Item item = this.b.a(id);
                    this.b.c(id);
                    return item;
                } catch (lp e) {
                    throw new RuntimeException("<FifoCache><17>, " + e);
                }
            }
            return null;
        } catch (lp e2) {
            throw new RuntimeException("<FifoCache><18>, There is something wrong with your provider");
        }
    }

    @Override // java.util.Queue
    public Item element() {
        Item item = peek();
        if (item == null) {
            throw new IndexOutOfBoundsException("<FifoCache><19>, nothing in the FIFO");
        }
        return item;
    }

    @Override // java.util.Queue
    public Item peek() {
        try {
            LinkedList<Long> idQueue = this.d.b();
            if (idQueue.size() > 0) {
                Long id = idQueue.get(0);
                this.d.a(idQueue);
                try {
                    return this.b.a(id);
                } catch (lp e) {
                    throw new RuntimeException("<FifoCache><20>, " + e);
                }
            }
            return null;
        } catch (lp e2) {
            throw new RuntimeException("<FifoCache><21>, There is something wrong with your provider");
        }
    }
}
