package G7;

import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3080a;
    public final Object b;

    public i(String module, List<h> list) {
        l.f(module, "module");
        this.f3080a = module;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return l.a(this.f3080a, iVar.f3080a) && this.b.equals(iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f3080a.hashCode() * 31);
    }

    public final String toString() {
        return "ModuleInfo(module=" + this.f3080a + ", itemInfoList=" + this.b + ')';
    }
}
