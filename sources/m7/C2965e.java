package m7;

import com.hannto.laser.HanntoError;

/* JADX INFO: renamed from: m7.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2965e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f24116a;
    public final HanntoError b;

    /* JADX INFO: renamed from: m7.e$a */
    public interface a {
        void a(HanntoError hanntoError);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2965e(HanntoError hanntoError) {
        this.f24116a = null;
        this.b = hanntoError;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C2965e(T t10) {
        this.f24116a = t10;
        this.b = null;
    }
}
