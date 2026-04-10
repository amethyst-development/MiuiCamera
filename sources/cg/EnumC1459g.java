package cg;

import Xe.u;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: renamed from: cg.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public enum EnumC1459g {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    public static final Set<EnumC1459g> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<EnumC1459g> f11863c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11877a;

    static {
        EnumC1459g[] enumC1459gArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (EnumC1459g enumC1459g : enumC1459gArrValues) {
            if (enumC1459g.f11877a) {
                arrayList.add(enumC1459g);
            }
        }
        b = u.w0(arrayList);
        f11863c = Xe.k.V(values());
    }

    EnumC1459g(boolean z4) {
        this.f11877a = z4;
    }
}
