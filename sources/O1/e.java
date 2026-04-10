package O1;

import F1.C0862a;
import M0.f;
import com.android.camera.ui.AbstractC1571c;
import f0.C2289B;
import java.util.HashSet;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5937a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f5937a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f5937a) {
            case 0:
                return ((Boolean) ((C0862a) this.b).invoke(obj)).booleanValue();
            case 1:
                return AbstractC1571c.a.lambda$drawLineLite$0((AbstractC1571c.a.C0217a) this.b, (AbstractC1571c.a.C0217a) obj);
            case 2:
                return ((HashSet) this.b).contains(Integer.valueOf(((com.android.camera.data.data.d) obj).f12804p));
            default:
                C2289B c2289b = (C2289B) this.b;
                c2289b.getClass();
                return c2289b.b.f21749a.stream().anyMatch(new M0.d(((f.a) obj).f5073a, 1));
        }
    }
}
