package com.soomla.traceback.i;

import com.soomla.traceback.FieldDefinition;
import com.soomla.traceback.FieldDefinitionBuilder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements FieldDefinition {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private List<Class> f1463 = new ArrayList();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f1464;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f1465;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f1466;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f1467;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f1468;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Class f1469;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f1470;

    public k() {
        m1127();
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1127() {
        this.f1469 = null;
        this.f1465 = 0;
        this.f1468 = true;
        this.f1467 = 0;
        this.f1466 = 0;
        this.f1470 = false;
        this.f1464 = 0;
        this.f1463.clear();
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1128(Class cls, int i, boolean z, int i2, int i3, boolean z2, int i4) {
        m1127();
        this.f1469 = cls;
        this.f1465 = i;
        this.f1468 = z;
        this.f1467 = i2;
        this.f1466 = i3;
        this.f1470 = z2;
        this.f1464 = i4;
    }

    @Override // com.soomla.traceback.FieldDefinition
    public final Class getTypeToFind() {
        return this.f1469;
    }

    @Override // com.soomla.traceback.FieldDefinition
    public final int getSkipFields() {
        return this.f1465;
    }

    @Override // com.soomla.traceback.FieldDefinition
    public final boolean shouldSearchForExactType() {
        return this.f1468;
    }

    @Override // com.soomla.traceback.FieldDefinition
    public final int getModifiersToInclude() {
        return this.f1467;
    }

    @Override // com.soomla.traceback.FieldDefinition
    public final int getModifiersToExclude() {
        return this.f1466;
    }

    @Override // com.soomla.traceback.FieldDefinition
    public final boolean shouldSearchInSuperclass() {
        return this.f1470;
    }

    @Override // com.soomla.traceback.FieldDefinition
    public final int getSuperLevelLimit() {
        return this.f1464;
    }

    @Override // com.soomla.traceback.FieldDefinition
    public final List<Class> getTypesToIgnore() {
        return this.f1463;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class d implements FieldDefinitionBuilder {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private k f1471 = new k();

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final FieldDefinitionBuilder addModifiersToInclude(int i) {
            this.f1471.f1467 |= i;
            return this;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final FieldDefinitionBuilder addModifiersToExclude(int i) {
            this.f1471.f1466 |= i;
            return this;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final FieldDefinitionBuilder reset() {
            this.f1471.m1127();
            return this;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final /* bridge */ /* synthetic */ FieldDefinition build() {
            return this.f1471;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final /* synthetic */ FieldDefinitionBuilder addTypeToIgnore(Class cls) {
            this.f1471.f1463.add(cls);
            return this;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final /* synthetic */ FieldDefinitionBuilder searchInSuperclass(boolean z, int i) {
            this.f1471.f1470 = z;
            this.f1471.f1464 = i;
            return this;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final /* synthetic */ FieldDefinitionBuilder searchInSuperclass(boolean z) {
            this.f1471.f1470 = z;
            this.f1471.f1464 = -1;
            return this;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final /* synthetic */ FieldDefinitionBuilder searchForExactType(boolean z) {
            this.f1471.f1468 = z;
            return this;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final /* synthetic */ FieldDefinitionBuilder skipFields(int i) {
            this.f1471.f1465 = i;
            return this;
        }

        @Override // com.soomla.traceback.FieldDefinitionBuilder
        public final /* synthetic */ FieldDefinitionBuilder setTypeToFind(Class cls) {
            this.f1471.f1469 = cls;
            return this;
        }
    }
}
