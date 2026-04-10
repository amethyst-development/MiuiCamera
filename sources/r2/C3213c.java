package r2;

import V3.InterfaceC1070g;
import V3.e1;
import android.view.View;
import com.android.camera.data.data.s;
import java.util.function.Consumer;

/* JADX INFO: renamed from: r2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3213c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27817a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C3213c(Object obj, int i10) {
        this.f27817a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f27817a) {
            case 0:
                ((e1) obj).onCloseFocusClick((View) this.b);
                break;
            default:
                ((InterfaceC1070g) obj).E5(String.valueOf(((s4.i) this.b).f28235g.a()), s.d() + "");
                break;
        }
    }
}
