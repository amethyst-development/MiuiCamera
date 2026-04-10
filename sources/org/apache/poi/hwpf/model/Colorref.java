package org.apache.poi.hwpf.model;

import V1.A;
import androidx.core.view.ViewCompat;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class Colorref implements Cloneable {
    private int value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Colorref() {
        this.value = -1;
    }

    public static Colorref valueOfIco(int i10) {
        switch (i10) {
            case 1:
                return new Colorref(0);
            case 2:
                return new Colorref(16711680);
            case 3:
                return new Colorref(16776960);
            case 4:
                return new Colorref(65280);
            case 5:
                return new Colorref(16711935);
            case 6:
                return new Colorref(255);
            case 7:
                return new Colorref(65535);
            case 8:
                return new Colorref(ViewCompat.MEASURED_SIZE_MASK);
            case 9:
                return new Colorref(9109504);
            case 10:
                return new Colorref(9145088);
            case 11:
                return new Colorref(25600);
            case 12:
                return new Colorref(9109643);
            case 13:
                return new Colorref(139);
            case 14:
                return new Colorref(52479);
            case 15:
                return new Colorref(11119017);
            case 16:
                return new Colorref(12632256);
            default:
                return new Colorref(0);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.value == ((Colorref) obj).value;
    }

    public int getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value;
    }

    public boolean isEmpty() {
        return this.value == -1;
    }

    public void serialize(byte[] bArr, int i10) {
        LittleEndian.putInt(bArr, i10, this.value);
    }

    public void setValue(int i10) {
        this.value = i10;
    }

    public byte[] toByteArray() {
        if (isEmpty()) {
            throw new IllegalStateException("Structure state (EMPTY) is not good for serialization");
        }
        byte[] bArr = new byte[4];
        serialize(bArr, 0);
        return bArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "[COLORREF] EMPTY";
        }
        return A.b(this.value, new StringBuilder("[COLORREF] 0x"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    public Colorref clone() throws CloneNotSupportedException {
        return new Colorref(this.value);
    }

    public Colorref(byte[] bArr, int i10) {
        this.value = LittleEndian.getInt(bArr, i10);
    }

    public Colorref(int i10) {
        this.value = i10;
    }
}
