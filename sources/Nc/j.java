package Nc;

import A3.C0693i0;
import S3.g;
import V3.InterfaceC1088p;
import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5779a;
    public final /* synthetic */ View b;

    public /* synthetic */ j(View view, int i10) {
        this.f5779a = i10;
        this.b = view;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f5779a) {
            case 0:
                View view = this.b;
                if (!((InterfaceC1088p) obj).onCameraPickerClicked(view)) {
                    g.a.f8386a.d(V3.r.class).ifPresent(new C0693i0(view, 5));
                }
                break;
            default:
                ((U1.g) obj).initView(this.b);
                break;
        }
    }
}
