package C3;

import V3.e1;
import java.util.function.Consumer;

/* JADX INFO: renamed from: C3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0777e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1453a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1454c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0777e(C0778f c0778f, boolean z4) {
        this.f1454c = c0778f;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f1453a) {
            case 0:
                ((V3.B) obj).yg(((C0778f) this.f1454c).f1460g.intValue(), this.b);
                break;
            default:
                ((e1) obj).hideTopBar(this.b, (int[]) this.f1454c);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0777e(boolean z4, int[] iArr) {
        this.b = z4;
        this.f1454c = iArr;
    }
}
