package c4;

import com.android.camera.module.BaseModule;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import io.reactivex.functions.Action;

/* JADX INFO: renamed from: c4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1424a implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11658a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1424a(Object obj, int i10) {
        this.f11658a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.nj(com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule):void */
    @Override // io.reactivex.functions.Action
    public final void run() throws Exception {
        switch (this.f11658a) {
            case 0:
                ((AbstractC1425b) this.b).c();
                break;
            case 1:
                ((BaseModule) this.b).lambda$startFaceDetection$34();
                break;
            default:
                ((DualVideoRecordModule) this.b).lambda$startVideoRecording$7();
                break;
        }
    }
}
