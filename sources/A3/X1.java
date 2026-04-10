package A3;

import L0.EnumC0933z;
import L0.InterfaceC0915g;
import com.android.camera.data.data.compat.common.ComponentThemeFilterBase;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X1 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f619a;
    public final /* synthetic */ int b;

    public /* synthetic */ X1(int i10, int i11) {
        this.f619a = i11;
        this.b = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.data.data.compat.common.ComponentThemeFilterBase.a(int, P0.d):boolean */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f619a) {
            case 0:
                return this.b == 167;
            case 1:
                return ((M0.g) obj).f5076a == this.b;
            case 2:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                int i10 = this.b;
                return (i10 == 3 && interfaceC0915g.c() == EnumC0933z.b) || (i10 == 4 && interfaceC0915g.c() == EnumC0933z.f4625a) || i10 == 5;
            default:
                return ComponentThemeFilterBase.lambda$mapToCloudItems$0(this.b, (P0.d) obj);
        }
    }
}
