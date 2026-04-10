package s0;

import V3.InterfaceC1065d0;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import java.util.LinkedList;
import java.util.function.Function;

/* JADX INFO: renamed from: s0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3293e implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28097a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Eg.E0.m(androidx.fragment.app.FragmentActivity, c1.l, int):k3.k, com.android.camera.fragment.modeselector.FragmentModeSelector.p1():boolean] */
    public /* synthetic */ C3293e(int i10) {
        this.f28097a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f28097a) {
            case 0:
                return Boolean.valueOf((((Integer) obj).intValue() == 0 || C3294f.w()) ? false : true);
            default:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                return Boolean.valueOf(((InterfaceC1065d0) obj).M8(2, 16));
        }
    }
}
