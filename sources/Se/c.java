package Se;

import com.xiaomi.utils.OpenGl3dUtils;
import java.util.function.Predicate;
import o3.C3084g;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8420a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f8420a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Object obj2 = this.b;
        switch (this.f8420a) {
            case 0:
                String[] strArr = OpenGl3dUtils.f20598a;
                return ((String) obj).contains((String) obj2);
            default:
                return ((C3084g) obj).f27071i.j(((C3084g) obj2).f27071i);
        }
    }
}
