package vf;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import vf.C3551u;

/* JADX INFO: renamed from: vf.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3552v extends Lambda implements InterfaceC2906a<C3551u.a<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3551u<Object> f29593a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3552v(C3551u<Object> c3551u) {
        super(0);
        this.f29593a = c3551u;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final C3551u.a<Object> invoke() {
        return new C3551u.a<>(this.f29593a);
    }
}
