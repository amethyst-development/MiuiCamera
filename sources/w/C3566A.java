package w;

import java.io.IOException;
import x.AbstractC3610b;

/* JADX INFO: renamed from: w.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3566A implements H<z.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3566A f29784a = new C3566A();

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // w.H
    public final z.d a(AbstractC3610b abstractC3610b, float f10) throws IOException {
        boolean z4 = abstractC3610b.j() == AbstractC3610b.EnumC0443b.f29976a;
        if (z4) {
            abstractC3610b.a();
        }
        float fG = (float) abstractC3610b.g();
        float fG2 = (float) abstractC3610b.g();
        while (abstractC3610b.e()) {
            abstractC3610b.n();
        }
        if (z4) {
            abstractC3610b.c();
        }
        return new z.d((fG / 100.0f) * f10, (fG2 / 100.0f) * f10);
    }
}
