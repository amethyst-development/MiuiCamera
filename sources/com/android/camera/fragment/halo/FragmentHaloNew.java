package com.android.camera.fragment.halo;

import A.C0542c0;
import Y.a;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogC;
import com.android.camera.ui.FlashHaloView;
import f0.u0;
import k3.g;
import k3.k;
import k3.o;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentHaloNew extends FragmentHaloBase {
    public Rect e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f14280f;

    @JacocoForceIgnore
    public final void Ac(Rect rect) {
        float fWidth = rect.width();
        float fHeight = rect.height();
        float fMax = (((Math.max(fWidth, fHeight) * 9.0f) / 16.0f) - Math.min(fWidth, fHeight)) / 2.0f;
        if (fHeight <= fWidth) {
            Rect rect2 = this.e;
            rect2.left = rect.left;
            rect2.top = (int) Math.floor(rect.top - fMax);
            Rect rect3 = this.e;
            rect3.right = rect.right;
            rect3.bottom = (int) Math.ceil(rect.bottom + fMax);
            return;
        }
        this.e.left = (int) Math.floor(rect.left - fMax);
        Rect rect4 = this.e;
        rect4.top = rect.top;
        rect4.right = (int) Math.ceil(rect.right + fMax);
        this.e.bottom = rect.bottom;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // V3.X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P8() {
        boolean z4;
        if (this.f14278a == null) {
            return;
        }
        EffectController effectControllerQ = EffectController.q();
        a aVar = a.f10219f;
        effectControllerQ.T(aVar.f10223a, ((ActivityBase) getActivity()).f11988k0);
        if (aVar.b) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.O0()) {
                z4 = !C3294f.s();
            }
        } else {
            z4 = false;
        }
        animateViews(z4 ? 1 : -1, false, (View) this.f14278a);
    }

    @Override // V3.X
    public final void U2() {
        boolean z4 = false;
        if (a.f10219f.b) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.O0()) {
                z4 = !C3294f.s();
            }
        }
        if (z4) {
            Zc(this.d, null, 1.0f, this.f14279c);
        }
    }

    @JacocoForceIgnore
    public final void Zc(Rect rect, g gVar, float f10, int i10) {
        int i11;
        if (this.f14278a == null) {
            return;
        }
        if (this.f14280f == null) {
            this.f14280f = new Rect();
        }
        if (this.e == null) {
            this.e = new Rect();
        }
        k kVarS = gVar != null ? gVar.s() : k.f23203a;
        Rect rect2 = this.e;
        rect2.left = rect.left;
        rect2.top = rect.top;
        rect2.right = rect.right;
        rect2.bottom = rect.bottom;
        if (i10 == 5) {
            Ac(rect);
        }
        Rect rect3 = this.f14280f;
        Rect rect4 = this.e;
        rect3.left = rect4.left;
        rect3.top = rect4.bottom;
        rect3.right = rect4.right;
        rect3.bottom = C3294f.f28100f;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            boolean zU = C3290b.U();
            k kVar = k.f23205f;
            k kVar2 = k.e;
            k kVar3 = k.f23204c;
            if (zU) {
                int i12 = C3294f.f28101g;
                int i13 = C3294f.f28100f;
                if (kVarS == kVar3 && i10 == 5) {
                    if (!this.e.contains(rect)) {
                        Rect rect5 = this.e;
                        rect5.left = rect.left;
                        rect5.top = rect.top;
                        rect5.right = rect.right;
                        rect5.bottom = rect.bottom;
                    }
                    Rect rect6 = this.f14280f;
                    Rect rect7 = this.e;
                    rect6.left = rect7.left;
                    rect6.right = rect7.right;
                }
                if (kVarS == kVar2) {
                    Rect rect8 = this.f14280f;
                    rect8.left = 0;
                    rect8.top = rect.bottom;
                    rect8.right = i12;
                }
                if (kVarS == kVar) {
                    Rect rect9 = this.f14280f;
                    rect9.left = 0;
                    float f11 = i13 / 2.0f;
                    rect9.top = (int) C0542c0.d(this.e.bottom, f11, f10, f11);
                    rect9.right = i12;
                }
            } else {
                boolean zM = C3290b.M();
                k kVar4 = k.f23206g;
                k kVar5 = k.f23207h;
                if (zM) {
                    int i14 = C3294f.f28101g;
                    int i15 = C3294f.f28100f;
                    if (kVarS == kVar5) {
                        if (!this.e.contains(rect)) {
                            Rect rect10 = this.e;
                            rect10.top = rect.top;
                            rect10.bottom = rect.bottom;
                        }
                        this.f14280f.top = rect.top;
                    }
                    if (kVarS == kVar4) {
                        Rect rect11 = this.e;
                        rect11.right = i14;
                        Rect rect12 = this.f14280f;
                        rect12.right = i14;
                        if (i10 == 4) {
                            float f12 = i14;
                            rect11.right = (int) (((rect.right - i14) * f10) + f12);
                            rect12.right = (int) (((rect.right - i14) * f10) + f12);
                        }
                    }
                    if (kVarS == kVar2) {
                        Rect rect13 = this.f14280f;
                        rect13.left = (int) (rect.left * f10);
                        rect13.top = this.e.bottom;
                        rect13.right = i14;
                        if (i10 == 4) {
                            rect13.right = (int) (((rect.right - i14) * f10) + i14);
                        }
                    }
                    if (kVarS == kVar) {
                        Rect rect14 = this.f14280f;
                        rect14.left = (int) (rect.left * f10);
                        float f13 = i15 / 2.0f;
                        rect14.top = (int) C0542c0.d(this.e.bottom, f13, f10, f13);
                        rect14.right = i14;
                        if (i10 == 4) {
                            rect14.right = (int) (((rect.right - i14) * f10) + i14);
                        }
                    }
                } else if (C3290b.O()) {
                    int i16 = C3294f.f28101g;
                    int i17 = C3294f.f28100f;
                    if (kVarS == kVar4) {
                        Rect rect15 = this.e;
                        rect15.left = 0;
                        rect15.top = rect.top;
                        rect15.right = Math.max(i16 / 2, rect.right);
                        Rect rect16 = this.f14280f;
                        Rect rect17 = this.e;
                        rect16.left = rect17.left;
                        rect16.right = rect17.right;
                    }
                    if (kVarS == kVar3 && i10 == 5) {
                        Ac(rect);
                        Rect rect18 = this.f14280f;
                        Rect rect19 = this.e;
                        rect18.left = rect19.left;
                        rect18.right = rect19.right;
                    }
                    if (kVarS == kVar5) {
                        this.e.left = 0;
                        Rect rect20 = this.f14280f;
                        rect20.left = 0;
                        if (i10 == 4) {
                            rect20.bottom = (int) (((i17 - r3) * f10) + rect.bottom);
                        }
                    }
                } else {
                    boolean zK = C3290b.K();
                    k kVar6 = k.d;
                    if (zK) {
                        int i18 = C3294f.f28101g;
                        if (kVarS == kVar6) {
                            Rect rect21 = this.e;
                            rect21.left = 0;
                            rect21.top = rect.top;
                            rect21.right = Math.max(i18 / 2, rect.right);
                            Rect rect22 = this.f14280f;
                            Rect rect23 = this.e;
                            rect22.left = rect23.left;
                            rect22.right = rect23.right;
                        }
                        if (kVarS == kVar3 && i10 == 5) {
                            Ac(rect);
                            Rect rect24 = this.f14280f;
                            Rect rect25 = this.e;
                            rect24.left = rect25.left;
                            rect24.right = rect25.right;
                        }
                        if (kVarS == kVar2) {
                            Rect rect26 = this.f14280f;
                            rect26.left = 0;
                            rect26.top = (int) (rect.top * f10);
                            rect26.right = i18 / 2;
                        }
                        if (kVarS == kVar) {
                            Rect rect27 = this.f14280f;
                            rect27.left = 0;
                            rect27.top = (int) (rect.top * f10);
                            rect27.right = i18 / 2;
                        }
                    } else if (C3290b.P()) {
                        if (Z.a.g().f20611n) {
                            int i19 = C3294f.f28101g;
                            int i20 = C3294f.f28100f;
                            Rect rect28 = this.f14280f;
                            rect28.left = 0;
                            int i21 = i20 / 2;
                            rect28.top = i21;
                            rect28.right = i19;
                            rect28.bottom = i20;
                            if (kVarS == kVar3) {
                                float f14 = this.e.bottom;
                                rect28.top = (int) ((((i20 / 2.0f) - f14) * f10) + f14);
                            }
                            if (kVarS == kVar5) {
                                float f15 = rect.left;
                                rect28.left = (int) C0542c0.d(0.0f, f15, f10, f15);
                                float f16 = this.e.bottom;
                                rect28.top = (int) ((((i20 / 2.0f) - f16) * f10) + f16);
                                if (i10 == 4) {
                                    rect28.right = (int) (((i19 - r3) * f10) + rect.right);
                                }
                            }
                            if (kVarS == kVar6) {
                                float f17 = rect.left;
                                rect28.left = (int) C0542c0.d(0.0f, f17, f10, f17);
                                rect28.top = i21;
                            }
                        } else {
                            int i22 = C3294f.f28101g;
                            int i23 = C3294f.f28100f;
                            Rect rect29 = this.f14280f;
                            rect29.left = 0;
                            int i24 = i23 / 2;
                            rect29.top = i24;
                            rect29.right = i22;
                            rect29.bottom = i23;
                            if (kVarS == kVar2) {
                                Rect rect30 = this.e;
                                rect30.top = 0;
                                rect30.bottom = i24;
                            }
                            if (kVarS == kVar3) {
                                rect29.top = this.e.bottom;
                            }
                            if (kVarS == kVar5) {
                                float f18 = rect.left;
                                rect29.left = (int) C0542c0.d(0.0f, f18, f10, f18);
                                rect29.top = this.e.bottom;
                                if (i10 == 4) {
                                    rect29.right = (int) (((i22 - r3) * f10) + rect.right);
                                }
                            }
                            if (kVarS == kVar6) {
                                float f19 = rect.left;
                                rect29.left = (int) C0542c0.d(0.0f, f19, f10, f19);
                                rect29.top = i24;
                            }
                        }
                    }
                }
            }
        } else if (C3594c.c()) {
            boolean zS = C3290b.S();
            k kVar7 = k.f23209j;
            k kVar8 = k.b;
            k kVar9 = k.f23208i;
            if (zS) {
                int i25 = C3294f.f28101g;
                Rect rect31 = this.f14280f;
                rect31.bottom = C3294f.f28100f;
                if (kVarS == kVar8) {
                    Rect rect32 = this.e;
                    i11 = 0;
                    rect32.left = 0;
                    rect32.right = i25;
                    rect31.left = 0;
                    rect31.right = i25;
                } else {
                    i11 = 0;
                }
                if (kVarS == kVar9) {
                    rect31.left = i11;
                    rect31.top = rect.bottom;
                    rect31.right = i25;
                }
                if (kVarS == kVar7) {
                    rect31.left = i11;
                    rect31.top = (int) (((rect.bottom - r4) * f10) + rect.top);
                    rect31.right = i25;
                }
            } else if (C3290b.Q()) {
                int i26 = C3294f.f28101g;
                int i27 = C3294f.f28100f;
                Rect rect33 = this.f14280f;
                rect33.left = 0;
                rect33.top = rect.bottom;
                rect33.right = i26;
                rect33.bottom = i27;
                if (kVarS == kVar9 && !this.e.contains(rect)) {
                    Rect rect34 = this.e;
                    rect34.left = rect.left;
                    rect34.right = rect.right;
                }
                if (kVarS == kVar7) {
                    this.f14280f.top = (int) (((rect.bottom - r4) * f10) + rect.top);
                }
            } else if (C3290b.V()) {
                int i28 = C3294f.f28101g;
                int i29 = C3294f.f28100f;
                Rect rect35 = this.f14280f;
                rect35.left = 0;
                rect35.top = rect.top;
                rect35.right = i28;
                rect35.bottom = i29;
                if (kVarS == kVar8) {
                    rect35.top = (int) (((rect.top - r3) * f10) + rect.bottom);
                }
                if (kVarS == kVar9) {
                    rect35.top = (int) (((rect.top - r3) * f10) + rect.bottom);
                }
            }
        }
        if (a.f10219f.b) {
            FlashHaloView flashHaloView = this.f14278a;
            Rect rect36 = this.f14280f;
            Rect rect37 = this.e;
            if (flashHaloView.f16209g0 && C3594c.c()) {
                flashHaloView.f16212j0 = rect36;
                flashHaloView.f16210h0 = rect;
                flashHaloView.f16211i0 = rect37;
                int i30 = rect37.left;
                int i31 = rect36.right;
                if (i30 < i31 && rect37.right > i31) {
                    rect37.left = i31;
                }
                int i32 = rect37.top;
                int i33 = rect36.bottom;
                if (i32 < i33 && rect37.bottom > i33) {
                    rect37.top = i33;
                }
                int i34 = rect37.right;
                int i35 = rect36.left;
                if (i34 > i35 && rect37.left < i35) {
                    rect37.right = i35;
                }
                int i36 = rect37.bottom;
                int i37 = rect36.top;
                if (i36 > i37 && rect37.top < i37) {
                    rect37.bottom = i37;
                }
                LogC.v("FlashHaloView", "rect1 = " + rect36 + " rect2 = " + rect + " rect3 = " + flashHaloView.f16211i0, new Object[0]);
                flashHaloView.f16213k0.reset();
                Path path = flashHaloView.f16213k0;
                Rect rect38 = flashHaloView.f16212j0;
                float f20 = (float) rect38.left;
                float f21 = (float) rect38.top;
                float f22 = (float) rect38.right;
                float f23 = rect38.bottom;
                Path.Direction direction = Path.Direction.CCW;
                path.addRect(f20, f21, f22, f23, direction);
                if (!flashHaloView.f16212j0.contains(flashHaloView.f16211i0)) {
                    Path path2 = flashHaloView.f16213k0;
                    Rect rect39 = flashHaloView.f16211i0;
                    path2.addRect(rect39.left, rect39.top, rect39.right, rect39.bottom, direction);
                }
                Path path3 = flashHaloView.f16213k0;
                Rect rect40 = flashHaloView.f16210h0;
                path3.addRect(rect40.left, rect40.top, rect40.right, rect40.bottom, direction);
                flashHaloView.invalidate();
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentHaloNew";
    }

    @Override // com.android.camera.fragment.halo.FragmentHaloBase, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14280f = new Rect();
        this.e = new Rect();
    }

    @Override // com.android.camera.fragment.halo.FragmentHaloBase, com.android.camera.fragment.AbstractFragment, k3.j
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void notifyPreviewRectChange(g gVar, Rect rect, float f10, o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        Zc(rect, gVar, f10, ((u0) Z.a.i().v(u0.class)).b());
    }
}
