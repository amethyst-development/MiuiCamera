package ve;

import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes6.dex */
public class i extends C3508a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f29408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f29409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f29410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f29411p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String text, Paint paint) {
        super(0);
        kotlin.jvm.internal.l.f(text, "text");
        kotlin.jvm.internal.l.f(paint, "paint");
        this.f29408m = text;
        this.f29409n = paint;
        this.f29410o = new Rect();
    }

    @Override // ve.C3508a
    public void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup)) {
            Paint paint = this.f29409n;
            Paint.Align textAlign = paint.getTextAlign();
            Paint.Align align = Paint.Align.RIGHT;
            Rect rect = this.f29410o;
            String str = this.f29408m;
            if (textAlign == align) {
                aVar.f(str, this.f29411p, -rect.top, paint);
            } else {
                aVar.f(str, 0.0f, -rect.top, paint);
            }
        }
    }

    @Override // ve.C3508a
    public Size f() {
        String str = this.f29408m;
        int length = str.length();
        Paint paint = this.f29409n;
        int i10 = 0;
        Rect rect = this.f29410o;
        paint.getTextBounds(str, 0, length, rect);
        kotlin.jvm.internal.l.f(paint, "paint");
        if (str != null && str.length() != 0) {
            int length2 = str.length();
            paint.getTextWidths(str, new float[length2]);
            int iCeil = 0;
            while (i10 < length2) {
                iCeil += (int) Math.ceil(r5[i10]);
                i10++;
            }
            i10 = iCeil;
        }
        this.f29411p = i10;
        return new Size(this.f29411p, rect.height());
    }
}
