package L0;

import android.graphics.Rect;
import android.view.View;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import f6.AbstractC2337b;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.util.function.Consumer;
import s0.C3294f;

/* JADX INFO: renamed from: L0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0911c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4571a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4572c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0911c(C0914f c0914f, F f10, int i10, InterfaceC2342g interfaceC2342g) {
        this.f4572c = c0914f;
        this.d = f10;
        this.b = i10;
        this.e = interfaceC2342g;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0146  */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        float[] fArr;
        int i10;
        switch (this.f4571a) {
            case 0:
                String str = (String) obj;
                C0914f c0914f = (C0914f) this.f4572c;
                c0914f.getClass();
                F f10 = (F) this.d;
                AbstractC2337b abstractC2337bC = f10.c(str);
                if (abstractC2337bC == null) {
                    Log.e("CameraItem", A.Q.e("drawLabel: tex ", str, "is null"), new Object[0]);
                    return;
                }
                A a10 = c0914f.b;
                int i11 = (a10 == A.FULL || a10 == A.UP_FULL || a10 == A.UP) ? this.b : 0;
                InterfaceC2342g interfaceC2342g = (InterfaceC2342g) this.e;
                C2336a c2336a = (C2336a) interfaceC2342g;
                c2336a.f21996c.d();
                synchronized (f10) {
                    fArr = f10.f4502a;
                }
                P0.g gVar = c2336a.f21996c;
                System.arraycopy(fArr, 0, gVar.e, 0, 16);
                Rect rect = new Rect(c0914f.t().b);
                Rect rect2 = new Rect();
                synchronized (f10) {
                    i10 = f10.f4503c;
                }
                if (i10 == 0) {
                    rect2 = Ec.a.h(((rect.width() / 2) + rect.left) - (abstractC2337bC.d() / 2), C3294f.b(14.55f) + rect.top + i11, abstractC2337bC.d(), abstractC2337bC.a());
                } else if (i10 == 90) {
                    rect2 = Ec.a.h(C3294f.b(14.55f) + rect.left + i11, ((rect.height() / 2) + rect.top) - (abstractC2337bC.d() / 2), abstractC2337bC.a(), abstractC2337bC.d());
                } else if (i10 != 180) {
                    if (i10 != 270) {
                        Log.e("CameraItem", "invalid orientation", new Object[0]);
                    } else {
                        rect2 = Ec.a.h(((rect.right - abstractC2337bC.a()) - C3294f.b(14.55f)) - i11, ((rect.height() / 2) + rect.top) - (abstractC2337bC.d() / 2), abstractC2337bC.a(), abstractC2337bC.d());
                    }
                }
                interfaceC2342g.b(new Q0.c(abstractC2337bC, rect2));
                gVar.c();
                return;
            default:
                com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) this.d;
                View view = (View) this.e;
                int i12 = this.b;
                V3.B b = (V3.B) obj;
                d2.g gVar2 = (d2.g) this.f4572c;
                gVar2.getClass();
                try {
                    String str2 = dVar.f12804p;
                    int i13 = dVar.f12799k;
                    if (i13 > 0) {
                        LogU.i("CvLensStateContainer", "onItemSelected: beautyLensValue = " + str2 + " displayNameRes = " + view.getContext().getString(i13));
                    }
                    if (gVar2.f20636h) {
                        b.D9(str2);
                    } else {
                        b.Bg(str2);
                    }
                    gVar2.a(i12);
                    V3.L.impl().ifPresent(new d2.f(gVar2, i12, 0));
                    return;
                } catch (IndexOutOfBoundsException | NumberFormatException e) {
                    Log.e("CvLensStateContainer", "invalid filter id: " + e.getMessage(), new Object[0]);
                    return;
                }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0911c(d2.g gVar, com.android.camera.data.data.d dVar, View view, int i10) {
        this.f4572c = gVar;
        this.d = dVar;
        this.e = view;
        this.b = i10;
    }
}
