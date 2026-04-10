package rg;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import sg.InterfaceC3354b;

/* JADX INFO: renamed from: rg.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3258e extends Lambda implements InterfaceC2906a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f28006a;
    public final /* synthetic */ InterfaceC3354b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ug.h f28007c;
    public final /* synthetic */ ug.h d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3258e(Z z4, InterfaceC3354b interfaceC3354b, ug.h hVar, ug.h hVar2) {
        super(0);
        this.f28006a = z4;
        this.b = interfaceC3354b;
        this.f28007c = hVar;
        this.d = hVar2;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Boolean invoke() {
        return Boolean.valueOf(C3260g.h(this.f28006a, this.b.i(this.f28007c), this.d));
    }
}
