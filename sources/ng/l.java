package ng;

import Bf.InterfaceC0752e;
import Df.e;
import Eg.V;
import ag.C1195b;
import bg.C1381f;
import fg.AbstractC2610g;
import java.util.List;
import java.util.Set;
import ng.C3060k;
import rg.C3269p;
import rg.X;
import sg.k;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qg.l f26854a;
    public final Bf.B b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f26855c;
    public final InterfaceC3058i d;
    public final InterfaceC3053d<Cf.c, AbstractC2610g<?>> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bf.H f26856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f26857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f26858h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Jf.a f26859i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f26860j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Iterable<Df.b> f26861k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Bf.D f26862l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C3060k.a f26863m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Df.a f26864n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Df.c f26865o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C1381f f26866p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final sg.k f26867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Df.e f26868r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List<X> f26869s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C3059j f26870t;

    public l(qg.l storageManager, Bf.B moduleDescriptor, InterfaceC3058i interfaceC3058i, InterfaceC3053d interfaceC3053d, Bf.H h10, r rVar, s sVar, Iterable fictitiousClassDescriptorFactories, Bf.D d, Df.a additionalClassPartsProvider, Df.c platformDependentDeclarationFilter, C1381f extensionRegistryLite, sg.l lVar, V v2, List list, int i10) {
        sg.l kotlinTypeChecker;
        m mVar = m.f26871a;
        u uVar = u.f26890a;
        Jf.a aVar = Jf.a.f4080a;
        C3060k.a aVar2 = C3060k.f26853a;
        if ((i10 & 65536) != 0) {
            sg.k.b.getClass();
            kotlinTypeChecker = k.a.b;
        } else {
            kotlinTypeChecker = lVar;
        }
        e.a aVar3 = e.a.f1983a;
        List typeAttributeTranslators = (i10 & 524288) != 0 ? Bg.l.q(C3269p.f28031a) : list;
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        kotlin.jvm.internal.l.f(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.l.f(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        kotlin.jvm.internal.l.f(additionalClassPartsProvider, "additionalClassPartsProvider");
        kotlin.jvm.internal.l.f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.l.f(extensionRegistryLite, "extensionRegistryLite");
        kotlin.jvm.internal.l.f(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.l.f(typeAttributeTranslators, "typeAttributeTranslators");
        this.f26854a = storageManager;
        this.b = moduleDescriptor;
        this.f26855c = mVar;
        this.d = interfaceC3058i;
        this.e = interfaceC3053d;
        this.f26856f = h10;
        this.f26857g = uVar;
        this.f26858h = rVar;
        this.f26859i = aVar;
        this.f26860j = sVar;
        this.f26861k = fictitiousClassDescriptorFactories;
        this.f26862l = d;
        this.f26863m = aVar2;
        this.f26864n = additionalClassPartsProvider;
        this.f26865o = platformDependentDeclarationFilter;
        this.f26866p = extensionRegistryLite;
        this.f26867q = kotlinTypeChecker;
        this.f26868r = aVar3;
        this.f26869s = typeAttributeTranslators;
        this.f26870t = new C3059j(this);
    }

    public final n a(Bf.E descriptor, Xf.c nameResolver, Xf.g gVar, Xf.h hVar, Xf.a metadataVersion, Tf.m mVar) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(metadataVersion, "metadataVersion");
        return new n(this, nameResolver, descriptor, gVar, hVar, metadataVersion, mVar, null, Xe.w.f10168a);
    }

    public final InterfaceC0752e b(C1195b classId) {
        kotlin.jvm.internal.l.f(classId, "classId");
        Set<C1195b> set = C3059j.f26849c;
        return this.f26870t.a(classId, null);
    }
}
