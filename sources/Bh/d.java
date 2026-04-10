package Bh;

import android.graphics.Rect;
import ri.C3283b;
import ri.InterfaceC3282a;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements InterfaceC3282a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1283a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1284c;

    @Override // ri.InterfaceC3282a
    public final void a(C3283b c3283b) {
        int[][] iArr = c3283b.f28074n;
        if (iArr == null) {
            Rect rect = c3283b.f28075o;
            c3283b.f28066f = rect.height();
            c3283b.f28067g = rect.width();
            c3283b.f28068h = rect.height();
            return;
        }
        int i10 = c3283b.f28064a;
        int i11 = c3283b.f28065c;
        int i12 = 0;
        int iMax = 0;
        for (int[] iArr2 : iArr) {
            int i13 = iArr2[0];
            int i14 = iArr2[1];
            if (i13 > i10) {
                i13 = i10;
            }
            iMax = Math.max(i13, iMax);
            i12 += i14;
        }
        c3283b.f28066f = i12;
        if (i12 <= i11) {
            i11 = i12;
        }
        c3283b.f28068h = i11;
        int iMax2 = Math.max(iMax, c3283b.b);
        c3283b.e = iMax2;
        c3283b.f28067g = iMax2;
    }

    @Override // ri.InterfaceC3282a
    public final boolean b(int i10, C3283b c3283b) {
        int i11 = c3283b.f28066f;
        return i11 > i10 || i11 > c3283b.f28065c;
    }

    @Override // ri.InterfaceC3282a
    public final int c(C3283b c3283b) {
        Rect rect = c3283b.f28077q;
        Rect rect2 = c3283b.f28076p;
        int i10 = rect.left + ((int) this.f1283a);
        boolean z4 = i10 <= c3283b.e;
        boolean z7 = i10 >= rect2.width() - c3283b.e;
        int i11 = this.f1284c;
        return z4 ? i11 : z7 ? (rect2.width() - i11) - c3283b.e : i10;
    }

    @Override // ri.InterfaceC3282a
    public final int g(C3283b c3283b) {
        Rect rect = c3283b.f28077q;
        Rect rect2 = c3283b.f28076p;
        float fHeight = (rect.top + ((int) this.b)) - (c3283b.f28066f / 2);
        if (fHeight < rect2.height() * 0.1f) {
            fHeight = rect2.height() * 0.1f;
        }
        float f10 = c3283b.f28066f;
        if (fHeight + f10 > rect2.height() * 0.9f) {
            fHeight = (rect2.height() * 0.9f) - f10;
        }
        if (fHeight < rect2.height() * 0.1f) {
            fHeight = rect2.height() * 0.1f;
            c3283b.f28068h = (int) (rect2.height() * 0.79999995f);
        }
        return (int) fHeight;
    }
}
