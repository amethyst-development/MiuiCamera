package D1;

import c1.AbstractC1415d;
import c1.o;
import com.xiaomi.engine.CameraOperationMode;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC1415d {
    public final /* synthetic */ int b;

    @Override // c1.AbstractC1415d, c1.m
    public final int b(o oVar) {
        switch (this.b) {
            case 0:
                return CameraOperationMode.SESSION_OPERATION_MODE_PANORMA;
            default:
                return 32780;
        }
    }

    @Override // c1.k
    public final int getModuleId() {
        switch (this.b) {
            case 0:
                return 176;
            default:
                return 179;
        }
    }
}
