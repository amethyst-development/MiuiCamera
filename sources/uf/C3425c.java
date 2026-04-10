package uf;

import Bf.T;
import Vf.h;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import lf.p;
import ng.w;
import sf.InterfaceC3334f;

/* JADX INFO: renamed from: uf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C3425c extends j implements p<w, h, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3425c f28837a = new C3425c(2);

    @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
    public final String getName() {
        return "loadFunction";
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3334f getOwner() {
        return D.f23411a.b(w.class);
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final String getSignature() {
        return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final T mo1invoke(w wVar, h hVar) {
        w p02 = wVar;
        h p12 = hVar;
        l.f(p02, "p0");
        l.f(p12, "p1");
        return p02.e(p12);
    }
}
