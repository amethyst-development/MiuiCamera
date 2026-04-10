package G1;

import F1.s;
import L0.InterfaceC0915g;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2982a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f2982a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f2982a) {
            case 0:
                FragmentPolaroidReview fragmentPolaroidReview = (FragmentPolaroidReview) this.b;
                return ((fragmentPolaroidReview.f13192j && s.a()) || fragmentPolaroidReview.f13190h.b) ? false : true;
            case 1:
                return ((InterfaceC0915g) obj).o() == ((M0.i) this.b).f5079a;
            case 2:
                Map.Entry entry = (Map.Entry) obj;
                String str = (String) this.b;
                return str != null && str.equals(((v9.b) entry.getValue()).f29167u);
            default:
                return ((HashSet) this.b).contains(Integer.valueOf(((com.android.camera.data.data.d) obj).f12804p));
        }
    }
}
