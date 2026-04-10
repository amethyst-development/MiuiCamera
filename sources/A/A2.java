package A;

import V3.InterfaceC1058a;
import com.android.camera.CameraAppImpl;
import com.android.camera.data.observeable.RxData;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.vlog.vv.FragmentVVGallery;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5a;
    public final /* synthetic */ Object b;

    public /* synthetic */ A2(Object obj, int i10) {
        this.f5a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws InterruptedException {
        Object obj2 = this.b;
        switch (this.f5a) {
            case 0:
                int i10 = CameraAppImpl.f12143f;
                ((CameraAppImpl) obj2).getClass();
                Log.e("CameraAppImpl", X.j((Throwable) obj, new StringBuilder("delete inner task: ")), new Object[0]);
                break;
            case 1:
                FragmentLiveReview.Zc((FragmentLiveReview) obj2, (Integer) obj);
                break;
            case 2:
                H2.g gVar = (H2.g) obj2;
                gVar.getClass();
                Log.e("WatermarkGeocoder", X.j((Throwable) obj, new StringBuilder("startLocationUpdates Error occurred: ")), new Object[0]);
                ArrayList<String> arrayList = gVar.e;
                if (arrayList != null) {
                    arrayList.clear();
                    gVar.e = null;
                }
                InterfaceC1058a.impl().ifPresent(new C0617r1(18));
                gVar.j();
                break;
            case 3:
                ((V2.e) obj2).invoke(obj);
                break;
            case 4:
                ((Bg.n) obj2).invoke(obj);
                break;
            case 5:
                FragmentVVGallery fragmentVVGallery = (FragmentVVGallery) obj2;
                fragmentVVGallery.e = (com.xiaomi.microfilm.vlog.vv.p) obj;
                fragmentVVGallery.yh();
                break;
            case 6:
                FragmentVVProcess.Zc((FragmentVVProcess) obj2, (RxData.c) obj);
                break;
            case 7:
                CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
                FragmentFu2Emoticon fragmentFu2Emoticon = (FragmentFu2Emoticon) obj2;
                fragmentFu2Emoticon.Gd();
                if (!fragmentFu2Emoticon.f19570q) {
                    fragmentFu2Emoticon.Td();
                } else {
                    fragmentFu2Emoticon.f19570q = false;
                    fragmentFu2Emoticon.ie();
                }
                break;
            case 8:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                m3.n nVar = (m3.n) obj2;
                nVar.getClass();
                String str = m3.n.f24038g;
                Log.d(str, "initFirstLoader load start", new Object[0]);
                aVar.h(nVar.a(aVar));
                aVar.d(false);
                Log.d(str, "initFirstLoader load end", new Object[0]);
                break;
            default:
                ((X0.c) obj2).invoke(obj);
                break;
        }
    }
}
