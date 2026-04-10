package A3;

import java.util.function.Function;

/* JADX INFO: renamed from: A3.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0733v implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f829a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0733v(int i10, int i11) {
        this.f829a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f829a) {
            case 0:
                return Boolean.valueOf(((b0.L) obj).isSwitchOn(this.b));
            default:
                return Boolean.valueOf(((b0.V) obj).isSwitchOn(this.b));
        }
    }
}
