package Fi;

import A.C0542c0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2962g;
    public volatile int b = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f2959a = 4103;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2961f = 0;
    public int e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2960c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: Fi.a$a, reason: collision with other inner class name */
    public static class C0037a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2963a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2964c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f2966g;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int i10 = this.f2960c;
        int i11 = aVar.f2960c;
        boolean z4 = i10 == i11 || Math.abs(i10 - i11) == 1;
        int i12 = this.d;
        int i13 = aVar.d;
        return this.f2959a == aVar.f2959a && z4 && (i12 == i13 || Math.abs(i12 - i13) == 1);
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResponsiveState@");
        sb2.append(hashCode());
        sb2.append("( type = ");
        sb2.append(this.b);
        sb2.append(", mode = ");
        sb2.append(this.f2959a);
        sb2.append(", windowDensity ");
        sb2.append(this.f2962g);
        sb2.append(", wWidthDp ");
        sb2.append(this.e);
        sb2.append(", wHeightDp ");
        sb2.append(this.f2961f);
        sb2.append(", wWidth ");
        sb2.append(this.f2960c);
        sb2.append(", wHeight ");
        return C0542c0.k(sb2, " )", this.d);
    }
}
