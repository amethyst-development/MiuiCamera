package U1;

import android.app.Activity;
import androidx.window.embedding.EmbeddingAdapter;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import java.util.Set;
import java.util.function.Predicate;
import p2.C3132a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8748a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f8748a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        C3132a.d dVar;
        switch (this.f8748a) {
            case 0:
                C3132a c3132a = (C3132a) obj;
                X.h hVar = ((FragmentBottomPopupTips) this.b).f13771s;
                return !(hVar == X.h.f9972a || hVar == X.h.d) || ((dVar = c3132a.f27391s) != null && dVar.a());
            case 1:
                return EmbeddingAdapter.m21translateActivityPredicates$lambda6((Set) this.b, (Activity) obj);
            case 2:
                return ((FragmentCinemasterProcess) this.b).lambda$handleEndpointFound$19((I0.c) obj);
            case 3:
                return ((GalleryContainerManager) this.b).f15487a.size() == 0;
            default:
                return ((Boolean) ((p3.k) this.b).invoke(obj)).booleanValue();
        }
    }
}
