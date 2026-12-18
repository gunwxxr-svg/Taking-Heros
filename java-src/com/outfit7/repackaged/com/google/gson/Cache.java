package com.outfit7.repackaged.com.google.gson;

/* JADX INFO: loaded from: classes2.dex */
interface Cache<K, V> {
    void addElement(K k, V v);

    V getElement(K k);

    V removeElement(K k);
}
