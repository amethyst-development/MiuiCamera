package F3;

import A.C0644w3;
import androidx.annotation.NonNull;
import ca.HandlerThreadC1434a;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerThreadC1434a.b f2694a;
    public final int b;

    public static class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2695a;

        public a(int i10) {
            super(C0644w3.i("Failure: ", i10));
            this.f2695a = i10;
        }
    }

    public m(int i10, HandlerThreadC1434a.b bVar) {
        this.b = i10;
        this.f2694a = bVar;
    }

    @NonNull
    public final String toString() {
        int i10 = this.b;
        if (i10 == 224) {
            return "Success: " + this.f2694a;
        }
        return "Failure: " + i10;
    }
}
