package Eg;

import java.io.IOException;
import tc.C3380c;

/* JADX INFO: loaded from: classes6.dex */
public final class B0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2425a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2426c;

    public /* synthetic */ B0(int i10, Object obj, Object obj2) {
        this.f2425a = i10;
        this.b = obj;
        this.f2426c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2425a) {
            case 0:
                ((C0843k) this.f2426c).B((C0840i0) this.b, We.s.f9920a);
                break;
            default:
                ((C3380c) this.b).a((IOException) this.f2426c);
                break;
        }
    }
}
