package N6;

import java.io.Serializable;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements M6.r, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.x f5663a;

    public r(J6.x xVar, J6.i iVar) {
        this.f5663a = xVar;
    }

    @Override // M6.r
    public final Object d(J6.g gVar) throws J6.k {
        String str;
        int i10 = P6.d.e;
        Annotation[] annotationArr = b7.i.f11433a;
        J6.x xVar = this.f5663a;
        if (xVar == null) {
            str = "<UNKNOWN>";
        } else {
            str = "\"" + xVar + "\"";
        }
        throw new P6.d(gVar.f3951f, "Invalid `null` value encountered for property ".concat(str));
    }
}
