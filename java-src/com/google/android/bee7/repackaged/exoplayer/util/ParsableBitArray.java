package com.google.android.bee7.repackaged.exoplayer.util;

/* JADX INFO: loaded from: classes4.dex */
public final class ParsableBitArray {
    private int bitOffset;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray(byte[] data) {
        this.data = data;
    }

    public void reset(byte[] data) {
        this.data = data;
        this.byteOffset = 0;
        this.bitOffset = 0;
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public void setPosition(int position) {
        this.byteOffset = position / 8;
        this.bitOffset = position - (this.byteOffset * 8);
    }

    public void skipBits(int n) {
        this.byteOffset += n / 8;
        this.bitOffset += n % 8;
        if (this.bitOffset > 7) {
            this.byteOffset++;
            this.bitOffset -= 8;
        }
    }

    public boolean readBit() {
        return readBits(1) == 1;
    }

    public int readBits(int n) {
        int retval;
        if (n == 0) {
            return 0;
        }
        int retval2 = 0;
        while (n >= 8) {
            n -= 8;
            retval2 |= readUnsignedByte() << n;
        }
        if (n > 0) {
            int nextBit = this.bitOffset + n;
            byte writeMask = (byte) (255 >> (8 - n));
            if (nextBit > 8) {
                retval = retval2 | (((getUnsignedByte(this.byteOffset) << (nextBit - 8)) | (getUnsignedByte(this.byteOffset + 1) >> (16 - nextBit))) & writeMask);
                this.byteOffset++;
            } else {
                retval = retval2 | ((getUnsignedByte(this.byteOffset) >> (8 - nextBit)) & writeMask);
                if (nextBit == 8) {
                    this.byteOffset++;
                }
            }
            this.bitOffset = nextBit % 8;
            return retval;
        }
        return retval2;
    }

    public int readUnsignedExpGolombCodedInt() {
        return readExpGolombCodeNum();
    }

    public int readSignedExpGolombCodedInt() {
        int codeNum = readExpGolombCodeNum();
        return (codeNum % 2 == 0 ? -1 : 1) * ((codeNum + 1) / 2);
    }

    private int readUnsignedByte() {
        int i;
        if (this.bitOffset != 0) {
            i = ((this.data[this.byteOffset] & 255) << this.bitOffset) | ((this.data[this.byteOffset + 1] & 255) >>> (8 - this.bitOffset));
        } else {
            i = this.data[this.byteOffset];
        }
        this.byteOffset++;
        return i & 255;
    }

    private int getUnsignedByte(int offset) {
        return this.data[offset] & 255;
    }

    private int readExpGolombCodeNum() {
        int leadingZeros = 0;
        while (!readBit()) {
            leadingZeros++;
        }
        return (leadingZeros > 0 ? readBits(leadingZeros) : 0) + ((1 << leadingZeros) - 1);
    }
}
