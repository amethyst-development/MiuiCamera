package c8;

import We.n;
import android.content.Context;
import android.util.LruCache;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f11726a;
    public final LruCache<String, Map<String, String>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f11727c;
    public final C1429a d;

    public c(Context context, String cachePath, long j10) {
        l.f(cachePath, "cachePath");
        this.f11726a = new File(cachePath);
        this.b = new LruCache<>((int) (j10 / ((long) 8)));
        this.f11727c = Ag.a.w(new C1430b(this, 0));
        this.d = new C1429a();
    }

    public final synchronized Map<String, String> a(String key) {
        l.f(key, "key");
        return this.b.get(key);
    }
}
