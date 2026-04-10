package He;

import L0.EnumC0933z;
import L0.InterfaceC0915g;
import M0.f;
import M0.h;
import android.app.Activity;
import androidx.view.ViewModelStoreOwner;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3505a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [He.e.g(Fe.b):void, b0.D.c(com.android.camera.data.data.t):void, com.android.camera.features.mode.capture.A.b():void, f0.B.j():void] */
    public /* synthetic */ b(int i10) {
        this.f3505a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f3505a) {
            case 0:
                return ((a) obj).d.equals("background");
            case 1:
                return ((InterfaceC0915g) obj).getSelectedIndex() != h.f5077a;
            case 2:
                return ((f.a) obj).a() == EnumC0933z.f4626c;
            case 3:
                return "107".equals(((com.android.camera.data.data.d) obj).f12804p);
            case 4:
                return ((Activity) obj) instanceof ViewModelStoreOwner;
            default:
                return ((f.a) obj).a() == EnumC0933z.f4626c;
        }
    }
}
