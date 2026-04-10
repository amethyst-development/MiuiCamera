package com.android.camera.effect.renders;

import A.C0589l2;
import A.S;
import android.text.TextUtils;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f6.C2336a;
import fd.C2589a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class v extends o {
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f13034j;

    public v(P0.h hVar) {
        n nVarF;
        n nVarF2;
        n nVarF3;
        n nVarF4;
        super(hVar);
        int i10 = P0.d.f6479w;
        this.f13032h = i10;
        int i11 = P0.d.f6481y;
        this.f13033i = i11;
        j jVar = new j(hVar);
        jVar.f12996g = new Q0.e();
        jVar.f12997h = new Q0.c();
        jVar.f12999j = new ArrayList<>();
        jVar.f13000k = -1;
        jVar.f13001l = -1;
        jVar.f13003n = false;
        s sVar = new s(hVar);
        jVar.c();
        jVar.a(sVar);
        jVar.f12998i = sVar;
        n nVar = jVar.f13004o;
        if (nVar != null) {
            jVar.a(nVar);
        }
        int i12 = this.f13032h;
        this.f13032h = EffectController.q().k();
        int i13 = this.f13033i;
        this.f13033i = EffectController.q().h();
        boolean z4 = this.f13030f;
        this.f13030f = TextUtils.isEmpty(EffectController.q().f12943l) ? false : !SessionDescription.SUPPORTED_SDP_VERSION.equals(r7.f12943l);
        Log.d("VideoRecorderRender", String.format(Locale.ENGLISH, "effectId: 0x%x->0x%x KaleidoscopeEnabled: %b->%b", Integer.valueOf(i12), Integer.valueOf(this.f13032h), Boolean.valueOf(z4), Boolean.valueOf(this.f13030f)), new Object[0]);
        boolean z7 = this.f13031g;
        boolean z10 = EffectController.q().f12942k;
        this.f13031g = z10;
        int i14 = this.f13032h;
        if (i14 != i12 || i13 != this.f13033i || this.f13030f != z4 || z7 != z10) {
            this.e = false;
            int i15 = this.f13033i;
            boolean z11 = this.f13030f;
            if (i14 != i10) {
                nVarF = ((C2336a) this.mGLCanvas).f21995a.f(i14);
                if (nVarF == null) {
                    EffectController.q().m(this.mGLCanvas, i14);
                    nVarF = ((C2336a) this.mGLCanvas).f21995a.f(i14);
                }
            } else {
                nVarF = null;
            }
            if (i15 != i11) {
                nVarF2 = ((C2336a) this.mGLCanvas).f21995a.f(i15);
                if (nVarF2 == null) {
                    EffectController.q().m(this.mGLCanvas, i15);
                    nVarF2 = ((C2336a) this.mGLCanvas).f21995a.f(i15);
                }
            } else {
                nVarF2 = null;
            }
            if (z11) {
                o oVar = ((C2336a) this.mGLCanvas).f21995a;
                int i16 = P0.d.f6474q;
                nVarF3 = oVar.f(i16);
                if (nVarF3 == null) {
                    EffectController.q().m(this.mGLCanvas, i16);
                    nVarF3 = ((C2336a) this.mGLCanvas).f21995a.f(i16);
                }
                nVarF3.setKaleidoscope(EffectController.q().f12943l);
            } else {
                nVarF3 = null;
            }
            if (z10) {
                o oVar2 = ((C2336a) this.mGLCanvas).f21995a;
                int i17 = P0.d.f6476s;
                nVarF4 = oVar2.f(i17);
                if (nVarF4 == null) {
                    EffectController.q().m(this.mGLCanvas, i17);
                    nVarF4 = ((C2336a) this.mGLCanvas).f21995a.f(i17);
                }
            } else {
                nVarF4 = null;
            }
            i iVar = this.f13034j;
            if (iVar != null) {
                iVar.c();
            }
            if (nVarF != null) {
                j().a(nVarF);
            }
            if (nVarF2 != null) {
                j().a(nVarF2);
            }
            if (nVarF3 != null) {
                j().a(nVarF3);
            }
            if (nVarF4 != null) {
                j().a(nVarF4);
            }
            i iVar2 = j().f13022a.size() > 0 ? this.f13034j : null;
            jVar.c();
            n nVar2 = jVar.f12998i;
            if (nVar2 != null) {
                jVar.a(nVar2);
            }
            if (iVar2 != null) {
                jVar.a(iVar2);
            }
            jVar.f13004o = iVar2;
        }
        a(jVar);
        a(new C1473b(hVar));
        boolean z12 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.N1()) {
            e0.q qVarF = Z.a.f();
            if (qVarF.B(qVarF.f21573r) == 187) {
                a(new D(this.mGLCanvas));
            }
        }
        a(new C2589a(this.mGLCanvas));
    }

    @Override // com.android.camera.effect.renders.o, com.android.camera.effect.renders.n
    public final void deleteBuffer() {
        i iVar = this.f13034j;
        if (iVar != null) {
            iVar.deleteBuffer();
        }
        super.deleteBuffer();
    }

    @Override // com.android.camera.effect.renders.o, com.android.camera.effect.renders.n
    public final void destroy() {
        i iVar = this.f13034j;
        if (iVar != null) {
            iVar.destroy();
        }
        super.destroy();
    }

    @Override // com.android.camera.effect.renders.o, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        int i10 = bVar.f7951a;
        if (i10 != 4 && i10 != 5 && i10 != 8 && i10 != 11 && i10 != 13) {
            Log.e("VideoRecorderRender", "unsupported target " + bVar.f7951a, new Object[0]);
            return false;
        }
        if (!this.e) {
            this.e = true;
            setViewportSize(this.mViewportWidth, this.mViewportHeight);
            setPreviewSize(this.mPreviewWidth, this.mPreviewHeight);
            i iVar = this.f13034j;
            if (iVar != null) {
                int i11 = this.mPreviewWidth;
                int i12 = this.mPreviewHeight;
                if (iVar.f12991f != i11 || iVar.f12992g != i12) {
                    Log.v("PipeRender", "setFrameBufferSize w:" + i11 + ",h:" + i12);
                    iVar.f12991f = i11;
                    iVar.f12992g = i12;
                    String strF = S.f(i11, "x", i12);
                    HashMap<String, T0.a> map = iVar.f12993h;
                    T0.a aVar = map.get(strF);
                    if (aVar == null) {
                        int i13 = iVar.mParentFrameBufferId;
                        aVar = new T0.a();
                        aVar.f8497a = new T0.c(null, i11, i12, i13);
                        aVar.b = new T0.c(null, i11, i12, i13);
                        StringBuilder sbB = C0589l2.b(i11, i12, "init@2: w=", " h=", " parentFbo=");
                        sbB.append(i13);
                        Log.d("DoubleBuffer", sbB.toString(), new Object[0]);
                        map.put(strF, aVar);
                        Log.v("PipeRender", "reInitFrameBuffers: bufferKey=" + strF);
                    }
                    iVar.e = aVar;
                }
            }
        }
        synchronized (this) {
            super.draw(bVar);
        }
        return true;
    }

    public final i j() {
        i iVar = this.f13034j;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this.mGLCanvas);
        this.f13034j = iVar2;
        return iVar2;
    }
}
