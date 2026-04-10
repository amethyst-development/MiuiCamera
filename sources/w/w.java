package w;

import android.graphics.PointF;
import java.io.IOException;
import x.AbstractC3610b;

/* JADX INFO: loaded from: classes.dex */
public final class w implements H<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f29816a = new w();

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // w.H
    public final PointF a(AbstractC3610b abstractC3610b, float f10) throws IOException {
        AbstractC3610b.EnumC0443b enumC0443bJ = abstractC3610b.j();
        if (enumC0443bJ != AbstractC3610b.EnumC0443b.f29976a && enumC0443bJ != AbstractC3610b.EnumC0443b.f29977c) {
            if (enumC0443bJ != AbstractC3610b.EnumC0443b.f29979g) {
                throw new IllegalArgumentException("Cannot convert json to point. Next token is " + enumC0443bJ);
            }
            PointF pointF = new PointF(((float) abstractC3610b.g()) * f10, ((float) abstractC3610b.g()) * f10);
            while (abstractC3610b.e()) {
                abstractC3610b.n();
            }
            return pointF;
        }
        return p.b(abstractC3610b, f10);
    }
}
