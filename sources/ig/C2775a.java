package ig;

import Bf.InterfaceC0752e;
import Nf.g;
import Of.e;
import Xe.q;
import Xe.w;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: ig.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2775a implements InterfaceC2778d {
    @Override // ig.InterfaceC2778d
    public final ArrayList a(g _context_receiver_0, InterfaceC0752e thisDescriptor) {
        l.f(_context_receiver_0, "_context_receiver_0");
        l.f(thisDescriptor, "thisDescriptor");
        w wVar = w.f10168a;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            q.H(arrayList, ((InterfaceC2778d) it.next()).a(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // ig.InterfaceC2778d
    public final void b(g _context_receiver_0, InterfaceC0752e thisDescriptor, C1199f name, Ye.b bVar) {
        l.f(_context_receiver_0, "_context_receiver_0");
        l.f(thisDescriptor, "thisDescriptor");
        l.f(name, "name");
        Iterator<E> it = w.f10168a.iterator();
        while (it.hasNext()) {
            ((InterfaceC2778d) it.next()).b(_context_receiver_0, thisDescriptor, name, bVar);
        }
    }

    @Override // ig.InterfaceC2778d
    public final ArrayList c(g _context_receiver_0, InterfaceC0752e thisDescriptor) {
        l.f(_context_receiver_0, "_context_receiver_0");
        l.f(thisDescriptor, "thisDescriptor");
        w wVar = w.f10168a;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            q.H(arrayList, ((InterfaceC2778d) it.next()).c(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // ig.InterfaceC2778d
    public final void d(g _context_receiver_0, InterfaceC0752e thisDescriptor, ArrayList arrayList) {
        l.f(_context_receiver_0, "_context_receiver_0");
        l.f(thisDescriptor, "thisDescriptor");
        Iterator<E> it = w.f10168a.iterator();
        while (it.hasNext()) {
            ((InterfaceC2778d) it.next()).d(_context_receiver_0, thisDescriptor, arrayList);
        }
    }

    @Override // ig.InterfaceC2778d
    public final ArrayList e(g _context_receiver_0, e thisDescriptor) {
        l.f(_context_receiver_0, "_context_receiver_0");
        l.f(thisDescriptor, "thisDescriptor");
        w wVar = w.f10168a;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            q.H(arrayList, ((InterfaceC2778d) it.next()).e(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // ig.InterfaceC2778d
    public final void f(g _context_receiver_0, e thisDescriptor, C1199f name, ArrayList arrayList) {
        l.f(_context_receiver_0, "_context_receiver_0");
        l.f(thisDescriptor, "thisDescriptor");
        l.f(name, "name");
        Iterator<E> it = w.f10168a.iterator();
        while (it.hasNext()) {
            ((InterfaceC2778d) it.next()).f(_context_receiver_0, thisDescriptor, name, arrayList);
        }
    }

    @Override // ig.InterfaceC2778d
    public final void g(g _context_receiver_0, InterfaceC0752e thisDescriptor, C1199f name, ArrayList arrayList) {
        l.f(_context_receiver_0, "_context_receiver_0");
        l.f(thisDescriptor, "thisDescriptor");
        l.f(name, "name");
        Iterator<E> it = w.f10168a.iterator();
        while (it.hasNext()) {
            ((InterfaceC2778d) it.next()).g(_context_receiver_0, thisDescriptor, name, arrayList);
        }
    }
}
