package Va;

import ba.AbstractC1364a;
import ba.InterfaceC1365b;
import ba.f;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements InterfaceC1365b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ta.d f9034a;

    public c(Ta.d documentManager) {
        l.f(documentManager, "documentManager");
        this.f9034a = documentManager;
    }

    @Override // ba.InterfaceC1365b
    public final AbstractC1364a a(f decoderParams) {
        l.f(decoderParams, "decoderParams");
        return new b(new d(this.f9034a, decoderParams));
    }
}
