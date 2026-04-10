package re;

import androidx.annotation.NonNull;
import com.xiaomi.okdownload.core.connection.a;
import java.io.IOException;
import oe.f;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements c, d {
    @Override // re.d
    public final long a(f fVar) throws IOException {
        try {
            return fVar.d();
        } catch (IOException e) {
            fVar.d.a(e);
            throw e;
        }
    }

    @Override // re.c
    @NonNull
    public final a.InterfaceC0280a b(f fVar) throws IOException {
        oe.d dVar = fVar.d;
        while (true) {
            try {
                if (dVar.c()) {
                    throw pe.c.f27480a;
                }
                return fVar.c();
            } catch (IOException e) {
                if (!(e instanceof pe.f)) {
                    oe.d dVar2 = fVar.d;
                    dVar2.a(e);
                    dVar2.b().f27744t.add(Integer.valueOf(fVar.f27241a));
                    throw e;
                }
                fVar.f27244g = 1;
                fVar.e();
            }
        }
    }
}
