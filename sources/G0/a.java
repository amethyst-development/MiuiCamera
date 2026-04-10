package G0;

import Ag.b;
import Bf.InterfaceC0749b;
import Xe.w;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2973a;

    @Override // Ag.b.c
    public Iterable f(Object obj) {
        InterfaceC0749b interfaceC0749bA = (InterfaceC0749b) obj;
        if (this.f2973a) {
            interfaceC0749bA = interfaceC0749bA != null ? interfaceC0749bA.a() : null;
        }
        Collection<? extends InterfaceC0749b> collectionK = interfaceC0749bA != null ? interfaceC0749bA.k() : null;
        return collectionK == null ? w.f10168a : collectionK;
    }
}
