package A3;

import P5.AbstractC0984a;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0688h implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f693a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0688h(String str, int i10) {
        this.f693a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f693a) {
            case 0:
                ((Yc.b) obj).Xb(this.b);
                break;
            case 1:
                ((V3.B) obj).Q1(this.b);
                break;
            case 2:
                ((V3.c1) obj).alertTopBarOperationTip("eis", 0, this.b);
                break;
            default:
                CinemasterModule.lambda$updateExposureTime$1(this.b, (AbstractC0984a) obj);
                break;
        }
    }
}
