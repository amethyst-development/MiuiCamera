package Vc;

import androidx.core.content.IntentSanitizer;
import androidx.core.util.Predicate;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9040a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.core.content.IntentSanitizer.Builder.<init>():void] */
    public /* synthetic */ b(int i10) {
        this.f9040a = i10;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        switch (this.f9040a) {
            case 0:
                return false;
            default:
                return IntentSanitizer.Builder.lambda$new$3((String) obj);
        }
    }
}
