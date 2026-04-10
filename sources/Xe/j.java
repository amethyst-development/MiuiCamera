package Xe;

import java.util.Iterator;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements Iterable<Object>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object[] f10161a;

    public j(Object[] objArr) {
        this.f10161a = objArr;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return Ae.b.p(this.f10161a);
    }
}
