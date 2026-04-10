package androidx.core.content;

import A3.Q1;
import V3.InterfaceC1065d0;
import androidx.core.content.IntentSanitizer;
import androidx.core.util.Predicate;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11037a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.core.content.IntentSanitizer.Builder.<init>():void, o3.o.b(o3.m):o3.n] */
    public /* synthetic */ o(int i10) {
        this.f11037a = i10;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        switch (this.f11037a) {
            case 0:
                return IntentSanitizer.Builder.lambda$new$2((String) obj);
            default:
                o3.n nVar = (o3.n) obj;
                boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new Q1(nVar, 3)).orElse(Boolean.FALSE)).booleanValue();
                int iA = nVar.a();
                int iA2 = X.f.a(iA);
                if (iA2 == 1) {
                    Log.v("FeatureUIRequests", "skip request caz invalid already added ? " + zBooleanValue);
                    return zBooleanValue;
                }
                if (iA2 != 2) {
                    if (iA2 == 8) {
                        if (nVar.f27099c == 240) {
                            throw new RuntimeException("executor must be set!");
                        }
                        if (iA == 24 && nVar.e == -1 && nVar.f27098a != -1) {
                            throw new RuntimeException("container must be unspecified!");
                        }
                    }
                } else if (iA == 3 && nVar.b != 0) {
                    StringBuilder sb2 = new StringBuilder("skip request caz invalid already removed ? ");
                    boolean z4 = !zBooleanValue;
                    sb2.append(z4);
                    Log.v("FeatureUIRequests", sb2.toString());
                    return z4;
                }
                return false;
        }
    }
}
