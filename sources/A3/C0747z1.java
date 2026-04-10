package A3;

import androidx.fragment.app.FragmentActivity;
import ia.C2767a;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0747z1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f848a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0747z1(int i10, int i11) {
        this.f848a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f848a) {
            case 0:
                ((a4.c) obj).n1(this.b * 0.1f);
                break;
            case 1:
                C2767a.c((FragmentActivity) obj, this.b, null, "");
                break;
            default:
                ((V3.x1) obj).ng(this.b, 11);
                break;
        }
    }
}
