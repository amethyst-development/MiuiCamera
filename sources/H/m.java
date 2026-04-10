package H;

import V1.A;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3225a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3226c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f3228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f3230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f3231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f3232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3233l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f3234m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap<Long, int[]> f3235n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ConcurrentHashMap<Long, Rect> f3236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3237p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public m() {
        this.f3225a = "";
        this.b = 1;
        this.f3226c = null;
        this.d = -1;
        this.e = 1;
        this.f3227f = -1;
        this.f3228g = 0;
        this.f3229h = -1;
        this.f3230i = new int[4];
        this.f3231j = new int[4];
        this.f3232k = new Rect();
        this.f3233l = false;
        this.f3234m = null;
        this.f3235n = new ConcurrentHashMap<>();
        this.f3236o = new ConcurrentHashMap<>();
        this.f3237p = false;
    }

    public final void a(long j10, int[] iArr, boolean z4) {
        if (z4) {
            ConcurrentHashMap<Long, int[]> concurrentHashMap = this.f3235n;
            if (j10 == -1) {
                concurrentHashMap.put(-1L, iArr);
            } else {
                int[] iArrRemove = concurrentHashMap.remove(-1L);
                if (iArrRemove != null) {
                    Log.d("WatermarkItem", A.g(new StringBuilder(" setCaptureCoordinate use mInvalidCoordinate "), iArrRemove), new Object[0]);
                    concurrentHashMap.put(Long.valueOf(j10), iArrRemove);
                } else {
                    concurrentHashMap.put(Long.valueOf(j10), iArr);
                }
            }
        }
        this.f3231j = iArr;
    }

    public final void b(View view, float f10, int i10, int i11, int i12) {
        if (view == null || i10 <= 0 || i11 <= 0) {
            this.f3234m = null;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        this.f3234m = C1115e.i(bitmapCreateBitmap, i12, f10, false);
    }

    @JacocoForceIgnore
    public final String toString() {
        return "WatermarkItem: key is " + this.f3225a + "; type is " + this.b + "; text is " + this.f3226c + "; res id is " + this.d + "; location is " + this.e + "; country is " + this.f3227f;
    }

    public m(String str, int i10, String str2, int i11, int i12, int i13) {
        this.f3225a = "";
        this.b = 1;
        this.f3226c = null;
        this.d = -1;
        this.e = 1;
        this.f3227f = -1;
        this.f3228g = 0;
        this.f3229h = -1;
        this.f3230i = new int[4];
        this.f3231j = new int[4];
        this.f3232k = new Rect();
        this.f3233l = false;
        this.f3234m = null;
        this.f3235n = new ConcurrentHashMap<>();
        this.f3236o = new ConcurrentHashMap<>();
        this.f3237p = false;
        this.f3225a = str;
        this.b = i10;
        this.f3226c = str2;
        this.d = i11;
        this.e = i12;
        this.f3227f = i13;
    }
}
