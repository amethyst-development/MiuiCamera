package A3;

import A.C0600n3;
import L0.C0914f;
import L0.InterfaceC0915g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import a4.InterfaceC1160a;
import android.util.Range;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import b0.C1310m;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.seekbar.TimerBurstSeekBar;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import com.android.camera2.compat.theme.custom.mm.top.C1610g0;
import com.android.camera2.compat.theme.custom.mm.top.C1631r0;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import f0.C2297J;
import g6.C2634a;
import java.util.function.Consumer;
import p5.C3136b;
import p5.InterfaceC3137c;
import w7.C3593b;

/* JADX INFO: renamed from: A3.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0745z implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f846a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0745z(F0.g gVar, int i10) {
        this.f846a = 2;
        this.b = gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        switch (this.f846a) {
            case 0:
                ((V3.c1) obj).alertRecommendDescTip("audio_track_desc", 0, ((Q0) this.b).f565a.getString(R.string.f1d), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 1:
                ((InterfaceC1087o0) obj).ca((P5.J[]) this.b);
                break;
            case 2:
                ((F0.g) this.b).f2532f = ((V3.M0) obj).b5();
                break;
            case 3:
                ((C0914f) this.b).d(((M0.i) obj).f5080c, false);
                break;
            case 4:
                ((M0.i) obj).f5079a = ((InterfaceC0915g) this.b).o();
                break;
            case 5:
                ((InterfaceC1160a) obj).ab((Range) this.b);
                break;
            case 6:
                ((InterfaceC1065d0) obj).Bd((o3.o) this.b);
                break;
            case 7:
                ((Rc.a) obj).D2((EffectItem) this.b);
                break;
            case 8:
                int i10 = FragmentBottomAction.f13776r0;
                ((InterfaceC1088p) obj).onCameraPickerClicked((View) this.b);
                break;
            case 9:
                Zc.h hVar = (Zc.h) this.b;
                V3.e1 e1Var = (V3.e1) obj;
                ActivityBase activityBase = hVar.f10573l.get();
                if (activityBase != null) {
                    if (activityBase.Si().f18266i instanceof MimojiVideoModule) {
                        boolean z4 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.p3() || !hVar.f10571j) {
                            e1Var.enableTopBarItem(true, 197, 193, 516, 162);
                        } else {
                            e1Var.disableTopBarItem(false, 193);
                            e1Var.enableTopBarItem(true, 197, 516, 162);
                        }
                    }
                    e1Var.updateConfigItem(193);
                    break;
                }
                break;
            case 10:
                ((C1310m) this.b).invoke(obj);
                break;
            case 11:
                ((com.android.camera.fragment.x) this.b).invoke(obj);
                break;
            case 12:
                final C2297J c2297j = (C2297J) obj;
                final FragmentTopMenu fragmentTopMenu = (FragmentTopMenu) this.b;
                fragmentTopMenu.getClass();
                int[] iArr = {0, c2297j.getItems().size() - 1};
                TimerBurstSeekBar timerBurstSeekBar = fragmentTopMenu.f14809t;
                Global.getContext().getColor(Sb.b.white_alpha_12);
                timerBurstSeekBar.setSeekBarConfig(new C3136b(iArr, c2297j.g(), 0, 0.0f, 1, new C0600n3(c2297j), false, Y.a.f10219f.m() ? R.style.h4g : R.style.h4f, C2634a.b(), com.android.camera.data.data.o.x(), true, false, new com.android.camera.fragment.top.F(), new InterfaceC3137c() { // from class: com.android.camera.fragment.top.C
                    @Override // p5.InterfaceC3137c
                    public final void G6(TimerBurstSeekBar timerBurstSeekBar2, float f10, int i11, int i12) {
                        FragmentTopMenu.wc(fragmentTopMenu, c2297j, timerBurstSeekBar2, i11);
                    }
                }));
                break;
            case 13:
                ((BaseModule) this.b).lambda$configFaceDetection$32((InterfaceC1087o0) obj);
                break;
            case 14:
                ((Camera2Module) this.b).lambda$playCameraSound$11((V3.a1) obj);
                break;
            case 15:
                ((VideoModule) this.b).lambda$onRecordStarted$26((V3.O0) obj);
                break;
            case 16:
                ((com.android.camera2.compat.theme.common.f) this.b).invoke(obj);
                break;
            case 17:
                FragmentCineManually.lambda$updateEVState$17((b0.W0) this.b, (InterfaceC1087o0) obj);
                break;
            case 18:
                ((BaseFilterFragment) this.b).lambda$initCloudFilter$4((com.android.camera.data.data.d) obj);
                break;
            case 19:
                ((Bg.n) this.b).invoke(obj);
                break;
            case 20:
                ((C1610g0) this.b).invoke(obj);
                break;
            case 21:
                ((Bg.n) this.b).invoke(obj);
                break;
            case 22:
                ((C1610g0) this.b).invoke(obj);
                break;
            case 23:
                ((Bg.n) this.b).invoke(obj);
                break;
            case 24:
                ((com.android.camera2.compat.theme.custom.mm.top.T0) this.b).invoke(obj);
                break;
            case 25:
                ((C1631r0) this.b).invoke(obj);
                break;
            case 26:
                ((MiLiveModule) this.b).lambda$resetToIdle$10((FragmentActivity) obj);
                break;
            case 27:
                ((VlogProModule) this.b).lambda$startSaveToLocal$7((V3.s1) obj);
                break;
            case 28:
                ((MimojiModule) this.b).lambda$initMimojiControl$0((FragmentActivity) obj);
                break;
            default:
                ((MimojiVideoModule) this.b).lambda$onReviewDoneClicked$16((FragmentActivity) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0745z(Object obj, int i10) {
        this.f846a = i10;
        this.b = obj;
    }
}
