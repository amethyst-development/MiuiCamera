package A;

import A3.C0727t;
import F1.C0865d;
import L0.C0929v;
import L0.InterfaceC0915g;
import M0.f;
import P5.C0998h;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1070g;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.View;
import b0.C1291c0;
import b0.C1293d0;
import b0.C1318q;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.night.photo.NightModule;
import com.android.camera.features.mode.street.ui.FragmentStreetWorkspace;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.log.Log;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera.ui.seekbar.TimerBurstSeekBar;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.android.camera2.compat.theme.custom.mm.top.C1626o0;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocShot;
import f0.C2295H;
import g6.C2634a;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import p5.C3136b;
import p5.InterfaceC3137c;
import w7.C3593b;

/* JADX INFO: renamed from: A.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0655z implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f430a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0655z(Object obj, int i10) {
        this.f430a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.night.photo.NightModule.Ei(com.android.camera.features.mode.night.photo.NightModule, com.android.camera.module.K):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 1;
        Object obj2 = this.b;
        switch (this.f430a) {
            case 0:
                int i11 = ActivityBase.f11951V0;
                ((com.android.camera.module.J) obj).getSurfaceTextureMgr().onSurfaceTextureUpdated((Q0.b) obj2);
                break;
            case 1:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((InterfaceC1070g) obj).hc(((Camera) obj2).f11995o);
                break;
            case 2:
                ((NightModule) obj2).lambda$updateEnablePreviewThumbnail$0((com.android.camera.module.K) obj);
                break;
            case 3:
                InterfaceC1098u0 interfaceC1098u0 = (InterfaceC1098u0) obj;
                KeyEvent keyEvent = (KeyEvent) obj2;
                if (keyEvent.getAction() == 0) {
                    interfaceC1098u0.C4(3);
                } else if (keyEvent.getAction() == 1) {
                    interfaceC1098u0.C4(-4);
                }
                break;
            case 4:
                InterfaceC1064d interfaceC1064d = (InterfaceC1064d) obj2;
                if (interfaceC1064d != null) {
                    interfaceC1064d.b();
                }
                break;
            case 5:
                Me.t tVar = (Me.t) obj;
                ((boolean[]) obj2)[0] = tVar.f5555a;
                tVar.f5555a = false;
                break;
            case 6:
                ((Bg.o) obj2).invoke(obj);
                break;
            case 7:
                f.a aVar = (f.a) obj;
                C0929v c0929v = (C0929v) obj2;
                ArrayList<InterfaceC0915g> arrayList = c0929v.f4617a;
                if (arrayList.stream().noneMatch(new C0865d(aVar, i10))) {
                    arrayList.add(c0929v.a(aVar.f5073a));
                    com.android.camera.data.data.v.g().getClass();
                }
                break;
            case 8:
                V3.c1 c1Var = (V3.c1) obj;
                M5.g gVar = (M5.g) obj2;
                gVar.getClass();
                V3.e1.impl().ifPresent(new C0727t(17));
                boolean zBooleanValue = ((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue();
                boolean zX = com.android.camera.data.data.j.X();
                int i12 = gVar.f5106c;
                if (zX) {
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (!c3593b.e.e4()) {
                        if (!zBooleanValue || i12 == 167) {
                            C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
                            c1293d0.getClass();
                            Resources resources = Global.getContext().getResources();
                            int iR = C0998h.R(c1293d0.e);
                            int i13 = O9.f.ultra_pixel_zoom_no_support_tip;
                            int i14 = O9.f.ultra_pixel_48mp;
                            String string = resources.getString(i13, resources.getString(i14));
                            switch (iR) {
                                case 1:
                                    string = resources.getString(i13, resources.getString(i14));
                                    break;
                                case 2:
                                    string = resources.getString(i13, resources.getString(O9.f.ultra_pixel_64mp));
                                    break;
                                case 3:
                                    string = resources.getString(i13, resources.getString(O9.f.ultra_pixel_108mp));
                                    break;
                                case 4:
                                    string = resources.getString(i13, resources.getString(O9.f.ultra_pixel_50mp));
                                    if (c1293d0.f11280m && Z.a.i().B()) {
                                        string = resources.getString(i13, resources.getString(O9.f.ultra_pixel_xxxmp));
                                    }
                                    break;
                                case 5:
                                    string = resources.getString(i13, resources.getString(O9.f.ultra_pixel_100mp));
                                    break;
                                case 6:
                                    string = resources.getString(i13, resources.getString(O9.f.ultra_pixel_xxxmp));
                                    break;
                                case 7:
                                    string = resources.getString(i13, resources.getString(O9.f.ultra_pixel_32mp));
                                    break;
                            }
                            c1Var.alertRecommendTipHint(0, string, 1000L);
                        } else {
                            c3593b.z();
                        }
                    }
                }
                b0.V v2 = (b0.V) Z.a.a().v(b0.V.class);
                if (v2.isSwitchOn(i12)) {
                    if (!v2.l(i12)) {
                        c1Var.alertRecommendTipHint(0, Global.getApplication().getResources().getString(t9.c.manually_raw_tip), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    } else {
                        c1Var.alertRecommendTipHint(0, Global.getApplication().getResources().getString(t9.c.manually_ultra_raw_tip), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    }
                }
                break;
            case 9:
                ((Bg.o) obj2).invoke(obj);
                break;
            case 10:
                ((Bg.o) obj2).invoke(obj);
                break;
            case 11:
                FragmentStreetWorkspace.Ki((FragmentStreetWorkspace) obj2, (V3.W0) obj);
                break;
            case 12:
                ((R3.m) obj2).f8156c.getClass();
                ((X3.c) obj).notifySpecifyDataSetChange(O9.f.pref_camera_iso_title_abbr);
                break;
            case 13:
                int i15 = FragmentBottomAction.f13776r0;
                ((InterfaceC1088p) obj).onCameraPickerClicked((View) obj2);
                break;
            case 14:
                ((FragmentFriendHost) obj2).lambda$handleTimeBurst$3((V3.A0) obj);
                break;
            case 15:
                int i16 = FragmentDocShot.f18492c;
                ((Za.c) obj2).invoke(obj);
                break;
            case 16:
                ((C1318q) obj2).invoke(obj);
                break;
            case 17:
                ((C1318q) obj2).invoke(obj);
                break;
            case 18:
                ((BasePanelFragment) obj2).lambda$unloadFragment$4((InterfaceC1065d0) obj);
                break;
            case 19:
                final C2295H c2295h = (C2295H) obj;
                final FragmentTopMenu fragmentTopMenu = (FragmentTopMenu) obj2;
                fragmentTopMenu.getClass();
                int[] iArr = {1, c2295h.getItems().size() - 1};
                TimerBurstSeekBar timerBurstSeekBar = fragmentTopMenu.f14811u;
                Global.getContext().getColor(Sb.b.white_alpha_12);
                timerBurstSeekBar.setSeekBarConfig(new C3136b(iArr, c2295h.g(), 0, 0.0f, 1, new I2.p(c2295h, 5), true, Y.a.f10219f.m() ? R.style.h4g : R.style.h4f, C2634a.b(), com.android.camera.data.data.o.x(), true, false, new com.android.camera.fragment.top.G(), new InterfaceC3137c() { // from class: com.android.camera.fragment.top.B
                    @Override // p5.InterfaceC3137c
                    public final void G6(TimerBurstSeekBar timerBurstSeekBar2, float f10, int i17, int i18) {
                        FragmentTopMenu.ud(fragmentTopMenu, c2295h, timerBurstSeekBar2, i17);
                    }
                }));
                fragmentTopMenu.f14811u.setNeedDrawMax(false);
                break;
            case 20:
                RectF rectFXf = ((InterfaceC1087o0) obj).xf();
                VideoBase videoBase = (VideoBase) obj2;
                if (rectFXf.left == 0.0f || rectFXf.top == 0.0f || rectFXf.right == 0.0f || rectFXf.bottom == 0.0f) {
                    videoBase.setSendFaceViewRect(false);
                } else {
                    RectF rectF = new RectF(rectFXf);
                    Rect rect = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    if (!((C1291c0) Z.a.a().v(C1291c0.class)).g() && com.android.camera.data.data.o.k0(videoBase.getModuleIndex())) {
                        boolean z7 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.getClass();
                        if (D.a.b() && com.android.camera.data.data.j.B(videoBase.getModuleIndex())) {
                            Log.d("VideoFaceDetectionCbImp", B2.f(rect, "onFaceDetected: setTrackRect rect="), new Object[0]);
                            videoBase.setTrackRect(rect, 2);
                        }
                    }
                    videoBase.setSendFaceViewRect(true);
                }
                break;
            case 21:
                ((VideoModule) obj2).lambda$updateMotionDetectionRect$55((V3.S0) obj);
                break;
            case 22:
                ((V3.c1) obj).setVolumeValue((float[]) obj2);
                break;
            case 23:
                ((SlowMotionModule) obj2).lambda$consumeMotionResult$11((V3.S0) obj);
                break;
            case 24:
                ((BaseFilterFragment) obj2).lambda$initData$0((com.android.camera.data.data.d) obj);
                break;
            case 25:
                ((C1626o0) obj2).invoke(obj);
                break;
            case 26:
                ((C1626o0) obj2).invoke(obj);
                break;
            case 27:
                ((com.android.camera2.compat.theme.custom.mm.top.G0) obj2).invoke(obj);
                break;
            case 28:
                ((com.android.camera2.compat.theme.custom.mm.top.G0) obj2).invoke(obj);
                break;
            default:
                ((Za.c) obj2).invoke(obj);
                break;
        }
    }
}
