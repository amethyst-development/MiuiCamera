package r2;

import A.C0542c0;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.Z0;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27819a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27820c;
    public boolean d;
    public boolean e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f27822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f27823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View.OnClickListener f27824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View.OnClickListener f27825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<g> f27826k;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f27828c;
        public b d;
        public View.OnClickListener e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View.OnClickListener f27829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<g> f27830g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27827a = 176;
        public int b = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f27831h = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f27832i = true;
    }

    public interface b {
        @Nullable
        C3211a updateResource(int i10);
    }

    public interface c {
        @Nullable
        h updateResource(int i10);
    }

    public g(a aVar) {
        this.f27820c = aVar.f27827a;
        this.f27819a = aVar.b;
        this.f27822g = aVar.f27828c;
        this.f27823h = aVar.d;
        this.f27824i = aVar.e;
        this.f27825j = aVar.f27829f;
        this.f27826k = aVar.f27830g;
        this.d = aVar.f27831h;
        this.f27821f = aVar.f27832i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof g)) {
            return super.equals(obj);
        }
        g gVar = (g) obj;
        return gVar.f27820c == this.f27820c && gVar.f27819a == this.f27819a && gVar.b == this.b;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{configItem=");
        sb2.append(Z0.a(this.f27820c));
        sb2.append(" ");
        int i10 = this.f27819a;
        if (i10 == 0) {
            sb2.append("gravity=NO_GRAVITY ");
        } else if (i10 == 17) {
            sb2.append("gravity=CENTER ");
        } else if (i10 == 8388611) {
            sb2.append("gravity=START ");
        } else if (i10 == 8388613) {
            sb2.append("gravity=END ");
        }
        sb2.append("enable=");
        sb2.append(this.d);
        sb2.append(" index=");
        return C0542c0.k(sb2, " }", this.b);
    }
}
