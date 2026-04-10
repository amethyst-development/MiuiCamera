package vf;

import Hf.C0873d;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: vf.L, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3520L extends Lambda implements InterfaceC2906a<List<? extends Type>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3521M f29488a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3520L(C3521M c3521m) {
        super(0);
        this.f29488a = c3521m;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final List<? extends Type> invoke() {
        Type typeC = this.f29488a.c();
        kotlin.jvm.internal.l.c(typeC);
        return C0873d.c(typeC);
    }
}
