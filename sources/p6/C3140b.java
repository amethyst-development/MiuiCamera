package p6;

import h.C2661c;
import h.InterfaceC2662d;
import i.C2735l;

/* JADX INFO: renamed from: p6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3140b implements InterfaceC3139a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27459a;
    public final long b;

    public C3140b(long j10, int i10) {
        this.f27459a = i10;
        this.b = j10;
    }

    @Override // p6.InterfaceC3139a
    public final void a(InterfaceC2662d interfaceC2662d) throws C2661c {
        C2735l c2735l = (C2735l) interfaceC2662d;
        c2735l.o("http://ns.google.com/photos/1.0/camera/", "MicroVideoVersion", new Integer(1));
        c2735l.o("http://ns.google.com/photos/1.0/camera/", "MicroVideo", new Integer(1));
        c2735l.o("http://ns.google.com/photos/1.0/camera/", "MicroVideoOffset", new Integer(this.f27459a));
        c2735l.o("http://ns.google.com/photos/1.0/camera/", "MicroVideoPresentationTimestampUs", new Long(this.b));
    }
}
