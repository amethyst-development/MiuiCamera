package Af;

import Af.h;
import Ef.I;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends Lambda implements InterfaceC2906a<h.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f950a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(I i10) {
        super(0);
        this.f950a = i10;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final h.a invoke() {
        return new h.a(this.f950a);
    }
}
