package h2;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import o3.AbstractC3082e;
import o3.C3084g;
import o3.n;
import o3.o;
import o3.q;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public final class m extends AbstractC3082e {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22318c;
    public final int[] d;

    public m(int[] iArr, int i10, int i11) {
        this.d = iArr;
        this.b = i10;
        this.f22318c = i11;
    }

    public static void d(m mVar, n nVar, ArrayList arrayList, Sc.f fVar, int i10) {
        C3084g c3084gB = mVar.b(nVar);
        m mVar2 = (m) super.clone();
        mVar2.b = i10;
        c3084gB.f27071i = mVar2;
        arrayList.add(c3084gB);
        if (j.d == null) {
            j.d = new j();
        }
        j jVar = j.d;
        synchronized (jVar) {
            int iA = X.f.a(c3084gB.f27063a);
            if (iA == 1 || iA == 4) {
                C3084g c3084gClone = c3084gB.clone();
                c3084gClone.f27063a = 1;
                jVar.f27109a.add(c3084gClone);
            } else if (iA != 2) {
                return;
            } else {
                jVar.f27109a.removeIf(new Se.c(c3084gB, 1));
            }
            fVar.a(jVar);
            Log.v("NormalRequestCache", "add opts : " + c3084gB + ", DynamicOpts : " + jVar.f27109a);
        }
    }

    @Override // o3.AbstractC3082e
    /* JADX INFO: renamed from: a */
    public final AbstractC3082e clone() {
        return (m) super.clone();
    }

    @Override // o3.q
    public final ArrayList c(final o oVar, final Sc.f fVar) {
        final ArrayList arrayList = new ArrayList();
        oVar.f27102a.iterator().forEachRemaining(new Consumer() { // from class: h2.k
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                final n nVar = (n) obj;
                final m mVar = this.f22314a;
                mVar.getClass();
                if (nVar.f27101g.test(nVar)) {
                    return;
                }
                IntStream intStreamStream = Arrays.stream(mVar.d);
                final ArrayList arrayList2 = arrayList;
                final Sc.f fVar2 = fVar;
                intStreamStream.forEach(new IntConsumer() { // from class: h2.l
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i10) {
                        m.d(mVar, nVar, arrayList2, fVar2, i10);
                    }
                });
                oVar.f(nVar);
            }
        });
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // o3.AbstractC3082e
    /* JADX INFO: renamed from: clone */
    public final Object mo48clone() throws CloneNotSupportedException {
        return (m) super.clone();
    }

    @Override // o3.q
    public final boolean i() {
        if (this.b != L.f15593a) {
            return false;
        }
        int i10 = this.f22318c;
        if (i10 == 0) {
            return true;
        }
        int iZ = Z.a.f().z();
        return i10 == (iZ != 0 ? iZ != 1 ? 0 : 2 : 1);
    }

    @Override // o3.AbstractC3082e, o3.q
    public final boolean j(q qVar) {
        if (!(qVar instanceof m)) {
            return false;
        }
        if (Arrays.equals(this.d, ((m) qVar).d)) {
            return i();
        }
        return false;
    }

    public final String toString() {
        return "Normal{m=" + this.b + ", f=" + this.f22318c + ", ms=" + Arrays.toString(this.d) + "} ";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // o3.AbstractC3082e, o3.q
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final q mo48clone() {
        return (m) super.clone();
    }
}
