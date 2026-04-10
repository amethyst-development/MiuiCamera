package I;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n extends p {
    @Override // I.p
    public final HashMap<String, H.h> c() {
        H.b bVar = this.b;
        if (bVar instanceof H.i) {
            return ((H.i) bVar).d(2);
        }
        return null;
    }

    @Override // I.p
    public final ArrayList<H.m> d() {
        return this.b.a();
    }
}
