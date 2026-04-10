package k1;

import c1.AbstractC1412a;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: renamed from: k1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2827b extends AbstractC1412a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23124c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2827b(int i10) {
        super(1);
        this.f23124c = i10;
    }

    @Override // c1.k
    public final int getModuleId() {
        switch (this.f23124c) {
            case 0:
                return 169;
            default:
                return MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD;
        }
    }

    @Override // c1.AbstractC1415d
    public final String m() {
        switch (this.f23124c) {
            case 0:
                return "FastMotionModuleDevice";
            default:
                return "SlowShutterModuleDevice";
        }
    }
}
