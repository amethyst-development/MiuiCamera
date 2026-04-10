package A;

import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import io.reactivex.functions.Action;
import java.io.File;
import java.util.Optional;

/* JADX INFO: renamed from: A.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0618r2 implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f375a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0618r2(Object obj, int i10) {
        this.f375a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.f375a) {
            case 0:
                Camera.i iVar = (Camera.i) this.b;
                iVar.getClass();
                LogK.d("CameraRunnable", "release surfaceTexture ...");
                Optional.ofNullable(iVar.f12137a.get()).map(new C0586l(1)).ifPresent(new G(1));
                return;
            default:
                com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c cVar = (com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c) this.b;
                Log.d(cVar.f15320a, "onCancel", new Object[0]);
                cVar.e = true;
                File file = cVar.b;
                if (file != null) {
                    file.delete();
                    return;
                } else {
                    kotlin.jvm.internal.l.n("shadowFile");
                    throw null;
                }
        }
    }
}
