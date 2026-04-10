package ve;

import A.C0594m2;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends C3508a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Bitmap f29389m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f29390n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f29391o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f29392p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f29393q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f29394r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RectF f29395s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Paint f29396t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Bitmap bitmap, int i10, String id2, float f10) {
        super(id2);
        kotlin.jvm.internal.l.f(bitmap, "bitmap");
        kotlin.jvm.internal.l.f(id2, "id");
        this.f29389m = bitmap;
        this.f29390n = i10;
        this.f29391o = "PendantBitmap";
        this.f29394r = new Rect(0, 0, 0, 0);
        this.f29395s = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        paint.setAntiAlias(true);
        paint.setAlpha((int) (255 * f10));
        this.f29396t = paint;
    }

    @Override // ve.C3508a
    public final void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup) && !this.f29392p) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iSave = ((Canvas) aVar.f7934a).save();
            int i10 = this.f29390n;
            aVar.k(i10, this.f29379g / 2.0f, this.f29380h / 2.0f);
            if (i10 % 180 != 0) {
                int i11 = this.f29379g;
                int i12 = this.f29380h;
                aVar.l((i11 - i12) / 2.0f, (i12 - i11) / 2.0f);
                this.f29395s = new RectF(0.0f, 0.0f, this.f29380h, this.f29379g);
            } else {
                this.f29395s = new RectF(0.0f, 0.0f, this.f29379g, this.f29380h);
            }
            Paint paint = this.f29396t;
            PorterDuff.Mode mode = this.f29393q;
            if (mode != null) {
                paint.setXfermode(new PorterDuffXfermode(mode));
            }
            aVar.e(this.f29389m, this.f29394r, this.f29395s, paint);
            aVar.j(iSave);
            Log.d(this.f29391o, C0594m2.d(jCurrentTimeMillis, new StringBuilder("doDraw: ")), new Object[0]);
        }
    }

    @Override // ve.C3508a
    public final Size f() {
        Bitmap bitmap = this.f29389m;
        this.f29394r = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        return this.f29390n % 180 != 0 ? new Size(bitmap.getHeight(), bitmap.getWidth()) : new Size(bitmap.getWidth(), bitmap.getHeight());
    }
}
