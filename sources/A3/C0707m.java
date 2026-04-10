package A3;

import P5.AbstractC0984a;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0707m implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f770a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0707m(String str, int i10) {
        this.f770a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f770a) {
            case 0:
                ((V3.U) obj).callRemoteOnReferenceTypeChanged(this.b);
                break;
            case 1:
                ((V3.U) obj).callRemoteOnCenterMarkChanged(this.b);
                break;
            case 2:
                ((V3.c1) obj).alertTopBarOperationTip("handle_camera_function", 0, this.b);
                break;
            case 3:
                ((V3.B) obj).Cc(Float.valueOf(this.b).floatValue());
                break;
            case 4:
                ((V3.c1) obj).alertUpdateValue(1, 0, this.b);
                break;
            case 5:
                ((V3.B) obj).Ta(this.b);
                break;
            default:
                ProRecModule.lambda$updateExposureTime$4(this.b, (AbstractC0984a) obj);
                break;
        }
    }
}
