package F2;

import android.graphics.Bitmap;
import androidx.annotation.DrawableRes;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2657a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f2658c;
    public final String d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.xiaomi.cam.watermark.b f2659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f2660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2661h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(Bitmap bitmap, String str, String str2, String str3, com.xiaomi.cam.watermark.b bVar) {
        this.f2658c = bitmap;
        this.d = str;
        this.f2660g = str2;
        this.f2661h = str3;
        this.f2659f = bVar;
    }

    public g(@DrawableRes int i10, String str, String str2, String str3, com.xiaomi.cam.watermark.b bVar) {
        this.e = i10;
        this.d = str;
        this.f2660g = str2;
        this.f2661h = str3;
        this.f2659f = bVar;
    }
}
