package org.apache.poi.hpsf;

import A.C0589l2;
import org.apache.poi.util.HexDump;

/* JADX INFO: loaded from: classes7.dex */
public class IllegalVariantTypeException extends VariantTypeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IllegalVariantTypeException(long j10, Object obj, String str) {
        super(j10, obj, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalVariantTypeException(long j10, Object obj) {
        StringBuilder sbC = C0589l2.c(j10, "The variant type ", " (");
        sbC.append(Variant.getVariantName(j10));
        sbC.append(", ");
        sbC.append(HexDump.toHex(j10));
        sbC.append(") is illegal in this context.");
        this(j10, obj, sbC.toString());
    }
}
