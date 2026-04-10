package A3;

import J.k;
import P5.C0998h;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1094s0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.location.Location;
import android.opengl.Matrix;
import android.util.Size;
import b0.C1325u;
import b0.C1331x;
import com.android.camera.R;
import com.android.camera.b;
import com.android.camera.effect.renders.C1473b;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.ambilight.FragmentAmbilight;
import com.android.camera.fragment.beauty.TemplateMakeupsFragment;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.dialog.AutoHibernationFragment;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.log.Log;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera2.compat.theme.custom.mm.top.C1622m0;
import com.android.camera2.compat.theme.custom.mm.top.C1639v0;
import com.android.camera2.compat.theme.custom.mm.top.C1647z0;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import f0.C2295H;
import f6.C2341f;
import f6.C2343h;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import s0.C3290b;

/* JADX INFO: renamed from: A3.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0736w implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f833a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0736w(Object obj, int i10) {
        this.f833a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.BasePanelFragment.ke(com.android.camera.fragment.BasePanelFragment, V3.K0):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 4;
        boolean z4 = false;
        int i11 = 1;
        switch (this.f833a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (com.android.camera.data.data.o.d0(j10.getModuleIndex()) && ((e0.f) Z.a.f().v(e0.f.class)).f21547c && j10.getModuleIndex() != 185) {
                    ((V3.c1) this.b).alertRecommendDescTip("speech_shutter_desc", 0, R.string.gnh);
                    ((e0.f) Z.a.f().v(e0.f.class)).f21547c = false;
                    break;
                }
                break;
            case 1:
                ((V3.B) obj).g2(((C0699j2) this.b).b.getModuleIndex());
                break;
            case 2:
                V3.B b = (V3.B) obj;
                C3.A a10 = (C3.A) this.b;
                a10.getClass();
                C1331x c1331x = (C1331x) Z.a.a().v(C1331x.class);
                if (c1331x != null) {
                    boolean z7 = a10.f1312i;
                    c1331x.f11326a = z7;
                    if (z7 && c1331x.isSwitchOn(160)) {
                        z4 = true;
                    }
                    b.v1(16, z4);
                }
                break;
            case 3:
                InterfaceC1058a interfaceC1058a = (InterfaceC1058a) obj;
                k.a aVar = (k.a) this.b;
                aVar.getClass();
                interfaceC1058a.eg("LOCATIONGET");
                interfaceC1058a.eg("LOCATIONLOST");
                H.m mVar = J.k.this.f3845k;
                if (mVar != null) {
                    interfaceC1058a.X4(mVar);
                }
                break;
            case 4:
                K9.a aVar2 = (K9.a) obj;
                String str = aVar2.f4259a;
                Context context = (Context) this.b;
                if (!L9.i.c(context, "watermarks/", str)) {
                    L9.i.f4835a.getAndAdd(1);
                }
                aVar2.e.forEach(new F2.f(i11, context, aVar2));
                break;
            case 5:
                ((O1.f) this.b).invoke(obj);
                break;
            case 6:
                O5.k kVar = (O5.k) this.b;
                int orientation = (360 - ((com.android.camera.module.K) obj).getOrientation()) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                boolean z10 = kVar.f6009m.get();
                if (!kVar.f6008l.get() && kVar.f6007k.get() && kVar.f6006j.get()) {
                    int i12 = z10 ? kVar.f6005i : -1;
                    if (kVar.b == null) {
                        O5.d dVar = new O5.d(0);
                        dVar.f21995a = new com.android.camera.effect.renders.o(dVar);
                        com.android.camera.effect.renders.o oVar = new com.android.camera.effect.renders.o(dVar);
                        dVar.b = oVar;
                        oVar.a(new com.android.camera.effect.renders.s(dVar));
                        dVar.b.a(new C1473b(dVar));
                        dVar.e();
                        kVar.f6016t = dVar;
                        dVar.g(kVar.f6003g.getWidth(), kVar.f6003g.getHeight());
                        Log.w("ZoomMap", "initZoomMapSurfaceTextureIfNeeded " + kVar.f6002f.getWidth() + "x" + kVar.f6002f.getHeight(), new Object[0]);
                        int[] iArr = new int[1];
                        Ge.i.d(36197, iArr);
                        C2341f c2341f = new C2341f(iArr[0]);
                        kVar.b = c2341f;
                        int width = kVar.f6002f.getWidth();
                        int height = kVar.f6002f.getHeight();
                        c2341f.f22005c = width;
                        c2341f.d = height;
                        kVar.f6000a.detachFromGLContext();
                        kVar.f6000a.attachToGLContext(kVar.b.b());
                        kVar.f6001c = new f6.k(Global.getApplication(), Ba.b.bg_zoom_map_pip, i12);
                        kVar.d = new f6.k(Global.getApplication(), kVar.f6004h, i12);
                    }
                    if (kVar.f6010n == null) {
                        kVar.f6010n = new O5.l(kVar.f6000a, kVar.b, kVar.f6001c, kVar.d, kVar.f6003g, kVar.f6012p);
                    }
                    if (kVar.f6000a != null) {
                        boolean z11 = z10 == (kVar.f6001c.f22028o == -1);
                        if (C0998h.o3(kVar.f6015s)) {
                            if (z11) {
                                f6.k kVar2 = kVar.f6001c;
                                kVar2.f22028o = i12;
                                kVar2.f22034g = false;
                                O5.l lVar = kVar.f6010n;
                                lVar.f6026g = kVar2;
                                Size size = lVar.f6030k;
                                lVar.f6027h = new Q0.c(kVar2, Ec.a.g(size.getWidth(), size.getHeight()));
                            }
                            kVar.f6010n.f6024c.b = i12;
                        }
                        O5.l lVar2 = kVar.f6010n;
                        O5.d dVar2 = kVar.f6016t;
                        lVar2.d.updateTexImage();
                        lVar2.d.getTransformMatrix(lVar2.f6023a);
                        float f10 = lVar2.f6031l;
                        if (f10 != 1.0f) {
                            float[] fArr = lVar2.f6023a;
                            Matrix.translateM(fArr, 0, 0.0f, (1.0f - f10) / 2.0f, 0.0f);
                            Matrix.scaleM(fArr, 0, 1.0f, f10, 1.0f);
                        }
                        dVar2.b(new Q0.e(lVar2.e, lVar2.f6023a, new Rect(0, 0, lVar2.f6030k.getWidth(), lVar2.f6030k.getHeight())));
                        if (lVar2.f6025f.width() > 0 && lVar2.f6025f.height() > 0) {
                            int width2 = lVar2.f6030k.getWidth() - lVar2.f6025f.width();
                            Q0.l lVar3 = lVar2.b;
                            C2343h c2343h = lVar2.f6024c;
                            lVar3.b = (width2 / 2.0f) - 3.0f;
                            lVar3.f7966c = ((lVar2.f6030k.getHeight() - lVar2.f6025f.height()) / 2.0f) - 3.0f;
                            lVar3.d = lVar2.f6025f.width() + 6.0f;
                            lVar3.e = lVar2.f6025f.height() + 6.0f;
                            lVar3.f7967f = c2343h;
                            lVar3.f7951a = 1;
                            dVar2.b(lVar3);
                        }
                        dVar2.b(lVar2.f6027h);
                        if (C0998h.o3(kVar.f6015s)) {
                            if (z11) {
                                f6.k kVar3 = kVar.d;
                                kVar3.f22028o = i12;
                                kVar3.f22034g = false;
                                O5.l lVar4 = kVar.f6010n;
                                lVar4.f6028i = kVar3;
                                lVar4.f6029j = new Q0.c(kVar3, Ec.a.h(lVar4.f6030k.getWidth() - lVar4.f6028i.d(), 0, lVar4.f6028i.d(), lVar4.f6028i.a()));
                            }
                            O5.l lVar5 = kVar.f6010n;
                            O5.d dVar3 = kVar.f6016t;
                            int i13 = orientation % 180;
                            if (i13 == 0) {
                                dVar3.b(lVar5.f6029j);
                            } else {
                                lVar5.getClass();
                                dVar3.f21996c.d();
                                float fD = lVar5.f6028i.d();
                                float fA = lVar5.f6028i.a();
                                P0.g gVar = dVar3.f21996c;
                                gVar.h(fD, fA);
                                gVar.e(i13, 0.0f, 0.0f, 1.0f);
                                Size size2 = lVar5.f6030k;
                                gVar.h(-size2.getWidth(), lVar5.f6028i.d() - size2.getWidth());
                                dVar3.b(lVar5.f6029j);
                                gVar.c();
                            }
                        }
                    } else {
                        Log.w("ZoomMap", "drawZoomMap ignore, surfaceTexture is released", new Object[0]);
                    }
                } else {
                    Log.w("ZoomMap", "drawZoomMap ignore, exiting", new Object[0]);
                }
                break;
            case 7:
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, ((P.c) this.b).e.getDisplayTitleString());
                break;
            case 8:
                Rc.a aVar3 = (Rc.a) obj;
                FragmentLiveMasterReview fragmentLiveMasterReview = (FragmentLiveMasterReview) this.b;
                fragmentLiveMasterReview.getClass();
                aVar3.t();
                Bg.l.u(CameraSchedulers.sSDKScheduler, new Be.d(i10, fragmentLiveMasterReview, aVar3));
                break;
            case 9:
                ((InterfaceC1066e) obj).updateTips(((FragmentAmbilight) this.b).f13527m);
                break;
            case 10:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                FragmentCloneProcess fragmentCloneProcess = (FragmentCloneProcess) this.b;
                interfaceC1065d0.H2(2, fragmentCloneProcess.getB(), 20);
                interfaceC1065d0.H2(4, fragmentCloneProcess.getB(), 20);
                break;
            case 11:
                Optional.ofNullable(((AutoHibernationFragment) this.b).getActivity()).ifPresent(new C0741x1((V3.c1) obj, 12));
                break;
            case 12:
                ((androidx.core.util.Consumer) this.b).accept((Location) obj);
                break;
            case 13:
                ((C1325u) this.b).invoke(obj);
                break;
            case 14:
                ((BasePanelFragment) this.b).lambda$onDetach$2((V3.K0) obj);
                break;
            case 15:
                ((com.android.camera.fragment.w) this.b).invoke(obj);
                break;
            case 16:
                final TemplateMakeupsFragment templateMakeupsFragment = (TemplateMakeupsFragment) this.b;
                ((V3.G0) obj).bb(templateMakeupsFragment.f13675a.isEnabled(), new IntSupplier() { // from class: com.android.camera.fragment.beauty.K
                    @Override // java.util.function.IntSupplier
                    public final int getAsInt() {
                        TemplateMakeupsFragment templateMakeupsFragment2 = templateMakeupsFragment;
                        templateMakeupsFragment2.getClass();
                        if (C3290b.U()) {
                            return templateMakeupsFragment2.getResources().getDimensionPixelSize(R.dimen.d4u);
                        }
                        Resources resources = templateMakeupsFragment2.getResources();
                        return (int) (resources.getDimension(R.dimen.bbo) + resources.getDimension(R.dimen.dhr) + C3290b.z());
                    }
                });
                break;
            case 17:
                C2295H c2295h = (C2295H) obj;
                FragmentTopMenu fragmentTopMenu = (FragmentTopMenu) this.b;
                fragmentTopMenu.getClass();
                String str2 = c2295h.i(c2295h.g()).f12802n;
                if (!str2.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                    fragmentTopMenu.f14816x.setContentDescription(fragmentTopMenu.getResources().getQuantityString(R.plurals.eon, Integer.parseInt(str2), Integer.valueOf(Integer.parseInt(str2))));
                } else {
                    fragmentTopMenu.f14816x.setContentDescription(fragmentTopMenu.getResources().getString(R.string.ewu));
                }
                break;
            case 18:
                ((SuperMoonModule) this.b).lambda$beginParallelProcess$10((b.C0201b) obj);
                break;
            case 19:
                ((VideoModule) this.b).lambda$doStopUI$33((V3.c1) obj);
                break;
            case 20:
                ((SlowMotionModule) this.b).lambda$slowMotionSuperClickEvent$6((V3.S0) obj);
                break;
            case 21:
                ((C1622m0) this.b).invoke(obj);
                break;
            case 22:
                ((C1325u) this.b).invoke(obj);
                break;
            case 23:
                ((C1639v0) this.b).invoke(obj);
                break;
            case 24:
                ((C1647z0) this.b).invoke(obj);
                break;
            case 25:
                ((O1.f) this.b).invoke(obj);
                break;
            case 26:
                ((C1639v0) this.b).invoke(obj);
                break;
            case 27:
                ((C1622m0) this.b).invoke(obj);
                break;
            case 28:
                ((O1.f) this.b).invoke(obj);
                break;
            default:
                ((com.android.camera2.compat.theme.custom.mm.top.editor.d) this.b).invoke(obj);
                break;
        }
    }
}
