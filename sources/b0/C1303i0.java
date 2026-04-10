package b0;

import f0.C2311m;
import java.util.function.Function;

/* JADX INFO: renamed from: b0.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1303i0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11294a;
    public final /* synthetic */ int b;

    public /* synthetic */ C1303i0(int i10, int i11) {
        this.f11294a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f11294a) {
            case 0:
                return Boolean.valueOf(((C2311m) obj).isSwitchOn(this.b));
            default:
                return Boolean.valueOf(((C1298g) obj).isSwitchOn(this.b));
        }
    }
}
