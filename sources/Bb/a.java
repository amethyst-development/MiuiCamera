package Bb;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements c, e<d<byte[], b>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1087a = new ArrayList();

    @Override // Bb.e
    public final d<byte[], b> a(d<byte[], b> dVar) {
        Iterator it = this.f1087a.iterator();
        while (it.hasNext()) {
            dVar = ((e) it.next()).a(dVar);
            if (dVar.d) {
                break;
            }
        }
        return dVar;
    }
}
