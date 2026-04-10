package r;

import A.Q;
import A3.H2;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: r.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3203e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f27791a;

    @Nullable
    public Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3203e(String... strArr) {
        this.f27791a = Arrays.asList(strArr);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean a(int i10, String str) {
        List<String> list = this.f27791a;
        if (i10 >= list.size()) {
            return false;
        }
        boolean z4 = i10 == list.size() - 1;
        String str2 = list.get(i10);
        if (!str2.equals("**")) {
            return (z4 || (i10 == list.size() + (-2) && ((String) H2.g(1, list)).equals("**"))) && (str2.equals(str) || str2.equals(CloudFilterItem.FILTER_TYPE_ALL));
        }
        if (!z4 && list.get(i10 + 1).equals(str)) {
            return i10 == list.size() + (-2) || (i10 == list.size() + (-3) && ((String) H2.g(1, list)).equals("**"));
        }
        if (z4) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < list.size() - 1) {
            return false;
        }
        return list.get(i11).equals(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final int b(int i10, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List<String> list = this.f27791a;
        if (list.get(i10).equals("**")) {
            return (i10 != list.size() - 1 && list.get(i10 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean c(int i10, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List<String> list = this.f27791a;
        if (i10 >= list.size()) {
            return false;
        }
        return list.get(i10).equals(str) || list.get(i10).equals("**") || list.get(i10).equals(CloudFilterItem.FILTER_TYPE_ALL);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean d(int i10, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List<String> list = this.f27791a;
        return i10 < list.size() - 1 || list.get(i10).equals("**");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f27791a);
        sb2.append(",resolved=");
        return Q.g(sb2, this.b != null, '}');
    }

    public C3203e(C3203e c3203e) {
        this.f27791a = new ArrayList(c3203e.f27791a);
        this.b = c3203e.b;
    }
}
