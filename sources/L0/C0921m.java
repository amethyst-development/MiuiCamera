package L0;

import android.graphics.Point;
import com.android.camera2.compat.theme.custom.mm.top.S0;
import com.xiaomi.utils.OpenGl3dUtils;
import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0921m implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4608a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0921m(Object obj, int i10) {
        this.f4608a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Object obj2 = this.b;
        switch (this.f4608a) {
            case 0:
                return ((Y) obj).a() == ((M0.g) obj2);
            case 1:
                Q0.n nVarT = ((InterfaceC0915g) obj).t();
                if (nVarT == null) {
                    return false;
                }
                Point point = (Point) obj2;
                return nVarT.b.contains(point.x, point.y);
            case 2:
                return ((Boolean) ((O1.u) obj2).invoke(obj)).booleanValue();
            case 3:
                String[] strArr = OpenGl3dUtils.f20598a;
                return ((String) obj).contains((String) obj2);
            default:
                return ((Boolean) ((S0) obj2).invoke(obj)).booleanValue();
        }
    }
}
