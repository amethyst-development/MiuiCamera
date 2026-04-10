package A3;

import V3.InterfaceC1086o;
import com.android.camera.module.video.ProVideoModule;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0700k implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f706a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ C0700k(boolean z4, int i10) {
        this.f706a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f706a) {
            case 0:
                ((InterfaceC1086o) obj).af(!this.b);
                break;
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof ProVideoModule) {
                    ((ProVideoModule) j10).configAudioMapRecorder(!this.b);
                }
                break;
            case 2:
                V3.B b = (V3.B) obj;
                if (!this.b) {
                    V3.B.impl().ifPresent(new V1.v(9));
                } else {
                    b.cc();
                }
                break;
            default:
                ((V3.c1) obj).alertFlashFrontAdjustSwitchLayout(true, this.b);
                break;
        }
    }
}
