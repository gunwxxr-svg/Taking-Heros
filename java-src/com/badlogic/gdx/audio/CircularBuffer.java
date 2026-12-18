package com.badlogic.gdx.audio;

import com.badlogic.gdx.math.MathUtils;

/* JADX INFO: loaded from: classes.dex */
public class CircularBuffer {
    private int available;
    private final short[] buffer;
    private int readPosition;
    private int writePosition;

    public CircularBuffer(int size) {
        this.buffer = new short[size];
    }

    public void write(short[] data, int offset, int count) {
        if (this.writePosition > this.readPosition || this.available == 0) {
            int copy = Math.min(this.buffer.length - this.writePosition, count);
            System.arraycopy(data, offset, this.buffer, this.writePosition, copy);
            this.writePosition = (this.writePosition + copy) % this.buffer.length;
            this.available += copy;
            count -= copy;
            if (count == 0) {
                return;
            }
        }
        int copy2 = Math.min(this.readPosition - this.writePosition, count);
        System.arraycopy(data, offset, this.buffer, this.writePosition, copy2);
        this.writePosition += copy2;
        this.available += copy2;
    }

    public void combine(short[] data, int offset, int count) {
        if (this.writePosition > this.readPosition || this.available == 0) {
            int copy = Math.min(this.buffer.length - this.writePosition, count);
            combine(data, offset, this.buffer, this.writePosition, copy);
            this.writePosition = (this.writePosition + copy) % this.buffer.length;
            this.available += copy;
            count -= copy;
            if (count == 0) {
                return;
            }
        }
        int copy2 = Math.min(this.readPosition - this.writePosition, count);
        combine(data, offset, this.buffer, this.writePosition, copy2);
        this.writePosition += copy2;
        this.available += copy2;
    }

    public int read(short[] data, int offset, int count) {
        if (this.available == 0) {
            return 0;
        }
        int count2 = Math.min(this.available, count);
        int copy = Math.min(this.buffer.length - this.readPosition, count2);
        System.arraycopy(this.buffer, this.readPosition, data, offset, copy);
        this.readPosition = (this.readPosition + copy) % this.buffer.length;
        this.available -= copy;
        int count3 = count2 - copy;
        if (count3 <= 0 || this.available <= 0) {
            return count2;
        }
        int copy2 = Math.min(this.buffer.length - this.available, count3);
        System.arraycopy(this.buffer, this.readPosition, data, offset, copy2);
        this.readPosition = (this.readPosition + copy2) % this.buffer.length;
        this.available -= copy2;
        return count2;
    }

    public void clear() {
        int n = this.buffer.length;
        for (int i = 0; i < n; i++) {
            this.buffer[i] = 0;
        }
        this.readPosition = 0;
        this.writePosition = 0;
        this.available = 0;
    }

    public void setWritePosition(int writePosition) {
        this.writePosition = Math.abs(writePosition) % this.buffer.length;
    }

    public int getWritePosition() {
        return this.writePosition;
    }

    public void setReadPosition(int readPosition) {
        this.readPosition = Math.abs(readPosition) % this.buffer.length;
    }

    public int getReadPosition() {
        return this.readPosition;
    }

    private void dump() {
        int i = 0;
        int n = this.buffer.length;
        while (i < n) {
            System.out.println(((int) this.buffer[i]) + (i == this.writePosition ? " <- write" : "") + (i == this.readPosition ? " <- read" : ""));
            i++;
        }
        System.out.println();
    }

    private static void combine(short[] src, int srcPos, short[] dest, int destPos, int length) {
        for (int i = 0; i < length; i++) {
            int destIndex = destPos + i;
            short a = src[srcPos + i];
            short b = dest[destIndex];
            dest[destIndex] = MathUtils.clamp((short) ((a + b) - ((a * b) / 32767)), (short) 0, Short.MAX_VALUE);
        }
    }

    public static void main(String[] args) throws Exception {
        CircularBuffer buffer = new CircularBuffer(5);
        short[] write = {1, 2, 3, 4, 5, 6, 7};
        short[] read = new short[3];
        buffer.write(write, 0, write.length);
        buffer.dump();
        System.out.println(buffer.read(read, 0, read.length) + " read\n");
        buffer.dump();
    }
}
