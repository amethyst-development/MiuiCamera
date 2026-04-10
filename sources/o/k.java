package o;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public final class k implements l, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f27012a = new Path();
    public final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f27013c = new Path();
    public final ArrayList d = new ArrayList();
    public final t.h e;

    public k(t.h hVar) {
        hVar.getClass();
        this.e = hVar;
    }

    @Override // o.i
    public final void b(ListIterator<InterfaceC3066b> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC3066b interfaceC3066bPrevious = listIterator.previous();
            if (interfaceC3066bPrevious instanceof l) {
                this.d.add((l) interfaceC3066bPrevious);
                listIterator.remove();
            }
        }
    }

    @TargetApi(19)
    public final void d(Path.Op op) {
        Matrix matrixE;
        Matrix matrixE2;
        Path path = this.b;
        path.reset();
        Path path2 = this.f27012a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            l lVar = (l) arrayList.get(size);
            if (lVar instanceof C3067c) {
                C3067c c3067c = (C3067c) lVar;
                ArrayList arrayList2 = (ArrayList) c3067c.b();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((l) arrayList2.get(size2)).getPath();
                    p.n nVar = c3067c.f26973k;
                    if (nVar != null) {
                        matrixE2 = nVar.e();
                    } else {
                        matrixE2 = c3067c.f26967c;
                        matrixE2.reset();
                    }
                    path3.transform(matrixE2);
                    path.addPath(path3);
                }
            } else {
                path.addPath(lVar.getPath());
            }
        }
        int i10 = 0;
        l lVar2 = (l) arrayList.get(0);
        if (lVar2 instanceof C3067c) {
            C3067c c3067c2 = (C3067c) lVar2;
            List<l> listB = c3067c2.b();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listB;
                if (i10 >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((l) arrayList3.get(i10)).getPath();
                p.n nVar2 = c3067c2.f26973k;
                if (nVar2 != null) {
                    matrixE = nVar2.e();
                } else {
                    matrixE = c3067c2.f26967c;
                    matrixE.reset();
                }
                path4.transform(matrixE);
                path2.addPath(path4);
                i10++;
            }
        } else {
            path2.set(lVar2.getPath());
        }
        this.f27013c.op(path2, path, op);
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((l) arrayList.get(i10)).e(list, list2);
            i10++;
        }
    }

    @Override // o.l
    public final Path getPath() {
        Path path = this.f27013c;
        path.reset();
        t.h hVar = this.e;
        if (hVar.b) {
            return path;
        }
        int iOrdinal = hVar.f28403a.ordinal();
        if (iOrdinal == 0) {
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i10 >= arrayList.size()) {
                    break;
                }
                path.addPath(((l) arrayList.get(i10)).getPath());
                i10++;
            }
        } else if (iOrdinal == 1) {
            d(Path.Op.UNION);
        } else if (iOrdinal == 2) {
            d(Path.Op.REVERSE_DIFFERENCE);
        } else if (iOrdinal == 3) {
            d(Path.Op.INTERSECT);
        } else if (iOrdinal == 4) {
            d(Path.Op.XOR);
        }
        return path;
    }
}
