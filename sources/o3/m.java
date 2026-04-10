package o3;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27092a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27093c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f27094f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27095a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27096c = PsExtractor.VIDEO_STREAM_MASK;
        public int d = PsExtractor.VIDEO_STREAM_MASK;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public k f27097f;

        public a(int i10, int i11) {
            this.f27095a = i10;
            this.b = i11;
        }
    }

    public m(a aVar) {
        this.f27092a = aVar.f27095a;
        this.f27093c = aVar.f27096c;
        this.b = aVar.b;
        this.d = aVar.d;
        this.f27094f = aVar.f27097f;
        this.e = aVar.e;
    }
}
