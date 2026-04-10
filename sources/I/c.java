package I;

import A.C0594m2;
import A.N2;
import V3.InterfaceC1060b;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2300b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {
    public int d;
    public b e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<H.m> f3626f = new ArrayList<>();

    public c(int i10) {
        this.b = new H.a();
        this.d = i10;
    }

    @Override // I.d
    public H.m a() {
        Log.d("ASDHandler", "ASDHandler findWatermark mASDListener = " + this.e, new Object[0]);
        ((C2300b) Z.a.i().v(C2300b.class)).e = true;
        if (this.e == null) {
            b bVar = new b(this);
            this.e = bVar;
            InterfaceC1060b interfaceC1060bA = InterfaceC1060b.a();
            if (interfaceC1060bA != null) {
                interfaceC1060bA.ba(bVar);
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new a(0, bVar, interfaceC1060bA));
            }
        }
        if (this.f3626f.size() == 0) {
            this.f3626f = c();
        }
        Log.d("ASDHandler", C0594m2.i(this.f3626f, new StringBuilder("findWatermark mList.size() = ")), new Object[0]);
        String str = F.a.f2519a.get(this.d, "negative");
        Log.d("ASDHandler", N2.g("key = ", str), new Object[0]);
        for (H.m mVar : this.f3626f) {
            if (TextUtils.equals(str, mVar.f3225a)) {
                return mVar;
            }
        }
        Log.d("ASDHandler", "ASD watermark null", new Object[0]);
        return null;
    }

    public abstract ArrayList<H.m> c();
}
