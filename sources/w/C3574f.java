package w;

import android.graphics.Color;
import java.io.IOException;
import x.AbstractC3610b;

/* JADX INFO: renamed from: w.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3574f implements H<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3574f f29795a = new C3574f();

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // w.H
    public final Integer a(AbstractC3610b abstractC3610b, float f10) throws IOException {
        boolean z4 = abstractC3610b.j() == AbstractC3610b.EnumC0443b.f29976a;
        if (z4) {
            abstractC3610b.a();
        }
        double dG = abstractC3610b.g();
        double dG2 = abstractC3610b.g();
        double dG3 = abstractC3610b.g();
        double dG4 = abstractC3610b.g();
        if (z4) {
            abstractC3610b.c();
        }
        if (dG <= 1.0d && dG2 <= 1.0d && dG3 <= 1.0d && dG4 <= 1.0d) {
            dG *= 255.0d;
            dG2 *= 255.0d;
            dG3 *= 255.0d;
            dG4 *= 255.0d;
        }
        return Integer.valueOf(Color.argb((int) dG4, (int) dG, (int) dG2, (int) dG3));
    }
}
