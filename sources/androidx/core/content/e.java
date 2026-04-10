package androidx.core.content;

import android.content.ComponentName;
import androidx.core.content.IntentSanitizer;
import androidx.core.util.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11031a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f11031a = i10;
        this.b = obj;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        int i10 = this.f11031a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return IntentSanitizer.Builder.lambda$allowComponentWithPackage$9((String) obj2, (ComponentName) obj);
            default:
                return ((Predicate) obj2).lambda$negate$1(obj);
        }
    }
}
