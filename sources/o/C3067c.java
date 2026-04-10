package o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import m.C2938j;
import n.C2991a;
import p.AbstractC3123a;
import r.C3203e;
import r.InterfaceC3204f;
import t.InterfaceC3359b;

/* JADX INFO: renamed from: o.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3067c implements InterfaceC3068d, l, AbstractC3123a.InterfaceC0375a, InterfaceC3204f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2991a f26966a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f26967c;
    public final Path d;
    public final RectF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f26969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f26970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2938j f26971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public ArrayList f26972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final p.n f26973k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3067c(C2938j c2938j, u.b bVar, t.o oVar) {
        s.k kVar;
        String str = oVar.f28424a;
        List<InterfaceC3359b> list = oVar.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC3066b interfaceC3066bA = list.get(i11).a(c2938j, bVar);
            if (interfaceC3066bA != null) {
                arrayList.add(interfaceC3066bA);
            }
        }
        while (true) {
            if (i10 >= list.size()) {
                kVar = null;
                break;
            }
            InterfaceC3359b interfaceC3359b = list.get(i10);
            if (interfaceC3359b instanceof s.k) {
                kVar = (s.k) interfaceC3359b;
                break;
            }
            i10++;
        }
        this(c2938j, bVar, str, oVar.f28425c, arrayList, kVar);
    }

    @Override // o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        Matrix matrix2 = this.f26967c;
        matrix2.set(matrix);
        p.n nVar = this.f26973k;
        if (nVar != null) {
            matrix2.preConcat(nVar.e());
        }
        RectF rectF2 = this.e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f26970h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList.get(size);
            if (interfaceC3066b instanceof InterfaceC3068d) {
                ((InterfaceC3068d) interfaceC3066b).a(rectF2, matrix2, z4);
                rectF.union(rectF2);
            }
        }
    }

    public final List<l> b() {
        if (this.f26972j == null) {
            this.f26972j = new ArrayList();
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f26970h;
                if (i10 >= arrayList.size()) {
                    break;
                }
                InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList.get(i10);
                if (interfaceC3066b instanceof l) {
                    this.f26972j.add((l) interfaceC3066b);
                }
                i10++;
            }
        }
        return this.f26972j;
    }

    @Override // o.InterfaceC3068d
    public final void c(Canvas canvas, Matrix matrix, int i10) {
        if (this.f26969g) {
            return;
        }
        Matrix matrix2 = this.f26967c;
        matrix2.set(matrix);
        p.n nVar = this.f26973k;
        if (nVar != null) {
            matrix2.preConcat(nVar.e());
            i10 = (int) (((((nVar.f27368j == null ? 100 : r9.f().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z4 = this.f26971i.f23940q;
        ArrayList arrayList = this.f26970h;
        boolean z7 = false;
        if (z4) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i11 >= arrayList.size()) {
                    break;
                }
                if (!(arrayList.get(i11) instanceof InterfaceC3068d) || (i12 = i12 + 1) < 2) {
                    i11++;
                } else if (i10 != 255) {
                    z7 = true;
                }
            }
        }
        if (z7) {
            RectF rectF = this.b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(rectF, matrix2, true);
            C2991a c2991a = this.f26966a;
            c2991a.setAlpha(i10);
            y.g.e(canvas, c2991a, rectF);
        }
        if (z7) {
            i10 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof InterfaceC3068d) {
                ((InterfaceC3068d) obj).c(canvas, matrix2, i10);
            }
        }
        if (z7) {
            canvas.restore();
        }
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.f26971i.invalidateSelf();
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        int size = list.size();
        ArrayList arrayList = this.f26970h;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList.get(size2);
            interfaceC3066b.e(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(interfaceC3066b);
        }
    }

    @Override // r.InterfaceC3204f
    public final void f(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        String str = this.f26968f;
        if (!c3203e.c(i10, str)) {
            return;
        }
        if (!"__container".equals(str)) {
            c3203e2.getClass();
            C3203e c3203e3 = new C3203e(c3203e2);
            c3203e3.f27791a.add(str);
            if (c3203e.a(i10, str)) {
                C3203e c3203e4 = new C3203e(c3203e3);
                c3203e4.b = this;
                arrayList.add(c3203e4);
            }
            c3203e2 = c3203e3;
        }
        if (!c3203e.d(i10, str)) {
            return;
        }
        int iB = c3203e.b(i10, str) + i10;
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.f26970h;
            if (i11 >= arrayList2.size()) {
                return;
            }
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList2.get(i11);
            if (interfaceC3066b instanceof InterfaceC3204f) {
                ((InterfaceC3204f) interfaceC3066b).f(c3203e, iB, arrayList, c3203e2);
            }
            i11++;
        }
    }

    @Override // r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        p.n nVar = this.f26973k;
        if (nVar != null) {
            nVar.c(t10, cVar);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        throw null;
    }

    @Override // o.l
    public final Path getPath() {
        Matrix matrix = this.f26967c;
        matrix.reset();
        p.n nVar = this.f26973k;
        if (nVar != null) {
            matrix.set(nVar.e());
        }
        Path path = this.d;
        path.reset();
        if (this.f26969g) {
            return path;
        }
        ArrayList arrayList = this.f26970h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList.get(size);
            if (interfaceC3066b instanceof l) {
                path.addPath(((l) interfaceC3066b).getPath(), matrix);
            }
        }
        return path;
    }

    public C3067c(C2938j c2938j, u.b bVar, String str, boolean z4, ArrayList arrayList, @Nullable s.k kVar) {
        this.f26966a = new C2991a();
        this.b = new RectF();
        this.f26967c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f26968f = str;
        this.f26971i = c2938j;
        this.f26969g = z4;
        this.f26970h = arrayList;
        if (kVar != null) {
            p.n nVar = new p.n(kVar);
            this.f26973k = nVar;
            nVar.a(bVar);
            nVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList.get(size);
            if (interfaceC3066b instanceof i) {
                arrayList2.add((i) interfaceC3066b);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((i) arrayList2.get(size2)).b(arrayList.listIterator(arrayList.size()));
        }
    }
}
