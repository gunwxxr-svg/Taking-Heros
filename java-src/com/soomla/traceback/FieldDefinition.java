package com.soomla.traceback;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface FieldDefinition {
    int getModifiersToExclude();

    int getModifiersToInclude();

    int getSkipFields();

    int getSuperLevelLimit();

    Class getTypeToFind();

    List<Class> getTypesToIgnore();

    boolean shouldSearchForExactType();

    boolean shouldSearchInSuperclass();
}
