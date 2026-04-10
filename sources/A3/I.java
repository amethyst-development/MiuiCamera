package A3;

import V3.InterfaceC1084n;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f492a;
    public final /* synthetic */ int b;

    public /* synthetic */ I(int i10, int i11) {
        this.f492a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f492a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                int moduleIndex = j10.getModuleIndex();
                int i10 = this.b;
                if (moduleIndex == 205) {
                    j10.getUserEventMgr().updatePreferenceInWorkThread(i10);
                }
                if (j10.getModuleIndex() == 163) {
                    j10.getUserEventMgr().updatePreferenceInWorkThread(i10);
                }
                break;
            case 1:
                ((InterfaceC1084n) obj).u9(this.b);
                break;
            default:
                MainTopBar.lambda$notifyDataChanged$42(this.b, (f0.m0) obj);
                break;
        }
    }
}
