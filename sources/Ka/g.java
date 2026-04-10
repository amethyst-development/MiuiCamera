package Ka;

import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4298a;
    public final /* synthetic */ String b;

    public /* synthetic */ g(String str, int i10) {
        this.f4298a = i10;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4298a) {
            case 0:
                return ((De.f) obj).f1978a.equals(this.b);
            default:
                Map.Entry entry = (Map.Entry) obj;
                String str = this.b;
                return str != null && str.equals(((v9.b) entry.getValue()).f29167u);
        }
    }
}
