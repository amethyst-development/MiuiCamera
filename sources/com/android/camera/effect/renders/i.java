package com.android.camera.effect.renders;

import A.C0644w3;
import android.graphics.Rect;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import f6.InterfaceC2342g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i extends o {
    public T0.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, T0.a> f12993h;

    public i(InterfaceC2342g interfaceC2342g) {
        super(interfaceC2342g);
        this.f12993h = new HashMap<>(1);
    }

    @Override // com.android.camera.effect.renders.o, com.android.camera.effect.renders.n
    public final void deleteBuffer() {
        super.deleteBuffer();
        synchronized (this) {
            try {
                Log.v("PipeRender", "destroyFrameBuffers: count=" + this.f12993h.size());
                for (T0.a aVar : this.f12993h.values()) {
                    T0.c cVar = aVar.f8497a;
                    if (cVar != null) {
                        cVar.d();
                        aVar.f8497a = null;
                    }
                    T0.c cVar2 = aVar.b;
                    if (cVar2 != null) {
                        cVar2.d();
                        aVar.b = null;
                    }
                }
                this.f12993h.clear();
                this.e = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a7 A[SYNTHETIC] */
    @Override // com.android.camera.effect.renders.o, com.android.camera.effect.renders.n
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean draw(Q0.b bVar) {
        int iB;
        boolean z4;
        int i10;
        ArrayList<n> arrayList;
        int i11;
        boolean z7;
        Q0.g gVar;
        int i12;
        Q0.b bVar2 = bVar;
        if (this.e == null) {
            Log.e("PipeRender", "framebuffer hasn't been initialized", new Object[0]);
            return false;
        }
        Rect rect = new Rect();
        int i13 = bVar2.f7951a;
        if (i13 == 5) {
            Q0.c cVar = (Q0.c) bVar2;
            rect.set(cVar.b);
            iB = cVar.f7952c.b();
            z4 = cVar.d;
        } else if (i13 != 6) {
            if (i13 == 13) {
                Q0.j jVar = (Q0.j) bVar2;
                rect.set(Ec.a.h(jVar.b, jVar.f7963c, 0, 0));
                i12 = jVar.d;
            } else if (i13 != 14) {
                Log.w("PipeRender", C0644w3.i("unsupported target ", i13), new Object[0]);
                z4 = false;
                iB = 0;
            } else {
                Q0.p pVar = (Q0.p) bVar2;
                rect.set(pVar.b);
                i12 = pVar.f7968c;
            }
            iB = i12;
            z4 = false;
        } else {
            Q0.g gVar2 = (Q0.g) bVar2;
            rect.set(gVar2.b);
            iB = gVar2.f7961c;
            z4 = gVar2.d;
        }
        if (rect.isEmpty()) {
            Log.e("PipeRender", String.format(Locale.ENGLISH, "invalid size: " + rect.toShortString(), new Object[0]), new Object[0]);
            return false;
        }
        int i14 = this.f12991f;
        int i15 = this.f12992g;
        ArrayList<n> arrayList2 = this.f13022a;
        if (arrayList2 == null) {
            return true;
        }
        int size = arrayList2.size();
        int i16 = 0;
        Q0.g gVar3 = null;
        while (i16 < size) {
            n nVar = arrayList2.get(i16);
            boolean z10 = i16 < size + (-1);
            U0.b.b("PipeRender", "renders[" + i16 + "]=" + nVar + " start");
            if (z10) {
                b(this.e.b(this.mParentFrameBufferId));
                U0.b.a("PipeRender", "begin bind output buffer");
            }
            if (i16 != 0) {
                i10 = i13;
                arrayList = arrayList2;
                T0.a aVar = this.e;
                int i17 = this.mParentFrameBufferId;
                if (T0.a.a(aVar.f8497a)) {
                    i11 = iB;
                } else {
                    aVar.f8497a.d();
                    f6.j jVar2 = aVar.f8497a.b;
                    i11 = iB;
                    aVar.f8497a = new T0.c(null, jVar2.f22005c, jVar2.d, i17);
                }
                z7 = false;
                nVar.setPreviousFrameBufferInfo(aVar.f8497a.f8500a[0], i14, i15);
                gVar = gVar3;
                if (!z10) {
                    gVar.b.set(rect);
                }
                nVar.draw(gVar);
            } else if (11 == i13 || 13 == i13 || !z10) {
                i10 = i13;
                arrayList = arrayList2;
                nVar.draw(bVar2);
                i11 = iB;
                gVar = gVar3;
                z7 = false;
            } else {
                int i18 = bVar2 instanceof Q0.c ? ((Q0.c) bVar2).f7953f : 0;
                i10 = i13;
                Rect rectG = Ec.a.g(i14, i15);
                Q0.g gVar4 = new Q0.g();
                arrayList = arrayList2;
                Rect rect2 = new Rect();
                gVar4.b = rect2;
                rect2.set(rectG);
                gVar4.f7961c = iB;
                gVar4.f7951a = 6;
                gVar4.d = z4;
                gVar4.e = i18;
                nVar.draw(gVar4);
                gVar3 = gVar4;
                i11 = iB;
                z7 = false;
                if (!z10) {
                    d();
                    U0.b.a("PipeRender", "end bind output buffer");
                    Q0.g gVar5 = new Q0.g(this.e.b(this.mParentFrameBufferId).b.f22004a, Ec.a.g(i14, i15), z4);
                    T0.a aVar2 = this.e;
                    T0.c cVar2 = aVar2.f8497a;
                    aVar2.f8497a = aVar2.b;
                    aVar2.b = cVar2;
                    gVar3 = gVar5;
                }
                i16++;
                bVar2 = bVar;
                i13 = i10;
                arrayList2 = arrayList;
                iB = i11;
            }
            gVar3 = gVar;
            if (!z10) {
            }
            i16++;
            bVar2 = bVar;
            i13 = i10;
            arrayList2 = arrayList;
            iB = i11;
        }
        return true;
    }
}
