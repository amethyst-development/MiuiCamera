package A3;

import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0716p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f783a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0716p(String str, int i10) {
        this.f783a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f783a) {
            case 0:
                ((V3.c1) obj).alertRecommendTipHint(0, this.b, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 1:
                ((V3.B) obj).qd(this.b);
                break;
            case 2:
                ((V3.B) obj).B1(174, this.b);
                break;
            case 3:
                ((V3.B) obj).B1(188, this.b);
                break;
            case 4:
                ((V3.B) obj).X1(this.b);
                break;
            default:
                ((V3.B) obj).B1(213, this.b);
                break;
        }
    }
}
