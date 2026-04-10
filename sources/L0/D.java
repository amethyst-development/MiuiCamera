package L0;

import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4499a;
    public final /* synthetic */ String b;

    public /* synthetic */ D(String str, int i10) {
        this.f4499a = i10;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4499a) {
            case 0:
                return ((C) obj).b.equals(this.b);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                String str = this.b;
                return str != null && str.equals(((v9.b) entry.getValue()).f29167u);
            default:
                T.c cVar = (T.c) obj;
                String str2 = this.b;
                return (str2 == null || cVar.f8495a != Integer.parseInt(str2) || cVar.b) ? false : true;
        }
    }
}
