package re;

import A.C0589l2;
import A.M;
import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import com.xiaomi.okdownload.core.connection.a;
import ie.C2773b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ke.C2849a;
import le.EnumC2905b;
import oe.f;

/* JADX INFO: renamed from: re.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3242a implements c, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f27959a = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");

    @Override // re.d
    public final long a(f fVar) throws IOException {
        long j10 = fVar.f27246i;
        int i10 = fVar.f27241a;
        boolean z4 = j10 != -1;
        qe.e eVarB = fVar.d.b();
        long j11 = 0;
        while (true) {
            try {
                if (fVar.f27245h == fVar.f27243f.size()) {
                    fVar.f27245h--;
                }
                long jD = fVar.d();
                if (jD == -1) {
                    break;
                }
                j11 += jD;
            } finally {
                fVar.a();
                if (!fVar.d.d) {
                    eVarB.b(i10);
                }
            }
        }
        if (z4) {
            C2849a c2849aB = eVarB.f27733i.b(i10);
            long j12 = c2849aB.f23321c.get();
            long j13 = c2849aB.b;
            if (j12 != j13) {
                StringBuilder sb2 = new StringBuilder("The current offset on block-info isn't update correct, ");
                sb2.append(c2849aB.f23321c.get());
                sb2.append(" != ");
                sb2.append(j13);
                throw new IOException(M.g(sb2, " on ", i10));
            }
            if (j11 != j10) {
                StringBuilder sbC = C0589l2.c(j11, "Fetch-length isn't equal to the response content-length, ", "!= ");
                sbC.append(j10);
                throw new IOException(sbC.toString());
            }
        }
        return j11;
    }

    @Override // re.c
    @NonNull
    public final a.InterfaceC0280a b(f fVar) throws IOException {
        a.InterfaceC0280a interfaceC0280aC = fVar.c();
        if (fVar.d.c()) {
            throw pe.c.f27480a;
        }
        ke.c cVar = fVar.f27242c;
        if (cVar.f23327g.size() == 1 && !cVar.f23329i) {
            String strF = interfaceC0280aC.f(HttpHeaders.CONTENT_RANGE);
            long j10 = -1;
            if (!je.d.b(strF)) {
                Matcher matcher = f27959a.matcher(strF);
                long j11 = matcher.find() ? Long.parseLong(matcher.group(1)) : -1L;
                if (j11 > 0) {
                    j10 = 1 + j11;
                }
            }
            if (j10 < 0) {
                String strF2 = interfaceC0280aC.f("Content-Length");
                if (!je.d.b(strF2)) {
                    j10 = Long.parseLong(strF2);
                }
            }
            long jD = cVar.d();
            if (j10 > 0 && j10 != jD) {
                C2849a c2849aB = cVar.b(0);
                boolean z4 = c2849aB.f23321c.get() + c2849aB.f23320a != 0;
                C2849a c2849a = new C2849a(0L, j10);
                ArrayList arrayList = cVar.f23327g;
                arrayList.clear();
                arrayList.add(c2849a);
                if (z4) {
                    throw new pe.f("Discard breakpoint because of on this special case, we have to download from beginning");
                }
                C2773b.a().b.f26779a.c(fVar.b, cVar, EnumC2905b.f23883h);
            }
        }
        try {
            if (fVar.f27251n.k(cVar)) {
                return interfaceC0280aC;
            }
            throw new IOException("Update store failed!");
        } catch (Exception e) {
            throw new IOException("Update store failed!", e);
        }
    }
}
