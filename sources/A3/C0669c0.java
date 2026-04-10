package A3;

import b0.C1297f0;
import com.android.camera.module.TimeFreezeModule;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: A3.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0669c0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f649a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0669c0(int i10, int i11) {
        this.f649a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f649a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                return j10 instanceof TimeFreezeModule ? Boolean.valueOf(((TimeFreezeModule) j10).dispatchConfigChange(this.b)) : Boolean.FALSE;
            case 1:
                return ((C1297f0) obj).getComponentValue(this.b);
            default:
                return Boolean.valueOf(((List) obj).contains(Integer.valueOf(this.b)));
        }
    }
}
