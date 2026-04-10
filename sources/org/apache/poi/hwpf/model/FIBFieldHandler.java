package org.apache.poi.hwpf.model;

import A.C0589l2;
import com.faceunity.core.model.hairBeauty.HairBeautyParam;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class FIBFieldHandler {
    public static final int AUTOSAVESOURCE = 35;
    public static final int BKDEDN = 68;
    public static final int BKDFTN = 66;
    public static final int BKDMOTHER = 64;
    public static final int CLX = 33;
    public static final int CMDS = 24;
    public static final int DGGINFO = 50;
    public static final int DOCUNDO = 77;
    public static final int DOP = 31;
    private static final int FIELD_SIZE = 8;
    public static final int FORMFLDSTTBS = 45;
    public static final int GRPXSTATNOWNERS = 36;
    public static final int MODIFIED = 87;
    public static final int PGDEDN = 67;
    public static final int PGDFTN = 65;
    public static final int PGDMOTHER = 63;
    public static final int PLCASUMY = 89;
    public static final int PLCDOAHDR = 39;
    public static final int PLCFANDREF = 4;
    public static final int PLCFANDTXT = 5;
    public static final int PLCFATNBKF = 42;
    public static final int PLCFATNBKL = 43;
    public static final int PLCFBKF = 22;
    public static final int PLCFBKL = 23;
    public static final int PLCFBTECHPX = 12;
    public static final int PLCFBTELVC = 86;
    public static final int PLCFBTEPAPX = 13;
    public static final int PLCFDOAMOM = 38;
    public static final int PLCFENDREF = 46;
    public static final int PLCFENDTXT = 47;
    public static final int PLCFFLDATN = 19;
    public static final int PLCFFLDEDN = 48;
    public static final int PLCFFLDFTN = 18;
    public static final int PLCFFLDHDR = 17;
    public static final int PLCFFLDHDRTXBX = 59;
    public static final int PLCFFLDMCR = 20;
    public static final int PLCFFLDMOM = 16;
    public static final int PLCFFLDTXBX = 57;
    public static final int PLCFFNDREF = 2;
    public static final int PLCFFNDTXT = 3;
    public static final int PLCFGLSY = 10;
    public static final int PLCFGRAM = 90;
    public static final int PLCFHDD = 11;
    public static final int PLCFHDRTXBXTXT = 58;

    @Deprecated
    public static final int PLCFLST = 73;
    public static final int PLCFLVC = 88;
    public static final int PLCFPAD = 7;
    public static final int PLCFPGDEDN = 49;
    public static final int PLCFPGDFTN = 34;
    public static final int PLCFPHE = 8;
    public static final int PLCFSEA = 14;
    public static final int PLCFSED = 6;
    public static final int PLCFSPL = 55;
    public static final int PLCFTXBXBKD = 75;
    public static final int PLCFTXBXHDRBKD = 76;
    public static final int PLCFTXBXTXT = 56;
    public static final int PLCFWKB = 54;
    public static final int PLCMCR = 25;
    public static final int PLCOCX = 85;
    public static final int PLCSPAHDR = 41;
    public static final int PLCSPAMOM = 40;
    public static final int PLCUPCRGBUSE = 81;
    public static final int PLCUPCUSP = 82;
    public static final int PLFLFO = 74;
    public static final int PLFLST = 73;
    public static final int PLGOSL = 84;
    public static final int PMS = 44;
    public static final int PRDRVR = 27;
    public static final int PRENVLAND = 29;
    public static final int PRENVPORT = 28;
    public static final int RGBUSE = 78;
    public static final int ROUTESLIP = 70;
    public static final int STSHF = 1;
    public static final int STSHFORIG = 0;
    public static final int STTBAUTOCAPTION = 53;
    public static final int STTBCAPTION = 52;
    public static final int STTBFASSOC = 32;
    public static final int STTBFATNBKMK = 37;
    public static final int STTBFBKMK = 21;
    public static final int STTBFFFN = 15;
    public static final int STTBFINTFLD = 69;
    public static final int STTBFMCR = 26;
    public static final int STTBFNM = 72;
    public static final int STTBFRMARK = 51;
    public static final int STTBFUSSR = 92;
    public static final int STTBGLSY = 9;
    public static final int STTBGLSYSTYLE = 83;
    public static final int STTBLISTNAMES = 91;
    public static final int STTBSAVEDBY = 71;
    public static final int STTBTTMBD = 61;
    public static final int STWUSER = 60;
    public static final int UNUSED = 62;
    public static final int USKF = 80;
    public static final int USP = 79;
    public static final int WSS = 30;
    private static POILogger log = POILogFactory.getLogger(FIBFieldHandler.class);
    private int[] _fields;
    private Map<Integer, UnhandledDataStructure> _unknownMap = new HashMap();

    public FIBFieldHandler(byte[] bArr, int i10, int i11, byte[] bArr2, HashSet<Integer> hashSet, boolean z4) {
        this._fields = new int[i11 * 2];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 8) + i10;
            int i14 = LittleEndian.getInt(bArr, i13);
            int i15 = LittleEndian.getInt(bArr, i13 + 4);
            if ((hashSet.contains(Integer.valueOf(i12)) ^ z4) && i15 > 0) {
                if (i14 + i15 > bArr2.length) {
                    POILogger pOILogger = log;
                    StringBuilder sbB = C0589l2.b(i14, i15, "Unhandled data structure points to outside the buffer. offset = ", ", length = ", ", buffer length = ");
                    sbB.append(bArr2.length);
                    pOILogger.log(5, sbB.toString());
                } else {
                    this._unknownMap.put(Integer.valueOf(i12), new UnhandledDataStructure(bArr2, i14, i15));
                }
            }
            int[] iArr = this._fields;
            int i16 = i12 * 2;
            iArr[i16] = i14;
            iArr[i16 + 1] = i15;
        }
    }

    private static String leftPad(String str, int i10, char c6) {
        if (str.length() >= i10) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10 - str.length(); i11++) {
            sb2.append(c6);
        }
        sb2.append(str);
        return sb2.toString();
    }

    public void clearFields() {
        Arrays.fill(this._fields, 0);
    }

    public int getFieldOffset(int i10) {
        return this._fields[i10 * 2];
    }

    public int getFieldSize(int i10) {
        return this._fields[(i10 * 2) + 1];
    }

    public int getFieldsCount() {
        return this._fields.length / 2;
    }

    public void setFieldOffset(int i10, int i11) {
        this._fields[i10 * 2] = i11;
    }

    public void setFieldSize(int i10, int i11) {
        this._fields[(i10 * 2) + 1] = i11;
    }

    public int sizeInBytes() {
        return this._fields.length * 4;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[FIBFieldHandler]:\n\tFields:\n\t");
        sb2.append(leftPad(HairBeautyParam.INDEX, 8, ' '));
        sb2.append(leftPad("FIB offset", 15, ' '));
        sb2.append(leftPad("Offset", 8, ' '));
        sb2.append(leftPad("Size", 8, ' '));
        sb2.append('\n');
        for (int i10 = 0; i10 < this._fields.length / 2; i10++) {
            sb2.append('\t');
            sb2.append(leftPad(Integer.toString(i10), 8, ' '));
            int i11 = (i10 * 8) + 154;
            sb2.append(leftPad(Integer.toString(i11), 6, ' '));
            sb2.append("   0x");
            sb2.append(leftPad(Integer.toHexString(i11), 4, '0'));
            sb2.append(leftPad(Integer.toString(getFieldOffset(i10)), 8, ' '));
            sb2.append(leftPad(Integer.toString(getFieldSize(i10)), 8, ' '));
            UnhandledDataStructure unhandledDataStructure = this._unknownMap.get(Integer.valueOf(i10));
            if (unhandledDataStructure != null) {
                sb2.append(" => Unknown structure of size ");
                sb2.append(unhandledDataStructure._buf.length);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public void writeTo(byte[] bArr, int i10, HWPFOutputStream hWPFOutputStream) throws IOException {
        for (int i11 = 0; i11 < this._fields.length / 2; i11++) {
            UnhandledDataStructure unhandledDataStructure = this._unknownMap.get(Integer.valueOf(i11));
            if (unhandledDataStructure != null) {
                int i12 = i11 * 2;
                this._fields[i12] = hWPFOutputStream.getOffset();
                LittleEndian.putInt(bArr, i10, hWPFOutputStream.getOffset());
                byte[] buf = unhandledDataStructure.getBuf();
                hWPFOutputStream.write(buf);
                this._fields[i12 + 1] = buf.length;
                LittleEndian.putInt(bArr, i10 + 4, buf.length);
            } else {
                int i13 = i11 * 2;
                LittleEndian.putInt(bArr, i10, this._fields[i13]);
                LittleEndian.putInt(bArr, i10 + 4, this._fields[i13 + 1]);
            }
            i10 += 8;
        }
    }
}
