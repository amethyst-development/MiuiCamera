package se;

import A.C0644w3;
import A.M;
import A.Q;
import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import com.xiaomi.okdownload.core.connection.a;
import ie.C2772a;
import ie.C2773b;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import je.d;
import ke.C2849a;
import le.EnumC2905b;
import ne.C3038b;
import oe.f;
import oe.g;
import pe.e;
import pe.h;
import re.c;

/* JADX INFO: renamed from: se.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3328b implements c {
    @Override // re.c
    @NonNull
    public final a.InterfaceC0280a b(f fVar) throws IOException {
        ke.c cVar = fVar.f27242c;
        com.xiaomi.okdownload.core.connection.a aVarB = fVar.b();
        C2772a c2772a = fVar.b;
        c2772a.getClass();
        aVarB.e("User-Agent", "OkDownload/");
        int i10 = fVar.f27241a;
        C2849a c2849aB = cVar.b(i10);
        if (c2849aB == null) {
            throw new IOException(C0644w3.i("No block-info found on ", i10));
        }
        StringBuilder sb2 = new StringBuilder("bytes=");
        AtomicLong atomicLong = c2849aB.f23321c;
        long j10 = atomicLong.get();
        long j11 = c2849aB.f23320a;
        aVarB.e("Range", Q.d(j11 + c2849aB.b, 1L, androidx.constraintlayout.core.a.g(M.e(j10 + j11, "-", sb2))));
        atomicLong.get();
        atomicLong.get();
        String str = cVar.f23325c;
        if (!d.b(str)) {
            aVarB.e(HttpHeaders.IF_MATCH, str);
        }
        oe.d dVar = fVar.d;
        if (dVar.c()) {
            throw pe.c.f27480a;
        }
        C3038b.a aVar = C2773b.a().b.f26779a;
        Map<String, List<String>> mapC = aVarB.c();
        aVar.getClass();
        int i11 = c2772a.b;
        Objects.toString(mapC);
        if (c2772a.f22747k) {
            aVar.f26780a.post(new C3038b.a.f(c2772a, i10, mapC));
        } else {
            c2772a.f22749m.getClass();
        }
        a.InterfaceC0280a interfaceC0280aC = fVar.c();
        if (dVar.c()) {
            throw pe.c.f27480a;
        }
        Map<String, List<String>> mapD = interfaceC0280aC.d();
        if (mapD == null) {
            mapD = new HashMap<>();
        }
        C3038b.a aVar2 = C2773b.a().b.f26779a;
        int responseCode = interfaceC0280aC.getResponseCode();
        aVar2.getClass();
        int i12 = c2772a.b;
        Objects.toString(mapD);
        if (c2772a.f22747k) {
            aVar2.f26780a.post(new C3038b.a.g(c2772a, i10, responseCode, mapD));
        } else {
            c2772a.f22749m.f(c2772a, i10, responseCode, mapD);
        }
        C2773b.a().f22771g.getClass();
        C2849a c2849aB2 = cVar.b(i10);
        int responseCode2 = interfaceC0280aC.getResponseCode();
        String strF = interfaceC0280aC.f("Etag");
        g gVar = C2773b.a().f22771g;
        boolean z4 = c2849aB2.f23321c.get() != 0;
        gVar.getClass();
        EnumC2905b enumC2905bA = g.a(responseCode2, z4, cVar, strF);
        if (enumC2905bA != null) {
            throw new e("Resume failed because of " + enumC2905bA);
        }
        g gVar2 = C2773b.a().f22771g;
        AtomicLong atomicLong2 = c2849aB2.f23321c;
        boolean z7 = atomicLong2.get() != 0;
        gVar2.getClass();
        if ((responseCode2 != 206 && responseCode2 != 200) || (responseCode2 == 200 && z7)) {
            throw new h(responseCode2, atomicLong2.get());
        }
        String strF2 = interfaceC0280aC.f("Content-Length");
        long j12 = -1;
        if (strF2 == null || strF2.length() == 0) {
            String strF3 = interfaceC0280aC.f(HttpHeaders.CONTENT_RANGE);
            if (strF3 != null && strF3.length() != 0) {
                try {
                    Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(strF3);
                    if (matcher.find()) {
                        j12 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                    }
                } catch (Exception e) {
                    e.toString();
                }
            }
        } else {
            try {
                j12 = Long.parseLong(strF2);
            } catch (NumberFormatException unused) {
            }
        }
        fVar.f27246i = j12;
        return interfaceC0280aC;
    }
}
