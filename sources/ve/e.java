package ve;

import android.graphics.Canvas;
import androidx.annotation.ColorInt;
import java.util.ArrayList;
import java.util.Iterator;
import ve.C3508a;

/* JADX INFO: loaded from: classes6.dex */
public class e extends C3508a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<C3508a> f29398m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e() {
        this(0);
    }

    @Override // ve.C3508a
    public void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup)) {
            for (C3508a c3508a : this.f29398m) {
                int iSave = ((Canvas) aVar.f7934a).save();
                aVar.l(c3508a.e, c3508a.f29378f);
                aVar.b(c3508a.f29379g, c3508a.f29380h);
                c3508a.b(aVar, requestLayerGroup);
                c3508a.a(aVar, requestLayerGroup);
                aVar.j(iSave);
            }
        }
    }

    @Override // ve.C3508a
    public final C3508a c(String str) {
        if (str.equals(this.f29376a)) {
            return this;
        }
        Iterator<C3508a> it = this.f29398m.iterator();
        while (it.hasNext()) {
            C3508a c3508aC = it.next().c(str);
            if (c3508aC != null) {
                return c3508aC;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // ve.C3508a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        for (C3508a c3508a : this.f29398m) {
            c3508a.i(i10, i11);
            c3508a.g(c3508a.f29379g, c3508a.f29380h);
            C3508a.C0419a c0419a = c3508a.d;
            int i18 = c0419a.f29386c;
            if ((i18 & 32) != 0) {
                i13 = (i10 / 2) - (c3508a.f29379g / 2);
                i14 = c0419a.d;
            } else if ((i18 & 8) != 0) {
                i13 = i10 - c3508a.f29379g;
                i14 = c0419a.d;
            } else {
                i12 = c0419a.d;
                c3508a.e = i12;
                if ((i18 & 16) == 0) {
                    i16 = (i11 / 2) - (c3508a.f29380h / 2);
                    i17 = c0419a.e;
                } else if ((i18 & 2) != 0) {
                    i16 = i11 - c3508a.f29380h;
                    i17 = c0419a.e;
                } else {
                    i15 = c0419a.e;
                    c3508a.e = i12 - (i12 % 2);
                    c3508a.f29378f = i15 - (i15 % 2);
                }
                i15 = i16 + i17;
                c3508a.e = i12 - (i12 % 2);
                c3508a.f29378f = i15 - (i15 % 2);
            }
            i12 = i13 + i14;
            c3508a.e = i12;
            if ((i18 & 16) == 0) {
            }
            i15 = i16 + i17;
            c3508a.e = i12 - (i12 % 2);
            c3508a.f29378f = i15 - (i15 % 2);
        }
    }

    @Override // ve.C3508a
    public final C3508a k(int i10, int i11, int i12, int i13, int i14) {
        super.k(i10, i11, i12, i13, i14);
        return this;
    }

    @Override // ve.C3508a
    public final C3508a m(int i10) {
        super.m(i10);
        return this;
    }

    public final void o(C3508a c3508a) {
        if (c3508a == null) {
            return;
        }
        this.f29398m.add(c3508a);
        c3508a.f29377c = this;
    }

    public final void p(int i10, int i11, int i12, int i13, int i14) {
        super.k(i10, i11, i12, i13, i14);
    }

    public final void q(@ColorInt int i10) {
        super.m(i10);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR ("") A[MD:(java.lang.String):void (m)] (LINE:2) call: ve.e.<init>(java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ e(int i10) {
        this("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String id2) {
        super(id2);
        kotlin.jvm.internal.l.f(id2, "id");
        this.f29398m = new ArrayList<>();
    }
}
