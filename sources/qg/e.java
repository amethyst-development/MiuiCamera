package qg;

import qg.c;
import rg.AbstractC3261h;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends c.i<Object> {
    public final /* synthetic */ AbstractC3261h.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC3261h.d f27763f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, AbstractC3261h.b bVar, AbstractC3261h.c cVar2, AbstractC3261h.d dVar) {
        super(cVar, bVar);
        this.e = cVar2;
        this.f27763f = dVar;
        if (cVar == null) {
            c.i.a(0);
            throw null;
        }
        this.d = null;
    }

    public static /* synthetic */ void a(int i10) {
        String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i10 != 2 ? 2 : 3];
        if (i10 != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i10 != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i10 == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    @Override // qg.c.f
    public final c.m<Object> c(boolean z4) {
        AbstractC3261h.c cVar = this.e;
        return cVar == null ? super.c(z4) : new c.m<>(cVar.invoke(Boolean.valueOf(z4)), false);
    }
}
