package Bg;

import cf.AbstractC1451h;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.jvm.internal.C2854b;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1263a = 0;
    public final /* synthetic */ Serializable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.p */
    /* JADX WARN: Multi-variable type inference failed */
    public k(lf.p pVar) {
        this.b = (AbstractC1451h) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [cf.h, lf.p] */
    @Override // Bg.h
    public final Iterator iterator() {
        switch (this.f1263a) {
            case 0:
                ?? r12 = (AbstractC1451h) this.b;
                i iVar = new i();
                iVar.d = Ae.b.i(iVar, iVar, r12);
                return iVar;
            default:
                float[] array = (float[]) this.b;
                kotlin.jvm.internal.l.f(array, "array");
                return new C2854b(array);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: float[] */
    /* JADX WARN: Multi-variable type inference failed */
    public k(float[] fArr) {
        this.b = fArr;
    }
}
