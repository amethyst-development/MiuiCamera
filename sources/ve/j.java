package ve;

import android.graphics.Paint;
import android.util.Size;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List<String> f29412q;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29413a;

        static {
            int[] iArr = new int[Paint.Align.values().length];
            try {
                iArr[Paint.Align.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Paint.Align.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f29413a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String text, Paint paint) {
        super(text, paint);
        kotlin.jvm.internal.l.f(text, "text");
        kotlin.jvm.internal.l.f(paint, "paint");
        this.f29412q = Cg.p.h0(text, new String[]{"\n"}, 0, 6);
    }

    @Override // ve.i, ve.C3508a
    public final void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup)) {
            Paint paint = this.f29409n;
            float fDescent = paint.descent() - paint.ascent();
            float f10 = -paint.ascent();
            for (String str : this.f29412q) {
                Paint.Align textAlign = paint.getTextAlign();
                int i10 = textAlign == null ? -1 : a.f29413a[textAlign.ordinal()];
                if (i10 == 1) {
                    aVar.f(str, this.f29411p, f10, paint);
                } else if (i10 != 2) {
                    aVar.f(str, 0.0f, f10, paint);
                } else {
                    aVar.f(str, this.f29411p / 2.0f, f10, paint);
                }
                f10 += fDescent;
            }
        }
    }

    @Override // ve.i, ve.C3508a
    public final Size f() {
        String str = this.f29408m;
        int length = str.length();
        Paint paint = this.f29409n;
        paint.getTextBounds(str, 0, length, this.f29410o);
        Iterator<T> it = this.f29412q.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int iCeil = (int) Math.ceil(paint.measureText((String) it.next()));
        while (it.hasNext()) {
            int iCeil2 = (int) Math.ceil(paint.measureText((String) it.next()));
            if (iCeil < iCeil2) {
                iCeil = iCeil2;
            }
        }
        this.f29411p = iCeil;
        return new Size(this.f29411p, (int) ((paint.descent() - paint.ascent()) * r0.size()));
    }
}
