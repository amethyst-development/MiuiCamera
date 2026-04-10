package og;

import Vf.a;
import Vf.f;
import Vf.h;
import Vf.k;
import Vf.m;
import Vf.p;
import Vf.r;
import Vf.t;
import ag.C1196c;
import bg.AbstractC1383h;
import bg.C1381f;
import java.util.List;
import kotlin.jvm.internal.l;
import mg.C2985a;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: og.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3112a extends C2985a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C3112a f27259m;

    static {
        C1381f c1381f = new C1381f();
        Wf.b.a(c1381f);
        AbstractC1383h.e<k, Integer> packageFqName = Wf.b.f9923a;
        l.e(packageFqName, "packageFqName");
        AbstractC1383h.e<Vf.c, List<Vf.a>> constructorAnnotation = Wf.b.f9924c;
        l.e(constructorAnnotation, "constructorAnnotation");
        AbstractC1383h.e<Vf.b, List<Vf.a>> classAnnotation = Wf.b.b;
        l.e(classAnnotation, "classAnnotation");
        AbstractC1383h.e<h, List<Vf.a>> functionAnnotation = Wf.b.d;
        l.e(functionAnnotation, "functionAnnotation");
        AbstractC1383h.e<m, List<Vf.a>> propertyAnnotation = Wf.b.e;
        l.e(propertyAnnotation, "propertyAnnotation");
        AbstractC1383h.e<m, List<Vf.a>> propertyGetterAnnotation = Wf.b.f9925f;
        l.e(propertyGetterAnnotation, "propertyGetterAnnotation");
        AbstractC1383h.e<m, List<Vf.a>> propertySetterAnnotation = Wf.b.f9926g;
        l.e(propertySetterAnnotation, "propertySetterAnnotation");
        AbstractC1383h.e<f, List<Vf.a>> enumEntryAnnotation = Wf.b.f9928i;
        l.e(enumEntryAnnotation, "enumEntryAnnotation");
        AbstractC1383h.e<m, a.b.c> compileTimeValue = Wf.b.f9927h;
        l.e(compileTimeValue, "compileTimeValue");
        AbstractC1383h.e<t, List<Vf.a>> parameterAnnotation = Wf.b.f9929j;
        l.e(parameterAnnotation, "parameterAnnotation");
        AbstractC1383h.e<p, List<Vf.a>> typeAnnotation = Wf.b.f9930k;
        l.e(typeAnnotation, "typeAnnotation");
        AbstractC1383h.e<r, List<Vf.a>> typeParameterAnnotation = Wf.b.f9931l;
        l.e(typeParameterAnnotation, "typeParameterAnnotation");
        f27259m = new C3112a(c1381f, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    public static String a(C1196c fqName) {
        String strB;
        l.f(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Cg.m.M(fqName.b(), NameUtil.PERIOD, '/'));
        sb2.append('/');
        if (fqName.d()) {
            strB = "default-package";
        } else {
            strB = fqName.f().b();
            l.e(strB, "fqName.shortName().asString()");
        }
        sb2.append(strB.concat(".kotlin_builtins"));
        return sb2.toString();
    }
}
