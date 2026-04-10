package P;

import V3.c1;
import V3.j1;
import com.android.camera.module.BaseModule;
import f0.C2308j;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6386a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2308j f6387c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ b(int i10, C2308j c2308j) {
        this.b = i10;
        this.f6387c = c2308j;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f6386a) {
            case 0:
                ((c1) obj).alertUpdateValue(1, 0, this.f6387c.b(this.b));
                break;
            default:
                BaseModule.lambda$onSATMasterIdChanged$38(this.b, this.f6387c, (j1) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ b(C2308j c2308j, int i10) {
        this.f6387c = c2308j;
        this.b = i10;
    }
}
