package org.apache.poi.hwpf.model;

import org.apache.poi.hwpf.model.types.StdfBaseAbstractType;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class StdfBase extends StdfBaseAbstractType {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StdfBase() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StdfBase stdfBase = (StdfBase) obj;
        return this.field_1_info1 == stdfBase.field_1_info1 && this.field_2_info2 == stdfBase.field_2_info2 && this.field_3_info3 == stdfBase.field_3_info3 && this.field_4_bchUpe == stdfBase.field_4_bchUpe && this.field_5_grfstd == stdfBase.field_5_grfstd;
    }

    public int hashCode() {
        return ((((((((this.field_1_info1 + 31) * 31) + this.field_2_info2) * 31) + this.field_3_info3) * 31) + this.field_4_bchUpe) * 31) + this.field_5_grfstd;
    }

    public byte[] serialize() {
        byte[] bArr = new byte[StdfBaseAbstractType.getSize()];
        serialize(bArr, 0);
        return bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public StdfBase(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }
}
