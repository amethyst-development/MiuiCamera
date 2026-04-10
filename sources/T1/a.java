package T1;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Comparable<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8502a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8503c;
    public final int d;
    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(int i10, int i11, int i12, int i13, int i14) {
        this.f8502a = i10;
        this.d = i13;
        this.b = i11;
        this.f8503c = i12;
        this.e = i14;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(@NonNull a aVar) {
        return Integer.compare(this.d, aVar.d);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f8502a == ((a) obj).f8502a;
        }
        return false;
    }

    public a(int i10, int i11, int i12) {
        this.b = i10;
        this.f8503c = i11;
        this.e = i12;
    }
}
