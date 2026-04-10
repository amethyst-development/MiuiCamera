package Bg;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1269a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f1269a = i10;
        this.b = obj;
    }

    @Override // Bg.h
    public final Iterator iterator() {
        switch (this.f1269a) {
            case 0:
                return new s(this.b);
            default:
                return new Cg.c((String) this.b);
        }
    }
}
