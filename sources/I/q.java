package I;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class q extends d {
    public ArrayList<H.m> d = new ArrayList<>();

    public q() {
        this.b = new H.l();
    }

    @Override // I.d
    public final H.m a() {
        if (this.d.isEmpty()) {
            this.d = this.b.a();
        }
        return this.d.get(0);
    }
}
