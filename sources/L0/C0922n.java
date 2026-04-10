package L0;

import C3.C0774b;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter;
import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0922n implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4609a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0922n(Object obj, int i10) {
        this.f4609a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4609a) {
            case 0:
                return ((M0.i) obj).f5079a == ((C0914f) this.b).f4581c;
            case 1:
                return ((M0.i) obj).f5080c == ((InterfaceC0915g) this.b).getSelectedIndex();
            case 2:
                return ((TopBarAdapter) this.b).lambda$updateActiveTopItems$2((r2.g) obj);
            default:
                return ((Boolean) ((C0774b) this.b).invoke(obj)).booleanValue();
        }
    }
}
