package Q6;

import J6.x;
import R6.AbstractC1040b;
import R6.j;
import R6.n;
import R6.o;
import java.beans.ConstructorProperties;
import java.beans.Transient;

/* JADX INFO: loaded from: classes2.dex */
public class d extends c {
    @Override // Q6.c
    public final x a(n nVar) {
        ConstructorProperties constructorPropertiesC;
        o oVarP = nVar.p();
        if (oVarP == null || (constructorPropertiesC = oVarP.c(ConstructorProperties.class)) == null) {
            return null;
        }
        String[] strArrValue = constructorPropertiesC.value();
        int iO = nVar.o();
        if (iO < strArrValue.length) {
            return x.a(strArrValue[iO]);
        }
        return null;
    }

    @Override // Q6.c
    public final Boolean b(j jVar) {
        Transient transientC = jVar.c(Transient.class);
        if (transientC != null) {
            return Boolean.valueOf(transientC.value());
        }
        return null;
    }

    @Override // Q6.c
    public final Boolean c(AbstractC1040b abstractC1040b) {
        if (abstractC1040b.c(ConstructorProperties.class) != null) {
            return Boolean.TRUE;
        }
        return null;
    }
}
