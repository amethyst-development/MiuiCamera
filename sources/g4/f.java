package g4;

import S3.g;
import V3.InterfaceC1066e;
import V3.InterfaceC1068f;
import V3.InterfaceC1086o;
import com.android.camera.data.data.j;
import com.android.camera.module.AmbilightModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoBase;
import e6.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements b<i.a[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f22213a;

    public f(WeakReference<J> weakReference) {
        this.f22213a = weakReference;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e9  */
    @Override // g4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(i.a[] aVarArr) {
        boolean z4;
        i.a[] aVarArr2 = aVarArr;
        if (aVarArr2 == null || aVarArr2.length <= 0) {
            return;
        }
        C2631a.a("(StateClass)scenes size:" + aVarArr2.length);
        int length = aVarArr2.length;
        for (int i10 = 0; i10 < length; i10++) {
            i.a aVar = aVarArr2[i10];
            C2631a.a("(StateClass)->" + aVar.toString());
            int i11 = aVar.f21620a;
            int i12 = aVar.b;
            if (i11 == 4) {
                ArrayList<d> arrayList = c.f22211a;
                if (arrayList != null) {
                    for (d dVar : arrayList) {
                        if (dVar.f22212a == i11) {
                            float f10 = i12;
                            z4 = dVar.b != f10;
                            dVar.b = f10;
                            if (z4) {
                                i.a[] aVarArr3 = {aVar};
                                WeakReference<J> weakReference = this.f22213a;
                                if (weakReference.get() != null) {
                                    J j10 = weakReference.get();
                                    if (j10 instanceof LongExposureModule) {
                                        LongExposureModule longExposureModule = (LongExposureModule) j10;
                                        if (j.U(longExposureModule.getExposureMode())) {
                                            longExposureModule.updateTripodAsdEnable(i12 != 0);
                                            InterfaceC1066e.impl().ifPresent(new Zc.c(27));
                                            Optional optionalD = g.a.f8386a.d(InterfaceC1068f.class);
                                            boolean zIsShowing = optionalD.isPresent() ? ((InterfaceC1068f) optionalD.get()).isShowing() : false;
                                            Optional<InterfaceC1086o> optionalImpl = InterfaceC1086o.impl();
                                            if (optionalImpl.isPresent()) {
                                                optionalImpl.get().ib(40, (i12 == 0 || zIsShowing) ? false : true, Z.a.f().g("pref_camera_tripod_key", true), new Object[0]);
                                            }
                                        } else if (j10 instanceof Camera2Module) {
                                            Camera2Module camera2Module = (Camera2Module) j10;
                                            camera2Module.setAsdScenes(aVarArr3);
                                            camera2Module.updatePreferenceInWorkThread(59);
                                        } else if (j10 instanceof AmbilightModule) {
                                            AmbilightModule ambilightModule = (AmbilightModule) j10;
                                            ambilightModule.setAsdScenes(aVarArr3);
                                            ambilightModule.updatePreferenceInWorkThread(59);
                                        }
                                        if (j10 instanceof VideoBase) {
                                            VideoBase videoBase = (VideoBase) j10;
                                            if (videoBase.mUserRecordSetting.g(videoBase.getActualCameraId())) {
                                                videoBase.updateTripodState(i12);
                                            }
                                        }
                                    }
                                }
                            } else {
                                C2631a.a("ON_TRIPOD scene no change");
                            }
                        }
                    }
                    z4 = false;
                    if (z4) {
                    }
                } else {
                    z4 = false;
                    if (z4) {
                    }
                }
            }
        }
    }
}
