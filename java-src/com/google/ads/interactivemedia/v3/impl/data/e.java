package com.google.ads.interactivemedia.v3.impl.data;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
final class e extends a.AbstractC0071a {
    private final int height;
    private final int left;
    private final int top;
    private final int width;

    e(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.height = i3;
        this.width = i4;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a
    public int left() {
        return this.left;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a
    public int top() {
        return this.top;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a
    public int height() {
        return this.height;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a
    public int width() {
        return this.width;
    }

    public String toString() {
        int i = this.left;
        int i2 = this.top;
        int i3 = this.height;
        return new StringBuilder(86).append("BoundingRect{left=").append(i).append(", top=").append(i2).append(", height=").append(i3).append(", width=").append(this.width).append("}").toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a.AbstractC0071a)) {
            return false;
        }
        a.AbstractC0071a abstractC0071a = (a.AbstractC0071a) obj;
        return this.left == abstractC0071a.left() && this.top == abstractC0071a.top() && this.height == abstractC0071a.height() && this.width == abstractC0071a.width();
    }

    public int hashCode() {
        return ((((((this.left ^ 1000003) * 1000003) ^ this.top) * 1000003) ^ this.height) * 1000003) ^ this.width;
    }
}
