package Ie;

import A.C0589l2;
import A.C0644w3;
import Be.l;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends l {
    @Override // Be.l
    @NonNull
    public final String toString() {
        Locale locale = Locale.ENGLISH;
        int iA = this.f1167c.a();
        int iA2 = this.d.a();
        Rect rect = this.f1168f;
        return C0644w3.k(C0589l2.b(iA, iA2, "RenderParams: fboIn(", ") fboOut(", ") width("), rect.width(), ") height(", rect.height(), ")");
    }
}
