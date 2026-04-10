package A3;

import A.C0607p0;
import F1.C0866e;
import L0.C0929v;
import L0.InterfaceC0915g;
import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1092r0;
import V3.InterfaceC1094s0;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.InputDevice;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.FragmentReferenceLine;
import com.android.camera.fragment.beauty.BaseBeautyMakeupFragment;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview;
import com.android.camera.module.FilmDreamModule;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoModule;
import com.android.camera.module.pano.PanoramaModuleBase;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.top.C1596a0;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.EndExtraTopBarLayout;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0740x0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f838a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0740x0(Object obj, int i10) {
        this.f838a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.extratopbar.EndExtraTopBarLayout.a(java.util.ArrayList, r2.g):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f838a) {
            case 0:
                ((X3.f) obj).Dh(((f0.f0) this.b).e);
                break;
            case 1:
                ((C0866e) this.b).invoke(obj);
                break;
            case 2:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                C0929v c0929v = (C0929v) this.b;
                c0929v.getClass();
                interfaceC0915g.g(false);
                int iOrdinal = interfaceC0915g.getSelectedIndex().ordinal();
                if (iOrdinal == 1 || iOrdinal == 2) {
                    interfaceC0915g.n(false);
                    interfaceC0915g.e((L0.A) com.android.camera.data.data.v.g().b.a().stream().filter(new Ka.j(interfaceC0915g.getSelectedIndex(), 1)).map(new C0607p0(11)).findAny().orElse(L0.A.UNDEFINED), c0929v.b, true);
                } else {
                    interfaceC0915g.p(false, true);
                }
                break;
            case 3:
                K9.a aVar = (K9.a) obj;
                String str = aVar.f4259a;
                Context context = (Context) this.b;
                if (!L9.i.c(context, "watermarks/", str)) {
                    L9.i.f4835a.getAndAdd(1);
                }
                aVar.e.forEach(new C0681f0(2, context, aVar));
                break;
            case 4:
                FragmentWatermarkPreview.Cb((FragmentWatermarkPreview) this.b, (Bitmap) obj);
                break;
            case 5:
                ((O1.t) this.b).invoke(obj);
                break;
            case 6:
                P5.K.h0(((AbstractC0984a) obj).B(), (byte[]) this.b);
                break;
            case 7:
                ((InterfaceC1065d0) obj).Bd((o3.o) this.b);
                break;
            case 8:
                ((Rc.a) obj).u(((FragmentLiveMasterReview) this.b).f19303t);
                break;
            case 9:
                ((K2.c) this.b).invoke(obj);
                break;
            case 10:
                FragmentReferenceLine fragmentReferenceLine = (FragmentReferenceLine) this.b;
                fragmentReferenceLine.getClass();
                fragmentReferenceLine.R(((S3.d) obj).getRatioUiType());
                break;
            case 11:
                ((InterfaceC1092r0) obj).Wg(((BaseBeautyMakeupFragment) this.b).getContext().getColor(Y.a.f10219f.b ? R.color.beauty_func_back_halo_mm : R.color.beauty_func_back_mm), "AI_BEAUTY");
                break;
            case 12:
                ((FragmentTopAlert) this.b).lambda$alertVideoUltraClear$52((S3.j) obj);
                break;
            case 13:
                ((FilmDreamModule) this.b).lambda$onReviewDoneClicked$3((FragmentActivity) obj);
                break;
            case 14:
                ((LongExposureModule) this.b).lambda$updateRecordingTime$6((V3.c1) obj);
                break;
            case 15:
                ((VideoModule) this.b).lambda$updateRecordStateWhenStopRecording$36((V3.O0) obj);
                break;
            case 16:
                ((PanoramaModuleBase) this.b).lambda$registerSensorListener$2((com.android.camera.module.K) obj);
                break;
            case 17:
                ((FragmentCineManually) this.b).lambda$updateCineManuallyLayout$3((LinearLayout.LayoutParams) obj);
                break;
            case 18:
                MainTopBar.lambda$setTopBarChildViewVisibility$41((r2.g) this.b, (V3.e1) obj);
                break;
            case 19:
                ((MainTopBar) this.b).lambda$onCloseFocusClick$29((V3.c1) obj);
                break;
            case 20:
                ((C1596a0) this.b).invoke(obj);
                break;
            case 21:
                ((O1.t) this.b).invoke(obj);
                break;
            case 22:
                ((com.android.camera2.compat.theme.custom.mm.top.I0) this.b).invoke(obj);
                break;
            case 23:
                ((com.android.camera2.compat.theme.custom.mm.top.J0) this.b).invoke(obj);
                break;
            case 24:
                ((com.android.camera2.compat.theme.custom.mm.top.I0) this.b).invoke(obj);
                break;
            case 25:
                EndExtraTopBarLayout.lambda$updateData$0((ArrayList) this.b, (r2.g) obj);
                break;
            case 26:
                ((DualVideoModuleBase) this.b).lambda$onInactive$53((J0.a) obj);
                break;
            case 27:
                DualVideoModuleBase.lambda$applyZoomForDevices$48((AbstractC0984a) this.b, (M0.i) obj);
                break;
            case 28:
                ((InputDevice) this.b).getId();
                ((V3.D) obj).getClass();
                break;
            default:
                ((InterfaceC1094s0) obj).o3(((b0.T) this.b).findIndexOfValue(SessionDescription.SUPPORTED_SDP_VERSION));
                break;
        }
    }
}
