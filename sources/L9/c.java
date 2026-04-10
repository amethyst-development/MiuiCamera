package L9;

import A.H2;
import com.android.camera.R;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.function.Consumer;
import n9.C3009B;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4827a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ c(int i10, ArrayList arrayList) {
        this.f4827a = i10;
        this.b = arrayList;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f4827a) {
            case 0:
                K9.a aVar = (K9.a) obj;
                K9.a aVar2 = new K9.a(aVar.f4259a, aVar.b, aVar.f4260c, aVar.d, new ArrayList());
                aVar.e.forEach(new H2(aVar2, 3));
                this.b.add(aVar2);
                break;
            default:
                for (com.xiaomi.cam.watermark.b bVar : ((C3009B) obj).b) {
                    if (bVar.l().f28812c.f30042h && r.d(bVar) && bVar.l().f28812c.f30045k.contains("showexternal")) {
                        Log.d("WatermarkTopMenu", "initWatermarkAdapterSimple: " + bVar.G() + " is support", new Object[0]);
                        this.b.add(new F2.g(bVar.l().f28812c.f30041g.f30054h.contains("leica") ? R.drawable.ic_watermark_top_icon_leica_simple : R.drawable.ic_watermark_top_icon_regular_simple, bVar.G(), bVar.G(), bVar.z(), bVar));
                    }
                }
                break;
        }
    }
}
