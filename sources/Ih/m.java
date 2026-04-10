package Ih;

import android.content.Context;
import androidx.annotation.NonNull;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SoftReference<T> f3833a = null;

    public abstract Object a(Context context);

    public final Object b(Context context) {
        Object objA;
        synchronized (this) {
            try {
                SoftReference<T> softReference = this.f3833a;
                if (softReference == null || (objA = softReference.get()) == null) {
                    objA = a(context);
                    this.f3833a = new SoftReference<>(objA);
                } else {
                    c(context, objA);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objA;
    }

    public void c(Context context, @NonNull Object obj) {
    }
}
