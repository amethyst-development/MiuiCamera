package K2;

import A3.H0;
import V3.InterfaceC1064d;
import android.graphics.Bitmap;
import com.android.camera.data.observeable.RxData;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.U0;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4222a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f4222a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f4222a) {
            case 0:
                ((g) this.b).invoke(obj);
                break;
            case 1:
                E3.i iVar = (E3.i) obj;
                FragmentFilmDreamProcess fragmentFilmDreamProcess = (FragmentFilmDreamProcess) this.b;
                fragmentFilmDreamProcess.getClass();
                if (iVar.b()) {
                    fragmentFilmDreamProcess.f14196k.setImageBitmap((Bitmap) iVar.get());
                }
                break;
            case 2:
                FragmentTimeBackflowProcess fragmentTimeBackflowProcess = (FragmentTimeBackflowProcess) this.b;
                fragmentTimeBackflowProcess.getClass();
                fragmentTimeBackflowProcess.Td(((Integer) ((RxData.c) obj).f12835a).intValue());
                break;
            case 3:
                CaptureModule captureModule = CaptureModule.this;
                if (!captureModule.isBlockSnap() && !captureModule.isDoingAction() && ((Boolean) InterfaceC1064d.impl().map(new H0(10)).orElse(Boolean.FALSE)).booleanValue()) {
                    Log.d("CaptureModule", "checkDraggingEnable can do multi capture ", new Object[0]);
                    captureModule.mWaitProcessDisposable.dispose();
                    break;
                }
                break;
            default:
                ((U0) this.b).invoke(obj);
                break;
        }
    }
}
