package A3;

import A.C0628t2;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1070g;
import V3.InterfaceC1087o0;
import V3.InterfaceC1094s0;
import android.text.Editable;
import androidx.fragment.app.FragmentActivity;
import b0.C1291c0;
import b0.C1309l0;
import com.android.camera.R;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.FilmDreamModule;
import com.android.camera.module.LongExposureModule;
import com.android.camera.ui.DragLayout;
import com.android.camera2.compat.theme.custom.mm.top.C1628p0;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: renamed from: A3.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0713o implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f778a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0713o(Object obj, int i10) {
        this.f778a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String string;
        Object[] objArr = 0;
        Object obj2 = this.b;
        switch (this.f778a) {
            case 0:
                ((com.android.camera.module.J) obj).getUserEventMgr().updatePreferenceInWorkThread((int[]) obj2);
                break;
            case 1:
                V3.c1 c1Var = (V3.c1) obj;
                Q0 q02 = (Q0) obj2;
                q02.getClass();
                C0996g c0996gO = F3.f.T().O(F3.f.T().x());
                if (C0998h.F3(c0996gO)) {
                    string = q02.f565a.getString(C0998h.t0(c0996gO) ? R.string.gt3 : R.string.gt4);
                } else if (C0998h.t0(c0996gO) || C3593b.C0436b.f29857a.e.h5()) {
                    string = q02.f565a.getString(R.string.gt5);
                } else {
                    string = ((Boolean) Optional.ofNullable((C1291c0) Z.a.a().v(C1291c0.class)).map(new C0711n0(b0.b1.g(Integer.parseInt("8"), 30), objArr == true ? 1 : 0)).orElse(Boolean.FALSE)).booleanValue() ? q02.f565a.getString(R.string.gt1, new Object[]{"60"}) : q02.f565a.getString(R.string.gt2, new Object[]{"60"});
                }
                c1Var.alertRecommendDescTip("track_focus_desc", 0, string, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 2:
                ((a4.c) obj).c0(Float.valueOf(((C1309l0) obj2).getDefaultValue(225)).floatValue(), 0);
                break;
            case 3:
                C3.c0 c0Var = (C3.c0) obj2;
                ((InterfaceC1087o0) obj).pa(c0Var.f1441m, c0Var.f1439k, c0Var.f1436h ? 1.0f : c0Var.f1067a.getZoomManager().F1(), c0Var.f1067a.getCameraManager().G0() == 1);
                break;
            case 4:
                L0.Y y10 = (L0.Y) obj;
                L0.X x2 = (L0.X) obj2;
                x2.getClass();
                if (y10.a() == M0.g.MAIN_SOURCE) {
                    y10.h();
                    x2.m();
                    x2.c(false);
                }
                break;
            case 5:
                ((J2.b) obj2).invoke(obj);
                break;
            case 6:
                com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) obj;
                O1.r rVar = (O1.r) obj2;
                String str = dVar.f12804p;
                rVar.getClass();
                if (!str.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                    rVar.f5956f.add(dVar.f12804p);
                }
                break;
            case 7:
                ((R3.i) obj2).f8150c.getClass();
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, O9.f.pref_manual_exposure_title_abbr);
                break;
            case 8:
                ((J2.b) obj2).invoke(obj);
                break;
            case 9:
                WatermarkEditActivity watermarkEditActivity = (WatermarkEditActivity) obj;
                String string2 = ((Editable) obj2).toString();
                int i10 = WatermarkEditActivity.f18505n;
                int iNi = watermarkEditActivity.Ni(string2);
                watermarkEditActivity.f18508h.setText(watermarkEditActivity.getString(Sa.h.watermark_count_format, new Object[]{Integer.valueOf(iNi), Integer.valueOf(watermarkEditActivity.Li())}));
                if (C0628t2.f402f.d) {
                    watermarkEditActivity.f18508h.setContentDescription(watermarkEditActivity.getResources().getString(Sa.h.accessibility_watermark_count_tip, watermarkEditActivity.getResources().getQuantityString(Sa.g.accessibility_watermark_characters_inputted, iNi, Integer.valueOf(iNi)), watermarkEditActivity.getResources().getQuantityString(Sa.g.accessibility_watermark_characters_max, watermarkEditActivity.Li(), Integer.valueOf(watermarkEditActivity.Li()))));
                }
                break;
            case 10:
                ((N2.e) obj2).invoke(obj);
                break;
            case 11:
                ((BasePanelFragment) obj2).lambda$onAttach$1((V3.K0) obj);
                break;
            case 12:
                ((FragmentTopAlert) obj2).lambda$addViewToTipLayout$11((S3.j) obj);
                break;
            case 13:
                Camera2Module.lambda$isTransitQueueFull$12((AtomicBoolean) obj2, (V3.U) obj);
                break;
            case 14:
                ((FilmDreamModule) obj2).lambda$startVideoRecording$2((FragmentActivity) obj);
                break;
            case 15:
                ((LongExposureModule) obj2).lambda$updateRecordingTime$7((InterfaceC1070g) obj);
                break;
            case 16:
                boolean z4 = DragLayout.f16062r;
                DragLayout dragLayout = (DragLayout) obj2;
                dragLayout.getClass();
                ((g5.d) obj).E8(new A.Z(dragLayout, 17));
                break;
            case 17:
                ((N2.e) obj2).invoke(obj);
                break;
            case 18:
                ((J2.b) obj2).invoke(obj);
                break;
            case 19:
                ((J2.b) obj2).invoke(obj);
                break;
            case 20:
                ((com.android.camera2.compat.theme.custom.mm.top.O0) obj2).invoke(obj);
                break;
            case 21:
                ((com.android.camera2.compat.theme.custom.mm.top.S0) obj2).invoke(obj);
                break;
            case 22:
                ((C1628p0) obj2).invoke(obj);
                break;
            case 23:
                ((com.android.camera2.compat.theme.custom.mm.top.i1) obj2).invoke(obj);
                break;
            case 24:
                ((com.android.camera2.compat.theme.custom.mm.top.i1) obj2).invoke(obj);
                break;
            case 25:
                ((MiLiveMasterModule) obj2).lambda$startVideoRecording$4((FragmentActivity) obj);
                break;
            case 26:
                ((J2.b) obj2).invoke(obj);
                break;
            default:
                V3.V v2 = (V3.V) obj;
                Log.d("ScreenLightCallbackImpl", "stopScreenLight: protocol = " + v2 + ",module = " + ((com.android.camera.module.J) obj2), new Object[0]);
                v2.a9();
                break;
        }
    }
}
