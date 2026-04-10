package V3;

import S3.g;
import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Optional;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public interface E0 extends S3.a {
    @Deprecated
    static E0 a() {
        return (E0) g.a.f8386a.c(E0.class);
    }

    static Optional<E0> impl() {
        return g.a.f8386a.d(E0.class);
    }

    boolean B4();

    AlertDialog G0(String str, boolean z4, Context context, boolean z7, Runnable runnable);

    boolean Kd(String str);

    @Nullable
    AlertDialog Qe(String str, Context context, boolean z4, Runnable runnable);

    boolean e1(String str);

    void init();

    void td(String str);
}
