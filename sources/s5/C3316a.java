package s5;

import A.C0542c0;
import android.view.View;
import com.android.camera.R;
import java.util.Objects;

/* JADX INFO: renamed from: s5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3316a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28236a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28237c;
    public int d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f28243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f28244l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f28245m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f28246n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final View.OnClickListener f28247o;

    /* JADX INFO: renamed from: s5.a$a, reason: collision with other inner class name */
    public static class C0399a<T extends C0399a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View.OnClickListener f28248a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f28249c;
        public boolean d;
        public boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f28250f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f28252h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f28253i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f28254j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f28255k;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public b f28258n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f28259o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f28251g = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f28256l = R.drawable.ic_button_bg;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f28257m = false;

        public C0399a(int i10) {
            this.b = i10;
        }
    }

    /* JADX INFO: renamed from: s5.a$b */
    public interface b {
        void a(View view);

        default void c(View view) {
        }
    }

    public <T extends C0399a> C3316a(C0399a c0399a) {
        this.f28247o = c0399a.f28248a;
        this.f28236a = c0399a.b;
        this.b = c0399a.f28249c;
        this.e = c0399a.e;
        this.f28238f = c0399a.f28250f;
        this.f28237c = c0399a.d;
        this.f28241i = c0399a.f28252h;
        this.d = c0399a.f28253i;
        this.f28243k = c0399a.f28254j;
        this.f28242j = c0399a.f28255k;
        this.f28245m = c0399a.f28257m;
        this.f28244l = c0399a.f28256l;
        this.f28246n = c0399a.f28258n;
        this.f28240h = c0399a.f28251g;
        this.f28239g = c0399a.f28259o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3316a c3316a = (C3316a) obj;
        return this.f28236a == c3316a.f28236a && this.b == c3316a.b && this.f28238f == c3316a.f28238f && this.f28237c == c3316a.f28237c && Objects.equals(this.f28247o, c3316a.f28247o);
    }

    public final int hashCode() {
        View.OnClickListener onClickListener = this.f28247o;
        return ((((((((((onClickListener != null ? onClickListener.hashCode() : 0) * 31) + this.f28236a) * 31) + this.b) * 31) + (this.f28237c ? 1 : 0)) * 31) + (this.f28238f ? 1 : 0)) * 31) + 1;
    }

    public final String toString() {
        return C0542c0.k(new StringBuilder("BasePanelEntranceItem{ mKey="), ", mSupportRotation=true}", this.f28236a);
    }
}
