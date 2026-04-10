package org.apache.poi.hwpf.model;

import org.apache.poi.hwpf.model.types.StdfPost2000AbstractType;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class StdfPost2000 extends StdfPost2000AbstractType {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StdfPost2000() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StdfPost2000 stdfPost2000 = (StdfPost2000) obj;
        return this.field_1_info1 == stdfPost2000.field_1_info1 && this.field_2_rsid == stdfPost2000.field_2_rsid && this.field_3_info3 == stdfPost2000.field_3_info3;
    }

    public int hashCode() {
        int i10 = (this.field_1_info1 + 31) * 31;
        long j10 = this.field_2_rsid;
        return ((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.field_3_info3;
    }

    public byte[] serialize() {
        byte[] bArr = new byte[StdfPost2000AbstractType.getSize()];
        serialize(bArr, 0);
        return bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public StdfPost2000(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }
}
