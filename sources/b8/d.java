package b8;

import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f11461a = new LinkedHashSet();

    public final void a(EnumC1361a enumC1361a) {
        Iterator it = this.f11461a.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(enumC1361a);
        }
    }
}
