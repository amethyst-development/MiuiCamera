package Kf;

import Kf.D;
import ag.C1196c;
import sf.InterfaceC3334f;

/* JADX INFO: loaded from: classes6.dex */
public final class w {
    public static final w d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f4474a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4475c;

    public /* synthetic */ class a extends kotlin.jvm.internal.j implements lf.l<C1196c, F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4476a = new a(1);

        @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
        public final String getName() {
            return "getDefaultReportLevelForAnnotation";
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final InterfaceC3334f getOwner() {
            return kotlin.jvm.internal.D.f23411a.c(u.class, "compiler.common.jvm");
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final String getSignature() {
            return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final F invoke(C1196c c1196c) {
            C1196c p02 = c1196c;
            kotlin.jvm.internal.l.f(p02, "p0");
            C1196c c1196c2 = u.f4470a;
            D.f4418a.getClass();
            E configuredReportLevels = D.a.b;
            We.e eVar = new We.e(1, 7, 20);
            kotlin.jvm.internal.l.f(configuredReportLevels, "configuredReportLevels");
            F f10 = (F) configuredReportLevels.f4420c.invoke(p02);
            if (f10 != null) {
                return f10;
            }
            E e = u.f4471c;
            e.getClass();
            v vVar = (v) e.f4420c.invoke(p02);
            if (vVar == null) {
                return F.IGNORE;
            }
            We.e eVar2 = vVar.b;
            return (eVar2 == null || eVar2.d - eVar.d > 0) ? vVar.f4472a : vVar.f4473c;
        }
    }

    static {
        C1196c c1196c = u.f4470a;
        We.e configuredKotlinVersion = We.e.e;
        kotlin.jvm.internal.l.f(configuredKotlinVersion, "configuredKotlinVersion");
        v vVar = u.d;
        We.e eVar = vVar.b;
        F globalReportLevel = (eVar == null || eVar.d - configuredKotlinVersion.d > 0) ? vVar.f4472a : vVar.f4473c;
        kotlin.jvm.internal.l.f(globalReportLevel, "globalReportLevel");
        d = new w(new z(globalReportLevel, globalReportLevel == F.WARN ? null : globalReportLevel), a.f4476a);
    }

    public w(z zVar, a getReportLevelForAnnotation) {
        kotlin.jvm.internal.l.f(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f4474a = zVar;
        this.b = getReportLevelForAnnotation;
        this.f4475c = zVar.d || getReportLevelForAnnotation.invoke(u.f4470a) == F.IGNORE;
    }

    public final String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f4474a + ", getReportLevelForAnnotation=" + this.b + ')';
    }
}
