package org.apache.poi.hwpf.model;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class Xstz {
    private static final POILogger log = POILogFactory.getLogger(Xstz.class);
    private final short _chTerm;
    private Xst _xst;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Xstz() {
        this._chTerm = (short) 0;
        this._xst = new Xst();
    }

    public void fillFields(byte[] bArr, int i10) {
        Xst xst = new Xst(bArr, i10);
        this._xst = xst;
        int size = xst.getSize() + i10;
        if (LittleEndian.getShort(bArr, size) != 0) {
            log.log(5, "chTerm at the end of Xstz at offset ", Integer.valueOf(size), " is not 0");
        }
    }

    public String getAsJavaString() {
        return this._xst.getAsJavaString();
    }

    public int getSize() {
        return this._xst.getSize() + 2;
    }

    public int serialize(byte[] bArr, int i10) {
        this._xst.serialize(bArr, i10);
        int size = this._xst.getSize() + i10;
        LittleEndian.putUShort(bArr, size, 0);
        return (size + 2) - i10;
    }

    public String toString() {
        return "[Xstz]" + this._xst.getAsJavaString() + "[/Xstz]";
    }

    public Xstz(byte[] bArr, int i10) {
        this._chTerm = (short) 0;
        fillFields(bArr, i10);
    }
}
