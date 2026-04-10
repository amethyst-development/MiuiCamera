package jj;

import fj.AbstractC2614a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2614a<T, ?> f23119a;
    public final ArrayList b = new ArrayList();

    public e(AbstractC2614a abstractC2614a) {
        this.f23119a = abstractC2614a;
    }

    public final void a(fj.d dVar) {
        AbstractC2614a<T, ?> abstractC2614a = this.f23119a;
        if (abstractC2614a != null) {
            for (fj.d dVar2 : abstractC2614a.f22185a.f22806c) {
                if (dVar == dVar2) {
                    return;
                }
            }
            throw new fj.c("Property '" + dVar.f22191c + "' is not part of " + abstractC2614a);
        }
    }
}
