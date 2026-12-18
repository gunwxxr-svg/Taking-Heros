package com.badlogic.gdx.audio.io;

import com.badlogic.gdx.utils.Disposable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Decoder implements Disposable {
    public abstract void dispose();

    public abstract int getChannels();

    public abstract float getLength();

    public abstract int getRate();

    public abstract int readSamples(short[] sArr, int i, int i2);

    public abstract int skipSamples(int i);

    public short[] readAllSamples() {
        short[] out = new short[(int) Math.ceil(getLength() * getRate() * getChannels())];
        short[] buffer = new short[5120];
        int totalSamples = 0;
        while (true) {
            int readSamples = readSamples(buffer, 0, buffer.length);
            if (readSamples <= 0) {
                break;
            }
            if (readSamples + totalSamples >= out.length) {
                short[] tmp = new short[readSamples + totalSamples];
                System.arraycopy(out, 0, tmp, 0, totalSamples);
                out = tmp;
            }
            System.arraycopy(buffer, 0, out, totalSamples, readSamples);
            totalSamples += readSamples;
        }
        if (out.length != totalSamples) {
            short[] tmp2 = new short[totalSamples];
            System.arraycopy(out, 0, tmp2, 0, totalSamples);
            return tmp2;
        }
        return out;
    }
}
