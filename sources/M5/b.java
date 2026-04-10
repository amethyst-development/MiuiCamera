package M5;

import V3.InterfaceC1074i;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import com.android.camera.R;
import com.android.camera.fragment.manually.FragmentProPanel;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu1;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.top.A0;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.List;
import java.util.function.Function;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5098a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f5098a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5098a) {
            case 0:
                return Boolean.valueOf(((T3.a) obj).Zg(((g) this.b).f5106c));
            case 1:
                return Camera2Module.lambda$prepareForKeyCamera$42((KeyEvent) this.b, (KeyEvent.DispatcherState) obj);
            case 2:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$185$lambda$183$lambda$182((l) this.b, obj);
            case 3:
                return (Fragment) ((List) obj).get(((FragmentProPanel) this.b).d.getCurrentItem());
            case 4:
                FragmentBottomMenu1 fragmentBottomMenu1 = (FragmentBottomMenu1) this.b;
                fragmentBottomMenu1.getClass();
                return Integer.valueOf(((InterfaceC1074i) obj).getHeight() - fragmentBottomMenu1.getResources().getDimensionPixelSize(R.dimen.dhw));
            default:
                return (Integer) ((A0) this.b).invoke(obj);
        }
    }
}
