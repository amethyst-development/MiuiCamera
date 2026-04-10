package Kf;

import ag.C1196c;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Kf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0903d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1196c f4448a = new C1196c("javax.annotation.meta.TypeQualifierNickname");
    public static final C1196c b = new C1196c("javax.annotation.meta.TypeQualifier");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1196c f4449c = new C1196c("javax.annotation.meta.TypeQualifierDefault");
    public static final C1196c d = new C1196c("kotlin.annotations.jvm.UnderMigration");
    public static final List<EnumC0902c> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f4450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedHashMap f4451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Set<C1196c> f4452h;

    static {
        EnumC0902c enumC0902c = EnumC0902c.FIELD;
        EnumC0902c enumC0902c2 = EnumC0902c.METHOD_RETURN_TYPE;
        EnumC0902c enumC0902c3 = EnumC0902c.VALUE_PARAMETER;
        List<EnumC0902c> listA = Xe.m.A(enumC0902c, enumC0902c2, enumC0902c3, EnumC0902c.TYPE_PARAMETER_BOUNDS, EnumC0902c.TYPE_USE);
        e = listA;
        C1196c c1196c = C.f4405c;
        Sf.k kVar = Sf.k.f8437c;
        List<EnumC0902c> list = listA;
        Map mapL = Xe.G.L(new We.j(c1196c, new r(new Sf.l(kVar), list, false)), new We.j(C.f4406f, new r(new Sf.l(kVar), list, false)));
        f4450f = mapL;
        LinkedHashMap linkedHashMap = new LinkedHashMap(Xe.G.L(new We.j(new C1196c("javax.annotation.ParametersAreNullableByDefault"), new r(new Sf.l(Sf.k.b), Bg.l.q(enumC0902c3))), new We.j(new C1196c("javax.annotation.ParametersAreNonnullByDefault"), new r(new Sf.l(kVar), Bg.l.q(enumC0902c3)))));
        linkedHashMap.putAll(mapL);
        f4451g = linkedHashMap;
        f4452h = Xe.k.V(new C1196c[]{C.f4408h, C.f4409i});
    }
}
