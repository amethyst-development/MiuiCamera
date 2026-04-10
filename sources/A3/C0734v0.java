package A3;

import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import com.android.camera.fragment.beauty.TsBeautyParamsFragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import h1.InterfaceC2673a;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0734v0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f830a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0734v0(boolean z4, int i10) {
        this.f830a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f830a) {
            case 0:
                ((InterfaceC1086o) obj).ib(40, true, z4, new Object[0]);
                break;
            case 1:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                int i10 = FragmentBottomAction.f13776r0;
                if (!z4 && interfaceC1065d0.M8(2, 16)) {
                    interfaceC1065d0.H2(2, 1, 20);
                    break;
                }
                break;
            case 2:
                ((e0.e) obj).h(z4);
                break;
            case 3:
                ((InterfaceC2673a) obj).changeViewAccessibility(z4);
                break;
            case 4:
                com.android.camera.data.data.w wVar = (com.android.camera.data.data.w) obj;
                if (!Arrays.asList(TsBeautyParamsFragment.f13685d0).contains(wVar.f12825c)) {
                    wVar.f12827g = false;
                } else if (!z4) {
                    wVar.f12827g = false;
                } else {
                    Log.d("TsBeautyParamsFragmentMM", "disable mutex item :" + wVar.f12825c, new Object[0]);
                    wVar.f12827g = true;
                }
                break;
            default:
                ((V3.c1) obj).updateRecordingTimeStyle(z4);
                break;
        }
    }
}
