package bg;

import bg.AbstractC1376a;
import bg.InterfaceC1391p;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: bg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1377b<MessageType extends InterfaceC1391p> implements InterfaceC1393r<MessageType> {
    static {
        int i10 = C1381f.b;
    }

    public static void b(InterfaceC1391p interfaceC1391p) throws C1385j {
        C1397v c1397v;
        if (interfaceC1391p == null || interfaceC1391p.isInitialized()) {
            return;
        }
        if (interfaceC1391p instanceof AbstractC1376a) {
            c1397v = new C1397v();
        } else {
            c1397v = new C1397v();
        }
        C1385j c1385j = new C1385j(c1397v.getMessage());
        c1385j.f11526a = interfaceC1391p;
        throw c1385j;
    }

    public final InterfaceC1391p c(ByteArrayInputStream byteArrayInputStream, C1381f c1381f) throws C1385j {
        MessageType messagetypeA;
        try {
            int i10 = byteArrayInputStream.read();
            if (i10 == -1) {
                messagetypeA = null;
            } else {
                if ((i10 & 128) != 0) {
                    i10 &= 127;
                    int i11 = 7;
                    while (true) {
                        if (i11 >= 32) {
                            while (i11 < 64) {
                                int i12 = byteArrayInputStream.read();
                                if (i12 == -1) {
                                    throw C1385j.a();
                                }
                                if ((i12 & 128) != 0) {
                                    i11 += 7;
                                }
                            }
                            throw new C1385j("CodedInputStream encountered a malformed varint.");
                        }
                        int i13 = byteArrayInputStream.read();
                        if (i13 == -1) {
                            throw C1385j.a();
                        }
                        i10 |= (i13 & 127) << i11;
                        if ((i13 & 128) == 0) {
                            break;
                        }
                        i11 += 7;
                    }
                }
                C1379d c1379d = new C1379d(new AbstractC1376a.AbstractC0190a.C0191a(byteArrayInputStream, i10));
                messagetypeA = a(c1379d, c1381f);
                try {
                    c1379d.a(0);
                } catch (C1385j e) {
                    e.f11526a = messagetypeA;
                    throw e;
                }
            }
            b(messagetypeA);
            return messagetypeA;
        } catch (IOException e2) {
            throw new C1385j(e2.getMessage());
        }
    }
}
