package M6;

import N6.z;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.xmlbeans.impl.common.NameUtil;
import z6.AbstractC3748i;
import z6.C3746g;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends J6.k {
    public final z e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f5179f;

    public v(AbstractC3748i abstractC3748i, String str, C3746g c3746g, z zVar) {
        super(abstractC3748i, str, c3746g);
        this.e = zVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        synchronized (this) {
        }
        return this;
    }

    @Override // J6.k, z6.C3749j, java.lang.Throwable
    public final String getMessage() {
        String strF = f();
        ArrayList arrayList = this.f5179f;
        if (arrayList == null) {
            return strF;
        }
        StringBuilder sb2 = new StringBuilder(strF);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb2.append(((w) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(NameUtil.PERIOD);
        return sb2.toString();
    }

    public final void j() {
        super.fillInStackTrace();
    }
}
