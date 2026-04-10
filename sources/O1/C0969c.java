package O1;

import P5.AbstractC0984a;
import V3.InterfaceC1076j;
import android.hardware.camera2.CameraCaptureSession;
import android.view.MotionEvent;
import com.android.camera.R;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Function;

/* JADX INFO: renamed from: O1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0969c implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5935a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0969c(Object obj, int i10) {
        this.f5935a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5935a) {
            case 0:
                return (Boolean) ((Eg.B) this.b).invoke(obj);
            case 1:
                return (Boolean) ((Eg.B) this.b).invoke(obj);
            case 2:
                return (Boolean) ((Eg.B) this.b).invoke(obj);
            case 3:
                return DualVideoModuleBase.lambda$onPreviewSessionSuccess$31((CameraCaptureSession) this.b, (AbstractC0984a) obj);
            case 4:
                FragmentBottomMenuBase fragmentBottomMenuBase = (FragmentBottomMenuBase) this.b;
                fragmentBottomMenuBase.getClass();
                return Integer.valueOf(((InterfaceC1076j) obj).getHeight() - fragmentBottomMenuBase.getResources().getDimensionPixelSize(R.dimen.dhw));
            default:
                return Boolean.valueOf(((a4.b) obj).J6((MotionEvent) this.b));
        }
    }
}
