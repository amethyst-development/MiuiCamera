package A3;

import V3.InterfaceC1098u0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f550a;
    public final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ N(b0.B0 b02, String str) {
        this.f550a = 2;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f550a) {
            case 0:
                ((W3.a) obj).b9(Float.parseFloat(this.b));
                break;
            case 1:
                ((X3.e) obj).b2(Integer.parseInt(this.b));
                break;
            case 2:
                ((InterfaceC1098u0) obj).ge(8, this.b);
                break;
            case 3:
                ((V3.B) obj).qd(this.b);
                break;
            case 4:
                ((V3.c1) obj).alertRecommendTipHint(0, this.b, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            default:
                ((X3.f) obj).tf(this.b);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ N(String str, int i10) {
        this.f550a = i10;
        this.b = str;
    }
}
