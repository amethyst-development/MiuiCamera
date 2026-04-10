package Kf;

import Bf.InterfaceC0749b;
import Bf.T;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Kf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0905f extends Lambda implements lf.l<InterfaceC0749b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T f4453a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0905f(T t10) {
        super(1);
        this.f4453a = t10;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(InterfaceC0749b interfaceC0749b) {
        InterfaceC0749b it = interfaceC0749b;
        kotlin.jvm.internal.l.f(it, "it");
        return Boolean.valueOf(H.f4432i.containsKey(Tf.u.b(this.f4453a)));
    }
}
