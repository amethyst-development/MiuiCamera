package dg;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.Y;
import ag.C1199f;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kg.l;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: dg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2246b extends Cc.b {
    public static final void d(InterfaceC0752e interfaceC0752e, LinkedHashSet<InterfaceC0752e> linkedHashSet, kg.i iVar, boolean z4) {
        for (InterfaceC0758k interfaceC0758k : l.a.a(iVar, kg.d.f23356o, 2)) {
            if (interfaceC0758k instanceof InterfaceC0752e) {
                InterfaceC0752e interfaceC0752eH = (InterfaceC0752e) interfaceC0758k;
                if (interfaceC0752eH.m0()) {
                    C1199f name = interfaceC0752eH.getName();
                    kotlin.jvm.internal.l.e(name, "descriptor.name");
                    InterfaceC0755h interfaceC0755hE = iVar.e(name, Jf.b.d);
                    interfaceC0752eH = interfaceC0755hE instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hE : interfaceC0755hE instanceof Y ? ((Y) interfaceC0755hE).h() : null;
                }
                if (interfaceC0752eH == null) {
                    continue;
                } else {
                    if (interfaceC0752e == null) {
                        i.a(27);
                        throw null;
                    }
                    int i10 = i.f21526a;
                    Iterator<AbstractC3250C> it = interfaceC0752eH.i().g().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (i.p(it.next(), interfaceC0752e.a())) {
                                linkedHashSet.add(interfaceC0752eH);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (z4) {
                        kg.i iVarB = interfaceC0752eH.B();
                        kotlin.jvm.internal.l.e(iVarB, "refinedDescriptor.unsubstitutedInnerClassesScope");
                        d(interfaceC0752e, linkedHashSet, iVarB, z4);
                    }
                }
            }
        }
    }
}
