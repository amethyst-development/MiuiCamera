package w;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import java.io.IOException;
import java.util.ArrayList;
import x.AbstractC3610b;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC3610b.a f29806a = AbstractC3610b.a.a("x", "y");

    @ColorInt
    public static int a(AbstractC3610b abstractC3610b) throws IOException {
        abstractC3610b.a();
        int iG = (int) (abstractC3610b.g() * 255.0d);
        int iG2 = (int) (abstractC3610b.g() * 255.0d);
        int iG3 = (int) (abstractC3610b.g() * 255.0d);
        while (abstractC3610b.e()) {
            abstractC3610b.n();
        }
        abstractC3610b.c();
        return Color.argb(255, iG, iG2, iG3);
    }

    public static PointF b(AbstractC3610b abstractC3610b, float f10) throws IOException {
        int iOrdinal = abstractC3610b.j().ordinal();
        if (iOrdinal == 0) {
            abstractC3610b.a();
            float fG = (float) abstractC3610b.g();
            float fG2 = (float) abstractC3610b.g();
            while (abstractC3610b.j() != AbstractC3610b.EnumC0443b.b) {
                abstractC3610b.n();
            }
            abstractC3610b.c();
            return new PointF(fG * f10, fG2 * f10);
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 6) {
                throw new IllegalArgumentException("Unknown point starts with " + abstractC3610b.j());
            }
            float fG3 = (float) abstractC3610b.g();
            float fG4 = (float) abstractC3610b.g();
            while (abstractC3610b.e()) {
                abstractC3610b.n();
            }
            return new PointF(fG3 * f10, fG4 * f10);
        }
        abstractC3610b.b();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (abstractC3610b.e()) {
            int iL = abstractC3610b.l(f29806a);
            if (iL == 0) {
                fD = d(abstractC3610b);
            } else if (iL != 1) {
                abstractC3610b.m();
                abstractC3610b.n();
            } else {
                fD2 = d(abstractC3610b);
            }
        }
        abstractC3610b.d();
        return new PointF(fD * f10, fD2 * f10);
    }

    public static ArrayList c(AbstractC3610b abstractC3610b, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        abstractC3610b.a();
        while (abstractC3610b.j() == AbstractC3610b.EnumC0443b.f29976a) {
            abstractC3610b.a();
            arrayList.add(b(abstractC3610b, f10));
            abstractC3610b.c();
        }
        abstractC3610b.c();
        return arrayList;
    }

    public static float d(AbstractC3610b abstractC3610b) throws IOException {
        AbstractC3610b.EnumC0443b enumC0443bJ = abstractC3610b.j();
        int iOrdinal = enumC0443bJ.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 6) {
                return (float) abstractC3610b.g();
            }
            throw new IllegalArgumentException("Unknown value for token of type " + enumC0443bJ);
        }
        abstractC3610b.a();
        float fG = (float) abstractC3610b.g();
        while (abstractC3610b.e()) {
            abstractC3610b.n();
        }
        abstractC3610b.c();
        return fG;
    }
}
