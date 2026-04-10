package R6;

import A.C0542c0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<?>[] f8260c = new Class[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8261a;
    public final Class<?>[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public y(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != y.class) {
            return false;
        }
        y yVar = (y) obj;
        if (!this.f8261a.equals(yVar.f8261a)) {
            return false;
        }
        Class<?>[] clsArr = this.b;
        int length = clsArr.length;
        Class<?>[] clsArr2 = yVar.b;
        if (clsArr2.length != length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (clsArr2[i10] != clsArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f8261a.hashCode() + this.b.length;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f8261a);
        sb2.append("(");
        return C0542c0.k(sb2, "-args)", this.b.length);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public y(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public y(String str, Class<?>[] clsArr) {
        this.f8261a = str;
        this.b = clsArr == null ? f8260c : clsArr;
    }
}
