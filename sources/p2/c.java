package p2;

import android.view.View;
import androidx.annotation.LayoutRes;
import p2.C3132a;

/* JADX INFO: loaded from: classes2.dex */
public class c extends C3132a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @LayoutRes
    public final int f27409t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f27410u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f27411w;

    public static class a extends C3132a.C0378a<a> {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @LayoutRes
        public int f27412s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public b f27413t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f27414u;
    }

    public interface b {
        void a(View view);
    }

    public c(a aVar) {
        super(aVar);
        this.f27409t = aVar.f27412s;
        this.f27410u = aVar.f27413t;
        this.f27411w = aVar.f27414u;
    }

    @Override // p2.C3132a
    public final void b(boolean z4) {
        this.f27385m = z4;
    }
}
