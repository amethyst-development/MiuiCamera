package org.apache.poi.hdgf.pointers;

/* JADX INFO: loaded from: classes7.dex */
public final class PointerV6 extends Pointer {
    @Override // org.apache.poi.hdgf.pointers.Pointer
    public boolean destinationCompressed() {
        return (this.format & 2) > 0;
    }

    @Override // org.apache.poi.hdgf.pointers.Pointer
    public boolean destinationHasChunks() {
        short s9 = this.format;
        return 208 <= s9 && s9 < 223;
    }

    @Override // org.apache.poi.hdgf.pointers.Pointer
    public boolean destinationHasPointers() {
        short s9;
        if (this.type == 20 || (s9 = this.format) == 29 || s9 == 30) {
            return true;
        }
        return 80 <= s9 && s9 < 96;
    }

    @Override // org.apache.poi.hdgf.pointers.Pointer
    public boolean destinationHasStrings() {
        short s9 = this.format;
        return 64 <= s9 && s9 < 80;
    }

    @Override // org.apache.poi.hdgf.pointers.Pointer
    public int getSizeInBytes() {
        return 18;
    }
}
