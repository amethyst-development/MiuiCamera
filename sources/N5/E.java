package N5;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5604a;
    public final /* synthetic */ float b;

    public /* synthetic */ E(float f10, int i10) {
        this.f5604a = i10;
        this.b = f10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Float f10 = (Float) obj;
        switch (this.f5604a) {
            case 0:
                if (f10.floatValue() == this.b) {
                }
                break;
            default:
                if (f10.floatValue() == this.b) {
                }
                break;
        }
        return false;
    }
}
