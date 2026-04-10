package Jg;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Fg.g f4119a;

    static {
        String property;
        int i10 = w.f4125a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            List<? extends o> listK = Bg.w.K(Bg.q.x(Arrays.asList(new Fg.a()).iterator()));
            Iterator it = listK.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iA = ((o) next).a();
                    do {
                        Object next2 = it.next();
                        int iA2 = ((o) next2).a();
                        if (iA < iA2) {
                            next = next2;
                            iA = iA2;
                        }
                    } while (it.hasNext());
                }
            }
            o oVar = (o) next;
            if (oVar != null) {
                try {
                    Fg.g gVarC = oVar.c(listK);
                    if (gVarC != null) {
                        f4119a = gVarC;
                        return;
                    }
                } catch (Throwable th2) {
                    oVar.b();
                    throw th2;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th3) {
            throw new ServiceConfigurationError(th3.getMessage(), th3);
        }
    }
}
