package org.apache.poi.hpsf;

import A.C0589l2;
import org.apache.poi.util.HexDump;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UnsupportedVariantTypeException extends VariantTypeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public UnsupportedVariantTypeException(long j10, Object obj) {
        StringBuilder sbC = C0589l2.c(j10, "HPSF does not yet support the variant type ", " (");
        sbC.append(Variant.getVariantName(j10));
        sbC.append(", ");
        sbC.append(HexDump.toHex(j10));
        sbC.append("). If you want support for this variant type in one of the next POI releases please submit a request for enhancement (RFE) to <http://issues.apache.org/bugzilla/>! Thank you!");
        super(j10, obj, sbC.toString());
    }
}
