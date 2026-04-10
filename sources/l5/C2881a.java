package l5;

import w6.C3587b;
import w6.C3588c;
import w6.InterfaceC3589d;

/* JADX INFO: renamed from: l5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2881a implements InterfaceC3589d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f23652a;
    public final /* synthetic */ C2882b b;

    public C2881a(C2882b c2882b, float f10) {
        this.b = c2882b;
        this.f23652a = f10;
    }

    @Override // w6.InterfaceC3589d
    public final void a(C3587b c3587b) {
        C2882b c2882b = this.b;
        if (c2882b.f23673u) {
            c2882b.f23673u = false;
            c3587b.f29833a = new C3588c(170.0d, 15.0d);
            c3587b.b(this.f23652a);
        }
    }

    @Override // w6.InterfaceC3589d
    public final void b(C3587b c3587b) {
        float f10 = (float) c3587b.f29834c.f29840a;
        C2882b c2882b = this.b;
        c2882b.d.f22354m = f10;
        c2882b.invalidateSelf();
    }
}
