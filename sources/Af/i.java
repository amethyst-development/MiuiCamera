package Af;

import Af.h;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends Lambda implements InterfaceC2906a<h.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f948a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h hVar) {
        super(0);
        this.f948a = hVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final h.a invoke() {
        h hVar = this.f948a;
        k kVar = hVar.f945f;
        if (kVar == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        h.a aVar = (h.a) kVar.invoke();
        hVar.f945f = null;
        return aVar;
    }
}
