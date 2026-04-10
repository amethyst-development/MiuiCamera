package o3;

import A3.H2;
import V3.InterfaceC1065d0;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27106a;
    public final /* synthetic */ int b;

    public /* synthetic */ s(int i10, int i11) {
        this.f27106a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
        switch (this.f27106a) {
            case 0:
                return Boolean.valueOf(interfaceC1065d0.M8(this.b, 4));
            default:
                List<Integer> listU0 = interfaceC1065d0.u0(this.b);
                return Integer.valueOf(listU0.isEmpty() ? PsExtractor.VIDEO_STREAM_MASK : ((Integer) H2.g(1, listU0)).intValue());
        }
    }
}
