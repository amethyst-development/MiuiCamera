package ja;

import android.graphics.Bitmap;
import android.location.Location;
import com.xiaomi.cam.watermark.WatermarkRemover;
import vc.EnumC3506b;

/* JADX INFO: renamed from: ja.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2808a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23026a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23027c;
    public final Bitmap d;
    public final EnumC3506b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short f23028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f23030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f23032j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Location f23033k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f23034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f23035m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f23036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f23037o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f23038p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WatermarkRemover.b f23039q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f23040r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f23041s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2808a(f fVar, int i10) {
        this.f23026a = "";
        this.f23034l = "";
        this.f23041s = 1.0f;
        this.b = fVar;
        this.f23027c = i10;
        this.d = null;
        this.e = EnumC3506b.f29371a;
    }

    public C2808a(Bitmap bitmap, EnumC3506b enumC3506b, int i10) {
        this.f23026a = "";
        this.f23034l = "";
        this.f23041s = 1.0f;
        this.b = null;
        this.f23027c = i10;
        this.d = bitmap;
        this.e = enumC3506b;
    }
}
