package o3;

import androidx.core.util.Predicate;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27098a;
    public int b = PsExtractor.VIDEO_STREAM_MASK;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27099c = PsExtractor.VIDEO_STREAM_MASK;
    public int d = PsExtractor.VIDEO_STREAM_MASK;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f27100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Predicate<n> f27101g;

    public abstract int a();

    public abstract n b(int i10);

    public abstract n c(int i10);

    public abstract n d();

    public abstract n e(int i10);

    @JacocoForceIgnore
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f27098a == nVar.f27098a && this.b == nVar.b && a() == nVar.a() && this.d == nVar.d && this.f27099c == nVar.f27099c;
    }

    public abstract n f(int i10);

    public abstract n g(int i10);

    public abstract n h();

    @JacocoForceIgnore
    public final int hashCode() {
        return ((((((a() + (((this.f27098a * 31) + this.b) * 31)) * 31) + this.f27099c) * 31) - 1) * 31) + this.d;
    }
}
