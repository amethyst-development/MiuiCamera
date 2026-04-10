package w;

import java.io.IOException;
import r.C3200b;
import x.AbstractC3610b;

/* JADX INFO: renamed from: w.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3576h implements H<C3200b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3576h f29797a = new C3576h();
    public static final AbstractC3610b.a b = AbstractC3610b.a.a("t", "f", "s", "j", com.xiaomi.onetrack.h.d.a.e, "lh", "ls", "fc", "sc", "sw", "of");

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // w.H
    public final C3200b a(AbstractC3610b abstractC3610b, float f10) throws IOException {
        C3200b.a aVar = C3200b.a.f27787a;
        abstractC3610b.b();
        C3200b.a aVar2 = aVar;
        String strI = null;
        String strI2 = null;
        float fG = 0.0f;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        float fG4 = 0.0f;
        int iH = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zF = true;
        while (abstractC3610b.e()) {
            switch (abstractC3610b.l(b)) {
                case 0:
                    strI = abstractC3610b.i();
                    break;
                case 1:
                    strI2 = abstractC3610b.i();
                    break;
                case 2:
                    fG = (float) abstractC3610b.g();
                    break;
                case 3:
                    int iH2 = abstractC3610b.h();
                    aVar2 = (iH2 <= 2 && iH2 >= 0) ? C3200b.a.values()[iH2] : aVar;
                    break;
                case 4:
                    iH = abstractC3610b.h();
                    break;
                case 5:
                    fG2 = (float) abstractC3610b.g();
                    break;
                case 6:
                    fG3 = (float) abstractC3610b.g();
                    break;
                case 7:
                    iA = p.a(abstractC3610b);
                    break;
                case 8:
                    iA2 = p.a(abstractC3610b);
                    break;
                case 9:
                    fG4 = (float) abstractC3610b.g();
                    break;
                case 10:
                    zF = abstractC3610b.f();
                    break;
                default:
                    abstractC3610b.m();
                    abstractC3610b.n();
                    break;
            }
        }
        abstractC3610b.d();
        return new C3200b(strI, strI2, fG, aVar2, iH, fG2, fG3, iA, iA2, fG4, zF);
    }
}
