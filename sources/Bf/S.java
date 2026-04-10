package Bf;

import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class S extends Lambda implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1201a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(Object obj, int i10) {
        super(0);
        this.f1201a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, lf.l] */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f1201a) {
            case 0:
                Q q10 = (Q) this.b;
                return (kg.i) q10.b.invoke(q10.f1200c);
            default:
                return (ArrayList) this.b;
        }
    }
}
