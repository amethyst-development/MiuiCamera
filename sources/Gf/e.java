package Gf;

import Cg.m;
import Gf.d;
import Tf.p;
import ag.C1195b;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f3152a;
    public final og.d b = new og.d();

    public e(ClassLoader classLoader) {
        this.f3152a = classLoader;
    }

    @Override // Tf.p
    public final p.a.b a(C1195b classId, Zf.e jvmMetadataVersion) {
        d dVarA;
        l.f(classId, "classId");
        l.f(jvmMetadataVersion, "jvmMetadataVersion");
        String strM = m.M(classId.h().b(), NameUtil.PERIOD, '$');
        if (!classId.g().d()) {
            strM = classId.g() + NameUtil.PERIOD + strM;
        }
        Class clsP = Ti.b.p(this.f3152a, strM);
        if (clsP == null || (dVarA = d.a.a(clsP)) == null) {
            return null;
        }
        return new p.a.b(dVarA);
    }
}
