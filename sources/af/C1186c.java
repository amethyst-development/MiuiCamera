package af;

import af.InterfaceC1191h;
import kotlin.jvm.internal.l;
import lf.p;

/* JADX INFO: renamed from: af.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C1186c implements p {
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Object obj, Object obj2) {
        String acc = (String) obj;
        InterfaceC1191h.a element = (InterfaceC1191h.a) obj2;
        l.f(acc, "acc");
        l.f(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }
}
