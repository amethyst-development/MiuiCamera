package P0;

import androidx.annotation.NonNull;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.faceunity.core.camera.FUCameraConstants;
import org.apache.poi.hssf.record.BOFRecord;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparable<d> {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final int f6464V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int f6465W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final int f6466Y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f6467j = b(0, 257);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f6468k = b(0, 258);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f6469l = b(0, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f6470m = b(0, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f6471n = b(0, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G6B5);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f6472o = b(0, 264);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f6473p = b(0, 265);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f6474q = b(0, 266);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f6475r = b(0, 267);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f6476s = b(0, 268);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f6477t = b(0, 269);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f6478u = b(0, FUCameraConstants.FRONT_CAMERA_ORIENTATION);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f6479w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f6480x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f6481y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6482a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6483c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6487i;

    static {
        int iB = b(1, 512);
        f6479w = iB;
        f6480x = b(7, 0);
        f6481y = b(13, 1024);
        f6464V = b(iB, 1280);
        f6465W = b(iB, BOFRecord.VERSION);
        f6466Y = b(iB, 2048);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(int i10, int i11, int i12, int i13) {
        this(i10 >> 16, i10 & 65535, i11, i12, i13);
    }

    public static int b(int i10, int i11) {
        return (i10 << 16) | i11;
    }

    public final int a() {
        return this.b | (this.f6482a << 16);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(@NonNull d dVar) {
        int i10 = dVar.e;
        int i11 = this.e;
        if (i11 == i10) {
            return 0;
        }
        return i11 > i10 ? 1 : -1;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f6482a == dVar.f6482a && this.b == dVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public d(int i10, int i11, int i12, int i13, int i14) {
        this.f6482a = i10;
        this.b = i11;
        this.e = i14;
        this.f6483c = i12;
        this.d = i13;
        this.f6487i = "NORMAL";
    }

    public d(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f6482a = i10;
        this.b = i11;
        this.e = i14;
        this.f6483c = i12;
        this.d = i13;
        this.f6484f = i15;
        this.f6487i = str;
    }
}
