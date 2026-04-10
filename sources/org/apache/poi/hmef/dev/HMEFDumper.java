package org.apache.poi.hmef.dev;

import Mf.f;
import V1.A;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import org.apache.poi.hmef.HMEFMessage;
import org.apache.poi.hmef.attribute.MAPIAttribute;
import org.apache.poi.hmef.attribute.TNEFAttribute;
import org.apache.poi.hmef.attribute.TNEFDateAttribute;
import org.apache.poi.hmef.attribute.TNEFProperty;
import org.apache.poi.hmef.attribute.TNEFStringAttribute;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class HMEFDumper {
    private InputStream inp;
    private boolean truncatePropertyData;

    public HMEFDumper(InputStream inputStream) throws IOException {
        this.inp = inputStream;
        long j10 = LittleEndian.readInt(inputStream);
        if (j10 != HMEFMessage.HEADER_SIGNATURE) {
            throw new IllegalArgumentException(A.c(j10, "TNEF signature not detected in file, expected 574529400 but got "));
        }
        LittleEndian.readUShort(inputStream);
    }

    private void dump() throws IOException {
        int i10 = 0;
        while (true) {
            int i11 = this.inp.read();
            if (i11 == -1) {
                return;
            }
            TNEFAttribute tNEFAttributeCreate = TNEFAttribute.create(this.inp);
            if (i11 == 2 && tNEFAttributeCreate.getProperty() == TNEFProperty.ID_ATTACHRENDERDATA) {
                i10++;
                PrintStream printStream = System.out;
                printStream.println();
                printStream.println("Attachment # " + i10);
                printStream.println();
            }
            PrintStream printStream2 = System.out;
            StringBuilder sbG = f.g(i11, "Level ", " : Type ");
            sbG.append(tNEFAttributeCreate.getType());
            sbG.append(" : ID ");
            sbG.append(tNEFAttributeCreate.getProperty().toString());
            printStream2.println(sbG.toString());
            if (tNEFAttributeCreate instanceof TNEFStringAttribute) {
                printStream2.println("      " + ((TNEFStringAttribute) tNEFAttributeCreate).getString());
            }
            if (tNEFAttributeCreate instanceof TNEFDateAttribute) {
                printStream2.println("      " + ((TNEFDateAttribute) tNEFAttributeCreate).getDate());
            }
            printStream2.println("  Data of length " + tNEFAttributeCreate.getData().length);
            if (tNEFAttributeCreate.getData().length > 0) {
                int length = tNEFAttributeCreate.getData().length;
                if (this.truncatePropertyData) {
                    length = Math.min(tNEFAttributeCreate.getData().length, 48);
                }
                int i12 = length / 16;
                if (i12 == 0) {
                    i12 = 1;
                }
                int i13 = 0;
                while (i13 < i12) {
                    int i14 = i13 * 16;
                    int i15 = i13 == i12 + (-1) ? length - i14 : 16;
                    byte[] bArr = new byte[i15];
                    System.arraycopy(tNEFAttributeCreate.getData(), i14, bArr, 0, i15);
                    System.out.print("  " + HexDump.dump(bArr, 0L, 0));
                    i13++;
                }
            }
            System.out.println();
            if (tNEFAttributeCreate.getProperty() == TNEFProperty.ID_MAPIPROPERTIES || tNEFAttributeCreate.getProperty() == TNEFProperty.ID_ATTACHMENT) {
                for (MAPIAttribute mAPIAttribute : MAPIAttribute.create(tNEFAttributeCreate)) {
                    System.out.println("    " + mAPIAttribute);
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] strArr) throws Exception {
        boolean z4 = true;
        if (strArr.length < 1) {
            throw new IllegalArgumentException("Filename must be given");
        }
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (strArr[i10].equalsIgnoreCase("--full")) {
                z4 = false;
            } else {
                HMEFDumper hMEFDumper = new HMEFDumper(new FileInputStream(strArr[i10]));
                hMEFDumper.setTruncatePropertyData(z4);
                hMEFDumper.dump();
            }
        }
    }

    public void setTruncatePropertyData(boolean z4) {
        this.truncatePropertyData = z4;
    }
}
