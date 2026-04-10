package ed;

import V1.A;
import Wb.f;
import com.android.camera.log.Log;
import j6.C2797b;

/* JADX INFO: renamed from: ed.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2268b {
    public static C2268b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f21679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f21680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f21681h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f21682a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21683c;
    public long d;

    static {
        boolean z4 = C2797b.f22983a;
        f21679f = z4 && f.c("camera.debug.mimoji.performance", false);
        f21680g = z4 && f.c("camera.debug.mimoji.create", false);
        f21681h = f.c("camera.debug.mimoji.fps", false);
        f.e("camera.debug.mimoji.fulog", 4);
    }

    public static final C2268b c() {
        if (e == null) {
            C2268b c2268b = new C2268b();
            c2268b.d = 0L;
            e = c2268b;
        }
        return e;
    }

    public final void a(int i10, int i11) {
        if (f21679f) {
            if (i10 == 0) {
                this.b = System.currentTimeMillis();
                this.f21683c = i11;
            }
            if (i10 != 1 || this.b <= 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            if (i11 == -1) {
                i11 = this.f21683c;
            }
            Log.d("MimojiDumpUtil", " RecordVideo , " + (i11 != 1 ? i11 != 2 ? i11 != 3 ? " edit " : " emoticon (gif+picture) " : " emoticon (gif) " : " gif ") + " : " + jCurrentTimeMillis, new Object[0]);
            this.b = 0L;
        }
    }

    public final void b(int i10) {
        if (f21679f) {
            if (i10 == 0) {
                this.f21682a = System.currentTimeMillis();
            }
            if (i10 != 1 || this.f21682a <= 0) {
                return;
            }
            Log.d("MimojiDumpUtil", A.d(System.currentTimeMillis() - this.f21682a, " TakePicture : ", "  ms "), new Object[0]);
            this.f21682a = 0L;
        }
    }
}
