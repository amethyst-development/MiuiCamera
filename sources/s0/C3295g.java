package s0;

import android.content.res.Resources;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: s0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3295g implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28111a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28112c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k3.k f28114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k3.g f28115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference<Resources> f28116i;

    public final int a(@DimenRes int i10) {
        Resources resources = this.f28116i.get();
        return resources != null ? resources.getDimensionPixelSize(i10) : C3290b.f28093c.getResources().getDimensionPixelSize(i10);
    }

    public final Object clone() throws CloneNotSupportedException {
        try {
            return (C3295g) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    @NonNull
    public final String toString() {
        return "appBoundWidth:" + this.f28111a + ",appBoundHeight:" + this.b + ",statusBarHeight:" + this.f28113f + ",displayMode:" + this.f28114g;
    }
}
