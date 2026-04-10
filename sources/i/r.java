package i;

import h.C2661c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static void a(C2735l c2735l, ByteArrayOutputStream byteArrayOutputStream, k.f fVar) throws C2661c {
        if (fVar.c(8192)) {
            c2735l.f22541a.s();
        }
        s sVar = new s();
        sVar.e = 1;
        try {
            sVar.b = new C2726c(byteArrayOutputStream);
            sVar.f22558c = new OutputStreamWriter(sVar.b, fVar.f());
            sVar.f22557a = c2735l;
            sVar.d = fVar;
            sVar.f22559f = fVar.b;
            sVar.f22558c = new OutputStreamWriter(sVar.b, fVar.f());
            sVar.d();
            String strH = sVar.h();
            sVar.f22558c.flush();
            sVar.a(strH.length());
            sVar.m(strH);
            sVar.f22558c.flush();
            sVar.b.close();
        } catch (IOException unused) {
            throw new C2661c("Error writing to the OutputStream", 0);
        }
    }
}
