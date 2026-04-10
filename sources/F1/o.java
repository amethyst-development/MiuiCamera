package F1;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1448e(c = "com.android.camera.features.mode.polaroid.ImagePrinterManger$onOriginJpegReceived$1$1", f = "ImagePrinterManger.kt", l = {}, m = "invokeSuspend")
public final class o extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super We.s>, Object> {
    public o() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new o(2, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        return ((o) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        We.l.b(obj);
        FragmentPolaroidReview fragmentPolaroidReview = ImagePrinterManger.f13161k;
        if (fragmentPolaroidReview != null) {
            fragmentPolaroidReview.ud();
        }
        FragmentPolaroidReview fragmentPolaroidReview2 = ImagePrinterManger.f13161k;
        if (fragmentPolaroidReview2 != null) {
            C0868g c0868g = fragmentPolaroidReview2.f13198p;
            A a10 = fragmentPolaroidReview2.f13190h;
            u uVar = fragmentPolaroidReview2.f13195m;
            c0868g.getClass();
            fragmentPolaroidReview2.ke(C0868g.b(a10, uVar, false));
        }
        return We.s.f9920a;
    }
}
