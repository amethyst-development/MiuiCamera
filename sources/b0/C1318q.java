package b0;

import f0.C2308j;
import java.util.List;

/* JADX INFO: renamed from: b0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1318q implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11309a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1327v f11310c;

    public /* synthetic */ C1318q(int i10, List list, C1327v c1327v) {
        this.f11309a = i10;
        this.b = list;
        this.f11310c = c1327v;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11309a) {
            case 0:
                return C1327v.x(this.b, this.f11310c, (U) obj);
            default:
                return C1327v.o(this.b, this.f11310c, (C2308j) obj);
        }
    }
}
