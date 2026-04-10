package T1;

import P5.AbstractC0984a;
import V3.InterfaceC1066e;
import V3.N0;
import android.view.View;
import android.widget.FrameLayout;
import com.android.camera.fragment.ambilight.FragmentAmbilight;
import com.android.camera.fragment.fastmotion.FragmentFastMotionPro;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8504a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8505c;

    public /* synthetic */ b(Object obj, int i10, int i11) {
        this.f8504a = i11;
        this.f8505c = obj;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8504a) {
            case 0:
                ((InterfaceC1066e) obj).onSceneModeSelect(this.b, ((FragmentAmbilight) this.f8505c).f13527m);
                break;
            case 1:
                ((N0) obj).resetData((com.android.camera.data.data.c) ((FragmentFastMotionPro) this.f8505c).b.get(this.b));
                break;
            case 2:
                FragmentCineManually.lambda$initLandscapeCineManuallyLayout$5((View) this.f8505c, this.b, (FrameLayout.LayoutParams) obj);
                break;
            default:
                ((DualVideoModuleBase) this.f8505c).lambda$updateSubCameraFocusMode$32(this.b, (AbstractC0984a) obj);
                break;
        }
    }
}
