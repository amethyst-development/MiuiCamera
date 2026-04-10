package com.android.camera.features.mode.capture;

import A.C0594m2;
import A.W;
import A3.s2;
import android.util.SparseArray;
import b0.C1290c;
import b0.C1293d0;
import b0.C1300h;
import b0.C1329w;
import b0.C1335z;
import b0.D;
import b0.F;
import b0.W0;
import c1.AbstractC1414c;
import com.android.camera.R;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import defpackage.C0491;
import f0.C2308j;
import f0.d0;
import j6.C2800e;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.f;
import q2.C3173a;
import q2.C3175c;
import r2.g;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: com.android.camera.features.mode.capture.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1477a extends AbstractC1414c {

    /* JADX INFO: renamed from: com.android.camera.features.mode.capture.a$a, reason: collision with other inner class name */
    public class C0206a implements c1.j {
        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final boolean c() {
            return true;
        }

        @Override // c1.j
        public final boolean d() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.c();
        }

        @Override // c1.j
        public final boolean e() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final int g() {
            return c1.j.f11619a;
        }

        @Override // c1.j
        public final int h() {
            return 3;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        boolean zO = Z.a.f().O();
        boolean zL = Z.a.f().L();
        c1.j jVarF = f();
        boolean z4 = false;
        boolean z7 = zO && C3290b.U() && jVarF.e();
        if (z7) {
            arrayList.add(this.d.b());
        }
        if (C3290b.U() && !this.f11610c.e && jVarF.c() && ((C1335z) Z.a.a().v(C1335z.class)).g()) {
            z4 = true;
        }
        if (z4) {
            arrayList.add(this.d.a());
        }
        if (z7 || z4) {
            arrayList.add(this.d.c());
        }
        boolean zU = Z.a.f().U();
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        if (zO) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.W0() != 0 && Z.a.f().I()) {
                g.a motionCaptureItemBuilder = TopConfigItemUtil.INSTANCE.getMotionCaptureItemBuilder();
                C0594m2.o(motionCaptureItemBuilder, motionCaptureItemBuilder, arrayList);
            }
        }
        boolean z11 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        if (!c3593b.x() && ((Boolean) C2800e.f23013a.getValue()).booleanValue() && zO && !zU && !this.f11610c.e) {
            g.a aiDetectItemBuilder = TopConfigItemUtil.INSTANCE.getAiDetectItemBuilder();
            C0594m2.o(aiDetectItemBuilder, aiDetectItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a menuIndicatorItemBuilder = topConfigItemUtil.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new r2.g(menuIndicatorItemBuilder));
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty() && c3593b.e.c3() && Z.a.f().I()) {
            g.a cvTypeItemBuilder = topConfigItemUtil.getCvTypeItemBuilder();
            C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
        }
        if (s2.p() && ((zO || zL) && !c3593b.e.Z1())) {
            g.a liveShotItemBuilder = topConfigItemUtil.getLiveShotItemBuilder(zL);
            C0594m2.o(liveShotItemBuilder, liveShotItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        if (Z.a.f().M()) {
            m(22, 4083);
        } else if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
            m(20, 268435447);
        }
        m(5, 1048575);
        if (com.android.camera.data.data.v.X(163, F3.f.T().P()) && Z.a.f().O()) {
            m(21, 3813);
        }
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        boolean zO = Z.a.f().O();
        boolean zU = Z.a.f().U();
        boolean zL = Z.a.f().L();
        F f10 = (F) w0A.v(F.class);
        int iZ = Z.a.f().z();
        if (f10.u() && zO) {
            g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
            C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
        }
        if (!((C1290c) w0A.v(C1290c.class)).isEmpty() && zO) {
            g.a aiSceneItemBuilder = TopConfigItemUtil.INSTANCE.getAiSceneItemBuilder();
            C0594m2.o(aiSceneItemBuilder, aiSceneItemBuilder, arrayList);
        }
        if (((Boolean) this.f11610c.f11623g.get()).booleanValue()) {
            g.a newMacroModeItemBuilder = TopConfigItemUtil.INSTANCE.getNewMacroModeItemBuilder();
            C0594m2.o(newMacroModeItemBuilder, newMacroModeItemBuilder, arrayList);
        }
        if (!zO) {
            if (!Z.a.f().N() && ((Boolean) this.f11610c.f11624h.get()).booleanValue()) {
                g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
                C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
            }
            TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
            g.a timerItemBuilder = topConfigItemUtil.getTimerItemBuilder();
            timerItemBuilder.getClass();
            arrayList.add(new r2.g(timerItemBuilder));
            if (MiThemeCompat.getImpl().getOperationNewTopMenu().isSettingEntranceInMenu()) {
                g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
                C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
            }
            if (s2.p() && C3593b.C0436b.f29857a.e.Z1() && zL) {
                g.a liveShotItemBuilder = topConfigItemUtil.getLiveShotItemBuilder(zL);
                C0594m2.o(liveShotItemBuilder, liveShotItemBuilder, arrayList);
            }
            return arrayList;
        }
        if (((Boolean) this.f11610c.f11624h.get()).booleanValue()) {
            g.a ratioItemBuilder2 = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder2, ratioItemBuilder2, arrayList);
        }
        if (!((C1293d0) w0A.v(C1293d0.class)).isEmpty()) {
            g.a ultraPixelItemBuilder = TopConfigItemUtil.INSTANCE.getUltraPixelItemBuilder();
            C0594m2.o(ultraPixelItemBuilder, ultraPixelItemBuilder, arrayList);
        }
        if (!zU) {
            g.a timerItemBuilder2 = TopConfigItemUtil.INSTANCE.getTimerItemBuilder();
            C0594m2.o(timerItemBuilder2, timerItemBuilder2, arrayList);
        }
        if (iZ == 0 && C3593b.C0436b.f29857a.e.E4()) {
            g.a tiltItemBuilder = TopConfigItemUtil.INSTANCE.getTiltItemBuilder();
            C0594m2.o(tiltItemBuilder, tiltItemBuilder, arrayList);
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.Y5()) {
            g.a timerBurstItemBuilder = TopConfigItemUtil.INSTANCE.getTimerBurstItemBuilder();
            ArrayList arrayList2 = new ArrayList();
            g.a aVar = new g.a();
            aVar.f27827a = 248;
            aVar.d = new W(20);
            androidx.constraintlayout.core.a.h(aVar, arrayList2);
            timerBurstItemBuilder.f27830g = arrayList2;
            androidx.constraintlayout.core.a.h(timerBurstItemBuilder, arrayList);
        }
        C0491 c0491 = c3593b.e;
        if (c0491.q3() && !zU) {
            g.a friendModeItemBuilder = TopConfigItemUtil.INSTANCE.getFriendModeItemBuilder();
            C0594m2.o(friendModeItemBuilder, friendModeItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil2 = TopConfigItemUtil.INSTANCE;
        g.a watermarkItemBuilder = topConfigItemUtil2.getWatermarkItemBuilder();
        watermarkItemBuilder.getClass();
        arrayList.add(new r2.g(watermarkItemBuilder));
        if (!((C1300h) w0A.v(C1300h.class)).isEmpty() && c3593b.e1() && Z.a.f().K()) {
            g.a beautyModeItemBuilder = topConfigItemUtil2.getBeautyModeItemBuilder();
            C0594m2.o(beautyModeItemBuilder, beautyModeItemBuilder, arrayList);
        }
        if (((C2308j) Z.a.i().v(C2308j.class)).f21858e0) {
            g.a apertureItemBuilder = topConfigItemUtil2.getApertureItemBuilder();
            C0594m2.o(apertureItemBuilder, apertureItemBuilder, arrayList);
        }
        if (s2.p() && c0491.Z1()) {
            g.a liveShotItemBuilder2 = topConfigItemUtil2.getLiveShotItemBuilder(zL);
            C0594m2.o(liveShotItemBuilder2, liveShotItemBuilder2, arrayList);
        }
        if (MiThemeCompat.getImpl().getOperationNewTopMenu().supportShine()) {
            g.a beautyItemBuilder = topConfigItemUtil2.getBeautyItemBuilder();
            C0594m2.o(beautyItemBuilder, beautyItemBuilder, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder2 = topConfigItemUtil2.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder2, settingItemBuilder2, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public final c1.j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0206a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 163;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList<Integer> h() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(33);
        arrayList.add(32);
        arrayList.add(34);
        arrayList.add(35);
        arrayList.add(36);
        arrayList.add(39);
        arrayList.add(41);
        arrayList.add(20);
        arrayList.add(21);
        arrayList.add(4);
        arrayList.add(7);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        boolean zI = Z.a.f().I();
        if (zI && Z.a.f().O()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.b6()) {
                f.a aVar = new f.a(5);
                aVar.f27412s = R.layout.e7x;
                aVar.f27402n = 1;
                aVar.f27413t = new x(this.f11609a, 163);
                aVar.f27399k = true;
                aVar.f27398j = true;
                aVar.f27392a = new Ya.d(1);
                aVar.f27395g = R.string.ew8;
                arrayList.add(new p2.f(aVar));
            }
        }
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.e(3, true ^ com.android.camera.data.data.j.X()));
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.g0() && !zI && !c3593b.f1() && !c3593b.e1()) {
            f.a aVar2 = new f.a(2);
            aVar2.f27412s = R.layout.e7i;
            aVar2.f27402n = 0;
            aVar2.f27413t = new androidx.appcompat.widget.a(3);
            aVar2.f27399k = false;
            arrayList.add(new p2.f(aVar2));
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final C3175c j() {
        if (!com.android.camera.data.data.v.e0()) {
            return null;
        }
        C3175c.a aVar = new C3175c.a();
        aVar.e = 228;
        aVar.f27596a = (com.android.camera.data.data.c) Z.a.i().v(ComponentRunningTiltValue.class);
        aVar.d = false;
        aVar.f27597c = C3175c.b.f27598a;
        aVar.b = new C3173a();
        return new C3175c(aVar);
    }
}
