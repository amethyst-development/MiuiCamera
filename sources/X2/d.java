package X2;

import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10033a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f10033a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object p02) {
        switch (this.f10033a) {
            case 0:
                l.f(p02, "p0");
                return (ObservableSource) ((c) this.b).invoke(p02);
            default:
                return FragmentDollyZoomProcess.Gd((FragmentDollyZoomProcess) this.b, (String) p02);
        }
    }
}
