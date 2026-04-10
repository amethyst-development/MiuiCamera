package Ig;

import Eg.G;
import Gg.v;
import Hg.InterfaceC0882e;
import Hg.InterfaceC0883f;
import Xe.u;
import af.C1192i;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f<T> implements k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1191h f3768a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gg.a f3769c;

    public f(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        this.f3768a = interfaceC1191h;
        this.b = i10;
        this.f3769c = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // Ig.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC0882e<T> a(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        InterfaceC1191h interfaceC1191h2 = this.f3768a;
        InterfaceC1191h interfaceC1191hPlus = interfaceC1191h.plus(interfaceC1191h2);
        Gg.a aVar2 = Gg.a.f3157a;
        Gg.a aVar3 = this.f3769c;
        int i11 = this.b;
        if (aVar == aVar2) {
            if (i11 != -3) {
                if (i10 != -3) {
                    if (i11 != -2) {
                        if (i10 == -2) {
                            i10 = i11;
                        } else {
                            i10 += i11;
                            if (i10 < 0) {
                                i10 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
            }
            aVar = aVar3;
        }
        return (kotlin.jvm.internal.l.a(interfaceC1191hPlus, interfaceC1191h2) && i10 == i11 && aVar == aVar3) ? this : c(interfaceC1191hPlus, i10, aVar);
    }

    public abstract Object b(v<? super T> vVar, InterfaceC1188e<? super We.s> interfaceC1188e);

    public abstract f<T> c(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar);

    @Override // Hg.InterfaceC0882e
    public Object collect(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) {
        Object objB = G.b(new d(interfaceC0883f, this, null), interfaceC1188e);
        return objB == EnumC1371a.f11494a ? objB : We.s.f9920a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        C1192i c1192i = C1192i.f10857a;
        InterfaceC1191h interfaceC1191h = this.f3768a;
        if (interfaceC1191h != c1192i) {
            arrayList.add("context=" + interfaceC1191h);
        }
        int i10 = this.b;
        if (i10 != -3) {
            arrayList.add("capacity=" + i10);
        }
        Gg.a aVar = Gg.a.f3157a;
        Gg.a aVar2 = this.f3769c;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return androidx.appcompat.widget.a.h(sb2, u.a0(arrayList, ", ", null, null, null, 62), ']');
    }
}
