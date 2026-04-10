package A;

import Xb.C1115e;
import android.graphics.Bitmap;
import com.android.camera.Camera;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity;
import com.android.camera.log.Log;
import com.xiaomi.milive.ui.LiveWorkspaceAdapter;
import h0.C2672g;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.lang.ref.Reference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f180a;
    public final /* synthetic */ Object b;

    public /* synthetic */ W0(Object obj, int i10) {
        this.f180a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object p02) {
        Object obj = this.b;
        switch (this.f180a) {
            case 0:
                E3.l lVar = (E3.l) p02;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Camera camera = (Camera) obj;
                camera.getClass();
                if (!lVar.b()) {
                    return lVar;
                }
                Reference reference = lVar.b;
                if (!((com.android.camera.module.J) reference.get()).getModuleState().isDeparted()) {
                    return lVar;
                }
                Log.d(camera.f12097W0, "cameraSingle: EXCEPTION_CAMERA_OPEN_CANCEL", new Object[0]);
                return new E3.l(225, (com.android.camera.module.J) reference.get());
            case 1:
                return ((WmCustomEditActivity) obj).f15163i.getText().toString().trim();
            case 2:
                Bitmap bitmap = (Bitmap) ((E3.i) p02).get();
                if (bitmap == null) {
                    return Boolean.FALSE;
                }
                C1115e.k(bitmap, (String) obj);
                return Boolean.TRUE;
            case 3:
                return ((LiveWorkspaceAdapter) obj).e.getText().toString().trim();
            case 4:
                Tc.u uVar = (Tc.u) p02;
                ((Tc.w) obj).f8618a = uVar;
                return uVar;
            case 5:
                kotlin.jvm.internal.l.f(p02, "p0");
                return (ObservableSource) ((X2.g) obj).invoke(p02);
            default:
                com.xiaomi.microfilm.vlog.vv.p pVar = (com.xiaomi.microfilm.vlog.vv.p) p02;
                ((C2672g) obj).f22303a = pVar;
                return pVar;
        }
    }
}
