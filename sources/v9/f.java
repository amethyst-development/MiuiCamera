package v9;

import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import com.android.camera.log.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final String f29193O = Build.VERSION.INCREMENTAL;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f29197D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int[] f29198E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f29199F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f29200G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f29201H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f29202I;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public long f29206N;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29208c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f29210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f29212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29214k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f29215l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f29216m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f29217n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29218o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MeteringRectangle f29219p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f29220q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f29221r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f29222s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f29223t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f29224u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f29225v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f29226w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f29227x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29228y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f29229z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29207a = "rear";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f29194A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f29195B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f29196C = "false";

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public byte f29203J = 0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f29204K = 0;
    public long L = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f29205M = 0;
    public transient JSONObject b = new JSONObject();

    public final void a() {
        this.f29210g = this.b.toString();
        this.b = null;
    }

    public final void b(boolean z4) {
        this.f29208c = z4;
        try {
            this.b.put("mirror", z4);
        } catch (JSONException e) {
            Log.e("PictureInfo", "setFrontMirror JSONException occurs ", e);
        }
    }

    public final void c(String str) {
        try {
            this.b.put("Hdr", str);
        } catch (JSONException e) {
            Log.e("PictureInfo", "setHdrType JSONException occurs ", e);
        }
    }

    public final void d(String str) {
        this.f29195B = str;
    }

    public final void e(int i10) {
        try {
            this.b.put("OpMode", i10);
        } catch (JSONException e) {
            Log.e("PictureInfo", "setOpMode JSONException occurs ", e);
        }
    }

    public final void f(boolean z4) {
        String str = z4 ? "front" : "rear";
        this.f29207a = str;
        try {
            this.b.put("sensorType", str);
        } catch (JSONException e) {
            Log.e("PictureInfo", "setSensorType JSONException occurs ", e);
        }
    }
}
