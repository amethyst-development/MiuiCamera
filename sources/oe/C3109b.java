package oe;

import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import com.xiaomi.okdownload.core.connection.a;
import ie.C2772a;
import ie.C2773b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import le.EnumC2905b;
import ne.C3038b;
import pe.h;

/* JADX INFO: renamed from: oe.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3109b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27221a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC2905b f27222c;
    public long d;

    @NonNull
    public final C2772a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ke.c f27223f;

    public C3109b(@NonNull C2772a c2772a, @NonNull ke.c cVar) {
        this.e = c2772a;
        this.f27223f = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() throws IOException {
        long j10;
        String strF;
        String strF2;
        boolean z4;
        byte[] bArrDigest;
        long j11;
        g gVar = C2773b.a().f22771g;
        C2772a c2772a = this.e;
        ke.c cVar = this.f27223f;
        c cVar2 = new c();
        C2773b.a().f22771g.c(c2772a);
        C2773b.a().f22771g.b();
        com.xiaomi.okdownload.core.connection.a aVarA = C2773b.a().d.a(c2772a.f22741c);
        try {
            if (!je.d.b(cVar.f23325c)) {
                aVarA.e(HttpHeaders.IF_MATCH, cVar.f23325c);
            }
            aVarA.e("Range", "bytes=0-0");
            C3038b.a aVar = C2773b.a().b.f26779a;
            aVar.b(c2772a, aVarA.c());
            a.InterfaceC0280a interfaceC0280aExecute = aVarA.execute();
            c2772a.f22756t = interfaceC0280aExecute.a();
            cVar2.e = interfaceC0280aExecute.getResponseCode();
            cVar2.f27226a = interfaceC0280aExecute.getResponseCode() == 206 ? true : "bytes".equals(interfaceC0280aExecute.f(HttpHeaders.ACCEPT_RANGES));
            String strF3 = interfaceC0280aExecute.f(HttpHeaders.CONTENT_RANGE);
            if (strF3 == null) {
                j10 = -1;
            } else {
                String[] strArrSplit = strF3.split("/");
                if (strArrSplit.length >= 2) {
                    try {
                        j10 = Long.parseLong(strArrSplit[1]);
                    } catch (NumberFormatException unused) {
                        j10 = -1;
                    }
                }
            }
            if (j10 == -1) {
                String strF4 = interfaceC0280aExecute.f(HttpHeaders.TRANSFER_ENCODING);
                if (strF4 != null) {
                    strF4.equals("chunked");
                }
                j10 = -1;
            }
            cVar2.b = j10;
            cVar2.f27227c = interfaceC0280aExecute.f("Etag");
            cVar2.d = c.a(interfaceC0280aExecute);
            Map<String, List<String>> mapD = interfaceC0280aExecute.d();
            if (mapD == null) {
                mapD = new HashMap<>();
            }
            aVar.a(c2772a, cVar2.e, mapD);
            if (cVar2.b == -1 && ((strF = interfaceC0280aExecute.f(HttpHeaders.CONTENT_RANGE)) == null || strF.length() <= 0)) {
                String strF5 = interfaceC0280aExecute.f(HttpHeaders.TRANSFER_ENCODING);
                if (!(strF5 != null && strF5.equals("chunked")) && (strF2 = interfaceC0280aExecute.f("Content-Length")) != null) {
                    z4 = strF2.length() > 0;
                }
            }
            if (z4) {
                aVarA = C2773b.a().d.a(c2772a.f22741c);
                C3038b.a aVar2 = C2773b.a().b.f26779a;
                try {
                    aVarA.b();
                    aVar2.b(c2772a, aVarA.c());
                    a.InterfaceC0280a interfaceC0280aExecute2 = aVarA.execute();
                    aVar2.a(c2772a, interfaceC0280aExecute2.getResponseCode(), interfaceC0280aExecute2.d());
                    String strF6 = interfaceC0280aExecute2.f("Content-Length");
                    if (strF6 == null) {
                        j11 = -1;
                        cVar2.b = j11;
                    } else {
                        try {
                            j11 = Long.parseLong(strF6);
                        } catch (NumberFormatException unused2) {
                            j11 = -1;
                        }
                        cVar2.b = j11;
                    }
                } finally {
                    aVarA.release();
                }
            }
            boolean z7 = cVar2.f27226a;
            long j12 = cVar2.b;
            boolean z10 = j12 == -1;
            String str = cVar2.f27227c;
            String str2 = cVar2.d;
            int i10 = cVar2.e;
            C2772a c2772a2 = this.e;
            ke.c cVar3 = this.f27223f;
            gVar.getClass();
            if (je.d.b(c2772a2.f22752p.f27257a)) {
                if (je.d.b(str2)) {
                    String str3 = c2772a2.f22741c;
                    Matcher matcher = g.f27255c.matcher(str3);
                    String string = null;
                    String strGroup = null;
                    while (matcher.find()) {
                        strGroup = matcher.group(1);
                    }
                    if (je.d.b(strGroup)) {
                        try {
                            bArrDigest = MessageDigest.getInstance("MD5").digest(str3.getBytes("UTF-8"));
                        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused3) {
                            bArrDigest = null;
                        }
                        if (bArrDigest != null) {
                            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
                            for (byte b : bArrDigest) {
                                int i11 = b & 255;
                                if (i11 < 16) {
                                    sb2.append('0');
                                }
                                sb2.append(Integer.toHexString(i11));
                            }
                            string = sb2.toString();
                        }
                        str2 = string;
                    } else {
                        str2 = strGroup;
                    }
                    if (str2 == null) {
                        throw new IOException("Can't find valid filename.");
                    }
                }
                if (je.d.b(c2772a2.f22752p.f27257a)) {
                    synchronized (c2772a2) {
                        if (je.d.b(c2772a2.f22752p.f27257a)) {
                            c2772a2.f22752p.f27257a = str2;
                            cVar3.f23326f.f27257a = str2;
                        }
                    }
                }
            }
            ke.c cVar4 = this.f27223f;
            cVar4.f23329i = z10;
            cVar4.f23325c = str;
            if (C2773b.a().f22768a.g(this.e)) {
                throw pe.b.f27479a;
            }
            EnumC2905b enumC2905bA = g.a(i10, this.f27223f.e() != 0, this.f27223f, str);
            boolean z11 = enumC2905bA == null;
            this.b = z11;
            this.f27222c = enumC2905bA;
            this.d = j12;
            this.f27221a = z7;
            if (i10 == 416 && j12 >= 0 && z11) {
                return;
            }
            boolean z12 = this.f27223f.e() != 0;
            if ((i10 != 206 && i10 != 200) || (i10 == 200 && z12)) {
                throw new h(i10, this.f27223f.e());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final String toString() {
        return "acceptRange[" + this.f27221a + "] resumable[" + this.b + "] failedCause[" + this.f27222c + "] instanceLength[" + this.d + "] " + super.toString();
    }
}
