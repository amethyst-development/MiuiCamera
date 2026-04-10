package vf;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import vf.C3511C;

/* JADX INFO: renamed from: vf.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3512D extends Lambda implements InterfaceC2906a<C3511C.a<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3511C<Object> f29456a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3512D(C3511C<Object> c3511c) {
        super(0);
        this.f29456a = c3511c;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final C3511C.a<Object> invoke() {
        return new C3511C.a<>(this.f29456a);
    }
}
