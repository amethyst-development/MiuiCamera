package mi;

import Ih.m;
import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static a b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Resources f24180a;

    public class a extends m<b> {
        @Override // Ih.m
        public final Object a(Context context) {
            b bVar = new b();
            bVar.f24180a = context.getResources();
            return bVar;
        }

        @Override // Ih.m
        public final void c(Context context, Object obj) {
            ((b) obj).f24180a = context.getResources();
        }
    }

    public static b a(@NonNull Context context) {
        if (b == null) {
            b = new a();
        }
        return (b) b.b(context);
    }
}
