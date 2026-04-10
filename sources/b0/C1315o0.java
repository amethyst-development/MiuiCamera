package b0;

import java.util.function.IntFunction;

/* JADX INFO: renamed from: b0.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1315o0 implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11305a;

    @Override // java.util.function.IntFunction
    public final Object apply(int i10) {
        switch (this.f11305a) {
            case 0:
                String strValueOf = String.valueOf(i10);
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = strValueOf;
                dVar.f12802n = String.valueOf(i10);
                return dVar;
            default:
                return new String[i10];
        }
    }
}
