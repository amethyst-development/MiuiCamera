package org.apache.poi.hwpf.model;

import org.apache.poi.util.BitField;
import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class PieceDescriptor {
    short descriptor;

    /* JADX INFO: renamed from: fc, reason: collision with root package name */
    int f27284fc;
    PropertyModifier prm;
    boolean unicode;
    private static BitField fNoParaLast = BitFieldFactory.getInstance(1);
    private static BitField fPaphNil = BitFieldFactory.getInstance(2);
    private static BitField fCopied = BitFieldFactory.getInstance(4);

    public PieceDescriptor(byte[] bArr, int i10) {
        this.descriptor = LittleEndian.getShort(bArr, i10);
        this.f27284fc = LittleEndian.getInt(bArr, i10 + 2);
        this.prm = new PropertyModifier(LittleEndian.getShort(bArr, i10 + 6));
        int i11 = this.f27284fc;
        if ((1073741824 & i11) == 0) {
            this.unicode = true;
        } else {
            this.unicode = false;
            this.f27284fc = (i11 & (-1073741825)) / 2;
        }
    }

    public static int getSizeInBytes() {
        return 8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PieceDescriptor.class != obj.getClass()) {
            return false;
        }
        PieceDescriptor pieceDescriptor = (PieceDescriptor) obj;
        if (this.descriptor != pieceDescriptor.descriptor) {
            return false;
        }
        PropertyModifier propertyModifier = this.prm;
        if (propertyModifier == null) {
            if (pieceDescriptor.prm != null) {
                return false;
            }
        } else if (!propertyModifier.equals(pieceDescriptor.prm)) {
            return false;
        }
        return this.unicode == pieceDescriptor.unicode;
    }

    public int getFilePosition() {
        return this.f27284fc;
    }

    public PropertyModifier getPrm() {
        return this.prm;
    }

    public int hashCode() {
        int i10 = (this.descriptor + 31) * 31;
        PropertyModifier propertyModifier = this.prm;
        return ((i10 + (propertyModifier == null ? 0 : propertyModifier.hashCode())) * 31) + (this.unicode ? 1231 : 1237);
    }

    public boolean isUnicode() {
        return this.unicode;
    }

    public void setFilePosition(int i10) {
        this.f27284fc = i10;
    }

    public byte[] toByteArray() {
        int i10 = this.f27284fc;
        if (!this.unicode) {
            i10 = (i10 * 2) | 1073741824;
        }
        byte[] bArr = new byte[8];
        LittleEndian.putShort(bArr, 0, this.descriptor);
        LittleEndian.putInt(bArr, 2, i10);
        LittleEndian.putShort(bArr, 6, this.prm.getValue());
        return bArr;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PieceDescriptor (pos: ");
        sb2.append(getFilePosition());
        sb2.append("; ");
        sb2.append(isUnicode() ? "unicode" : "non-unicode");
        sb2.append("; prm: ");
        sb2.append(getPrm());
        sb2.append(")");
        return sb2.toString();
    }
}
