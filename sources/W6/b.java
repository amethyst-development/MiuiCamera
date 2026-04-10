package W6;

import J6.C;
import W6.k;
import java.io.IOException;
import java.io.Serializable;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.C3749j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends J6.l implements Serializable {
    @Override // z6.InterfaceC3759t
    public AbstractC3748i.b c() {
        return null;
    }

    @Override // J6.m
    public abstract void f(AbstractC3745f abstractC3745f, C c6) throws IOException;

    @Override // J6.l
    public String toString() {
        try {
            J6.v vVar = k.f9816a;
            k.b bVar = new k.b(this);
            vVar.getClass();
            C6.i iVar = new C6.i(vVar.d.c());
            try {
                vVar.a(vVar.b(iVar), bVar);
                I6.n nVar = iVar.f1689a;
                String strG = nVar.g();
                nVar.m();
                return strG;
            } catch (C3749j e) {
                throw e;
            } catch (IOException e2) {
                throw J6.k.g(e2);
            }
        } catch (IOException e4) {
            throw new RuntimeException(e4);
        }
    }
}
