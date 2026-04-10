package Fg;

import We.s;
import b0.C1327v;
import b0.Y;
import java.util.List;
import lf.l;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2951a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2952c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f2951a = i10;
        this.b = obj;
        this.f2952c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f2951a) {
            case 0:
                ((f) this.b).f2954a.removeCallbacks((e) this.f2952c);
                return s.f9920a;
            default:
                return C1327v.t((List) this.b, (C1327v) this.f2952c, (Y) obj);
        }
    }
}
