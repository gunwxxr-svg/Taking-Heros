package com.outfit7.engine.sound;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class Speech extends Sound {
    public Speech() {
    }

    public Speech(short[] speech) {
        this(speech, speech.length);
    }

    public Speech(short[] speech, int nSamples) {
        this.nSamples = nSamples;
        if (speech != null) {
            if (nSamples == 0) {
                this.speech = speech;
            } else {
                this.speech = (short[]) speech.clone();
            }
            if (nSamples < this.speech.length) {
                Arrays.fill(this.speech, nSamples, this.speech.length, (short) 0);
            }
        }
    }

    public void extendSound(short[] sa) {
        if (this.nSamples + sa.length <= this.speech.length) {
            System.arraycopy(sa, 0, this.speech, this.nSamples, sa.length);
            this.nSamples += sa.length;
        }
    }
}
