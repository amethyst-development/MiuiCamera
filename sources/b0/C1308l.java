package b0;

import java.util.List;

/* JADX INFO: renamed from: b0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1308l implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11297a = 1;
    public final /* synthetic */ C1327v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f11298c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C1308l(C1327v c1327v, List list) {
        this.b = c1327v;
        this.f11298c = list;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11297a) {
            case 0:
                return C1327v.i(this.f11298c, this.b, (C1297f0) obj);
            default:
                return C1327v.z(this.b, this.f11298c, (f0.l0) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C1308l(List list, C1327v c1327v) {
        this.f11298c = list;
        this.b = c1327v;
    }
}
