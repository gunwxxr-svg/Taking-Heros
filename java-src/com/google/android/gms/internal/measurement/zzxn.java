package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* JADX INFO: loaded from: classes4.dex */
final class zzxn<FieldDescriptorType> extends zzxm<FieldDescriptorType, Object> {
    zzxn(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzxm
    public final void zzsm() {
        if (!isImmutable()) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= zzxw()) {
                    break;
                }
                Map.Entry<FieldDescriptorType, Object> entryZzbu = zzbu(i2);
                if (((zzvf) entryZzbu.getKey()).zzvy()) {
                    entryZzbu.setValue(Collections.unmodifiableList((List) entryZzbu.getValue()));
                }
                i = i2 + 1;
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : zzxx()) {
                if (((zzvf) entry.getKey()).zzvy()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zzsm();
    }
}
