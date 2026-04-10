package Of;

import Xe.I;
import ag.C1199f;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends Lambda implements InterfaceC2906a<Set<? extends C1199f>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f6326a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(k kVar) {
        super(0);
        this.f6326a = kVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Set<? extends C1199f> invoke() {
        k kVar = this.f6326a;
        return I.B(kVar.a(), kVar.c());
    }
}
