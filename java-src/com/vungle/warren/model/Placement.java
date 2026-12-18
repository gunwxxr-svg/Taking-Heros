package com.vungle.warren.model;

import android.support.annotation.NonNull;
import android.util.Log;
import com.google.gson.JsonObject;
import com.vungle.warren.persistence.Memorable;
import com.vungle.warren.persistence.MemoryUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class Placement implements Memorable, Cloneable {
    private static final String TAG = "Placement";
    private final Set<String> advertisementIDs;
    private final boolean autoCached;
    private final String identifier;
    private final boolean incentivized;
    private long wakeupTime;

    public Placement(String identifier) {
        this.identifier = identifier;
        this.autoCached = false;
        this.incentivized = false;
        this.advertisementIDs = new LinkedHashSet();
    }

    public Placement(byte[] array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("Cannot recreate from empty array!");
        }
        ByteBuffer buffy = ByteBuffer.wrap(array);
        this.identifier = MemoryUtils.extractString(buffy);
        this.advertisementIDs = new LinkedHashSet(Arrays.asList(MemoryUtils.extractStringArray(buffy)));
        this.incentivized = buffy.get() == 1;
        this.autoCached = buffy.get() == 1;
        this.wakeupTime = buffy.getLong();
    }

    public Placement(JsonObject jsonObject) throws IllegalArgumentException {
        if (jsonObject.has("reference_id")) {
            this.identifier = jsonObject.get("reference_id").getAsString();
            this.autoCached = jsonObject.has("is_auto_cached") && jsonObject.get("is_auto_cached").getAsBoolean();
            this.incentivized = jsonObject.has("is_incentivized") && jsonObject.get("is_incentivized").getAsBoolean();
            this.advertisementIDs = new LinkedHashSet();
            return;
        }
        throw new IllegalArgumentException("Missing placement reference ID, cannot use placement!");
    }

    public void addAdvertisementID(String advertisementID) {
        this.advertisementIDs.add(advertisementID);
    }

    public boolean removeAdvertisementID(String advertisementID) {
        return this.advertisementIDs.remove(advertisementID);
    }

    public List<String> getAdvertisementIDs() {
        return new ArrayList(this.advertisementIDs);
    }

    public void snooze(long sleepTime) {
        this.wakeupTime = System.currentTimeMillis() + (1000 * sleepTime);
    }

    public long getWakeupTime() {
        return this.wakeupTime;
    }

    @Override // com.vungle.warren.persistence.Memorable
    public byte[] toByteArray() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            MemoryUtils.writeString(this.identifier, out);
            MemoryUtils.writeStringArray((String[]) this.advertisementIDs.toArray(new String[this.advertisementIDs.size()]), out);
            out.write(this.incentivized ? 1 : 0);
            out.write(this.autoCached ? 1 : 0);
            out.write(MemoryUtils.toBytes(this.wakeupTime));
            return out.toByteArray();
        } catch (IOException e) {
            Log.e("Placement#toByteArray()", "Failed to write " + this + " to a byte array.");
            return new byte[0];
        }
    }

    @Override // com.vungle.warren.persistence.Memorable
    @NonNull
    public String getId() {
        return this.identifier;
    }

    public boolean equalsIgnoreAdvertisements(Object obj) {
        if (!(obj instanceof Placement)) {
            return false;
        }
        Placement wrap = (Placement) obj;
        return wrap.identifier.equals(this.identifier) && wrap.incentivized == this.incentivized && wrap.autoCached == this.autoCached;
    }

    public boolean equals(Object o) {
        boolean zEquals = true;
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Placement placement = (Placement) o;
        if (this.autoCached != placement.autoCached || this.incentivized != placement.incentivized || this.wakeupTime != placement.wakeupTime) {
            return false;
        }
        if (this.identifier != null) {
            if (!this.identifier.equals(placement.identifier)) {
                return false;
            }
        } else if (placement.identifier != null) {
            return false;
        }
        if (this.advertisementIDs != null) {
            zEquals = this.advertisementIDs.equals(placement.advertisementIDs);
        } else if (placement.advertisementIDs != null) {
            zEquals = false;
        }
        return zEquals;
    }

    public int hashCode() {
        int result = this.identifier != null ? this.identifier.hashCode() : 0;
        return (((((((result * 31) + (this.advertisementIDs != null ? this.advertisementIDs.hashCode() : 0)) * 31) + (this.autoCached ? 1 : 0)) * 31) + (this.incentivized ? 1 : 0)) * 31) + ((int) (this.wakeupTime ^ (this.wakeupTime >>> 32)));
    }

    public boolean isAutoCached() {
        return this.autoCached;
    }

    public boolean isIncentivized() {
        return this.incentivized;
    }

    public Placement copy() {
        try {
            return (Placement) clone();
        } catch (CloneNotSupportedException e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    public static Placement restore(int oldVersion, int newVersion, byte[] data) {
        if (data == null || data.length <= 0) {
            return null;
        }
        return new Placement(Arrays.copyOfRange(data, 1, data.length));
    }

    public String toString() {
        return "Placement{identifier='" + this.identifier + "', advertisementIDs=" + this.advertisementIDs + ", autoCached=" + this.autoCached + ", incentivized=" + this.incentivized + ", wakeupTime=" + this.wakeupTime + '}';
    }
}
