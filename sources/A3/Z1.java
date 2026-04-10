package A3;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Z1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f632a;
    public final /* synthetic */ float b;

    public /* synthetic */ Z1(float f10, int i10) {
        this.f632a = i10;
        this.b = f10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f632a) {
            case 0:
                ((a4.d) obj).a0(this.b);
                break;
            case 1:
                ((S3.j) obj).Pg(this.b);
                break;
            default:
                a4.c cVar = (a4.c) obj;
                com.android.camera.data.data.j.E0(cVar.Ue(this.b));
                cVar.M();
                break;
        }
    }
}
