package A3;

import A.C0534a2;
import A.C0558f1;
import L0.C0910b;
import L0.Y;
import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1072h;
import V3.InterfaceC1088p;
import V3.InterfaceC1092r0;
import a4.InterfaceC1160a;
import android.view.View;
import androidx.view.MutableLiveData;
import b0.C1316p;
import com.android.camera.R;
import com.android.camera.fragment.FragmentMasterFilter;
import com.android.camera.fragment.beauty.BaseBeautyMakeupFragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.mm.top.C1600c0;
import com.android.camera2.compat.theme.custom.mm.top.C1608f0;
import com.android.camera2.compat.theme.custom.mm.top.C1645y0;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import h2.C2680g;
import java.util.HashSet;
import java.util.function.Consumer;
import s0.C3290b;

/* JADX INFO: renamed from: A3.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0693i0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f699a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0693i0(Object obj, int i10) {
        this.f699a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Q0 q02;
        Object obj2 = this.b;
        switch (this.f699a) {
            case 0:
                q02 = (Q0) obj2;
                q02.getClass();
                String componentValue = ((f0.f0) Z.a.i().v(f0.f0.class)).getComponentValue(160);
                AbstractC0984a abstractC0984aR = ((com.android.camera.module.J) obj).getCameraManager().r();
                if (abstractC0984aR != null) {
                    abstractC0984aR.E0(null);
                    abstractC0984aR.F0(null);
                    abstractC0984aR.G0(null);
                }
                componentValue.getClass();
                switch (componentValue) {
                    case "1":
                        q02.h8().ifPresent(new C0558f1(11));
                        break;
                    case "2":
                        q02.h8().ifPresent(new C0534a2(6));
                        break;
                    case "3":
                        q02.h8().ifPresent(new C0742y(4));
                        break;
                }
                Log.d("ConfigChangeImpl", "resetSoftlight: mode = ".concat(componentValue), new Object[0]);
                break;
            case 1:
                ((LongExposureModule) ((com.android.camera.module.J) obj2)).updatePreferenceInWorkThread(59);
                ((InterfaceC1066e) obj).updateTips(0);
                break;
            case 2:
                ((V3.B) obj).g2(((C0699j2) obj2).b.getModuleIndex());
                break;
            case 3:
                FragmentVideoPrompter fragmentVideoPrompter = (FragmentVideoPrompter) obj2;
                fragmentVideoPrompter.getClass();
                if (((InterfaceC1065d0) obj).Wb(5, 236) && C3290b.S()) {
                    fragmentVideoPrompter.f15010i0 = true;
                    fragmentVideoPrompter.f14996a.setScaleX(-1.0f);
                    break;
                }
                break;
            case 4:
                ((Y.a) obj).b(((C0910b) obj2).f4562a);
                break;
            case 5:
                ((V3.r) obj).B7((View) obj2);
                break;
            case 6:
                FragmentBottomAction.Gd((FragmentBottomAction) obj2, (InterfaceC1088p) obj);
                break;
            case 7:
                ((C1316p) obj2).invoke(obj);
                break;
            case 8:
                ((FragmentMasterFilter) obj2).f13398n.add(new MutableLiveData());
                break;
            case 9:
                ((InterfaceC1092r0) obj).Wg(((BaseBeautyMakeupFragment) obj2).getContext().getColor(Y.a.f10219f.b ? R.color.beauty_func_back_halo_mm : R.color.beauty_func_back_mm), "AI_BEAUTY");
                break;
            case 10:
                ((FragmentTopAlert) obj2).lambda$updateProVideoRecordingSimpleView$55((V3.G0) obj);
                break;
            case 11:
                ((VideoModule) obj2).lambda$onStartRecorderSucceed$27((InterfaceC1160a) obj);
                break;
            case 12:
                V3.c1 c1Var = (V3.c1) obj;
                c1Var.updateHistogramStatsData((int[]) obj2);
                c1Var.refreshHistogramStatsView();
                break;
            case 13:
                ((com.android.camera2.compat.theme.common.e) obj2).invoke(obj);
                break;
            case 14:
                ((InterfaceC1072h) obj).U5((V3.Y) obj2);
                break;
            case 15:
                ((C1608f0) obj2).invoke(obj);
                break;
            case 16:
                ((com.android.camera2.compat.theme.custom.mm.top.Z) obj2).invoke(obj);
                break;
            case 17:
                ((J2.c) obj2).invoke(obj);
                break;
            case 18:
                ((C1645y0) obj2).invoke(obj);
                break;
            case 19:
                ((C1645y0) obj2).invoke(obj);
                break;
            case 20:
                ((C1600c0) obj2).invoke(obj);
                break;
            case 21:
                ((com.android.camera2.compat.theme.custom.mm.top.X0) obj2).invoke(obj);
                break;
            case 22:
                ((com.android.camera2.compat.theme.custom.mm.top.Z0) obj2).invoke(obj);
                break;
            case 23:
                ((LiveModuleSubVV) obj2).lambda$startSaveToLocal$11((Y3.g) obj);
                break;
            case 24:
                ((J2.c) obj2).invoke(obj);
                break;
            default:
                ((HashSet) obj2).add(Integer.valueOf(((C2680g.a) obj).b.b));
                break;
        }
    }
}
