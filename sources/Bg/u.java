package Bg;

import java.util.Iterator;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class u implements Iterable<Object>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f1272a;

    public u(h hVar) {
        this.f1272a = hVar;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return this.f1272a.iterator();
    }
}
