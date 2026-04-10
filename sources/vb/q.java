package vb;

import android.util.Pair;
import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29340a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Pair<Integer, Integer> f29345i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Size f29347k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Pair<Float, Float> f29350n;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int[] f29360x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f29355s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f29356t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f29357u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f29358v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Deprecated
    public boolean f29359w = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29361y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f29362z = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f29338A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f29339B = 0.0f;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29341c = -1;
    public int d = -1;
    public int e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29342f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29343g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29344h = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29346j = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f29348l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f29349m = -1.0d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29351o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f29352p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f29353q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f29354r = new ArrayList();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q f29363a = new q();

        public final void a(int i10, int i11) {
            this.f29363a.f29345i = new Pair<>(Integer.valueOf(i10), Integer.valueOf(i11));
        }
    }

    @JacocoForceIgnore
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f29340a == qVar.f29340a && this.f29358v == qVar.f29358v && this.f29359w == qVar.f29359w && this.f29360x == qVar.f29360x && this.b == qVar.b && this.f29341c == qVar.f29341c && this.d == qVar.d && this.e == qVar.e && this.f29342f == qVar.f29342f && this.f29343g == qVar.f29343g && this.f29344h == qVar.f29344h && this.f29346j == qVar.f29346j && this.f29348l == qVar.f29348l && Double.compare(qVar.f29349m, this.f29349m) == 0 && this.f29351o == qVar.f29351o && this.f29352p == qVar.f29352p && this.f29353q == qVar.f29353q && this.f29355s == qVar.f29355s && this.f29356t == qVar.f29356t && this.f29361y == qVar.f29361y && this.f29362z == qVar.f29362z && this.f29338A == qVar.f29338A && this.f29339B == qVar.f29339B && Objects.equals(this.f29345i, qVar.f29345i) && Objects.equals(this.f29347k, qVar.f29347k) && Objects.equals(this.f29350n, qVar.f29350n) && Objects.equals(this.f29354r, qVar.f29354r);
    }

    @JacocoForceIgnore
    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f29340a), Boolean.valueOf(this.f29358v), Boolean.valueOf(this.f29359w), this.f29360x, Integer.valueOf(this.b), Integer.valueOf(this.f29341c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f29342f), Integer.valueOf(this.f29343g), Integer.valueOf(this.f29344h), this.f29345i, Integer.valueOf(this.f29346j), this.f29347k, 2, Integer.valueOf(this.f29348l), Double.valueOf(this.f29349m), this.f29350n, Integer.valueOf(this.f29351o), Long.valueOf(this.f29352p), Integer.valueOf(this.f29353q), Boolean.valueOf(this.f29355s), Boolean.valueOf(this.f29356t), Boolean.valueOf(this.f29357u), Boolean.valueOf(this.f29361y), Boolean.valueOf(this.f29362z), Boolean.valueOf(this.f29338A), Float.valueOf(this.f29339B), this.f29354r);
    }

    @JacocoForceIgnore
    public final String toString() {
        return "MediaRecorderParameter{mEnableAudio=" + this.f29340a + ", mEnableAudioRaw=" + this.f29358v + ", mIsAudio4Ch=" + this.f29359w + ", mAudioConfigs=" + this.f29360x + ", mAudioChannels=" + this.b + ", mAudioEncoder=" + this.f29341c + ", mAudioEncodingBitRate=" + this.d + ", mAudioSamplingRate=" + this.e + ", mAudioSource=" + this.f29342f + ", mAudioLatency=" + this.f29339B + ", mVideoEncoder=" + this.f29343g + ", mVideoEncodingBitRate=" + this.f29344h + ", mVideoEncodingProfileLevel=" + this.f29345i + ", mVideoVideoFrameRate=" + this.f29346j + ", mVideoSize=" + this.f29347k + ", mVideoSource=2, mOutputFormat=" + this.f29348l + ", mCaptureRate=" + this.f29349m + ", mLocation=" + this.f29350n + ", mMaxDuration=" + this.f29351o + ", mMaxFileSize=" + this.f29352p + ", mOrientationHint=" + this.f29353q + ", mIsHdr10PlusOn=" + this.f29355s + ", mIsCClookOn=" + this.f29356t + ", mIsLogOn=" + this.f29357u + ", mNalLengthOptOn=" + this.f29361y + ", mCloseQcomCac=" + this.f29362z + ", mIsSecondaryStorage=" + this.f29338A + ", mExtraParameters=" + this.f29354r + '}';
    }
}
