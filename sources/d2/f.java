package d2;

import V3.InterfaceC1061b0;
import V3.InterfaceC1065d0;
import V3.L;
import V3.N0;
import androidx.fragment.app.Fragment;
import com.android.camera.fragment.manually.FragmentManually;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import java.util.LinkedList;
import java.util.function.Consumer;
import o3.o;
import o3.x;
import p3.j;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20630a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20631c;

    public /* synthetic */ f(Object obj, int i10, int i11) {
        this.f20630a = i11;
        this.f20631c = obj;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.b;
        Object obj2 = this.f20631c;
        switch (this.f20630a) {
            case 0:
                ((L) obj).Df(i10, ((g) obj2).f20634f);
                break;
            case 1:
                ((N0) obj).resetData((com.android.camera.data.data.c) ((FragmentManually) obj2).f14313f.get(i10));
                break;
            case 2:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((FragmentModeSelector) obj2).getClass();
                if (i10 != -1) {
                    o oVar = new o();
                    oVar.c(2, 242, i10);
                    oVar.f27103c = new x();
                    interfaceC1065d0.Bd(oVar);
                }
                break;
            default:
                j.a aVar = (j.a) obj2;
                aVar.getClass();
                ((InterfaceC1061b0) ((Fragment) obj)).onContainerAnimationEnd(i10, 21, false, aVar.f27431a.getAndSet(false));
                break;
        }
    }
}
