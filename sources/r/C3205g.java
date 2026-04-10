package r;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;
import m.C2932d;

/* JADX INFO: renamed from: r.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class C3205g {
    public static final C3205g b = new C3205g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruCache<String, C2932d> f27792a = new LruCache<>(20);

    @VisibleForTesting
    public C3205g() {
    }
}
