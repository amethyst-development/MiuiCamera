package vf;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import vf.C3554x;

/* JADX INFO: renamed from: vf.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3555y extends Lambda implements InterfaceC2906a<C3554x.a<Object, Object, Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3554x<Object, Object, Object> f29599a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3555y(C3554x<Object, Object, Object> c3554x) {
        super(0);
        this.f29599a = c3554x;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final C3554x.a<Object, Object, Object> invoke() {
        return new C3554x.a<>(this.f29599a);
    }
}
