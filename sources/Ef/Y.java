package Ef;

import Bf.e0;
import Ef.Z;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class Y extends Lambda implements InterfaceC2906a<List<? extends e0>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z.a f2323a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Z.a aVar) {
        super(0);
        this.f2323a = aVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final List<? extends e0> invoke() {
        return (List) this.f2323a.f2330l.getValue();
    }
}
