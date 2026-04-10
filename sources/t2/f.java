package t2;

import A.C0644w3;
import Be.n;
import Ge.k;
import S3.g;
import V3.InterfaceC1072h;
import V3.L0;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.media.MediaRouter;
import android.os.Handler;
import android.os.SystemProperties;
import android.os.Trace;
import android.view.Display;
import android.view.View;
import androidx.core.hardware.display.DisplayManagerCompat;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.ThermalDetector;
import com.android.camera.display.manager.CamLayoutManagerImpl;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import io.reactivex.Completable;
import j6.C2796a;
import java.util.List;
import k3.o;
import o5.C3090f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements n, L0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f28488g = SystemProperties.getInt("presentation.display.frame.lost", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f28489a;
    public Camera b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28490c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28491f;

    @Override // V3.L0
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public final void G2() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            L5(1);
            return;
        }
        b bVar = this.f28489a;
        if (bVar != null) {
            bVar.getClass();
            Log.d("CameraPresentation", "hideAutoHibernation", new Object[0]);
            bVar.f28467r.setVisibility(8);
        }
    }

    @Override // V3.L0
    public final void L5(int i10) {
        Display presentationDisplay;
        if (!this.b.f11991m && com.android.camera.data.data.j.I()) {
            b bVar = this.f28489a;
            if (bVar != null) {
                if (i10 == 3) {
                    return;
                }
                bVar.b();
                this.f28489a.d();
                return;
            }
            C3299k.h(true);
            Camera camera = this.b;
            int i11 = this.d;
            int i12 = this.f28490c;
            MediaRouter.RouteInfo selectedRoute = ((MediaRouter) camera.getSystemService("media_router")).getSelectedRoute(2);
            if (selectedRoute == null || selectedRoute.getPresentationDisplay() == null) {
                Display[] displays = ((DisplayManager) camera.getSystemService("display")).getDisplays(DisplayManagerCompat.DISPLAY_CATEGORY_PRESENTATION);
                if (displays.length > 0) {
                    Log.d("PresentationDisplay", "getPresentationDisplay from displayManager", new Object[0]);
                    presentationDisplay = displays[0];
                } else {
                    Log.d("PresentationDisplay", "getPresentationDisplay from CompatibilityUtils", new Object[0]);
                    presentationDisplay = C2796a.a(camera)[1];
                }
            } else {
                Log.d("PresentationDisplay", "getPresentationDisplay from mediaRouter", new Object[0]);
                presentationDisplay = selectedRoute.getPresentationDisplay();
            }
            if (presentationDisplay == null) {
                throw new IllegalArgumentException("Can't find presentation display.");
            }
            b bVar2 = new b(camera, presentationDisplay, i11, i12);
            this.f28489a = bVar2;
            bVar2.show();
            Camera camera2 = this.b;
            if (camera2.B() != null) {
                camera2.f11988k0.l(this);
            }
            Log.d("PresentationDisplay", "presentation display show", new Object[0]);
        }
    }

    @Override // V3.L0
    public final void Lh(int i10, boolean z4) {
        b bVar;
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if ((C3594c.d() && z4) || (bVar = this.f28489a) == null || !bVar.f28463n) {
            return;
        }
        if (bVar.d.getVisibility() != 0) {
            float f10 = bVar.f28460k;
            if (z4) {
                bVar.d.setTextSize(1, (bVar.getResources().getDimensionPixelSize(R.dimen.dar) * 0.7f) / f10);
            } else {
                bVar.d.setTextSize(1, bVar.getResources().getDimensionPixelSize(R.dimen.dar) / f10);
            }
            Completable.create(new O.a(bVar.d)).subscribe();
        }
        bVar.d.setText(String.valueOf(i10));
    }

    @Override // V3.L0
    public final void Me(M.g gVar, int i10) {
        if (gVar == null) {
            return;
        }
        gVar.d(268435441, this);
        this.d = i10;
        this.f28490c = gVar.f5062j;
    }

    @Override // V3.L0
    public final void Q() {
        b bVar = this.f28489a;
        if (bVar != null) {
            Log.d("CameraPresentation", "hideDelayNumber " + bVar.f28463n, new Object[0]);
            if (bVar.f28463n && bVar.d.getVisibility() != 8) {
                bVar.d.setVisibility(8);
            }
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // V3.L0
    public final void Qd(int r17) {
        /*
            r16 = this;
            boolean r0 = w7.C3593b.f29847h
            w7.b r0 = w7.C3593b.C0436b.f29857a
            r0.getClass()
            boolean r0 = w7.C3594c.d()
            if (r0 == 0) goto Le
            return
        Le:
            r0 = r16
            t2.b r0 = r0.f28489a
            if (r0 == 0) goto L235
            d0.j r1 = Z.a.g()
            java.lang.Class<s4.e> r2 = s4.e.class
            java.lang.Object r1 = r1.v(r2)
            s4.e r1 = (s4.e) r1
            f0.s0 r2 = Z.a.i()
            boolean r2 = r2.f21957x
            java.lang.String r3 = "/"
            r4 = 172(0xac, float:2.41E-43)
            r5 = 167(0xa7, float:2.34E-43)
            r6 = -1
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r9 = 8
            switch(r17) {
                case 0: goto L19b;
                case 1: goto L114;
                case 2: goto L10b;
                case 3: goto Lcd;
                case 4: goto L96;
                case 5: goto L50;
                case 6: goto L37;
                default: goto L35;
            }
        L35:
            goto L235
        L37:
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r1.setVisibility(r9)
            android.widget.ImageView r1 = r0.f28472x
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L235
            android.widget.ImageView r1 = r0.f28472x
            r1.clearAnimation()
            android.widget.ImageView r0 = r0.f28472x
            r0.setVisibility(r9)
            goto L235
        L50:
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L235
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r1.cancelAnimation()
            android.widget.ImageView r1 = r0.f28472x
            r1.setVisibility(r8)
            android.view.animation.RotateAnimation r1 = new android.view.animation.RotateAnimation
            r14 = 1
            r15 = 1056964608(0x3f000000, float:0.5)
            r10 = 0
            r11 = 1135869952(0x43b40000, float:360.0)
            r12 = 1
            r13 = 1056964608(0x3f000000, float:0.5)
            r9 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15)
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131492975(0x7f0c006f, float:1.8609417E38)
            int r2 = r2.getInteger(r3)
            long r2 = (long) r2
            r1.setDuration(r2)
            android.view.animation.LinearInterpolator r2 = new android.view.animation.LinearInterpolator
            r2.<init>()
            r1.setInterpolator(r2)
            r2 = 1
            r1.setRepeatMode(r2)
            r1.setRepeatCount(r6)
            android.widget.ImageView r0 = r0.f28472x
            r0.startAnimation(r1)
            goto L235
        L96:
            android.widget.LinearLayout r1 = r0.f28468s
            r1.setVisibility(r9)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r1 = r0.f28471w
            r1.setVisibility(r9)
            android.view.animation.AlphaAnimation r1 = r0.f28445W
            if (r1 == 0) goto La7
            r1.cancel()
        La7:
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            int r1 = r1.getVisibility()
            if (r1 != 0) goto Lb9
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r1.cancelAnimation()
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r1.setVisibility(r9)
        Lb9:
            android.widget.ImageView r1 = r0.f28472x
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L235
            android.widget.ImageView r1 = r0.f28472x
            r1.clearAnimation()
            android.widget.ImageView r0 = r0.f28472x
            r0.setVisibility(r9)
            goto L235
        Lcd:
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r1 = r0.f28471w
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L235
            android.view.animation.AlphaAnimation r1 = r0.f28445W
            if (r1 != 0) goto L102
            android.view.animation.AlphaAnimation r1 = new android.view.animation.AlphaAnimation
            r2 = 0
            r1.<init>(r7, r2)
            r0.f28445W = r1
            r2 = 400(0x190, double:1.976E-321)
            r1.setDuration(r2)
            android.view.animation.AlphaAnimation r1 = r0.f28445W
            r2 = 100
            r1.setStartOffset(r2)
            android.view.animation.AlphaAnimation r1 = r0.f28445W
            android.view.animation.DecelerateInterpolator r2 = new android.view.animation.DecelerateInterpolator
            r2.<init>()
            r1.setInterpolator(r2)
            android.view.animation.AlphaAnimation r1 = r0.f28445W
            r2 = 2
            r1.setRepeatMode(r2)
            android.view.animation.AlphaAnimation r1 = r0.f28445W
            r1.setRepeatCount(r6)
        L102:
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r1 = r0.f28471w
            android.view.animation.AlphaAnimation r0 = r0.f28445W
            r1.startAnimation(r0)
            goto L235
        L10b:
            android.view.animation.AlphaAnimation r0 = r0.f28445W
            if (r0 == 0) goto L235
            r0.cancel()
            goto L235
        L114:
            int r2 = r0.f28448a
            r6 = 163(0xa3, float:2.28E-43)
            if (r2 == r6) goto L166
            if (r2 == r5) goto L166
            if (r2 == r4) goto L147
            r1 = 173(0xad, float:2.42E-43)
            if (r2 == r1) goto L124
            goto L235
        L124:
            e0.q r1 = Z.a.f()
            boolean r1 = r1.I()
            if (r1 == 0) goto L235
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r1.setVisibility(r8)
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r2 = 2131952013(0x7f13018d, float:1.9540457E38)
            r1.setAnimation(r2)
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r1.setProgress(r7)
            com.airbnb.lottie.LottieAnimationView r0 = r0.f28444V
            r0.playAnimation()
            goto L235
        L147:
            boolean r1 = com.android.camera.data.data.j.D(r2)
            if (r1 == 0) goto L235
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r1.setVisibility(r8)
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r2 = 2131952014(0x7f13018e, float:1.9540459E38)
            r1.setAnimation(r2)
            com.airbnb.lottie.LottieAnimationView r1 = r0.f28444V
            r1.setProgress(r7)
            com.airbnb.lottie.LottieAnimationView r0 = r0.f28444V
            r0.playAnimation()
            goto L235
        L166:
            boolean r2 = r1.b()
            if (r2 == 0) goto L235
            boolean r2 = t2.b.a()
            if (r2 != 0) goto L235
            android.widget.LinearLayout r2 = r0.f28468s
            r2.setVisibility(r8)
            int r2 = com.android.camera.data.data.s.d()
            android.widget.TextView r4 = r0.f28469t
            int r1 = r1.a()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r4.setText(r1)
            android.widget.TextView r0 = r0.f28470u
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
            goto L235
        L19b:
            int r6 = r0.f28448a
            if (r6 == r5) goto L1e0
            r5 = 169(0xa9, float:2.37E-43)
            if (r6 == r5) goto L1ce
            if (r6 == r4) goto L1b6
            r4 = 180(0xb4, float:2.52E-43)
            if (r6 == r4) goto L1b6
            r4 = 183(0xb7, float:2.56E-43)
            if (r6 == r4) goto L1ce
            r4 = 214(0xd6, float:3.0E-43)
            if (r6 == r4) goto L1ce
            switch(r6) {
                case 162: goto L1b6;
                case 163: goto L1e0;
                case 164: goto L1ce;
                default: goto L1b4;
            }
        L1b4:
            goto L235
        L1b6:
            boolean r1 = com.android.camera.data.data.j.D(r6)
            if (r1 != 0) goto L235
            android.widget.LinearLayout r1 = r0.f28468s
            r1.setVisibility(r9)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r1 = r0.f28471w
            r1.setVisibility(r8)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r0 = r0.f28471w
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView$RecordingTimeStyle r1 = com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView.RecordingTimeStyle.VIDEO_RECORD_TIME_STYLE
            r0.switchRecordingTimeStyle(r1)
            goto L235
        L1ce:
            android.widget.LinearLayout r1 = r0.f28468s
            r1.setVisibility(r9)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r1 = r0.f28471w
            r1.setVisibility(r8)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r0 = r0.f28471w
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView$RecordingTimeStyle r1 = com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView.RecordingTimeStyle.FASTMOTION_TIME_STYLE
            r0.switchRecordingTimeStyle(r1)
            goto L235
        L1e0:
            boolean r4 = r1.b()
            if (r4 != 0) goto L202
            if (r2 != 0) goto L202
            android.widget.LinearLayout r1 = r0.f28468s
            r1.setVisibility(r9)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r1 = r0.f28471w
            r1.setVisibility(r8)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r1 = r0.f28471w
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView$RecordingTimeStyle r2 = com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView.RecordingTimeStyle.VIDEO_RECORD_TIME_STYLE
            r1.switchRecordingTimeStyle(r2)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r0 = r0.f28471w
            java.lang.String r1 = "00:15"
            r2 = 0
            r0.updateRecordingTime(r1, r2)
            goto L235
        L202:
            android.widget.LinearLayout r2 = r0.f28468s
            boolean r4 = t2.b.a()
            if (r4 == 0) goto L20b
            r8 = r9
        L20b:
            r2.setVisibility(r8)
            int r2 = com.android.camera.data.data.s.d()
            android.widget.TextView r4 = r0.f28469t
            int r1 = r1.a()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r4.setText(r1)
            android.widget.TextView r1 = r0.f28470u
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r1.setText(r2)
            com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView r0 = r0.f28471w
            r0.setVisibility(r9)
        L235:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.f.Qd(int):void");
    }

    @Override // V3.L0
    public final void animateCapture() {
        b bVar = this.f28489a;
        if (bVar != null) {
            Log.d("CameraPresentation", "animateCapture mAnimState :" + bVar.f28446Y, new Object[0]);
            if (bVar.f28446Y == 0) {
                bVar.f28446Y = 1;
            }
        }
    }

    @Override // com.android.camera.fragment.InterfaceC1480a, k3.j
    public final boolean canProvide() {
        return true;
    }

    @Override // V3.L0
    public final void cancel() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4()) {
            Camera camera = this.b;
            if (camera.B() != null) {
                camera.f11988k0.v(this);
            }
            if (this.f28489a != null) {
                C3299k.h(false);
                this.f28489a.cancel();
                Log.d("PresentationDisplay", "presentation display cancel", new Object[0]);
                this.f28489a = null;
            }
        }
    }

    @Override // V3.L0
    public final void hide() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4()) {
            Camera camera = this.b;
            if (camera.B() != null) {
                camera.f11988k0.v(this);
            }
            b bVar = this.f28489a;
            if (bVar != null) {
                bVar.cancel();
                Log.d("PresentationDisplay", "presentation display hide", new Object[0]);
                this.f28489a = null;
            }
        }
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public final boolean isEnableClick() {
        return false;
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public final boolean needViewClear() {
        return false;
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        Log.d("PresentationDisplay", C0644w3.i("notifyAfterFrameAvailable ", i10), new Object[0]);
        CamLayoutManagerImpl camLayoutManagerImpl = this.b.Si().f18264g;
        if (camLayoutManagerImpl != null && camLayoutManagerImpl.e()) {
            this.e = true;
            return;
        }
        this.e = false;
        if (com.android.camera.data.data.j.I()) {
            L5(1);
        } else {
            cancel();
        }
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
    }

    @Override // k3.j
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, o oVar) {
        if (oVar == o.f23228c && this.e) {
            Log.d("PresentationDisplay", "notifyPreviewRectChange " + oVar, new Object[0]);
            this.e = false;
            if (com.android.camera.data.data.j.I()) {
                L5(1);
            } else {
                cancel();
            }
        }
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // k3.j
    public final void onLayoutChange(k3.g gVar, k3.g gVar2) {
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public final void onShot(X.h hVar) {
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        this.d = i10;
        b bVar = this.f28489a;
        if (bVar != null) {
            bVar.f28448a = i10;
        }
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        int i11 = 360 - i10;
        int i12 = i11 >= 0 ? i11 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (i11 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (i12 == this.f28490c) {
            return;
        }
        b bVar = this.f28489a;
        if (bVar != null && !bVar.isShowing()) {
            this.f28490c = i12;
            return;
        }
        b bVar2 = this.f28489a;
        this.f28490c = i12;
        if (bVar2 != null) {
            bVar2.c(i12);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(L0.class, this);
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA != null) {
            interfaceC1072hA.U5(this);
        }
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
    }

    @Override // V3.L0
    public final void tg(String str, String str2) {
        b bVar;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d() || (bVar = this.f28489a) == null) {
            return;
        }
        bVar.getClass();
        if (!(str == null && str2 == null) && bVar.f28471w.getVisibility() == 0) {
            bVar.f28471w.updateRecordingTime(str, str2);
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        cancel();
        g.a.f8386a.b(L0.class, this);
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA != null) {
            interfaceC1072hA.v3(this);
        }
    }

    @Override // V3.L0
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public final void y3() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            cancel();
            return;
        }
        b bVar = this.f28489a;
        if (bVar != null) {
            bVar.getClass();
            Log.d("CameraPresentation", "showAutoHibernation", new Object[0]);
            bVar.f28467r.setVisibility(0);
        }
    }

    @Override // Be.n
    public final void z() {
        b bVar = this.f28489a;
        if (bVar == null || bVar.f28451c == null || !bVar.f28463n || bVar.f28452c0 == null || bVar.f28453d0 == null) {
            return;
        }
        boolean z4 = true;
        this.f28491f++;
        if (!ThermalDetector.a() && ThermalDetector.b.f12739a.b < 4) {
            z4 = false;
        }
        if (C3299k.c() && z4) {
            int i10 = this.f28491f;
            int i11 = f28488g;
            if (i10 % i11 == 0) {
                StringBuilder sbG = Mf.f.g(i11, "requestRender skip needJumpFrameCount:", ",jumpFrame");
                sbG.append(this.f28491f);
                Log.w("PresentationDisplay", sbG.toString(), new Object[0]);
                return;
            }
        }
        b bVar2 = this.f28489a;
        Camera camera = bVar2.b;
        if (camera == null) {
            return;
        }
        Trace.beginSection("CameraPresentation::onDrawFrame");
        C3090f c3090f = camera.f11988k0;
        if (c3090f == null && bVar2.f28452c0 == null && bVar2.f28453d0 != null) {
            Trace.endSection();
            return;
        }
        float[] fArrC = c3090f.c();
        k kVar = bVar2.f28453d0;
        Be.i iVar = new Be.i(10, bVar2, fArrC);
        Handler handler = kVar.b;
        if (handler != null) {
            handler.post(iVar);
        }
        Trace.endSection();
    }
}
