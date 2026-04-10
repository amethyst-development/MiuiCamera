package A;

import A.C0602o0;
import Oc.h;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: A.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0582k0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f328a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0582k0(Object obj, int i10) {
        this.f328a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f328a) {
            case 0:
                C0602o0.a aVar = (C0602o0.a) obj;
                C0602o0 c0602o0 = (C0602o0) this.b;
                c0602o0.getClass();
                if (!((Boolean) V3.R0.impl().map(new C0597n0(0)).orElse(Boolean.FALSE)).booleanValue()) {
                    aVar.getClass();
                    int i10 = aVar.b;
                    int i11 = aVar.f355a;
                    if (i11 != i10) {
                        a4.d.impl().ifPresent(new C0592m0(aVar, 0));
                        float[] fArr = c0602o0.f347a;
                        float f10 = i11 > fArr.length - 1 ? 1.0f : fArr[i11];
                        Ib.i iVar = new Ib.i();
                        iVar.f3746a = "key_zoom";
                        Ib.g gVar = new Ib.g();
                        gVar.f3742a = new LinkedHashMap();
                        gVar.b = new LinkedHashMap();
                        gVar.e = new LinkedHashMap();
                        iVar.b = gVar;
                        iVar.c(aVar.d ? "auto_orientation" : "auto_face", "attr_zoom_adjusted_mode");
                        iVar.c(Wb.g.n(f10), "attr_zoom_ratio");
                        iVar.d();
                        c0602o0.f348c = i11;
                    }
                } else {
                    c0602o0.f350g = true;
                }
                break;
            case 1:
                ((Bd.b) this.b).invoke(obj);
                break;
            default:
                h.a aVar2 = (h.a) this.b;
                aVar2.getClass();
                Oc.h hVar = Oc.h.this;
                Log.d(hVar.f6230a, "create bitmap success: " + ((Boolean) obj) + ", video file exists: " + new File(hVar.f6231a0).exists(), new Object[0]);
                break;
        }
    }
}
