package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ag;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaSection.java */
/* JADX INFO: loaded from: classes4.dex */
public class al<T extends ag> extends ak {
    public static final float cP = 0.0f;
    public static final int cQ = 10;
    public static final int cR = -1;

    @NonNull
    private final String name;

    @NonNull
    private final ArrayList<aj<T>> cS = new ArrayList<>();

    @NonNull
    private final ArrayList<ae> cT = new ArrayList<>();

    @NonNull
    private final ArrayList<ae> cU = new ArrayList<>();

    @NonNull
    private final ArrayList<ae> cV = new ArrayList<>();
    private boolean allowClose = true;
    private float allowCloseDelay = 0.0f;
    private int cW = 10;
    private int cX = -1;

    /* JADX INFO: compiled from: MediaSection.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        public static final String cY = "preroll";
        public static final String cZ = "postroll";
        public static final String da = "pauseroll";
        public static final String db = "midroll";
    }

    @NonNull
    public static al<VideoData> q(@NonNull String str) {
        return s(str);
    }

    @NonNull
    public static al<AudioData> r(@NonNull String str) {
        return s(str);
    }

    @NonNull
    private static <T extends ag> al<T> s(@NonNull String str) {
        return new al<>(str);
    }

    private al(@NonNull String str) {
        this.name = str;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public void setAllowClose(boolean allowClose) {
        this.allowClose = allowClose;
    }

    public void setAllowCloseDelay(float allowCloseDelay) {
        this.allowCloseDelay = allowCloseDelay;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    public void e(int i) {
        this.cW = i;
    }

    public int P() {
        return this.cW;
    }

    public int Q() {
        return this.cX;
    }

    public void f(int i) {
        this.cX = i;
    }

    public void a(@NonNull aj<T> ajVar) {
        this.cS.add(ajVar);
    }

    public void a(@NonNull aj<T> ajVar, int i) {
        int size = this.cS.size();
        if (i >= 0 && i <= size) {
            this.cS.add(i, ajVar);
            for (ae aeVar : this.cV) {
                int position = aeVar.getPosition();
                if (position >= i) {
                    aeVar.b(position + 1);
                }
            }
        }
    }

    @NonNull
    public List<aj<T>> R() {
        return new ArrayList(this.cS);
    }

    @NonNull
    public ArrayList<ae> S() {
        return new ArrayList<>(this.cU);
    }

    @Override // com.my.target.ak
    public int getBannersCount() {
        return this.cS.size();
    }

    @Nullable
    public ae T() {
        if (this.cT.size() > 0) {
            return this.cT.remove(0);
        }
        return null;
    }

    @NonNull
    public ArrayList<ae> a(float f) {
        ArrayList<ae> arrayList = new ArrayList<>();
        for (ae aeVar : this.cU) {
            if (aeVar.getPoint() == f) {
                arrayList.add(aeVar);
            }
        }
        if (arrayList.size() > 0) {
            this.cU.removeAll(arrayList);
        }
        return arrayList;
    }

    public void c(@NonNull ae aeVar) {
        if (aeVar.A()) {
            this.cU.add(aeVar);
        } else if (aeVar.y()) {
            this.cT.add(aeVar);
        } else {
            this.cV.add(aeVar);
        }
    }

    public void U() {
        this.cV.clear();
    }

    public void a(@NonNull al<T> alVar) {
        this.cS.addAll(alVar.cS);
        this.cT.addAll(alVar.cT);
        this.cU.addAll(alVar.cU);
        e(alVar.F());
    }

    public boolean V() {
        return (this.cU.isEmpty() && this.cT.isEmpty()) ? false : true;
    }
}
