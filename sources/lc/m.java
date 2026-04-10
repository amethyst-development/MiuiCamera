package lc;

import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23852a;
    public final /* synthetic */ f b;

    public /* synthetic */ m(f fVar, int i10) {
        this.f23852a = i10;
        this.b = fVar;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        WeakReference weakReference = (WeakReference) obj;
        switch (this.f23852a) {
            case 0:
                if (weakReference.get() == this.b) {
                }
                break;
            default:
                if (weakReference.get() == this.b) {
                }
                break;
        }
        return false;
    }
}
