package Cf;

import Xe.G;
import Xe.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public enum n {
    CLASS(true),
    ANNOTATION_CLASS(true),
    TYPE_PARAMETER(false),
    PROPERTY(true),
    FIELD(true),
    LOCAL_VARIABLE(true),
    VALUE_PARAMETER(true),
    CONSTRUCTOR(true),
    FUNCTION(true),
    PROPERTY_GETTER(true),
    PROPERTY_SETTER(true),
    TYPE(false),
    /* JADX INFO: Fake field, exist only in values array */
    STAR_PROJECTION(false),
    FILE(false),
    /* JADX INFO: Fake field, exist only in values array */
    STAR_PROJECTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    PROPERTY_PARAMETER(false),
    /* JADX INFO: Fake field, exist only in values array */
    STAR_PROJECTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    PROPERTY_PARAMETER(false),
    CLASS_ONLY(false),
    OBJECT(false),
    STANDALONE_OBJECT(false),
    COMPANION_OBJECT(false),
    INTERFACE(false),
    ENUM_CLASS(false),
    ENUM_ENTRY(false),
    LOCAL_CLASS(false),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITH_BACKING_FIELD(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITH_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITH_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    BACKING_FIELD(true),
    /* JADX INFO: Fake field, exist only in values array */
    INITIALIZER(false),
    /* JADX INFO: Fake field, exist only in values array */
    DESTRUCTURING_DECLARATION(false),
    /* JADX INFO: Fake field, exist only in values array */
    LAMBDA_EXPRESSION(false),
    /* JADX INFO: Fake field, exist only in values array */
    ANONYMOUS_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT_LITERAL(false);

    public static final HashMap<String, n> b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List<n> f1755c;
    public static final List<n> d;
    public static final List<n> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List<n> f1759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List<n> f1761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List<n> f1763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List<n> f1765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final List<n> f1767j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final List<n> f1768k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final List<n> f1769l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final List<n> f1770m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List<n> f1771n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f1772o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1782a;

    static {
        for (n nVar : values()) {
            b.put(nVar.name(), nVar);
        }
        n[] nVarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (n nVar2 : nVarArrValues) {
            if (nVar2.f1782a) {
                arrayList.add(nVar2);
            }
        }
        u.w0(arrayList);
        Xe.k.V(values());
        n nVar3 = ANNOTATION_CLASS;
        n nVar4 = CLASS;
        f1755c = Xe.m.A(nVar3, nVar4);
        d = Xe.m.A(LOCAL_CLASS, nVar4);
        e = Xe.m.A(CLASS_ONLY, nVar4);
        n nVar5 = COMPANION_OBJECT;
        n nVar6 = OBJECT;
        f1759f = Xe.m.A(nVar5, nVar6, nVar4);
        f1761g = Xe.m.A(STANDALONE_OBJECT, nVar6, nVar4);
        f1763h = Xe.m.A(INTERFACE, nVar4);
        f1765i = Xe.m.A(ENUM_CLASS, nVar4);
        n nVar7 = ENUM_ENTRY;
        n nVar8 = PROPERTY;
        n nVar9 = FIELD;
        f1767j = Xe.m.A(nVar7, nVar8, nVar9);
        n nVar10 = PROPERTY_SETTER;
        f1768k = Bg.l.q(nVar10);
        n nVar11 = PROPERTY_GETTER;
        f1769l = Bg.l.q(nVar11);
        f1770m = Bg.l.q(FUNCTION);
        n nVar12 = FILE;
        f1771n = Bg.l.q(nVar12);
        e eVar = e.CONSTRUCTOR_PARAMETER;
        n nVar13 = VALUE_PARAMETER;
        f1772o = G.L(new We.j(eVar, nVar13), new We.j(e.FIELD, nVar9), new We.j(e.PROPERTY, nVar8), new We.j(e.FILE, nVar12), new We.j(e.PROPERTY_GETTER, nVar11), new We.j(e.PROPERTY_SETTER, nVar10), new We.j(e.RECEIVER, nVar13), new We.j(e.SETTER_PARAMETER, nVar13), new We.j(e.PROPERTY_DELEGATE_FIELD, nVar9));
    }

    n(boolean z4) {
        this.f1782a = z4;
    }
}
