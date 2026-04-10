package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class VariantBool {
    static final int SIZE = 2;
    private static final POILogger logger = POILogFactory.getLogger(VariantBool.class);
    private boolean _value;

    public VariantBool(byte[] bArr, int i10) {
        short s9 = LittleEndian.getShort(bArr, i10);
        if (s9 == 0) {
            this._value = false;
        } else if (s9 == 65535) {
            this._value = true;
        } else {
            logger.log(5, "VARIANT_BOOL value '", Short.valueOf(s9), "' is incorrect");
            this._value = s9 != 0;
        }
    }

    public boolean getValue() {
        return this._value;
    }

    public void setValue(boolean z4) {
        this._value = z4;
    }
}
