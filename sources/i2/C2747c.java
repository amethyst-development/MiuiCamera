package i2;

import V3.N0;
import b1.InterfaceC1337a;
import j6.C2797b;
import java.util.function.Consumer;
import miui.hardware.display.DisplayFeatureManager;
import v3.C3449A;

/* JADX INFO: renamed from: i2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2747c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22570a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2747c(Object obj, int i10) {
        this.f22570a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f22570a) {
            case 0:
                ((N0) obj).resetData((com.android.camera.data.data.c) this.b);
                break;
            default:
                ((InterfaceC1337a) obj).fa(((C3449A) this.b).b);
                if ("lcd".equals(C2797b.f22999o)) {
                    try {
                        DisplayFeatureManager.getInstance().setScreenEffect(7, 3);
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
        }
    }
}
