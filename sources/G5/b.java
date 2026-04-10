package G5;

import A3.H2;
import I5.c;
import I5.d;
import Wb.f;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.android.camera.log.Log;
import f6.AbstractC2339d;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC2339d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final boolean f3025u = H2.l(f.b("ro.miui.ui.font.mi_font_path", "system/fonts/MiLanProVF.ttf"));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f3026n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f3027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final I5.b f3028p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f3029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final H5.b f3030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f3031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final H5.a f3032t;

    public b(int i10, int i11, boolean z4, float f10, I5.b bVar, H5.b bVar2, c cVar, d dVar, H5.a aVar) {
        super(i10, i11);
        this.f3026n = z4;
        this.f3027o = f10;
        this.f3028p = bVar;
        this.f3030r = bVar2;
        this.f3029q = cVar;
        this.f3031s = dVar;
        this.f3032t = aVar;
    }

    @Override // f6.AbstractC2339d
    public final void n(Canvas canvas, Bitmap bitmap) {
        Log.d("WestCoastDeviceWaterMarkTexture", "onDraw: bitmap size = " + bitmap.getWidth() + "x" + bitmap.getHeight() + ", mIsLTR=" + this.f3026n, new Object[0]);
        int i10 = f3025u ? 12 : 28;
        I5.b bVar = this.f3028p;
        int i11 = bVar.d;
        H5.b bVar2 = this.f3030r;
        int iMax = Math.max(i11, bVar2.f3311c);
        int iMin = Math.min(bVar.d, bVar2.f3311c);
        int i12 = bVar.f3699c;
        c cVar = this.f3029q;
        int i13 = i12 + cVar.f3699c + bVar2.e + bVar2.b;
        d dVar = this.f3031s;
        int i14 = dVar.f3699c;
        float f10 = i13 >= i14 ? 0.0f : (i14 - i13) * 0.5f;
        H5.a aVar = this.f3032t;
        int i15 = aVar.f3311c;
        int i16 = aVar.d;
        if (i16 == 0) {
            i16 = aVar.e;
        }
        float f11 = (((iMax - iMin) * 0.5f) + (i16 + i15)) - bVar.e;
        canvas.drawText(bVar.f3698a, f10, f11, bVar.b);
        float f12 = f10 + bVar.f3699c;
        canvas.drawText(cVar.f3698a, f12, f11, cVar.b);
        float f13 = f12 + cVar.f3699c;
        int i17 = (int) (bVar2.e + f13);
        int i18 = aVar.f3311c;
        int i19 = aVar.d;
        if (i19 == 0) {
            i19 = aVar.e;
        }
        int i20 = i19 + i18;
        bVar2.f3310a.setBounds(i17, i20, bVar2.b + i17, bVar2.f3311c + i20);
        bVar2.f3310a.draw(canvas);
        canvas.drawText(dVar.f3698a, i14 >= i13 ? 0 : (int) ((i13 - i14) * 0.5f), (i10 * this.f3027o) + f11 + iMax, dVar.b);
        int i21 = aVar.b;
        int i22 = (int) ((((f13 + bVar2.e) + bVar2.b) * 0.5f) - (i21 * 0.5f));
        aVar.f3310a.setBounds(i22, 0, i21 + i22, aVar.f3311c);
        aVar.f3310a.draw(canvas);
    }
}
