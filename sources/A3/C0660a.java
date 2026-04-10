package A3;

import S3.g;
import V3.InterfaceC1060b;

/* JADX INFO: renamed from: A3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0660a implements InterfaceC1060b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I.b f633a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f634c;

    @Override // V3.InterfaceC1060b
    public final int J4() {
        return this.b;
    }

    @Override // V3.InterfaceC1060b
    public final boolean N5() {
        return this.f634c;
    }

    @Override // V3.InterfaceC1060b
    public final void Za() {
        this.b = 0;
        this.f634c = false;
    }

    @Override // V3.InterfaceC1060b
    public final void ba(I.b bVar) {
        this.f633a = bVar;
    }

    @Override // V3.InterfaceC1060b
    public final void onASDChange(int i10) {
        if (this.b != i10) {
            this.b = i10;
            I.b bVar = this.f633a;
            if (bVar != null) {
                this.f634c = bVar.a(i10);
            }
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(InterfaceC1060b.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC1060b.class, this);
    }
}
