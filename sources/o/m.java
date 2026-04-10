package o;

import A.C0542c0;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import m.C2938j;
import p.AbstractC3123a;
import p.C3125c;
import r.C3203e;
import t.r;

/* JADX INFO: loaded from: classes.dex */
public final class m implements l, AbstractC3123a.InterfaceC0375a, j {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2938j f27015c;
    public final int d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3125c f27016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC3123a<?, PointF> f27017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3125c f27018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final C3125c f27019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3125c f27020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final C3125c f27021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C3125c f27022l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f27024n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f27014a = new Path();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h2.i f27023m = new h2.i();

    public m(C2938j c2938j, u.b bVar, t.j jVar) {
        this.f27015c = c2938j;
        this.b = jVar.f28408a;
        int i10 = jVar.b;
        this.d = i10;
        this.e = jVar.f28414j;
        AbstractC3123a<?, ?> abstractC3123aA = jVar.f28409c.a();
        this.f27016f = (C3125c) abstractC3123aA;
        AbstractC3123a<PointF, PointF> abstractC3123aA2 = jVar.d.a();
        this.f27017g = abstractC3123aA2;
        AbstractC3123a<?, ?> abstractC3123aA3 = jVar.e.a();
        this.f27018h = (C3125c) abstractC3123aA3;
        AbstractC3123a<?, ?> abstractC3123aA4 = jVar.f28411g.a();
        this.f27020j = (C3125c) abstractC3123aA4;
        AbstractC3123a<?, ?> abstractC3123aA5 = jVar.f28413i.a();
        this.f27022l = (C3125c) abstractC3123aA5;
        if (i10 == 1) {
            this.f27019i = (C3125c) jVar.f28410f.a();
            this.f27021k = (C3125c) jVar.f28412h.a();
        } else {
            this.f27019i = null;
            this.f27021k = null;
        }
        bVar.b(abstractC3123aA);
        bVar.b(abstractC3123aA2);
        bVar.b(abstractC3123aA3);
        bVar.b(abstractC3123aA4);
        bVar.b(abstractC3123aA5);
        if (i10 == 1) {
            bVar.b(this.f27019i);
            bVar.b(this.f27021k);
        }
        abstractC3123aA.a(this);
        abstractC3123aA2.a(this);
        abstractC3123aA3.a(this);
        abstractC3123aA4.a(this);
        abstractC3123aA5.a(this);
        if (i10 == 1) {
            this.f27019i.a(this);
            this.f27021k.a(this);
        }
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.f27024n = false;
        this.f27015c.invalidateSelf();
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList.get(i10);
            if (interfaceC3066b instanceof r) {
                r rVar = (r) interfaceC3066b;
                if (rVar.f27048c == r.a.f28439a) {
                    ((ArrayList) this.f27023m.f22313a).add(rVar);
                    rVar.b(this);
                }
            }
            i10++;
        }
    }

    @Override // r.InterfaceC3204f
    public final void f(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        y.f.e(c3203e, i10, arrayList, c3203e2, this);
    }

    @Override // r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        C3125c c3125c;
        C3125c c3125c2;
        if (t10 == m.p.f23976o) {
            this.f27016f.j(cVar);
            return;
        }
        if (t10 == m.p.f23977p) {
            this.f27018h.j(cVar);
            return;
        }
        if (t10 == m.p.f23967f) {
            this.f27017g.j(cVar);
            return;
        }
        if (t10 == m.p.f23978q && (c3125c2 = this.f27019i) != null) {
            c3125c2.j(cVar);
            return;
        }
        if (t10 == m.p.f23979r) {
            this.f27020j.j(cVar);
            return;
        }
        if (t10 == m.p.f23980s && (c3125c = this.f27021k) != null) {
            c3125c.j(cVar);
        } else if (t10 == m.p.f23981t) {
            this.f27022l.j(cVar);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        return this.b;
    }

    @Override // o.l
    public final Path getPath() {
        float f10;
        double d;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        m mVar;
        AbstractC3123a<?, PointF> abstractC3123a;
        float f22;
        double d10;
        double d11;
        m mVar2 = this;
        boolean z4 = mVar2.f27024n;
        Path path = mVar2.f27014a;
        if (z4) {
            return path;
        }
        path.reset();
        if (mVar2.e) {
            mVar2.f27024n = true;
            return path;
        }
        int iA = t.i.a(mVar2.d);
        AbstractC3123a<?, PointF> abstractC3123a2 = mVar2.f27017g;
        C3125c c3125c = mVar2.f27020j;
        C3125c c3125c2 = mVar2.f27022l;
        C3125c c3125c3 = mVar2.f27018h;
        C3125c c3125c4 = mVar2.f27016f;
        if (iA == 0) {
            float fFloatValue = c3125c4.f().floatValue();
            double radians = Math.toRadians((c3125c3 != null ? c3125c3.f().floatValue() : 0.0d) - 90.0d);
            double d12 = fFloatValue;
            float f23 = (float) (6.283185307179586d / d12);
            float f24 = f23 / 2.0f;
            float f25 = fFloatValue - ((int) fFloatValue);
            if (f25 != 0.0f) {
                radians += (double) ((1.0f - f25) * f24);
            }
            float fFloatValue2 = c3125c.f().floatValue();
            m mVar3 = this;
            float fFloatValue3 = mVar3.f27019i.f().floatValue();
            C3125c c3125c5 = mVar3.f27021k;
            float fFloatValue4 = c3125c5 != null ? c3125c5.f().floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = c3125c2 != null ? c3125c2.f().floatValue() / 100.0f : 0.0f;
            if (f25 != 0.0f) {
                float fD = C0542c0.d(fFloatValue2, fFloatValue3, f25, fFloatValue3);
                double d13 = fD;
                float fCos = (float) (Math.cos(radians) * d13);
                float fSin = (float) (d13 * Math.sin(radians));
                path.moveTo(fCos, fSin);
                d = radians + ((double) ((f23 * f25) / 2.0f));
                f12 = fCos;
                f13 = fD;
                f11 = fSin;
                f10 = f24;
            } else {
                double d14 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d14);
                float fSin2 = (float) (d14 * Math.sin(radians));
                path.moveTo(fCos2, fSin2);
                f10 = f24;
                d = radians + ((double) f10);
                f11 = fSin2;
                f12 = fCos2;
                f13 = 0.0f;
            }
            double dCeil = Math.ceil(d12) * 2.0d;
            double d15 = d;
            float f26 = fFloatValue3;
            int i10 = 0;
            boolean z7 = false;
            while (true) {
                double d16 = i10;
                if (d16 >= dCeil) {
                    break;
                }
                float f27 = z7 ? fFloatValue2 : f26;
                float f28 = (f13 == 0.0f || d16 != dCeil - 2.0d) ? f10 : (f23 * f25) / 2.0f;
                if (f13 == 0.0f || d16 != dCeil - 1.0d) {
                    f14 = f28;
                    f15 = f27;
                    f16 = fFloatValue2;
                } else {
                    f14 = f28;
                    f16 = fFloatValue2;
                    f15 = f13;
                }
                double d17 = f15;
                float f29 = f23;
                float f30 = f13;
                float fCos3 = (float) (Math.cos(d15) * d17);
                float fSin3 = (float) (d17 * Math.sin(d15));
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    path.lineTo(fCos3, fSin3);
                    f17 = fSin3;
                    f18 = f10;
                    f20 = f26;
                    f19 = f14;
                    f21 = f25;
                    mVar = this;
                } else {
                    float f31 = f11;
                    double dAtan2 = (float) (Math.atan2(f11, f12) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    f17 = fSin3;
                    f18 = f10;
                    double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan22);
                    float fSin5 = (float) Math.sin(dAtan22);
                    float f32 = z7 ? fFloatValue4 : fFloatValue5;
                    float f33 = z7 ? fFloatValue5 : fFloatValue4;
                    float f34 = (z7 ? f26 : f16) * f32 * 0.47829f;
                    float f35 = fCos4 * f34;
                    float f36 = f34 * fSin4;
                    float f37 = (z7 ? f16 : f26) * f33 * 0.47829f;
                    float f38 = fCos5 * f37;
                    float f39 = f37 * fSin5;
                    if (f25 != 0.0f) {
                        if (i10 == 0) {
                            f35 *= f25;
                            f36 *= f25;
                        } else if (d16 == dCeil - 1.0d) {
                            f38 *= f25;
                            f39 *= f25;
                        }
                    }
                    f19 = f14;
                    f20 = f26;
                    f21 = f25;
                    mVar = this;
                    path.cubicTo(f12 - f35, f31 - f36, f38 + fCos3, f17 + f39, fCos3, f17);
                }
                d15 += (double) f19;
                z7 = !z7;
                i10++;
                mVar3 = mVar;
                f12 = fCos3;
                f25 = f21;
                fFloatValue2 = f16;
                f23 = f29;
                f10 = f18;
                f11 = f17;
                f26 = f20;
                f13 = f30;
            }
            mVar2 = mVar3;
            PointF pointFF = abstractC3123a2.f();
            path.offset(pointFF.x, pointFF.y);
            path.close();
        } else if (iA == 1) {
            int iFloor = (int) Math.floor(c3125c4.f().floatValue());
            if (c3125c3 == null) {
                abstractC3123a = abstractC3123a2;
            } else {
                abstractC3123a = abstractC3123a2;
                dFloatValue = c3125c3.f().floatValue();
            }
            double radians2 = Math.toRadians(dFloatValue - 90.0d);
            double d18 = iFloor;
            float fFloatValue6 = c3125c2.f().floatValue() / 100.0f;
            float fFloatValue7 = c3125c.f().floatValue();
            double d19 = fFloatValue7;
            float fCos6 = (float) (Math.cos(radians2) * d19);
            float fSin6 = (float) (Math.sin(radians2) * d19);
            path.moveTo(fCos6, fSin6);
            double d20 = (float) (6.283185307179586d / d18);
            double d21 = radians2 + d20;
            double dCeil2 = Math.ceil(d18);
            int i11 = 0;
            while (i11 < dCeil2) {
                float fCos7 = (float) (Math.cos(d21) * d19);
                int i12 = i11;
                float fSin7 = (float) (Math.sin(d21) * d19);
                if (fFloatValue6 != 0.0f) {
                    double d22 = d19;
                    double dAtan23 = (float) (Math.atan2(fSin6, fCos6) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan23);
                    float fSin8 = (float) Math.sin(dAtan23);
                    d10 = d21;
                    double dAtan24 = (float) (Math.atan2(fSin7, fCos7) - 1.5707963267948966d);
                    float f40 = fFloatValue7 * fFloatValue6 * 0.25f;
                    d11 = d22;
                    f22 = fFloatValue7;
                    path.cubicTo(fCos6 - (fCos8 * f40), fSin6 - (fSin8 * f40), fCos7 + (((float) Math.cos(dAtan24)) * f40), (f40 * ((float) Math.sin(dAtan24))) + fSin7, fCos7, fSin7);
                } else {
                    f22 = fFloatValue7;
                    d10 = d21;
                    d11 = d19;
                    path.lineTo(fCos7, fSin7);
                }
                fSin6 = fSin7;
                fFloatValue7 = f22;
                i11 = i12 + 1;
                d19 = d11;
                d21 = d10 + d20;
                fCos6 = fCos7;
            }
            PointF pointFF2 = abstractC3123a.f();
            path.offset(pointFF2.x, pointFF2.y);
            path.close();
            mVar2 = this;
        }
        path.close();
        mVar2.f27023m.c(path);
        mVar2.f27024n = true;
        return path;
    }
}
