package L0;

import A.C0581k;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import f6.AbstractC2337b;
import f6.C2336a;
import f6.C2341f;
import f6.InterfaceC2342g;
import java.util.function.Consumer;
import java.util.function.Predicate;
import o5.C3093i;
import s0.C3294f;

/* JADX INFO: renamed from: L0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0912d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4574a;
    public final /* synthetic */ InterfaceC2342g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4575c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C0912d(Object obj, Object obj2, InterfaceC2342g interfaceC2342g, int i10) {
        this.f4574a = i10;
        this.f4575c = obj;
        this.d = obj2;
        this.b = interfaceC2342g;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x022b  */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        float f10;
        float[] fArr;
        int i10;
        f6.j jVar;
        boolean zBooleanValue;
        switch (this.f4574a) {
            case 0:
                String str = (String) obj;
                C0914f c0914f = (C0914f) this.f4575c;
                c0914f.getClass();
                F f11 = (F) this.d;
                AbstractC2337b abstractC2337bC = f11.c(str);
                if (abstractC2337bC == null) {
                    Log.e("CameraItem", A.Q.e("drawLabel: tex ", str, "is null"), new Object[0]);
                    return;
                }
                InterfaceC2342g interfaceC2342g = this.b;
                C2336a c2336a = (C2336a) interfaceC2342g;
                c2336a.f21996c.d();
                C3093i c3093i = c0914f.f4592p;
                if (c3093i == null) {
                    f10 = c0914f.f4591o;
                } else if (c3093i.b()) {
                    float f12 = c0914f.f4590n;
                    c0914f.f4591o = f12;
                    c0914f.f4592p = null;
                    f10 = f12;
                } else {
                    float fA = c0914f.f4592p.a();
                    f10 = (c0914f.f4590n * fA) + ((1.0f - fA) * c0914f.f4591o);
                }
                float f13 = f10 * c0914f.f4585i;
                P0.g gVar = c2336a.f21996c;
                gVar.f6492g = f13;
                synchronized (f11) {
                    fArr = f11.f4502a;
                }
                System.arraycopy(fArr, 0, gVar.e, 0, 16);
                Rect rect = new Rect(c0914f.t().b);
                synchronized (f11) {
                    i10 = f11.f4503c;
                }
                if (i10 == 0) {
                    rect.left = C3294f.b(10.91f) + rect.left;
                    rect.top = (rect.bottom - C3294f.b(4.36f)) - abstractC2337bC.a();
                    rect.right = abstractC2337bC.d() + rect.left;
                    rect.bottom = abstractC2337bC.a() + rect.top;
                    interfaceC2342g.b(new Q0.c(abstractC2337bC, rect));
                } else if (i10 == 90) {
                    rect.left = C3294f.b(7.27f) + rect.left;
                    rect.top = (rect.bottom - C3294f.b(7.27f)) - abstractC2337bC.d();
                    rect.right = abstractC2337bC.a() + rect.left;
                    rect.bottom = abstractC2337bC.d() + rect.top;
                    interfaceC2342g.b(new Q0.c(abstractC2337bC, rect));
                } else if (i10 != 180) {
                    if (i10 == 270) {
                    }
                }
                gVar.c();
                return;
            default:
                X x2 = (X) this.f4575c;
                EnumC0933z enumC0933z = (EnumC0933z) this.d;
                InterfaceC2342g interfaceC2342g2 = this.b;
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                x2.getClass();
                Log.d("RenderManager", "updateBlurTex: E " + enumC0933z, new Object[0]);
                int iOrdinal = enumC0933z.ordinal();
                F f14 = x2.f4543q;
                if (iOrdinal == 0) {
                    jVar = (f6.j) f14.b("f_b");
                } else if (iOrdinal == 1) {
                    jVar = (f6.j) f14.b("b_b");
                } else {
                    if (iOrdinal != 2) {
                        throw new UnsupportedOperationException("param error: " + enumC0933z);
                    }
                    jVar = (f6.j) f14.b("r_b");
                }
                final Q0.e eVar = (Q0.e) interfaceC0915g.t();
                synchronized (x2.f4537k) {
                    zBooleanValue = ((Boolean) x2.f4536j.stream().filter(new Predicate() { // from class: L0.S
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            return ((Y) obj2).d().b() == eVar.d.b();
                        }
                    }).findFirst().map(new C0581k(5)).orElse(Boolean.FALSE)).booleanValue();
                    break;
                }
                if (!zBooleanValue || jVar == null) {
                    return;
                }
                Q0.e eVar2 = (Q0.e) interfaceC0915g.t();
                EnumC0933z enumC0933zC = interfaceC0915g.c();
                int i11 = d0.f4576a;
                int i12 = jVar.f22005c;
                int i13 = jVar.d;
                T0.b bVar = new T0.b(interfaceC2342g2, jVar);
                ((C2336a) interfaceC2342g2).b.b(bVar);
                C2341f c2341f = eVar2.d;
                float[] fArr2 = new float[16];
                Matrix.setIdentityM(fArr2, 0);
                d0.j(enumC0933zC, fArr2);
                interfaceC2342g2.b(new Q0.e(c2341f, fArr2, new Rect(0, 0, i12, i13)));
                GLES20.glFinish();
                C2336a c2336a2 = (C2336a) interfaceC2342g2;
                c2336a2.b.d();
                bVar.d = null;
                int[] iArr = (int[]) bVar.b;
                MIGL.glDeleteFramebuffers(iArr, "FrameBuffer");
                MIGLUtil.resetArray(iArr);
                bVar.f8499c = null;
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = jVar.f22005c;
                    int i16 = jVar.d;
                    T0.b bVar2 = new T0.b(interfaceC2342g2, jVar);
                    EffectController.q().m(interfaceC2342g2, P0.d.f6467j);
                    interfaceC2342g2.c();
                    c2336a2.b.b(bVar2);
                    Q0.d dVar = new Q0.d(jVar, new Rect(0, 0, i15, i16));
                    dVar.f7951a = 10;
                    interfaceC2342g2.b(dVar);
                    GLES20.glFinish();
                    c2336a2.b.d();
                    bVar2.d = null;
                    int[] iArr2 = (int[]) bVar2.b;
                    MIGL.glDeleteFramebuffers(iArr2, "FrameBuffer");
                    MIGLUtil.resetArray(iArr2);
                    bVar2.f8499c = null;
                }
                Log.d("DualVideoUtil", A.W.a(jCurrentTimeMillis, "ms", new StringBuilder("blur tex  cost time = ")), new Object[0]);
                Log.d("RenderManager", "updateBlurTex: " + enumC0933z, new Object[0]);
                return;
        }
    }
}
