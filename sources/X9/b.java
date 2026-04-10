package X9;

import X9.a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public class b<T> implements X9.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X9.a<T>[] f10095a;

    public static class a<T> implements a.InterfaceC0137a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f10096a;

        public a(ArrayList arrayList) {
            this.f10096a = arrayList;
        }

        @Override // X9.a.InterfaceC0137a
        public final a.InterfaceC0137a a(Object value, String str) {
            l.f(value, "value");
            Iterator<T> it = this.f10096a.iterator();
            while (it.hasNext()) {
                ((a.InterfaceC0137a) it.next()).a(value, str);
            }
            return this;
        }

        @Override // X9.a.InterfaceC0137a
        public final void apply() {
            Iterator<T> it = this.f10096a.iterator();
            while (it.hasNext()) {
                ((a.InterfaceC0137a) it.next()).apply();
            }
        }
    }

    public b(X9.a<T>... aVarArr) {
        this.f10095a = aVarArr;
    }

    @Override // X9.a
    public final Object a(Object obj, String str) {
        X9.a<T> aVar;
        X9.a<T>[] aVarArr = this.f10095a;
        int length = aVarArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                aVar = null;
                break;
            }
            aVar = aVarArr[i10];
            if (aVar.contains(str)) {
                break;
            }
            i10++;
        }
        return aVar != null ? aVar.a(obj, str) : obj;
    }

    @Override // X9.a
    public final void b(String str, Object value) {
        l.f(value, "value");
        for (X9.a<T> aVar : this.f10095a) {
            aVar.b(str, value);
        }
    }

    @Override // X9.a
    public final void clear() {
        for (X9.a<T> aVar : this.f10095a) {
            aVar.clear();
        }
    }

    @Override // X9.a
    public final boolean contains(String str) {
        for (X9.a<T> aVar : this.f10095a) {
            if (aVar.contains(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // X9.a
    public final a.InterfaceC0137a<T> edit() {
        X9.a<T>[] aVarArr = this.f10095a;
        ArrayList arrayList = new ArrayList(aVarArr.length);
        for (X9.a<T> aVar : aVarArr) {
            arrayList.add(aVar.edit());
        }
        return new a(arrayList);
    }

    @Override // X9.a
    public final void remove(String str) {
        for (X9.a<T> aVar : this.f10095a) {
            aVar.remove(str);
        }
    }
}
