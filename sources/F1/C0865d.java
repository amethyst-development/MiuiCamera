package F1;

import L0.InterfaceC0915g;
import M0.f;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;
import q3.b;

/* JADX INFO: renamed from: F1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0865d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2602a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0865d(Object obj, int i10) {
        this.f2602a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f2602a) {
            case 0:
                return ((Boolean) ((C0864c) this.b).invoke(obj)).booleanValue();
            case 1:
                return ((InterfaceC0915g) obj).o() == ((f.a) this.b).f5073a;
            default:
                b.a aVar = (b.a) ((WeakReference) obj).get();
                return aVar == null || aVar == ((b.a) this.b);
        }
    }
}
