package Ja;

import A.N;
import F1.q;
import F1.r;
import G1.m;
import af.C1193j;
import android.content.Context;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.hannto.avocado.lib.AvocadoManager;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Ia.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4068a;
    public ImagePrinterManger b;

    public d(Context context) {
        this.f4068a = context;
    }

    @Override // Ia.a
    public final Object a(q qVar) throws Throwable {
        C1193j c1193j = new C1193j(Ae.b.m(qVar));
        AvocadoManager.getInstance().resume(new b(c1193j));
        Object objA = c1193j.a();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objA;
    }

    @Override // Ia.a
    public final void b(int i10) {
        AvocadoManager.getInstance().connectUsbDevice(this.f4068a, i10, new Fc.a(this, 1));
    }

    @Override // Ia.a
    public final Object c(q qVar) throws Throwable {
        C1193j c1193j = new C1193j(Ae.b.m(qVar));
        AvocadoManager.getInstance().getMixedStatus(new m(c1193j, 1));
        Object objA = c1193j.a();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objA;
    }

    @Override // Ia.a
    public final void d(String fileName) {
        l.f(fileName, "fileName");
        AvocadoManager.getInstance().createJob(fileName, 1, new c(this));
    }

    @Override // Ia.a
    public final Object e(int i10, r rVar) throws Throwable {
        C1193j c1193j = new C1193j(Ae.b.m(rVar));
        AvocadoManager.getInstance().getJobInfo(i10, new G1.l(c1193j, 1));
        Object objA = c1193j.a();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objA;
    }

    @Override // Ia.a
    public final void f(int i10) {
        AvocadoManager.getInstance().cancelJob(i10, new N(3));
    }

    @Override // Ia.a
    public final Object g(AbstractC1452i abstractC1452i) throws Throwable {
        C1193j c1193j = new C1193j(Ae.b.m(abstractC1452i));
        AvocadoManager.getInstance().getDeviceStatus(new a(c1193j, 0));
        Object objA = c1193j.a();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objA;
    }
}
