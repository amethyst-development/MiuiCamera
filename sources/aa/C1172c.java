package aa;

import ba.AbstractC1364a;
import ba.InterfaceC1365b;
import ba.f;
import com.android.camera.module.C1552o;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: aa.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1172c implements InterfaceC1365b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1552o f10831a;

    public C1172c(C1552o c1552o) {
        this.f10831a = c1552o;
    }

    @Override // ba.InterfaceC1365b
    public final AbstractC1364a a(f decoderParams) {
        l.f(decoderParams, "decoderParams");
        return new C1171b(new d(this.f10831a, decoderParams));
    }
}
