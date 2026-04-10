package A5;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import s.l;
import z.C3731a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements b, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f852a;
    public Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [o5.f.d(De.d, java.lang.Object[]):void] */
    public /* synthetic */ a(int i10, boolean z4) {
        this.f852a = i10;
    }

    @Override // s.l
    public List b() {
        return (List) this.b;
    }

    public abstract Object c();

    public Object d() {
        if (!((Optional) ((AtomicReference) this.b).get()).isPresent()) {
            synchronized (((AtomicReference) this.b)) {
                try {
                    if (!((Optional) ((AtomicReference) this.b).get()).isPresent()) {
                        ((AtomicReference) this.b).set(Optional.ofNullable(c()));
                    }
                } finally {
                }
            }
        }
        return ((Optional) ((AtomicReference) this.b).get()).get();
    }

    public abstract void e(C5.a aVar);

    public void f(Class cls, String str) {
        ((HashMap) this.b).put(str, cls);
    }

    @Override // s.l
    public boolean isStatic() {
        List list = (List) this.b;
        if (list.isEmpty()) {
            return true;
        }
        return list.size() == 1 && ((C3731a) list.get(0)).c();
    }

    public String toString() {
        switch (this.f852a) {
            case 4:
                StringBuilder sb2 = new StringBuilder();
                List list = (List) this.b;
                if (!list.isEmpty()) {
                    sb2.append("values=");
                    sb2.append(Arrays.toString(list.toArray()));
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public a(int i10) {
        this.f852a = i10;
        switch (i10) {
            case 2:
                this.b = new HashMap();
                break;
            case 3:
                this.b = new AtomicReference(Optional.empty());
                break;
            default:
                this.b = new C5.c(this);
                break;
        }
    }

    public a(List list) {
        this.f852a = 4;
        this.b = list;
    }
}
