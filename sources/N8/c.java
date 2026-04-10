package N8;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal<String> f5697a = new ThreadLocal<>();
    public final ArrayList b = new ArrayList();

    public final synchronized void a(int i10, @NonNull String str, @Nullable Object... objArr) {
        str.getClass();
        ThreadLocal<String> threadLocal = this.f5697a;
        if (threadLocal.get() != null) {
            threadLocal.remove();
        }
        if (objArr.length != 0) {
            String.format(str, objArr);
        }
        synchronized (this) {
            for (a aVar : this.b) {
                if (aVar.b()) {
                    aVar.a();
                }
            }
        }
    }
}
