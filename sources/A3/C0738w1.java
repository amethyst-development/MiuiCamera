package A3;

import V3.InterfaceC1076j;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.android.camera.R;
import com.android.camera.fragment.manually.FragmentProPanel;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu1;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: A3.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0738w1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f835a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0738w1(Object obj, int i10) {
        this.f835a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f835a) {
            case 0:
                return Boolean.valueOf(((V3.J) obj).e9((KeyEvent) this.b));
            case 1:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$185$lambda$183$lambda$181((lf.l) this.b, obj);
            case 2:
                return (Fragment) ((List) obj).get(((FragmentProPanel) this.b).e.getCurrentItem());
            case 3:
                FragmentBottomMenu1 fragmentBottomMenu1 = (FragmentBottomMenu1) this.b;
                fragmentBottomMenu1.getClass();
                return Integer.valueOf(((InterfaceC1076j) obj).getHeight() - fragmentBottomMenu1.getResources().getDimensionPixelSize(R.dimen.dhw));
            default:
                return Boolean.valueOf(((a4.b) obj).J6((MotionEvent) this.b));
        }
    }
}
