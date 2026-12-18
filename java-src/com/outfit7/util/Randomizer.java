package com.outfit7.util;

import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class Randomizer {
    private static final Random RANDOM = new Random();
    private PermutationSet<Integer> mainPermutationSet;
    private int[] mainWeights;
    private int repeatNTimes = 0;
    private int repeatNTimesCurrent;
    private int[] repeatingIndexes;
    private PermutationSet<Integer> repeatingPermutationSet;
    private int[] repeatingWeights;

    public Randomizer(int[] mainWeights) {
        this.mainWeights = mainWeights;
    }

    public static int getRandomIndex(int range) {
        return RANDOM.nextInt(range);
    }

    public static int getWeightedRandomIndex(int[] weights) {
        int sum = 0;
        for (int weight : weights) {
            sum += weight;
        }
        int random = RANDOM.nextInt(sum);
        int sum2 = 0;
        for (int i = 0; i < weights.length; i++) {
            sum2 += weights[i];
            if (sum2 > random) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002e A[LOOP:2: B:17:0x0028->B:19:0x002e, LOOP_END] */
    public int getWeightedRandomIndex() {
        int j;
        if (this.mainPermutationSet == null) {
            this.mainPermutationSet = new PermutationSet<>();
            for (int i = 0; i < this.mainWeights.length; i++) {
                if (this.repeatingIndexes != null) {
                    int j2 = 0;
                    while (true) {
                        if (j2 < this.repeatingIndexes.length) {
                            if (this.repeatingIndexes[j2] != i) {
                                j2++;
                            }
                        } else {
                            for (j = 0; j < this.mainWeights[i]; j++) {
                                this.mainPermutationSet.add(Integer.valueOf(i));
                            }
                        }
                    }
                } else {
                    while (j < this.mainWeights[i]) {
                        this.mainPermutationSet.add(Integer.valueOf(i));
                    }
                }
            }
            if (this.repeatingIndexes != null) {
                this.repeatingPermutationSet = new PermutationSet<>();
                this.repeatingWeights = new int[this.repeatingIndexes.length];
                for (int i2 = 0; i2 < this.repeatingIndexes.length; i2++) {
                    this.repeatingWeights[i2] = this.mainWeights[this.repeatingIndexes[i2]];
                    for (int j3 = 0; j3 < this.repeatingWeights[i2]; j3++) {
                        this.repeatingPermutationSet.add(Integer.valueOf(this.repeatingIndexes[i2]));
                    }
                }
            }
            this.repeatNTimesCurrent = this.repeatNTimes;
        }
        if (this.repeatNTimesCurrent > 0) {
            this.repeatNTimesCurrent--;
            return this.repeatingPermutationSet.get().intValue();
        }
        this.repeatNTimesCurrent = this.repeatNTimes;
        return this.mainPermutationSet.get().intValue();
    }

    public int[] getWeights() {
        return this.mainWeights;
    }

    public void setWeights(int[] weights) {
        this.mainWeights = weights;
    }

    public int[] getRepeatingIndexes() {
        return this.repeatingIndexes;
    }

    public void setRepeatingIndexes(int[] repeatingIndexes) {
        this.repeatingIndexes = repeatingIndexes;
    }

    public int getRepeatNTimes() {
        return this.repeatNTimes;
    }

    public void setRepeatNTimes(int repeatNTimes) {
        this.repeatNTimes = repeatNTimes;
    }
}
