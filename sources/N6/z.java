package N6;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import y6.AbstractC3670K;
import y6.InterfaceC3673N;

/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5683a;
    public final AbstractC3670K.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedList<a> f5684c;
    public InterfaceC3673N d;

    public z(AbstractC3670K.a aVar) {
        this.b = aVar;
    }

    public final void a(a aVar) {
        if (this.f5684c == null) {
            this.f5684c = new LinkedList<>();
        }
        this.f5684c.add(aVar);
    }

    public final void b(Object obj) throws IOException {
        InterfaceC3673N interfaceC3673N = this.d;
        AbstractC3670K.a aVar = this.b;
        interfaceC3673N.d(aVar, obj);
        this.f5683a = obj;
        Object obj2 = aVar.f30257c;
        LinkedList<a> linkedList = this.f5684c;
        if (linkedList != null) {
            Iterator<a> it = linkedList.iterator();
            this.f5684c = null;
            while (it.hasNext()) {
                it.next().a(obj2, obj);
            }
        }
    }

    public final String toString() {
        return String.valueOf(this.b);
    }

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M6.v f5685a;
        public final Class<?> b;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(M6.v vVar, Class<?> cls) {
            this.f5685a = vVar;
            this.b = cls;
        }

        public abstract void a(Object obj, Object obj2) throws IOException;

        public a(M6.v vVar, J6.i iVar) {
            this.f5685a = vVar;
            this.b = iVar.f3983a;
        }
    }
}
