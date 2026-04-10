package o3;

import A.A1;
import A.C0589l2;
import A.T1;
import A3.C0;
import L0.C0919k;
import L0.C0928u;
import S3.g;
import V3.InterfaceC1065d0;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.A0;
import com.android.camera2.compat.theme.custom.mm.top.G0;
import d6.C2203A;
import h2.C2674a;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements InterfaceC1065d0, Consumer<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27086a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27087c;
    public ObservableEmitter<o> d;
    public Disposable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h2.i f27088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3080c f27089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T1 f27090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3083f f27091i;

    @Override // V3.InterfaceC1065d0
    public final void B3(boolean z4) {
        h2.i iVar;
        if (!z4 || (iVar = this.f27088f) == null) {
            return;
        }
        Iterator it = ((ArrayList) iVar.f22313a).iterator();
        while (it.hasNext()) {
            ((r) it.next()).reset();
        }
    }

    @Override // V3.InterfaceC1065d0
    public final void Bd(o oVar) {
        Disposable disposable = this.e;
        if (disposable == null || disposable.isDisposed()) {
            Log.w("FeatureUIManager", "loadDynamicUI fail.", new Object[0]);
        } else if (oVar.e) {
            accept(oVar);
        } else {
            this.d.onNext(oVar);
        }
    }

    @Override // V3.InterfaceC1065d0
    public final boolean C5(int i10) {
        C3083f c3083f = this.f27091i;
        Object objOrElse = Optional.ofNullable(c3083f.d.get()).map(new K4.t(new G0(i10, c3083f, 2), 3)).orElse(2);
        kotlin.jvm.internal.l.e(objOrElse, "orElse(...)");
        return (((Number) objOrElse).intValue() & 8) == 8;
    }

    @Override // V3.InterfaceC1065d0
    public final int D4(int i10) {
        return ((C2674a) this.f27089g.f27056f).a(i10);
    }

    @Override // V3.InterfaceC1065d0
    public final boolean F3() {
        if (this.b) {
            return this.f27087c;
        }
        return true;
    }

    @Override // V3.InterfaceC1065d0
    public final void H2(int i10, int i11, int i12) {
        o oVar = new o();
        oVar.c(i10, i11, i12);
        oVar.f27103c = new x();
        Bd(oVar);
    }

    @Override // V3.InterfaceC1065d0
    public final boolean M8(int i10, int i11) {
        C3083f c3083f = this.f27091i;
        Object objOrElse = Optional.ofNullable(c3083f.d.get()).map(new M5.b(new A0(c3083f, i10, 3), 5)).orElse(2);
        kotlin.jvm.internal.l.e(objOrElse, "orElse(...)");
        return (((Number) objOrElse).intValue() & i11) == i11;
    }

    @Override // V3.InterfaceC1065d0
    public final void U3(int i10, int i11, int i12) {
        o oVarD = C0589l2.d(i10, i11, i12);
        oVarD.f27103c = new x();
        Bd(oVarD);
    }

    @Override // V3.InterfaceC1065d0
    public final boolean Wb(int i10, int i11) {
        C3080c c3080c = this.f27089g;
        if (i10 == -1) {
            Log.e(c3080c.f27054a, "containerType is unspecified ", new Object[0]);
            return false;
        }
        List<Integer> listB = c3080c.b(i10);
        if (listB.isEmpty()) {
            return false;
        }
        return listB.contains(Integer.valueOf(i11));
    }

    @Override // V3.InterfaceC1065d0
    public final void h5(int i10) {
        C3080c c3080c = this.f27089g;
        synchronized (c3080c) {
            List<T.c> list = c3080c.f27055c.f27070c.get(7);
            list.clear();
            list.add(new T.c(i10));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: accept(Ljava/lang/Object;)V */
    @Override // io.reactivex.functions.Consumer
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void accept(o oVar) {
        Sc.f fVar = new Sc.f(this, 6);
        AbstractC3082e abstractC3082e = oVar.f27103c;
        ArrayList<C3084g> arrayListC = abstractC3082e != null ? abstractC3082e.c(oVar, fVar) : new ArrayList(0);
        if (arrayListC.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(arrayListC.size());
        for (C3084g c3084g : arrayListC) {
            if (c3084g.f27071i.i()) {
                arrayList.add(c3084g);
            }
        }
        Log.v("FeatureUIManager", "loadDynamic opts src: " + arrayListC + ", dst : " + arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        C3080c c3080c = this.f27089g;
        Runnable runnable = oVar.d;
        c3080c.getClass();
        Log.v(c3080c.f27054a, "loadDynamic opts " + arrayList);
        c3080c.c((List) arrayList.stream().map(new C0919k(c3080c, 5)).collect(Collectors.toCollection(new C2203A(9))), new A1(12, c3080c, runnable));
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(InterfaceC1065d0.class, this);
    }

    @Override // V3.InterfaceC1065d0
    public final List<Integer> u0(int i10) {
        List<T.c> list = this.f27091i.f27070c.get(i10);
        return list == null ? new ArrayList() : (List) list.stream().map(new C0(26)).filter(new C0928u(4)).collect(Collectors.toList());
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC1065d0.class, this);
    }

    @Override // V3.InterfaceC1065d0
    public final int y5(int i10) {
        HashMap map = h.f27072a;
        Integer num = (Integer) new HashMap(h.b).get(Integer.valueOf(i10));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
