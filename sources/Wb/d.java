package Wb;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile T f9862a;

    public abstract T a();

    public final T b() {
        if (this.f9862a == null) {
            synchronized (this) {
                try {
                    if (this.f9862a == null) {
                        this.f9862a = a();
                    }
                } finally {
                }
            }
        }
        return this.f9862a;
    }
}
