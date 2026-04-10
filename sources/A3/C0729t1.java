package A3;

import V3.InterfaceC1065d0;
import V3.InterfaceC1074i;
import android.view.KeyEvent;
import com.android.camera.R;
import com.android.camera.features.mode.idcard.IdCardModule;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.ui.DragLayout;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Function;
import kb.InterfaceC2845a;

/* JADX INFO: renamed from: A3.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0729t1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f815a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0729t1(Object obj, int i10) {
        this.f815a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Object obj2 = this.b;
        switch (this.f815a) {
            case 0:
                return Boolean.valueOf(((V3.J) obj).V1((KeyEvent) obj2));
            case 1:
                DragLayout dragLayout = (DragLayout) obj2;
                return Boolean.valueOf(((g5.d) obj).i8((int) dragLayout.d, (int) dragLayout.e));
            case 2:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((FragmentModeSelector) obj2).getClass();
                List<Integer> listU0 = ((InterfaceC1065d0) obj).u0(2);
                return Boolean.valueOf(InterfaceC1065d0.mh(242, listU0) || InterfaceC1065d0.mh(179, listU0));
            case 3:
                FragmentBottomMenuBase fragmentBottomMenuBase = (FragmentBottomMenuBase) obj2;
                fragmentBottomMenuBase.getClass();
                return Integer.valueOf(((InterfaceC1074i) obj).getHeight() - fragmentBottomMenuBase.getResources().getDimensionPixelSize(R.dimen.dhw));
            default:
                return ((IdCardModule) obj2).lambda$generatePhotoTitle$0((InterfaceC2845a) obj);
        }
    }
}
