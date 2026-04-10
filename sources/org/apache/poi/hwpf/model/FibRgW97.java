package org.apache.poi.hwpf.model;

import org.apache.poi.hwpf.model.types.FibRgW97AbstractType;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class FibRgW97 extends FibRgW97AbstractType {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FibRgW97() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FibRgW97 fibRgW97 = (FibRgW97) obj;
        return this.field_10_reserved10 == fibRgW97.field_10_reserved10 && this.field_11_reserved11 == fibRgW97.field_11_reserved11 && this.field_12_reserved12 == fibRgW97.field_12_reserved12 && this.field_13_reserved13 == fibRgW97.field_13_reserved13 && this.field_14_lidFE == fibRgW97.field_14_lidFE && this.field_1_reserved1 == fibRgW97.field_1_reserved1 && this.field_2_reserved2 == fibRgW97.field_2_reserved2 && this.field_3_reserved3 == fibRgW97.field_3_reserved3 && this.field_4_reserved4 == fibRgW97.field_4_reserved4 && this.field_5_reserved5 == fibRgW97.field_5_reserved5 && this.field_6_reserved6 == fibRgW97.field_6_reserved6 && this.field_7_reserved7 == fibRgW97.field_7_reserved7 && this.field_8_reserved8 == fibRgW97.field_8_reserved8 && this.field_9_reserved9 == fibRgW97.field_9_reserved9;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((this.field_10_reserved10 + 31) * 31) + this.field_11_reserved11) * 31) + this.field_12_reserved12) * 31) + this.field_13_reserved13) * 31) + this.field_14_lidFE) * 31) + this.field_1_reserved1) * 31) + this.field_2_reserved2) * 31) + this.field_3_reserved3) * 31) + this.field_4_reserved4) * 31) + this.field_5_reserved5) * 31) + this.field_6_reserved6) * 31) + this.field_7_reserved7) * 31) + this.field_8_reserved8) * 31) + this.field_9_reserved9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FibRgW97(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }
}
