package Fg;

import Eg.C0843k;
import We.s;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0843k f2953a;
    public final /* synthetic */ f b;

    public e(C0843k c0843k, f fVar) {
        this.f2953a = c0843k;
        this.b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2953a.B(this.b, s.f9920a);
    }
}
