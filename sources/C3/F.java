package C3;

import android.util.Pair;
import androidx.window.embedding.EmbeddingAdapter;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1323a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1324c;

    public /* synthetic */ F(int i10, Object obj, Object obj2) {
        this.f1323a = i10;
        this.b = obj;
        this.f1324c = obj2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f1323a) {
            case 0:
                return ((P5.J[]) this.b).length > 0 && ((com.android.camera.module.J) this.f1324c).getModuleState().K();
            default:
                return EmbeddingAdapter.m19translateActivityIntentPredicates$lambda3((EmbeddingAdapter) this.b, (Set) this.f1324c, (Pair) obj);
        }
    }
}
