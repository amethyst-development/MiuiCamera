package Xf;

import A.N;
import Xe.C1129i;
import Xe.k;
import Xe.u;
import Xe.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f10172a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10173c;
    public final int d;
    public final List<Integer> e;

    public a(int... numbers) {
        List<Integer> listS0;
        l.f(numbers, "numbers");
        this.f10172a = numbers;
        Integer numI = k.I(0, numbers);
        this.b = numI != null ? numI.intValue() : -1;
        Integer numI2 = k.I(1, numbers);
        this.f10173c = numI2 != null ? numI2.intValue() : -1;
        Integer numI3 = k.I(2, numbers);
        this.d = numI3 != null ? numI3.intValue() : -1;
        if (numbers.length <= 3) {
            listS0 = w.f10168a;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(N.h(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, NameUtil.PERIOD));
            }
            listS0 = u.s0(new C1129i(numbers).subList(3, numbers.length));
        }
        this.e = listS0;
    }

    public final boolean a(int i10, int i11, int i12) {
        int i13 = this.b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f10173c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.d >= i12;
    }

    public final boolean equals(Object obj) {
        if (obj != null && getClass().equals(obj.getClass())) {
            a aVar = (a) obj;
            if (this.b == aVar.b && this.f10173c == aVar.f10173c && this.d == aVar.d && l.a(this.e, aVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.b;
        int i11 = (i10 * 31) + this.f10173c + i10;
        int i12 = (i11 * 31) + this.d + i11;
        return this.e.hashCode() + (i12 * 31) + i12;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f10172a) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? "unknown" : u.a0(arrayList, ".", null, null, null, 62);
    }
}
