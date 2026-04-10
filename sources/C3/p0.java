package C3;

import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import com.android.camera.fragment.top.FragmentTopAlert;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1554a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ p0(boolean z4, int i10) {
        this.f1554a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f1554a) {
            case 0:
                ((InterfaceC1086o) obj).ib(7, false, this.b, new Object[0]);
                break;
            default:
                FragmentTopAlert.lambda$handleProVideoRecordingSimple$46(this.b, (InterfaceC1065d0) obj);
                break;
        }
    }
}
