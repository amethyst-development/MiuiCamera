package a2;

import V3.R0;
import f0.u0;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10673a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ h(boolean z4, int i10) {
        this.f10673a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10673a) {
            case 0:
                R0 r02 = (R0) obj;
                return Boolean.valueOf((r02.isPrepareRecording() || r02.isRecorderStopping()) && !this.b);
            default:
                return Integer.valueOf(((u0) obj).a(this.b));
        }
    }
}
