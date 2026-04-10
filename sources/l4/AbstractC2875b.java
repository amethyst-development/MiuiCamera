package l4;

import android.app.Application;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.os.Handler;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import j6.C2796a;
import java.util.Arrays;

/* JADX INFO: renamed from: l4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2875b implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f23492a;
    public u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f23493c;
    public P9.o d;
    public byte[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Image f23495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f23498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f23499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f23500l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f23501m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Location f23502n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public v9.f f23503o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f23504p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f23505q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f23506r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Ja.a f23507s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f23508t;

    /* JADX INFO: renamed from: l4.b$a */
    @JacocoForceIgnore
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Uri f23509a;
        public P9.o b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f23510c;
        public boolean d;
        public Image e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23511f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f23512g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f23513h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f23514i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f23515j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Handler f23516k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Location f23517l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public v9.f f23518m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f23519n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f23520o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Ja.a f23521p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f23522q = r9.d.d();

        public String toString() {
            return "Builder{mUri=" + this.f23509a + ", mData=" + Arrays.toString(this.f23510c) + ", mNeedThumbnail=" + this.d + ", mYuvImage=" + this.e + ", mSize=" + this.f23511f + ", mWidth=" + this.f23512g + ", mHeight=" + this.f23513h + ", mOrientation=" + this.f23514i + ", mIsHeic=" + this.f23515j + ", mLocation=" + this.f23517l + ", mInfo=" + this.f23518m + ", mDate=" + this.f23519n + ", mAlgorithmName='" + this.f23520o + "', mParallelTaskData=" + this.b + '}';
        }
    }

    public AbstractC2875b(a aVar) {
        this.f23493c = aVar.f23509a;
        this.d = aVar.b;
        this.e = aVar.f23510c;
        this.f23494f = aVar.d;
        this.f23504p = aVar.f23519n;
        this.f23502n = aVar.f23517l == null ? null : new Location(aVar.f23517l);
        this.f23495g = aVar.e;
        this.f23496h = aVar.f23511f;
        this.f23497i = aVar.f23512g;
        this.f23498j = aVar.f23513h;
        this.f23499k = aVar.f23514i;
        this.f23500l = aVar.f23515j;
        this.f23505q = aVar.f23520o;
        this.f23501m = aVar.f23516k;
        this.f23507s = aVar.f23521p;
        this.f23503o = aVar.f23518m;
        this.f23508t = aVar.f23522q;
    }

    public static int a(P9.o oVar) {
        if (oVar == null || oVar.f7738G) {
            return 0;
        }
        byte[] bArr = oVar.f7772j;
        int length = bArr == null ? 0 : bArr.length;
        if (oVar.f7788r.f7829a) {
            length *= c(oVar) ? 5 : 4;
        }
        byte[] bArr2 = oVar.f7776l;
        int length2 = length + (bArr2 == null ? 0 : bArr2.length);
        byte[] bArr3 = oVar.f7778m;
        return (bArr3 != null ? bArr3.length : 0) + length2;
    }

    public static boolean c(P9.o oVar) {
        P9.p pVar;
        return (oVar == null || (pVar = oVar.f7788r) == null || !C2796a.c(pVar.f7813J)) ? false : true;
    }

    public final int b() {
        P9.p pVar;
        int i10;
        P9.o oVar = this.d;
        if (oVar != null && (pVar = oVar.f7788r) != null && (i10 = pVar.f7853n0) > 0) {
            return i10;
        }
        Log.d("BaseSaveRequest", "mParallelTaskData or mParallelTaskData.getDataParameter is null, causing targetVersion to be incorrect", new Object[0]);
        return 2;
    }
}
